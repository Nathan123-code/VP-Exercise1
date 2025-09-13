package com.nathan.wizardadventure

class Enemy(val type: String, val maxHp: Int) {
    var Hp = maxHp
    val isAlive: Boolean get() = Hp > 0

    fun takeDamage(damage: Int){
        Hp -= damage
        if (Hp < 0) Hp = 0
    }

    fun attack(player: Player){
        player.takeDamage(10)
        println("Enemy attacks for 10 damage!")
    }

    fun showStatus(){
        println("${type}mon")
        println("HP: $Hp/$maxHp")
        println("Type: $type")
    }
}