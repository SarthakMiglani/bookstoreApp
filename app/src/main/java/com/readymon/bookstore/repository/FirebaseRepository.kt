package com.readymon.bookstore.repository

import com.readymon.bookstore.model.Book
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class FirebaseRepository {
    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    init {
        // Enable offline persistence
        firestore.firestoreSettings = com.google.firebase.firestore.FirebaseFirestoreSettings.Builder()
            .setPersistenceEnabled(true)
            .build()
    }


    suspend fun signUp(email: String, password: String): Result<FirebaseUser> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            Result.success(result.user!!)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signIn(email: String, password: String): Result<FirebaseUser> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            Result.success(result.user!!)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut() {
        auth.signOut()
    }

    fun getCurrentUser(): FirebaseUser? = auth.currentUser


    suspend fun addToFavorites(book: Book): Result<Unit> {
        return try {
            val userId = getCurrentUser()?.uid ?: return Result.failure(Exception("User not logged in"))
            firestore.collection("users")
                .document(userId)
                .collection("favorites")
                .document(book.id)
                .set(book.toMap(), SetOptions.merge())
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeFromFavorites(bookId: String): Result<Unit> {
        return try {
            val userId = getCurrentUser()?.uid ?: return Result.failure(Exception("User not logged in"))
            firestore.collection("users")
                .document(userId)
                .collection("favorites")
                .document(bookId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getFavorites(): Flow<List<Book>> = callbackFlow {
        val userId = getCurrentUser()?.uid
        if (userId == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }

        val listener = firestore.collection("users")
            .document(userId)
            .collection("favorites")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val favorites = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(Book::class.java)
                } ?: emptyList()

                trySend(favorites)
            }

        awaitClose { listener.remove() }
    }

    suspend fun isFavorite(bookId: String): Boolean {
        return try {
            val userId = getCurrentUser()?.uid ?: return false
            val doc = firestore.collection("users")
                .document(userId)
                .collection("favorites")
                .document(bookId)
                .get()
                .await()
            doc.exists()
        } catch (e: Exception) {
            false
        }
    }
}