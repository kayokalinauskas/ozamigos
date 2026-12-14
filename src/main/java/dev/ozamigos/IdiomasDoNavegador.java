package dev.ozamigos;

import org.springframework.boot.tomcat.TomcatConnectorCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Quantos idiomas o navegador pode mandar no Accept-Language.
 *
 * <p>O Tomcat recusa um pedido com mais de 10 (maxLocaleCount), e o Spring lê os idiomas de todo pedido
 * (RequestContextFilter): o navegador de quem tinha muitos idiomas na lista recebia erro 500 em todas as páginas, até no
 * link de um convite (13/12/2026). O servidor não usa os idiomas; o tamanho do cabeçalho já é limitado pelo do pedido.
 */
@Configuration
public class IdiomasDoNavegador {

    static final int IDIOMAS_NO_MAXIMO = 200;

    @Bean
    TomcatConnectorCustomizer aceitarMuitosIdiomas() {
        return conector -> conector.setMaxLocaleCount(IDIOMAS_NO_MAXIMO);
    }
}
