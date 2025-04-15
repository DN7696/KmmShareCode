package com.datnguyen.a76.mealideal.core.appfirebase

class FbIosFireStore: FbFireStore {
//    private val firestore = FIRFirestore.firestore()

    override suspend fun getDocument(collection: String, documentId: String): Map<String, Any>? {
        return try {
//            firestore.collectionWithPath(collection)
//                .documentWithPath(documentId)
//                .getDocument()
//                .data as? Map<String, Any>
            null
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getDocuments(collection: String): List<Map<String, Any>> {
        TODO("Not yet implemented")
    }

    override suspend fun addDocument(collection: String, data: Map<String, Any>): String {
        TODO("Not yet implemented")
    }

    override suspend fun updateDocument(
        collection: String,
        documentId: String,
        data: Map<String, Any>
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun deleteDocument(collection: String, documentId: String) {
        TODO("Not yet implemented")
    }

    override suspend fun queryDocuments(
        collection: String,
        field: String,
        value: Any,
        operator: String
    ): List<Map<String, Any>> {
        TODO("Not yet implemented")
    }

}