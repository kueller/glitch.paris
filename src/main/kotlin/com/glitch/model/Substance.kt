package com.glitch.model

import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

object SubstanceTable : IntIdTable("substance") {
    val name = varchar("name", 100)
    val brand = varchar("brand", 100).nullable()
    val commonName = varchar("common_name", 100).nullable()
    val notes = varchar("notes", 256).nullable()
}

class Substance(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Substance>(SubstanceTable) {
        fun getAll(): List<Substance> = transaction { Substance.all().sortedBy { it.name } }
    }

    var name: String by SubstanceTable.name
    var brand: String? by SubstanceTable.brand
    var commonName: String? by SubstanceTable.commonName
    var notes: String? by SubstanceTable.notes
}