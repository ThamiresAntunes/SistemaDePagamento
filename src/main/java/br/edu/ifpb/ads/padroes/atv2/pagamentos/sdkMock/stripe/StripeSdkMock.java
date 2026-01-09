package br.edu.ifpb.ads.padroes.atv2.pagamentos.sdkMock.stripe;

//simulação de API externa
public class StripeSdkMock {

    public void processarPagamento(double valor) {
        System.out.println("[Stripe SDK] Pagamento de R$ " + valor + " processado");
    }

}
