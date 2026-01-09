package br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway;

import br.edu.ifpb.ads.padroes.atv2.pagamentos.sdkMock.stripe.StripeSdkMock;

public class StripeGateway implements PagamentoGateway {

    private StripeSdkMock sdk = new StripeSdkMock();

    @Override
    public void pagar(double valor) {
        sdk.processarPagamento(valor);
    }
}
