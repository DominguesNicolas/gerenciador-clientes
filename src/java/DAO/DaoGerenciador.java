/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import util.Conexao;

/**
 *
 * @author alunocmc
 */
public class DaoGerenciador {
        /**
     * Método para cadastrar o cliente
     * 
     * @param cli
     * @throws ClassNotFoundException
     * @throws SQLException 
     */
    public void cadastrar(Cliente cli) throws ClassNotFoundException, SQLException{
        Connection con = Conexao.getConexao();
        String SQL = "insert into cliente(nome, cpf, email, tel, ende, dtnasc, status, sexo, estcivil) values (?,?,?,?,?,?,?,?,?)";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, cli.getNome());
        comando.setString(2, cli.getCpf());
        comando.setString(3, cli.getEmail());
        comando.setString(4, cli.getTel());
        comando.setString(5, cli.getEnde());
        comando.setString(6, cli.getDtnasc());
        comando.setString(7, cli.getStatus());
        comando.setString(8, cli.getSexo());
        comando.setString(9, cli.getEstadocivil());
        comando.execute();
        con.close();
    }
    
    /**
     * Método para deletar o cliente
     * 
     * @param cli
     * @throws ClassNotFoundException
     * @throws SQLException 
     */
    public void deletar(Cliente cli) throws ClassNotFoundException, SQLException{
        Connection con = Conexao.getConexao();
        String SQL = "delete from cliente where id = ?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setInt(1, cli.getId());
        comando.execute();
        con.close();
    }
    
    /**
     * Método para atualizar dados do cliente
     * 
     * @param cli
     * @throws ClassNotFoundException
     * @throws SQLException 
     */
    public void atualizar(Cliente cli) throws ClassNotFoundException, SQLException{
        Connection con = Conexao.getConexao();
        String SQL = "update cliente set nome = ?, email = ?, tel = ?, ende = ?, estcivil = ? where id = ?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, cli.getNome());
        comando.setString(2, cli.getEmail());
        comando.setString(3, cli.getTel());
        comando.setString(4, cli.getEnde());
        comando.setString(5, cli.getEstadocivil());
        comando.setInt(6, cli.getId()); 
        comando.execute();
        con.close();
    }
     /**
      * Método para consultar por ID
      * 
      * @param cli
      * @return
      * @throws ClassNotFoundException
      * @throws SQLException 
      */
    public Cliente consultarById(Cliente cli) throws ClassNotFoundException, SQLException{
        Connection con = Conexao.getConexao();
        String SQL = "select * from cliente where id = ?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setInt(1, cli.getId());
        ResultSet resultado = comando.executeQuery();
        Cliente c = new Cliente();
        if(resultado.next()){
            c.setId(resultado.getInt("id"));
            c.setNome(resultado.getString("nome"));
            c.setCpf(resultado.getString("cpf"));
            c.setEmail(resultado.getString("email"));
            c.setTel(resultado.getString("tel"));
            c.setEnde(resultado.getString("ende"));
            c.setDtnasc(resultado.getString("dtnasc"));
            c.setStatus(resultado.getString("status"));
            c.setSexo(resultado.getString("sexo"));
            c.setEstadocivil(resultado.getString("estcivil"));
        }
        con.close();
        return c;       
    }
     /**
      * Método para consultar todos os clientes
      * 
      * @return
      * @throws ClassNotFoundException
      * @throws SQLException 
      */
    public List<Cliente> consultarTodos() throws ClassNotFoundException, SQLException{
        Connection con = Conexao.getConexao();
        String SQL = "select * from cliente";
        PreparedStatement comando = con.prepareStatement(SQL);
        ResultSet resultado = comando.executeQuery();
        List<Cliente> listcli = new ArrayList<Cliente>();
        int cont = 0;
        while(resultado.next()){
            Cliente cli = new Cliente();
            cli.setId(resultado.getInt("id"));
            cli.setNome(resultado.getString("nome"));
            cli.setCpf(resultado.getString("cpf"));
            cli.setEmail(resultado.getString("email"));
            cli.setTel(resultado.getString("tel"));
            cli.setEnde(resultado.getString("ende"));
            cli.setDtnasc(resultado.getString("dtnasc"));
            cli.setStatus(resultado.getString("status"));
            cli.setSexo(resultado.getString("sexo"));
            cli.setEstadocivil(resultado.getString("estcivil"));
            listcli.add(cli);
        }
        con.close();
        return listcli;
    }
}
