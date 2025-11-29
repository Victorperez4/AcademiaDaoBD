package com.ejemplodao.ifaces;

import java.util.List;

import com.ejemplodao.models.Estudiante;

public interface IDao<T, V> {

    /**
     * 
     * @param model objeto que va a guardar
     * @return true si se ha creado bien
     */
    public boolean createRecord(T model);

    /**
     * 
     * @param idModel Clave del registro a consultar
     * @return Registro encontrado casteado al modelo
     */
    public T readRecord(V dniEstudiante);

    /**
     * 
     * @param model Datos nuevos
     * @param dniEstudiante Id de registro a cambiar
     * @return
     */
    public boolean updateRecord(T model, V dniEstudiante);

    /**
     * 
     * @param dniEstudiante Id del registro a eliminar
     * @return True si no ha petado
     */
    public boolean deleteRecord(V dniEstudiante);

    /**
     * 
     * @return Devuelve todos los registro de una entidad
     */
    public List<T> readRecords();

    Object execute(String action, Estudiante modelo, String dniEstudiante);

}