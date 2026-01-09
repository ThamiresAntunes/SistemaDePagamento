package br.edu.ifpb.ads.padroes.atv2.pagamentos.config;

import com.google.inject.AbstractModule;

import br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway.PagamentoGateway;
import br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway.PayPalGateway;

public class PagamentoModulePayPal extends AbstractModule {

    @Override
    protected void configure() {
        bind(PagamentoGateway.class).to(PayPalGateway.class);
    }


}
