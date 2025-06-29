package com.datnguyen.a76.mealideal.core.appfirebase


actual class FbFireStore {
//    private val firestore = FIRFirestore.firestore()

    actual suspend fun getDocument(collection: String, documentId: String): Map<String, Any>? {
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

    actual suspend fun getDocuments(collection: String): List<Map<String, Any>> {
        return emptyList()
    }

    actual suspend fun addDocument(collection: String, data: Map<String, Any>): String {
        return ""
    }

    actual suspend fun updateDocument(
        collection: String,
        documentId: String,
        data: Map<String, Any>
    ) {
    }

    actual suspend fun deleteDocument(collection: String, documentId: String) {
    }

    actual suspend fun queryDocuments(
        collection: String,
        field: String,
        value: Any,
        operator: String
    ): List<Map<String, Any>> {
        return emptyList()
    }

}