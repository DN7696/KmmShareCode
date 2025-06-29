package com.datnguyen.a76.mealideal.core.appfirebase

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

actual class FbFireStore {
    private val firestore = Firebase.firestore

    actual suspend fun getDocument(collection: String, documentId: String): Map<String, Any>? {
        return firestore.collection(collection)
            .document(documentId)
            .get()
            .await()
            .data
    }

    actual suspend fun getDocuments(collection: String): List<Map<String, Any>> {
        return firestore.collection(collection)
            .get()
            .await()
            .documents
            .mapNotNull { it.data }
    }

    actual suspend fun addDocument(collection: String, data: Map<String, Any>): String {
        val docRef = firestore.collection(collection)
            .add(data)
            .await()
        return docRef.id
    }

    actual suspend fun updateDocument(
        collection: String,
        documentId: String,
        data: Map<String, Any>
    ) {
        firestore.collection(collection)
            .document(documentId)
            .update(data)
            .await()
    }

    actual suspend fun deleteDocument(collection: String, documentId: String) {
        firestore.collection(collection)
            .document(documentId)
            .delete()
            .await()
    }

    actual suspend fun queryDocuments(
        collection: String,
        field: String,
        value: Any,
        operator: String
    ): List<Map<String, Any>> {
        return firestore.collection(collection)
            .whereEqualTo(field, value)
            .get()
            .await()
            .documents
            .mapNotNull { it.data }
    }
}