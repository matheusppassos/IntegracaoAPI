package br.com.laboratorio.integracao_saude.dto;

//todas as variáveis que precisamos
public record ExameLaboratorioDTO(
    String cpfPaciente,
    String nomePaciente,
    String codigoExame,
    String resultado,
    String dataExame
) {
}