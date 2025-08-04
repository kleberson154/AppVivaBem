package com.kleberson.vivabem.model

data class Medicines(val id: Int, val name: String, val time: String) {
    override fun toString(): String {
        return "Medicines(id=$id, name='$name', type='$time')"
    }
}