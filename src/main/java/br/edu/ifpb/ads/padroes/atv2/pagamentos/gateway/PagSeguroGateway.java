package br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway;

import br.edu.ifpb.ads.padroes.atv2.pagamentos.sdkMock.pagSeguro.PagSeguroSdkMock;

public class PagSeguroGateway implements PagamentoGateway{

    private PagSeguroSdkMock sdk = new PagSeguroSdkMock();

    @Override
    public void pagar(double valor) {
        sdk.efetuarCobranca(valor);
    }
}
