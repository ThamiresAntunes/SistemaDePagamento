package br.edu.ifpb.ads.padroes.atv2.pagamentos.sdkMock.paypal;

//simulação de API externa
public class PayPalSdkMock {

    public void enviarPagamento(double valor) {
        System.out.println("[PayPal SDK] Pagamento de R$ " + valor + " enviado");
    }

}
