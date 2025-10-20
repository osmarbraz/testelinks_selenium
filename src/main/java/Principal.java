
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Principal {

    public static void main(String[] args) {
        // Cria uma nova instância do driver do Chrome
        WebDriver driver = new ChromeDriver();
        //Atraso de 10 segundos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            // (1) Acessar uma página
            driver.get("https://www.selenium.dev/selenium/web/linked_image.html");

            //Recupera todos os links
            List<WebElement> links = driver.findElements(By.tagName("a"));

            //Abre o arquivo com os dados
            FileWriter relatorio = new FileWriter("relatorio.txt");

            //Percorre os links encontrados
            for (WebElement link : links) {
                //Recupera um link
                String url = link.getAttribute("href");
                //Se não tiver url passa para a próxima
                if (url == null || url.isEmpty()) {
                    continue;
                }

                try {
                    //Testa o link
                    HttpURLConnection conexao = (HttpURLConnection) (new URL(url).openConnection());
                    conexao.setRequestMethod("GET");
                    conexao.connect();
                    //Recupera o código de resposta
                    int codigo = conexao.getResponseCode();

                    // Salva o resultado
                    if (codigo >= 400) {
                        relatorio.write("❌ Quebrado: " + url + " | Código: " + codigo + "\n");
                        System.out.println("❌ " + url + " (" + codigo + ")");
                    } else {
                        relatorio.write("✅ Válido: " + url + " | Código: " + codigo + "\n");
                        System.out.println("✅ " + url + " (" + codigo + ")");
                    }
                } catch (Exception e) {
                    relatorio.write("⚠ Erro ao acessar: " + url + "\n");
                }
            }
            //Fecha o arquivo de relatório
            relatorio.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        //Fecha o navegador
        driver.quit();
    }
}
