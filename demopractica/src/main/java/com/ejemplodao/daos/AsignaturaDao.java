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
import com.ejemplodao.models.Asignatura;


public class AsignaturaDao implements IDao<Asignatura, Integer>{
    private final Connection connection;
    private PreparedStatement preQuery;
    private boolean isSuccess = false;

    private final Asignatura asignatura;
    private final List<Asignatura> asignaturas;

        private static final String INSERT_ASIGNATURA = "INSERT INTO Asignaturas (codigo, nombre, horas) VALUES(?,?,?)";

    public AsignaturaDao(){
        connection = ConnectToDB.getInstance().getConnection();
        asignatura = new Asignatura();
        asignaturas = new ArrayList<>();
    }

    @Override
    public boolean createRecord(Asignatura modelo) {
        try {
            preQuery = connection.prepareStatement(INSERT_ASIGNATURA);
            preQuery.setInt(1, modelo.getCodigo());
            preQuery.setString(2, modelo.getNombre());
            preQuery.setInt(3, modelo.getHoras());

            // Mostrar consulta
            System.out.println(preQuery);

            if(preQuery.executeUpdate() > 0 ){
                isSuccess = true;
            }

        } catch (SQLException e) {
            Logger.getLogger(AsignaturaDao.class.getName()).log(Level.SEVERE,null,e.getMessage());
        }
        return isSuccess;
    }

    @Override
    public Asignatura readRecord(Integer idModel) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readRecord'");
    }

}
