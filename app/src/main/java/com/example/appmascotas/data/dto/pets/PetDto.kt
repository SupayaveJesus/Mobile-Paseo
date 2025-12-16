package com.example.appmascotas.data.remote.dto.pets

import com.google.gson.annotations.SerializedName

data class PetDto(
    val id: Int? = null,

    @SerializedName("owner_id")
    val ownerId: Int? = null,

    val name: String? = null,

    @SerializedName(value = "species", alternate = ["type"])
    val species: String? = null,

    val notes: String? = null,

    @SerializedName(value = "photoUrl", alternate = ["photo_url", "photo"])
    val photoUrl: String? = null,
) {
    fun resolvedPhotoUrl(): String? =
        photoUrl?.takeIf { it.isNotBlank() && it.lowercase() != "null" }
}
