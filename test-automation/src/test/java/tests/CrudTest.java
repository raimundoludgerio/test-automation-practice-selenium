package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.CrudPage;

public class CrudTest extends BaseTest {


    @Test
    void deveAbrirTelaCrudComSucesso() {

        CrudPage page = new CrudPage(driver, wait);

        page.open();

        // TODO: Fazer testes aqui
    }
}
