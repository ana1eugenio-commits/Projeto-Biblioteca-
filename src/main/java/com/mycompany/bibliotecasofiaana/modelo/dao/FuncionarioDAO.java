package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDAO extends GenericoDAO<Funcionario>{

    
    public void salvar(Funcionario objFuncionario){

        String sql =
        "INSERT INTO funcionario(" +
        "nomeFuncionario, cpf, dataNascimento, email, " +
        "telefone, cargo, dataContratacao, salario)" +
        " VALUES(?,?,?,?,?,?,?,?)";

        save(sql,

        objFuncionario.getNomeFuncionario(),
        objFuncionario.getCpf(),
        objFuncionario.getDataNascimento(),
        objFuncionario.getEmail(),
        objFuncionario.getTelefone(),
        objFuncionario.getCargo(),
        objFuncionario.getDataContratacao(),
        objFuncionario.getSalario()

        );
    }


    
    public void alterar(Funcionario objFuncionario){

        String sql =
        "UPDATE funcionario SET " +
        "nomeFuncionario=?, " +
        "cpf=?, " +
        "dataNascimento=?, " +
        "email=?, " +
        "telefone=?, " +
        "cargo=?, " +
        "dataContratacao=?, " +
        "salario=? " +
        "WHERE codFuncionario=?";

        save(sql,

        objFuncionario.getNomeFuncionario(),
        objFuncionario.getCpf(),
        objFuncionario.getDataNascimento(),
        objFuncionario.getEmail(),
        objFuncionario.getTelefone(),
        objFuncionario.getCargo(),
        objFuncionario.getDataContratacao(),
        objFuncionario.getSalario(),
        objFuncionario.getCodFuncionario()

        );
    }


    
    public void excluir(Funcionario objFuncionario){

        String sql =
        "DELETE FROM funcionario WHERE codFuncionario=?";

        save(sql,
        objFuncionario.getCodFuncionario());

    }



    
    public Funcionario buscarPorId(int id){

        String sql =
        "SELECT * FROM funcionario WHERE codFuncionario=?";

        return buscarPorId(
                sql,
                new FuncionarioRowMapper(),
                id);

    }



   
    public List<Funcionario> buscarTodos(){

        String sql =
        "SELECT * FROM funcionario";

        return buscarTodos(
                sql,
                new FuncionarioRowMapper());

    }



    public class FuncionarioRowMapper
            implements RowMapper<Funcionario>{

        @Override
        public Funcionario mapRow(ResultSet rs)
                throws SQLException{

            Funcionario objFuncionario =
                    new Funcionario();

            objFuncionario.setCodFuncionario(
                    rs.getInt("codFuncionario"));

            objFuncionario.setNomeFuncionario(
                    rs.getString("nomeFuncionario"));

            objFuncionario.setCpf(
                    rs.getString("cpf"));

            objFuncionario.setDataNascimento(
                    rs.getDate("dataNascimento"));

            objFuncionario.setEmail(
                    rs.getString("email"));

            objFuncionario.setTelefone(
                    rs.getString("telefone"));

            objFuncionario.setCargo(
                    rs.getString("cargo"));

            objFuncionario.setDataContratacao(
                    rs.getDate("dataContratacao"));

            objFuncionario.setSalario(
                    rs.getDouble("salario"));

            return objFuncionario;
        }

    }

}