package com.example.integradorbitacoras.data.network.dao

import com.example.integradorbitacoras.data.network.model.EntradaFormulario

@Dao
interface EntradaFormulariodao {

    @Insert
    suspend fun insert(entrada: EntradaFormulario)

    @Update
    suspend fun update(entrada: EntradaFormulario)

    @Delete
    suspend fun delete(entrada: EntradaFormulario)

    @Query("SELECT * FROM entradas_formulario ORDER BY id DESC")
    fun getAll(): Flow<List<EntradaFormulario>>
}