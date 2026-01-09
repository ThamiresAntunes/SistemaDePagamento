package br.edu.ifpb.ads.padroes.atv2.pagamentos.app;

import br.edu.ifpb.ads.padroes.atv2.pagamentos.config.PagamentoModulePagSeguro;
import br.edu.ifpb.ads.padroes.atv2.pagamentos.config.PagamentoModulePayPal;
import br.edu.ifpb.ads.padroes.atv2.pagamentos.config.PagamentoModuleStripe;
import br.edu.ifpb.ads.padroes.atv2.pagamentos.service.PagamentoService;

import com.google.inject.Guice;
import com.google.inject.Injector;

public class Main {
    public static void main(String[] args) {

        // Teste com o PagSeguro
        Injector injectorPagSeguro = Guice.createInjector(new PagamentoModulePagSeguro());
        PagamentoService servicePagSeguro =
                injectorPagSeguro.getInstance(PagamentoService.class);
        servicePagSeguro.pagar(50.0);

        // Teste com o PayPal
        Injector injectorPayPal= Guice.createInjector(new PagamentoModulePayPal());
        PagamentoService servicePayPal =
                injectorPayPal.getInstance(PagamentoService.class);
        servicePayPal.pagar(100.0);

        // Teste com o Stripe
        Injector injectorStripe = Guice.createInjector(new PagamentoModuleStripe());
        PagamentoService serviceStripe =
                injectorStripe.getInstance(PagamentoService.class);
        serviceStripe.pagar(200.0);

    }
}
