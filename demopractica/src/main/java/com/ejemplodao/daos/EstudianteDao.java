package com.ejemplodao.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.ejemplodao.db.ConnectToDB;
import com.ejemplodao.ifaces.IDao;
import com.ejemplodao.models.Estudiante;

public class EstudianteDao implements IDao<Estudiante, String>{
    private final Connection connection;
    private PreparedStatement preQuery;
    private boolean isSuccess = false;

    private final Estudiante estudiante;
    private final List<Estudiante> estudiantes;

    private static final String INSERT_ESTUDIANTE = "INSERT INTO Estudiantes (DNI, nombre, apellido, direccion, fecha_nacimiento, CP, telefono) VALUES(?,?,?,?,?,?,?)";
    private static final String SELECT_ESTUDIANTE_BY_ID = "SELECT DNI, nombre, apellido, direccion, fecha_nacimiento, CP, telefono FROM Estudiantes WHERE DNI = ?";
    private static final String UPDATE_ESTUDIANTE = "UPDATE Estudiantes SET DNI = ?, nombre = ?, apellido = ?, direccion = ?, fecha_nacimiento = ?, CP = ?, telefono = ? WHERE DNI = ?";
    private static final String DELETE_ESTUDIANTE = "DELETE FROM Estudiantes WHERE DNI = ?";
    private static final String SELECT_ALL_ESTUDIANTES = "SELECT DNI, nombre, apellido, direccion, fecha_nacimiento, CP, telefono FROM Estudiantes";  

    public EstudianteDao(){
        connection = ConnectToDB.getInstance().getConnection();
        estudiante = new Estudiante();
        estudiantes = new ArrayList<>();
    }

    @Override
    public boolean createRecord(Estudiante modelo) {
        try {
            preQuery = connection.prepareStatement(INSERT_ESTUDIANTE);
            preQuery.setString(1, modelo.getDni());
            preQuery.setString(2, modelo.getNombre());
            preQuery.setString(3, modelo.getApellido());
            preQuery.setString(4, modelo.getDireccion());
            preQuery.setString(5, modelo.getFechaNacimiento());
            preQuery.setInt(6, modelo.getCp());
            preQuery.setInt(7, modelo.getTelefono());

            // Mostrar consulta
            System.out.println(preQuery);
            System.out.println("Estudiante registrado");

            if(preQuery.executeUpdate() > 0 ){
                isSuccess = true;
            }

        } catch (SQLException e) {
            Logger.getLogger(EstudianteDao.class.getName()).log(Level.SEVERE,null,e.getMessage());
        }
        return isSuccess;
    }

    public Estudiante readRecord(String DNI) {
        try {
            preQuery = connection.prepareStatement(SELECT_ESTUDIANTE_BY_ID);
            preQuery.setString(1, DNI);
            ResultSet data = preQuery.executeQuery();

            if (data.next()) {
                estudiante.setDni(data.getString("dni"));
                estudiante.setNombre(data.getString("nombre"));
                estudiante.setApellido(data.getString("apellido"));
                estudiante.setDireccion(data.getString("direccion"));
                estudiante.setFechaNacimiento(data.getString("fecha_nacimiento"));
                estudiante.setCp(data.getInt("cp"));
                estudiante.setTelefono(data.getInt("telefono"));
            }
            else {
                return null;
            }
        } catch (SQLException ex) {
            Logger.getLogger(EstudianteDao.class.getName()).log(Level.SEVERE, null, ex);
        }

        return estudiante;
    }

    public boolean updateRecord(Estudiante model, String dni) {
        try {
            preQuery = connection.prepareStatement(UPDATE_ESTUDIANTE);
  
            preQuery.setString(1, model.getDni());
            preQuery.setString(2, model.getNombre());
            preQuery.setString(3, model.getApellido());
            preQuery.setString(4, model.getDireccion());
            preQuery.setString(5, model.getFechaNacimiento());
            preQuery.setInt(6, model.getCp());
            preQuery.setInt(7, model.getTelefono());


            if (preQuery.executeUpdate() > 0) {
                isSuccess = true;
            }

        } catch (SQLException ex) {
            Logger.getLogger(EstudianteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return isSuccess;
    }

    public boolean deleteRecord(String dni) {
        try {
            preQuery = connection.prepareStatement(DELETE_ESTUDIANTE);
            preQuery.setString(1, dni);

            if (preQuery.executeUpdate() > 0) {
                isSuccess = true;
            }

        } catch (SQLException ex) {
            Logger.getLogger(EstudianteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return isSuccess;
    }

    @Override
    public List<Estudiante> readRecords() {
        try {
            preQuery = connection.prepareStatement(SELECT_ALL_ESTUDIANTES);
            ResultSet data = preQuery.executeQuery();

            while (data.next()) {
                estudiantes.add(new Estudiante(data.getString("dni"), data.getString("nombre"), data.getString("apellido"), data.getString("direccion"), data.getString("fecha_nacimiento"), data.getInt("CP"), data.getInt("telefono")));
            }

        } catch (SQLException ex) {
            Logger.getLogger(EstudianteDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return estudiantes;
    }

    @Override
    public Object execute(String action, Estudiante modelo, String dniEstudiante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
}

