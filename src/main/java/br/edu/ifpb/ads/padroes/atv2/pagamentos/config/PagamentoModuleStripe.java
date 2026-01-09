package br.edu.ifpb.ads.padroes.atv2.pagamentos.config;

import br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway.PagamentoGateway;
import br.edu.ifpb.ads.padroes.atv2.pagamentos.gateway.StripeGateway;
import com.google.inject.AbstractModule;

public class PagamentoModuleStripe extends AbstractModule {

    @Override
    protected void configure() {
        bind(PagamentoGateway.class).to(StripeGateway.class);
    }

}
