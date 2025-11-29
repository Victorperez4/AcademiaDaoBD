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
import com.ejemplodao.models.Aula;
import com.ejemplodao.models.Profesor;

public class AulaDao implements IDao<Aula, Integer>{
    private final Connection connection;
    private PreparedStatement preQuery;
    private boolean isSuccess = false;

    private final Aula aula;
    private final List<Profesor> aulas;

        private static final String INSERT_AULA = "INSERT INTO Aulas (codigo, piso, pupitres) VALUES(?,?,?)";

    public AulaDao(){
        connection = ConnectToDB.getInstance().getConnection();
        aula = new Aula();
        aulas = new ArrayList<>();
    }

    @Override
    public boolean createRecord(Aula modelo) {
        try {
            preQuery = connection.prepareStatement(INSERT_AULA);
            preQuery.setInt(1, modelo.getCodigo());
            preQuery.setInt(2, modelo.getPiso());
            preQuery.setInt(3, modelo.getPupitres());

            // Mostrar consulta
            System.out.println(preQuery);

            if(preQuery.executeUpdate() > 0 ){
                isSuccess = true;
            }

        } catch (SQLException e) {
            Logger.getLogger(AulaDao.class.getName()).log(Level.SEVERE,null,e.getMessage());
        }
        return isSuccess;
    }

    @Override
    public Aula readRecord(Integer idModel) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readRecord'");
    }

}
