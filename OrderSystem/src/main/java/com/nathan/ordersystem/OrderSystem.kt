package com.nathan.ordersystem

class OrderSystem {
    val menu = mutableListOf<Menu>()
    val orders = mutableListOf<Order>()

    init{
        menu.add(Menu("Nasi Goreng", "Fried rice with egg and chicken", 15000.0))
        menu.add(Menu("Mie Goreng", "Fried noodle with egg and chicken",12000.0))
        menu.add(Menu("Mie Ayam", "Noodle soup with chicken", 13000.0))
    }


    fun start() {
        var option: Int
        do {
            mainMenu()
            option = readLine()?.toIntOrNull() ?: 0
            when (option) {
                1 -> makeOrder()
                2 -> viewOrder()
                3 -> viewMenu()
                4 -> addMenu()
                5 -> changeMenu()
                6 -> deleteMenu()
                7 -> println("Thank you!")
                else -> println("Invalid choice!")
            }
        } while (option != 7)
        println()
    }

    fun mainMenu() {
        println("=== MAIN MENU ===")
        println("1. Make Order")
        println("2. View Orders")
        println("3. View Menu")
        println("4. Add Menu Item")
        println("5. Change Menu Item")
        println("6. Delete Menu Item")
        println("7. Exit")
        print("Choose: ")
    }

    fun makeOrder() {
        if (menu.isEmpty()) {
            println("Menu is empty!")
            return
        }
        println("=== Make Order ===")
        print("Nama customer: ")
        val name = readLine()!!
        val items = mutableListOf<OrderedItem>()
        var ordering = true
        while (ordering) {
            viewMenu()
            val menuOption = numCheck("Choose menu item (0 to finish): ")
            if (menuOption == 0) {
                ordering = false
            } else if (menuOption in 1..menu.size) {
                val menuItem = menu[menuOption - 1]
                val quantity = numCheck("Quantity: ")
                if (quantity > 0) {
                    items.add(OrderedItem(menuItem, quantity))
                    println("${menuItem.name} x$quantity added to order.")
                } else {
                    println("Quantity must be greater than 0.")
                }
            } else {
                println("Invalid choice!")
            }
        }
        if (items.isNotEmpty()) {
            val order = Order(name, items)
            orders.add(order)
            println("Order placed successfully!")
            order.showOrder()
        } else {
            println("Order canceled")
        }
    }

    fun viewOrder() {
        println("=== VIEW ORDERS ===")
        if (orders.isEmpty()) {
            println("No orders found!")
        } else {
            for ((index, order) in orders.withIndex()) {
                println("${index + 1}. ${order.customerName}")
                order.items.forEach { item ->
                    println("- ${item.menu.name} - ${item.menu.description} - Rp${item.menu.price} x${item.quantity}")
                }
            }
        }
    }

    fun viewMenu() {
        println("=== VIEW MENU ===")
        if (menu.isEmpty()) {
            println("Menu is empty!")
        } else {
            for ((index, item) in menu.withIndex()) {
                println("${index + 1}. ${item.name} - ${item.description} - Rp${item.price}")
            }
        }
    }

    fun addMenu() {
        println("=== ADD MENU ITEM ===")
        print("Menu name: ")
        val name = readLine()!!
        print("Menu description: ")
        val description = readLine()!!
        val price = numCheck("Menu price: ").toDouble()
        menu.add(Menu(name, description, price))
        println("Menu '$name' added successfully!")
    }

    fun changeMenu() {
        if (menu.isEmpty()) {
            println("Menu is empty!")
            return
        }
        println("=== CHANGE MENU ITEM ===")
        viewMenu()
        val menuOption = numCheck("Choose menu item to change (0 to cancel): ")
        if (menuOption in 1..menu.size) {
            val menuItem = menu[menuOption - 1]
            print("New name: ")
            val newName = readLine()!!.ifEmpty { menuItem.name }
            print("New description: ")
            val newDescription = readLine()!!.ifEmpty { menuItem.description }
            val newPrice = numCheck("New price (0 to keep ${menuItem.price}): ").toDouble()
            menu[menuOption - 1] = Menu(newName, newDescription, if (newPrice == 0.0) menuItem.price else newPrice)
            println("Menu item updated successfully!")
        } else {
            println("Invalid choice!")
        }
    }

    fun deleteMenu() {
        if (menu.isEmpty()) {
            println("Menu is empty!")
            return
        }
        println("=== DELETE MENU ITEM ===")
        viewMenu()
        val menuOption = numCheck("Choose menu item to delete (0 to cancel): ")
        if (menuOption in 1..menu.size) {
            val menuItem = menu[menuOption - 1]
            print("Are you sure you want to delete '${menuItem.name}'? (y/n): ")
            val confirm = readLine()!!.lowercase()
            if (confirm == "y") {
                menu.removeAt(menuOption - 1)
                println("Menu item deleted successfully!")
            } else {
                println("Deletion canceled.")
            }
        } else {
            println("Invalid choice!")
        }
    }

    fun numCheck(prompt: String): Int {
        while (true) {
            print(prompt)
            try {
                return readLine()!!.toInt()
            } catch (e: NumberFormatException) {
                println("Invalid input! Please enter a number.")
            }
        }
    }
}