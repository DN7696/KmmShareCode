package com.datnguyen.a76.mealideal.composeappgateway

interface FbFireStoreGateway {
    suspend fun getDocument(collection: String, documentId: String): Map<String, Any>?
    suspend fun getDocuments(collection: String): List<Map<String, Any>>
    suspend fun addDocument(collection: String, data: Map<String, Any>): String
    suspend fun updateDocument(collection: String, documentId: String, data: Map<String, Any>)
    suspend fun deleteDocument(collection: String, documentId: String)
    suspend fun queryDocuments(
        collection: String,
        field: String,
        value: Any,
        operator: String = "=="
    ): List<Map<String, Any>>
}
