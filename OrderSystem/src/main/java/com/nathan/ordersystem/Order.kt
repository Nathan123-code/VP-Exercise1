package com.nathan.ordersystem

class Order (
    val customerName: String,
    val items: List<OrderedItem>
){
    fun totalPrice(): Double{
        var total = 0.0
        for (item in items) {
            total += item.totalPrice()
        }
        return total
    }

    fun showOrder(){
        println("Order for $customerName")
        for (item in items) {
            println("${item.menu.name} x${item.quantity} - \$${item.totalPrice()}")
        }
        println("Total: Rp${totalPrice()}")
    }
}