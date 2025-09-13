package com.nathan.wizardadventure

class Player(var name: String? = null) {
    var maxHp = 50
    var Hp = 50
    var maxMana = 30
    var mana = 30
    var kills = 0
    var killsNeeded = 5
    var manaPotions = 5
    var healthPotions = 5
    var isEvolved = false
    var lifesteal = 0

    val isAlive: Boolean get() = Hp > 0

    fun showStats(){
        println("Name: $name")
        println("HP: $Hp/$maxHp")
        println("Mana: $mana/$maxMana")
        println("Kills: $kills/$killsNeeded")
        println("Health Potions: $healthPotions")
        println("Mana Potions: $manaPotions")
        println("Lifesteal: $lifesteal%")
        if (isEvolved) {
            println("You have evolved! You are stronger now!")
            println("Lifesteal: $lifesteal")
        }
    }

    fun basicAttack(enemy: Enemy): Int {
        val damage = 7 // Example fixed damage
        enemy.takeDamage(damage)
        return damage
    }

    fun drinkManaPotion() {
        if (manaPotions > 0) {
            mana += 15
            if(mana > maxMana) mana = maxMana
            manaPotions--
        } else{
            println("No mana potions left!")
        }
    }

    fun drinkHealthPotion() {
        if (healthPotions > 0) {
            Hp += 25
            if(Hp > maxHp) Hp = maxHp
            healthPotions--
        } else{
            println("No health potions left!")
        }
    }

    fun attack(enemy: Enemy, spellType: String): Int {
        if (mana < 10) {
            println("not enough mana!")
            return 0
        }

        mana -= 10
        var damage = 10

        if (isEvolved) {
            damage = (damage * 1.5).toInt()
        }

        when {
            spellType == "Fire" && enemy.type == "Grass" -> {
                damage *= 2
                println("It's super effective!")
            }
            spellType == "Water" && enemy.type == "Fire" -> {
                damage *= 2
                println("It's super effective!")
            }
            spellType == "Grass" && enemy.type == "Water" -> {
                damage *= 2
                println("It's super effective!")
            }
        }

        enemy.takeDamage(damage)

        if (isEvolved && lifesteal > 0) {
            val heal = lifesteal
            if (heal > (maxHp - Hp)){
                Hp = maxHp
            } else {
                Hp += heal
                println("You healed $heal HP from lifesteal!")
            }
        }

        return damage
    }

    fun takeDamage(damage: Int) {
        Hp -= damage
        if (Hp < 0) Hp = 0
    }

    fun addKill(){
        kills++
        if (isEvolved) {
            lifesteal++
            println("Lifesteal +1!")
        } else if (kills >= killsNeeded){
            evolve()
        }
    }

    fun evolve(){
        isEvolved = true
        maxHp = (maxHp * 1.5).toInt()
        maxMana = (maxMana * 1.5).toInt()
        Hp = maxHp
        mana = maxMana
        lifesteal = 1
        println("$name has evolved! Stats increased!")
    }

}