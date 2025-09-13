package com.nathan.wizardadventure

import kotlin.random.Random

class WizardAdventure {
    private lateinit var player: Player
    private var isRunning = true

    fun start() {
        while (true) {
            println("What's your name?")
            val name = readlnOrNull()
            if (name.isNullOrBlank()) {
                println("Name cannot be empty!")
                continue
            }
            player = Player(name)
            println("Good luck, $name! You're gonna need it!")
            break
        }

        while (isRunning && player.isAlive) {
            mainMenu()
        }

        while (!player.isAlive) {
            println("You Died! Restarting...")
            start()
            break
        }
    }

    private fun mainMenu() {
        while (true) {
            println("What will you do?")
            println("1. View Stats")
            println("2. Enter Battle")
            println("3. Exit")
            println("Choose: ")

            val input = readlnOrNull()
            val choice = input?.toIntOrNull()
            when (choice) {
                1 -> {
                    viewStats()
                    break
                }
                2 -> {
                    startBattle()
                    break
                }
                3 -> {
                    println("Good Bye!")
                    isRunning = false
                    break
                }
                else -> println("Invalid choice")
            }
        }
    }

    private fun viewStats() {
        while (true) {
            player.showStats()
            println("a. Drink Mana Potion")
            println("b. Drink Health Potion")
            println("c. Change Name")
            println("d. Back")
            print("Choose: ")

            when (readLine()?.trim()?.lowercase()) {
                "a" -> player.drinkManaPotion()
                "b" -> player.drinkHealthPotion()
                "c" -> changeName()
                "d" -> break
                else -> println("Invalid choice!!")
            }
        }
    }

    fun changeName() {
        while (true) {
            print("Enter new name: ")
            val newName = readLine()
            if (!newName.isNullOrBlank()) {
                player.name = newName
                println("Name changed successfully!!")
                break
            } else {
                println("Name cannot be empty!")
            }
        }
    }

    fun startBattle() {
        val enemy = createRandomEnemy()
        val battle = Battle(player, enemy)
        battle.start()
    }

    fun createRandomEnemy(): Enemy {
        val types = listOf("Fire", "Water", "Grass")
        val randomType = types.random()
        val randomHp = Random.nextInt(30, 61)
        return Enemy(randomType, randomHp)
    }
}
