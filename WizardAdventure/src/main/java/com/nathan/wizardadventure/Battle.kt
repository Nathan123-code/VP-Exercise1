package com.nathan.wizardadventure

class Battle(val player: Player, val enemy: Enemy) {
    fun start(){
        println("____ BATTLE _____")

        while(player.isAlive && enemy.isAlive){
            showBattleStatus()
            playerTurn()
            if (enemy.isAlive) enemy.attack(player)
        }

        endBattle()
    }

    fun showBattleStatus(){
        println("\n${player.name}")
        println("HP: ${player.Hp}/${player.maxHp}")
        println("Mana: ${player.mana}/${player.maxMana}")
        println("Health Pots: ${player.healthPotions}")
        println("Mana Pots: ${player.manaPotions}")
        enemy.showStatus()
    }

    fun playerTurn(){
        var actionTaken = false

        while(!actionTaken){
            println("Choose your action:")
            println("a. Fire Attack")
            println("b. Water Attack")
            println("c. Grass Attack")
            println("d. Drink Potion")
            println("e. Basic Attack")
            println("f. Run")

            when(readLine()?.trim()?.lowercase()) {
                "a" -> {
                    val damage = player.attack(enemy, "Fire")
                    if (damage > 0) println("You used Fire Attack for $damage damage!")
                    actionTaken = true
                }
                "b" -> {
                    val damage = player.attack(enemy, "Water")
                    if (damage > 0) println("You used Water Attack for $damage damage!")
                    actionTaken = true
                }
                "c" -> {
                    val damage = player.attack(enemy, "Grass")
                    if (damage > 0) println("You used Grass Attack for $damage damage!")
                    actionTaken = true
                }
                "d" -> drinkPotion()
                "e" -> {
                    val damage = player.basicAttack(enemy)
                    println("You used Basic Attack for $damage damage!")
                    actionTaken = true
                }
                "f" -> {
                    println("You ran away!")
                    enemy.Hp = 0
                    actionTaken = true
                }
                else -> println("Invalid choice!")
            }
        }
    }

    fun drinkPotion(){
        println("Drink:\n1. Health\n2. Mana\n3. Cancel")
        val input = readLine()
        val choice = input?.toIntOrNull()
        when(choice){
            1 -> player.drinkHealthPotion()
            2 -> player.drinkManaPotion()
            3 -> return
            else -> println("Invalid choice!")
        }
    }

    fun endBattle(){
        if (!enemy.isAlive){
            println("You Win!!")
            player.addKill()
        } else if (!player.isAlive){
            println("You Lose!!")
        }
    }
}
