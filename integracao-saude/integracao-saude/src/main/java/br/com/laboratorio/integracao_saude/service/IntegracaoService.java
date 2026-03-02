package br.com.laboratorio.integracao_saude.service;

import br.com.laboratorio.integracao_saude.dto.ExameLaboratorioDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service //avisa ao spring que essa classe é uma service
//essa classe tem a nossa regra de negócio
public class IntegracaoService {

    //o spring vai ler o application.yml e injetar o valor aqui
    @Value("${api.siscan.url}")
    private String siscanUrl;

    public void processarEEnviarExame(ExameLaboratorioDTO exame) {
        //simulando o preparo do envio dos exames
        System.out.println("[SERVICE] Iniciando o processamento do exame...");
        System.out.println("[SERVICE] O paciente é: " + exame.nomePaciente());
        System.out.println("[SERVICE] Preparando conexão com o SISCAN na URL: " + siscanUrl);
        
        //aqui sera o código para fazer a requisição HTTP para fora
    }
}