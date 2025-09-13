package com.nathan.ordersystem

class OrderedItem (
    val menu: Menu,
    var quantity: Int
){
    fun totalPrice(): Double {
        return menu.price * quantity
    }
}