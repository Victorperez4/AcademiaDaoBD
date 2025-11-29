package com.ejemplodao.factory;
import com.ejemplodao.daos.EstudianteDao;
import com.ejemplodao.ifaces.IDao;

public class DaoFactory {

    public enum DaoType{
        ESTUDIANTE
    }

    @SuppressWarnings("unchecked")
    public static <T, V> IDao<T, V> getDao(DaoType daoType) {
        return switch (daoType) {
            case ESTUDIANTE -> (IDao<T, V>) new EstudianteDao();
        };
    }
}