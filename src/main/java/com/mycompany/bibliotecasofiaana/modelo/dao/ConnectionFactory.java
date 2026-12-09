/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecasofiaana.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author 16387412633
 */
public class ConnectionFactory {
    // Nome do banco (igual ao usado em sql/usuario_e_recuperacao.sql).
    // Ajuste para o nome exato do banco criado no seu MySQL, se for diferente.
    private static final String DB_URL = "jdbc:mysql://localhost:3306/bliblioteca_infog_sofiaeana?useSSL=false&zeroDateTimeBehavior=CONVERT_TO_NULL";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "1234";
    
    
    private static ConnectionFactory instance;
    
    
    private ConnectionFactory(){
        try{
            Class.forName(DB_DRIVER);
        }catch(ClassNotFoundException ex){
            throw new RuntimeException("Driver do banco de dados não encontrado.", ex);
        }
    }
    
    
    public static ConnectionFactory getInstance(){
        if(instance==null){
            instance = new ConnectionFactory();
        }
        return instance;
    }
    
    public Connection getConnection() throws SQLException{
        return DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
    }
    
    public PreparedStatement getPreparedStatement(String sql) throws SQLException{
        Connection con = getConnection();
        return con.prepareStatement(sql, 1);
    }
}