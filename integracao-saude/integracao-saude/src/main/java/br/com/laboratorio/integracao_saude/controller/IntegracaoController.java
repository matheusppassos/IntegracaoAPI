package br.com.laboratorio.integracao_saude.controller;

//importei o service tbm
import br.com.laboratorio.integracao_saude.service.IntegracaoService;
//importei o dto
import br.com.laboratorio.integracao_saude.dto.ExameLaboratorioDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController //sinaliza ao spring que responde requesições web po JSON
@RequestMapping("/api/exames") //esse é o endereço base
//essa classe é a nossa API
public class IntegracaoController {

    //adicionei o serviço para o controller poder usar
    private final IntegracaoService integracaoService;

    //o spring automaticamente injeta o service pronto no construtor
    public IntegracaoController(IntegracaoService integracaoService) {
        this.integracaoService = integracaoService;
    }

    //avisamos que estamos esperandoo envio de dados
    @PostMapping("/enviar")
    public ResponseEntity<String> receberExame(@RequestBody ExameLaboratorioDTO exame) {
        
        /**System.out.println("Nome do Paciente: " + exame.nomePaciente());
        System.out.println("CPF: " + exame.cpfPaciente());
        System.out.println("Resultado: " + exame.resultado());*/
        System.out.println("[CONTROLLER] Recebido! Repassando para o Service...");
        
        //aqui vamos adicionar a nossa regra de negocio para enviar ao governo
        integracaoService.processarEEnviarExame(exame);

        // aqui retornamos um HTTP 200 e uma mensagem para o laboratório
        return ResponseEntity.ok("Sucesso! Exame recebido pela a API!");
    }
}