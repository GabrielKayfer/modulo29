package test.java.br.com.glira;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import main.java.br.com.glira.dao.IProdutoDAO;
import main.java.br.com.glira.dao.ProdutoDAO;
import main.java.br.com.glira.domain.Produto;

public class ProdutoTest {
    private IProdutoDAO produtoDAO;

    @Before
    public void init() throws Exception {
        produtoDAO = new ProdutoDAO();
        limparTabela();
    }

    @Test
    public void cadastrarTest() throws Exception {
        Produto produto = new Produto();
        produto.setCodigo("P10");
        produto.setNome("Notebook");
        Integer countCad = produtoDAO.cadastrar(produto);
        assertTrue(countCad == 1);

        Produto produtoBD = produtoDAO.buscar("P10");
        assertNotNull(produtoBD);
        assertEquals(produto.getCodigo(), produtoBD.getCodigo());
        assertEquals(produto.getNome(), produtoBD.getNome());

        Integer countDel = produtoDAO.excluir(produtoBD);
        assertTrue(countDel == 1);
    }

    @Test
    public void buscarTest() throws Exception {
        Produto produto = new Produto();
        produto.setCodigo("P20");
        produto.setNome("Monitor");
        Integer countCad = produtoDAO.cadastrar(produto);
        assertTrue(countCad == 1);

        Produto produtoBD = produtoDAO.buscar("P20");
        assertNotNull(produtoBD);
        assertEquals(produto.getCodigo(), produtoBD.getCodigo());
        assertEquals(produto.getNome(), produtoBD.getNome());

        Integer countDel = produtoDAO.excluir(produtoBD);
        assertTrue(countDel == 1);
    }

    @Test
    public void excluirTest() throws Exception {
        Produto produto = new Produto();
        produto.setCodigo("P30");
        produto.setNome("Teclado");
        Integer countCad = produtoDAO.cadastrar(produto);
        assertTrue(countCad == 1);

        Produto produtoBD = produtoDAO.buscar("P30");
        assertNotNull(produtoBD);

        Integer countDel = produtoDAO.excluir(produtoBD);
        assertTrue(countDel == 1);

        Produto produtoExcluido = produtoDAO.buscar("P30");
        assertNull(produtoExcluido);
    }

    @Test
    public void buscarTodosTest() throws Exception {
        Produto produto1 = new Produto();
        produto1.setCodigo("P40");
        produto1.setNome("Mouse");
        Integer countCad1 = produtoDAO.cadastrar(produto1);
        assertTrue(countCad1 == 1);

        Produto produto2 = new Produto();
        produto2.setCodigo("P50");
        produto2.setNome("Headset");
        Integer countCad2 = produtoDAO.cadastrar(produto2);
        assertTrue(countCad2 == 1);

        List<Produto> list = produtoDAO.buscarTodos();
        assertNotNull(list);
        assertEquals(2, list.size());

        int countDel = 0;
        for (Produto produto : list) {
            produtoDAO.excluir(produto);
            countDel++;
        }
        assertEquals(list.size(), countDel);

        list = produtoDAO.buscarTodos();
        assertEquals(0, list.size());
    }

    @Test
    public void atualizarTest() throws Exception {
        Produto produto = new Produto();
        produto.setCodigo("P60");
        produto.setNome("Impressora");
        Integer countCad = produtoDAO.cadastrar(produto);
        assertTrue(countCad == 1);

        Produto produtoBD = produtoDAO.buscar("P60");
        assertNotNull(produtoBD);

        produtoBD.setCodigo("P70");
        produtoBD.setNome("Impressora Laser");
        Integer countUpdate = produtoDAO.atualizar(produtoBD);
        assertTrue(countUpdate == 1);

        Produto produtoBD1 = produtoDAO.buscar("P60");
        assertNull(produtoBD1);

        Produto produtoBD2 = produtoDAO.buscar("P70");
        assertNotNull(produtoBD2);
        assertEquals(produtoBD.getId(), produtoBD2.getId());
        assertEquals(produtoBD.getCodigo(), produtoBD2.getCodigo());
        assertEquals(produtoBD.getNome(), produtoBD2.getNome());
    }

    private void limparTabela() throws Exception {
        List<Produto> list = produtoDAO.buscarTodos();
        for (Produto produto : list) {
            produtoDAO.excluir(produto);
        }
    }
}
