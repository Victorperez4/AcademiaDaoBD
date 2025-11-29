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
import com.ejemplodao.models.Curso;

public class CursoDao implements IDao<Curso, Integer>{
    private final Connection connection;
    private PreparedStatement preQuery;
    private boolean isSuccess = false;

    private final Curso curso;
    private final List<Curso> cursos;

        private static final String INSERT_CURSO = "INSERT INTO Cursos (codigo, nombre) VALUES(?,?)";

    public CursoDao(){
        connection = ConnectToDB.getInstance().getConnection();
        curso = new Curso();
        cursos = new ArrayList<>();
    }

    @Override
    public boolean createRecord(Curso modelo) {
        try {
            preQuery = connection.prepareStatement(INSERT_CURSO);
            preQuery.setInt(1, modelo.getCodigo());
            preQuery.setString(2, modelo.getNombre());

            // Mostrar consulta
            System.out.println(preQuery);

            if(preQuery.executeUpdate() > 0 ){
                isSuccess = true;
            }

        } catch (SQLException e) {
            Logger.getLogger(CursoDao.class.getName()).log(Level.SEVERE,null,e.getMessage());
        }
        return isSuccess;
    }

    @Override
    public Curso readRecord(Integer idModel) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readRecord'");
    }

}
