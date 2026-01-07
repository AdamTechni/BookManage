package com.example.bookmanage.data.local

import android.content.Context
import android.content.SharedPreferences

class FavoritesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        "book_favorites",
        Context.MODE_PRIVATE
    )
    
    companion object {
        private const val KEY_FAVORITES = "favorites"
        private const val SEPARATOR = ","
    }
    
    fun addFavorite(id: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.add(id)
        saveFavorites(favorites)
    }
    
    fun removeFavorite(id: String) {
        val favorites = getFavorites().toMutableSet()
        favorites.remove(id)
        saveFavorites(favorites)
    }
    
    fun isFavorite(id: String): Boolean {
        return getFavorites().contains(id)
    }
    
    fun getFavorites(): Set<String> {
        val favoritesString = prefs.getString(KEY_FAVORITES, "") ?: ""
        return if (favoritesString.isEmpty()) {
            emptySet()
        } else {
            favoritesString.split(SEPARATOR).toSet()
        }
    }
    
    private fun saveFavorites(favorites: Set<String>) {
        prefs.edit()
            .putString(KEY_FAVORITES, favorites.joinToString(SEPARATOR))
            .apply()
    }
}
