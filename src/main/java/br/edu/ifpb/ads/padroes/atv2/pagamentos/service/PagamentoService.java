package br.edu.ifpb.ads.padroes.atv2.pagamentos.service;

import br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway.PagamentoGateway;

import javax.inject.Inject;

public class PagamentoService {

    private PagamentoGateway gateway;

    @Inject
    public PagamentoService(PagamentoGateway gateway) {
        this.gateway = gateway;
    }

    public void pagar(double valor) {
        System.out.println("Iniciando pagamento...");
        gateway.pagar(valor);
        System.out.println("Pagamento finalizado.");
    }
}
