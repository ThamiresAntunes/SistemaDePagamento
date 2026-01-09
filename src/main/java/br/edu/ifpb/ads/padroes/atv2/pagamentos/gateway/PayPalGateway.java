package br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway;

import br.edu.ifpb.ads.padroes.atv2.pagamentos.sdkMock.paypal.PayPalSdkMock;

public class PayPalGateway implements PagamentoGateway {

    private PayPalSdkMock sdk = new PayPalSdkMock();

    @Override
    public void pagar(double valor) {
        sdk.enviarPagamento(valor);
    }
}
