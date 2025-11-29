package com.ejemplodao.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ConnectToDB {
    private static ConnectToDB connectInstance;
    private Connection connection;

    private static final String URL = "jdbc:sqlite:c:\\bddao\\academia.db";

    private ConnectToDB(){
        try {
            connection = DriverManager.getConnection(URL);
            System.out.println("Conectado");
        }catch (Exception e){

            Logger.getLogger(ConnectToDB.class.getName()).log(Level.SEVERE,null,e.getMessage());
        }
    }

    public static ConnectToDB getInstance(){
        if (connectInstance == null){
            connectInstance = new ConnectToDB();
        }
        return connectInstance;
    }

    public Connection getConnection(){
        return connection;
    }
}
