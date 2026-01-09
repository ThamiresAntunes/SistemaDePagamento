## 🧩Atividade 01 desse repositório  
O sistema de RPG original foi modificado para adotar uma arquitetura mais flexível e desacoplada, aplicando conceitos semelhantes aos utilizados no sistema de pagamentos.  
### 🔄 Motivo da modificação:
- Reduzir o acoplamento entre classes
- Facilitar a troca e extensão de comportamentos
- Melhorar a organização e a manutenibilidade do código

Essas mudanças permitem que novas regras, comportamentos ou funcionalidades sejam adicionadas ao sistema de RPG sem impactar diretamente as classes centrais, tornando o projeto mais alinhado às boas práticas de engenharia de software.

## 💰Atividade 02 desse repositório
Este projeto implementa um sistema simples de processamento de pagamentos para um e-commerce, desenvolvido em Java, com foco no uso de Padrões de Projeto e Injeção de Dependência utilizando a biblioteca Google Guice.  
O sistema foi projetado para suportar múltiplos gateways de pagamento (como PayPal, Stripe e PagSeguro), de forma desacoplada e extensível, permitindo a adição de novos meios de pagamento (ex.: Pix) sem a necessidade de modificar a classe principal de serviço.    
### 🎯 Objetivos Técnicos Atendidos  

- Uso de Injeção de Dependência sem Spring Framework
- Aplicação do Princípio da Inversão de Dependência (SOLID)
- Sistema aberto para extensão e fechado para modificação
- Simulação de integrações externas através de SDKs mock
