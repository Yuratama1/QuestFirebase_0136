package com.ternakku.questfirebase_0136.repositori

import com.google.firebase.firestore.FirebaseFirestore
import com.ternakku.questfirebase_0136.modeldata.Siswa
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun editSatuSiswa(id: Long, siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {

    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        val snapshot = collection.get().await()

        return snapshot.documents.map { doc ->
            Siswa(
                id = doc.getLong("id") ?: 0L,
                nama = doc.getString("nama") ?: "",
                alamat = doc.getString("alamat") ?: "",
                telpon = doc.getString("telpon") ?: ""
            )
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val docRef = if (siswa.id == 0L) {
            collection.document()
        } else {
            collection.document(siswa.id.toString())
        }

        val idSiswa = siswa.id.takeIf { it != 0L }
            ?: docRef.id.hashCode().toLong()

        val data = hashMapOf(
            "id" to idSiswa,
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )

        docRef.set(data).await()
    }

    override suspend fun getSatuSiswa(id: Long): Siswa? {
        val query = collection
            .whereEqualTo("id", id)
            .get()
            .await()

        return query.documents.firstOrNull()?.let { doc ->
            Siswa(
                id = doc.getLong("id") ?: 0L,
                nama = doc.getString("nama") ?: "",
                alamat = doc.getString("alamat") ?: "",
                telpon = doc.getString("telpon") ?: ""
            )
        }
    }

    override suspend fun editSatuSiswa(id: Long, siswa: Siswa) {
        val docQuery = collection
            .whereEqualTo("id", id)
            .get()
            .await()

        val docId = docQuery.documents.firstOrNull()?.id
            ?: throw Exception("Data siswa dengan ID $id tidak ditemukan")

        collection.document(docId).set(
            mapOf(
                "id" to id,
                "nama" to siswa.nama,
                "alamat" to siswa.alamat,
                "telpon" to siswa.telpon
            )
        ).await()
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        val docQuery = collection
            .whereEqualTo("id", id)
            .get()
            .await()

        val docId = docQuery.documents.firstOrNull()?.id
            ?: throw Exception("Data siswa dengan ID $id tidak ditemukan")

        collection.document(docId).delete().await()
    }
}