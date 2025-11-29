package com.ejemplodao.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.ejemplodao.db.ConnectToDB;
import com.ejemplodao.ifaces.IDao;
import com.ejemplodao.models.Profesor;

public class ProfesorDao implements IDao<Profesor, Integer>{
    private final Connection connection;
    private PreparedStatement preQuery;
    private boolean isSuccess = false;

    private final Profesor profesor;
    private final List<Profesor> profesores;

        private static final String INSERT_PROFESOR = "INSERT INTO Profesores (DNI, nombre, apellido, direccion, fecha_nacimiento, CP, telefono) VALUES(?,?,?,?,?,?,?)";

    public ProfesorDao(){
        connection = ConnectToDB.getInstance().getConnection();
        profesor = new Profesor();
        profesores = new ArrayList<>();
    }

    @Override
    public boolean createRecord(Profesor modelo) {
        try {
            preQuery = connection.prepareStatement(INSERT_PROFESOR);
            preQuery.setString(1, modelo.getDni());
            preQuery.setString(2, modelo.getNombre());
            preQuery.setString(3, modelo.getApellido());
            preQuery.setString(4, modelo.getDireccion());
            preQuery.setString(5, modelo.getFechaNacimiento());
            preQuery.setInt(6, modelo.getCp());
            preQuery.setInt(7, modelo.getTelefono());

            // Mostrar consulta
            System.out.println(preQuery);

            if(preQuery.executeUpdate() > 0 ){
                isSuccess = true;
            }

        } catch (SQLException e) {
            Logger.getLogger(ProfesorDao.class.getName()).log(Level.SEVERE,null,e.getMessage());
        }
        return isSuccess;
    }

    @Override
    public Profesor readRecord(Integer idModel) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readRecord'");
    }

}
