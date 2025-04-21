package com.datnguyen.a76.mealideal.core.domain.extensions

fun <T> MutableList<T>.replaceBy(newItem: T, condition: (T) -> Boolean): MutableList<T> {
    val index = indexOfFirst(condition)
    if (index != -1) {
        this[index] = newItem
    }
    return this
}

fun <T> MutableList<T>.replaceBy(newItem: T, index: Int): MutableList<T> {
    if (index < 0 || index >= size) {
        throw IndexOutOfBoundsException("Index $index is out of bounds for list of size $size")
    }
    this[index] = newItem
    return this
}