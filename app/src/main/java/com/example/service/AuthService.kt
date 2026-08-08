package com.example.service

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

object AuthService {

    private fun getAuth(): FirebaseAuth? {
        return try {
            FirebaseAuth.getInstance()
        } catch (e: Exception) {
            null
        }
    }

    val currentUser: FirebaseUser?
        get() = getAuth()?.currentUser

    val isUserLoggedIn: Boolean
        get() = currentUser != null

    val userEmail: String?
        get() = currentUser?.email

    suspend fun signInWithEmail(email: String, pass: String): Result<FirebaseUser?> {
        val auth = getAuth()
        if (auth == null) {
            return Result.failure(Exception("Firebase Auth offline mode. Local session active."))
        }
        return suspendCancellableCoroutine { continuation ->
            auth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener { result ->
                    if (continuation.isActive) continuation.resume(Result.success(result.user))
                }
                .addOnFailureListener { exception ->
                    if (continuation.isActive) continuation.resume(Result.failure(exception))
                }
        }
    }

    suspend fun signUpWithEmail(email: String, pass: String): Result<FirebaseUser?> {
        val auth = getAuth()
        if (auth == null) {
            return Result.failure(Exception("Firebase Auth offline mode. Local session active."))
        }
        return suspendCancellableCoroutine { continuation ->
            auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener { result ->
                    if (continuation.isActive) continuation.resume(Result.success(result.user))
                }
                .addOnFailureListener { exception ->
                    if (continuation.isActive) continuation.resume(Result.failure(exception))
                }
        }
    }

    fun signOut() {
        try {
            getAuth()?.signOut()
        } catch (_: Exception) {}
    }
}
