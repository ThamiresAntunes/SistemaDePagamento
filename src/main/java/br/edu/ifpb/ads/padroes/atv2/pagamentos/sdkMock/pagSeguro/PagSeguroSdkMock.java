package br.edu.ifpb.ads.padroes.atv2.pagamentos.sdkMock.pagSeguro;

//simulação de API externa
public class PagSeguroSdkMock {

    public void efetuarCobranca(double valor) {
        System.out.println("[PagSeguro SDK] Cobrança de R$ " + valor + " efetuada");
    }

}
