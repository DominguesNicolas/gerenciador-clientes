/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.DaoGerenciador;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Cliente;

@WebServlet(name = "GerenciadorServlet", urlPatterns = {"/GerenciadorServlet"})
public class GerenciadorServlet extends HttpServlet {

    // ========================================================================
    // doPost: CADASTRAR, ATUALIZAR e DELETAR
    // ========================================================================

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        configurarRespostaJson(response);

        String acao = request.getParameter("acao");

        try {
            DaoGerenciador dao = new DaoGerenciador();

            if ("cadastrar".equals(acao)) {
                Cliente cli = extrairClienteCadastro(request);
                dao.cadastrar(cli);
                enviarSucesso(response, "Cliente cadastrado com sucesso!");

            } else if ("atualizar".equals(acao)) {
                Cliente cli = extrairClienteAtualizacao(request);
                dao.atualizar(cli);
                enviarSucesso(response, "Cliente atualizado com sucesso!");

            } else if ("deletar".equals(acao)) {
                Cliente cli = new Cliente();
                cli.setId(Integer.parseInt(request.getParameter("id")));
                dao.deletar(cli);
                enviarSucesso(response, "Cliente deletado com sucesso!");

            } else {
                enviarErro(response, HttpServletResponse.SC_BAD_REQUEST, "Acao nao reconhecida.");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            enviarErro(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Erro interno: " + e.getMessage());
        } catch (NumberFormatException e) {
            enviarErro(response, HttpServletResponse.SC_BAD_REQUEST,
                    "ID informado é inválido.");
        }
    }

    // ========================================================================
    // doGet: LISTAR, CONSULTAR POR ID, CONTADOR
    // ========================================================================

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        configurarRespostaJson(response);

        String acao = request.getParameter("acao");

        try {
            DaoGerenciador dao = new DaoGerenciador();

            if ("listar".equals(acao) || acao == null) {
                List<Cliente> lista = dao.consultarTodos();
                escreverResposta(response, listaToJson(lista));

            } else if ("consultarById".equals(acao)) {
                Cliente cliParam = new Cliente();
                cliParam.setId(Integer.parseInt(request.getParameter("id")));
                Cliente c = dao.consultarById(cliParam);

                if (c.getId() == 0) {
                    enviarErro(response, HttpServletResponse.SC_NOT_FOUND,
                            "Cliente nao encontrado.");
                } else {
                    escreverResposta(response, clienteToJson(c));
                }

            } else if ("contador".equals(acao)) {
                List<Cliente> lista = dao.consultarTodos();
                escreverResposta(response, String.valueOf(lista.size()));

            } else {
                enviarErro(response, HttpServletResponse.SC_BAD_REQUEST,
                        "Acao nao reconhecida.");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            enviarErro(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Erro interno: " + e.getMessage());
        } catch (NumberFormatException e) {
            enviarErro(response, HttpServletResponse.SC_BAD_REQUEST,
                    "ID informado é inválido.");
        }
    }

    // ========================================================================
    // Helpers de resposta HTTP — ÚNICO ponto de escrita no response
    // ========================================================================

    /** Define Content-Type e CORS uma única vez. */
    private void configurarRespostaJson(HttpServletResponse response) {
        response.setContentType("application/json; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Access-Control-Allow-Origin", "*");
    }

    /** Escreve qualquer corpo JSON no response. */
    private void escreverResposta(HttpServletResponse response, String json)
            throws IOException {
        PrintWriter out = response.getWriter();
        out.print(json);
        out.flush();
    }

    /** Resposta de sucesso padronizada: {"sucesso":true,"mensagem":"..."} */
    private void enviarSucesso(HttpServletResponse response, String mensagem)
            throws IOException {
        escreverResposta(response,
                "{\"sucesso\":true,\"mensagem\":" + jsonStr(mensagem) + "}");
    }

    /** Resposta de erro padronizada com status HTTP adequado. */
    private void enviarErro(HttpServletResponse response, int status, String mensagem)
            throws IOException {
        response.setStatus(status);
        escreverResposta(response,
                "{\"sucesso\":false,\"mensagem\":" + jsonStr(mensagem) + "}");
    }

    // ========================================================================
    // Helpers de extração de parâmetros
    // ========================================================================

    private Cliente extrairClienteCadastro(HttpServletRequest request) {
        Cliente cli = new Cliente();
        cli.setNome(request.getParameter("nome"));
        cli.setCpf(request.getParameter("cpf"));
        cli.setEmail(request.getParameter("email"));
        cli.setTel(request.getParameter("tel"));
        cli.setEnde(request.getParameter("end"));
        cli.setDtnasc(request.getParameter("dtnasc"));
        cli.setStatus(request.getParameter("status"));
        cli.setSexo(request.getParameter("sexo"));
        cli.setEstadocivil(request.getParameter("estcivil"));
        return cli;
    }

    private Cliente extrairClienteAtualizacao(HttpServletRequest request) {
        Cliente cli = new Cliente();
        cli.setId(Integer.parseInt(request.getParameter("id")));
        cli.setNome(request.getParameter("nome"));
        cli.setEmail(request.getParameter("email"));
        cli.setTel(request.getParameter("tel"));
        cli.setEnde(request.getParameter("end"));
        cli.setEstadocivil(request.getParameter("estcivil"));
        return cli;
    }

    // ========================================================================
    // Helpers de serialização JSON
    // ========================================================================

    private String clienteToJson(Cliente c) {
        return "{"
            + "\"id\":"       + c.getId()                + ","
            + "\"nome\":"     + jsonStr(c.getNome())      + ","
            + "\"cpf\":"      + jsonStr(c.getCpf())       + ","
            + "\"email\":"    + jsonStr(c.getEmail())     + ","
            + "\"tel\":"      + jsonStr(c.getTel())       + ","
            + "\"end\":"      + jsonStr(c.getEnde())      + ","
            + "\"dtnasc\":"   + jsonStr(c.getDtnasc())    + ","
            + "\"status\":"   + jsonStr(c.getStatus())    + ","
            + "\"sexo\":"     + jsonStr(c.getSexo())      + ","
            + "\"estcivil\":" + jsonStr(c.getEstadocivil())
            + "}";
    }

    private String listaToJson(List<Cliente> lista) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < lista.size(); i++) {
            sb.append(clienteToJson(lista.get(i)));
            if (i < lista.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    /** Escapa uma String para JSON, tratando null como null JSON. */
    private String jsonStr(String s) {
        if (s == null) return "null";
        return "\"" + s.replace("\\", "\\\\")
                       .replace("\"", "\\\"")
                       .replace("\n", "\\n")
                       .replace("\r", "\\r") + "\"";
    }
}

