# Órbita Dive para Android

![Android 11+](https://img.shields.io/badge/Android-11%2B-34a853) ![Licença MIT](https://img.shields.io/badge/licen%C3%A7a-MIT-purple) ![Versão](https://img.shields.io/badge/release-0.0.19-7c4dcc)

**Controle seu Android por voz, com acessibilidade e motores de IA configuráveis.**

[Baixar APK da versão 0.0.19](https://github.com/xsx3/Orbita-Dive-Android/releases/tag/v0.0.19) · [Código-fonte](https://github.com/xsx3/Orbita-Dive-Android)

> Release estável do projeto (canal principal). As verificações automatizadas passaram; a compatibilidade com todos os aparelhos e provedores ainda depende de testes reais. Não é um produto oficial dos provedores de IA.

App Android nativo independente. Não é o Órbita Bot, não depende de servidor MausBot e não altera o desktop. Direção: Pedro Henrique / XP Sky. Catálogo e formatos de requisição adaptados da versão Windows 0.1.89. Crédito à base Benson (Kenvero), MIT.

## Demonstração em funcionamento

![Demonstração do Órbita Dive para Android](orbita-dive-android-demonstracao.gif)

## Teste no Android 11 ou superior

1. Instale o APK. Em alguns fabricantes, o Android exige que o usuário permita configurações restritas do aplicativo instalado manualmente antes de ativar uma acessibilidade. Não desabilite o Play Protect.
2. Abra o Órbita Dive. Configure chaves individuais dos provedores e salve. Por exemplo, Deepgram Nova-3 (PT-BR) e Gemini. A configuração inicial não contém chaves. As opções ficam em cartões recolhíveis de visão, transcrição e privacidade/diagnóstico. Selecione o raciocínio Mínimo/Baixo/Médio/Alto/Máximo; por padrão Médio e somente enviado aos modelos que suportam o parâmetro. O diagnóstico mostra separadamente os tempos de captura, pausa, transcrição e análise visual. A versão 0.0.2 permite prints da interface; campos de chave ficam mascarados.
3. Ative o serviço de acessibilidade explicitamente nas configurações do Android. Volte à tela inicial do aplicativo.
4. Ative a sessão de voz e autorize microfone e notificação. O botão circular inicia a escuta contínua após a confirmação. Arraste-o livremente; a posição é persistida. A fala termina automaticamente após 700 ms de silêncio (ajustável para 500/1100 ms). Toque para pausar ou retomar a escuta. Segure para configurações, cancelar, encerrar a sessão ou confirmar um alvo pendente.
5. Teste "abra YouTube", "voltar", "tela inicial", "rolar para baixo", "mostrar números", "toque no número dois", "toque em Buscar" e "digite olá". A seleção por número depende dos controles visíveis e acionáveis. A IA toca automaticamente no alvo comum identificado; opções iguais são numeradas. Somente um ponto visual sem controle verificável pede confirmação. Se a tela mudar, a ação é recusada. Um comando faz uma ação, não inicia uma cadeia autônoma.
6. Diga "parar" ou toque no botão para pausar; use a ação Parar da notificação para encerrar. Bloquear a tela também interrompe a sessão.

Acessibilidade de toque: Android 11+, captura pela API de acessibilidade com autorização do usuário. A escuta é contínua somente durante uma sessão iniciada com consentimento explícito, com indicador e notificação visíveis. O serviço não se reinicia após encerramento. Trechos de fala são enviados ao motor selecionado; silêncio é descartado. A confirmação por voz usa a mesma transcrição escolhida.

## Matriz de motores

Visão com formatos de requisição portados: OpenAI (Responses), Anthropic, OpenRouter, Gemini, Groq, Cloudflare Workers AI (Gemma/Qwen/Llama via endpoint de chat, Moondream via API específica), Cohere, Mistral, OpenCode Console/Go (quatro protocolos) e endpoint compatível com OpenAI via HTTPS. Modelo editável, seleção sem chamadas de cobrança automáticas. Os IDs iniciais correspondem ao catálogo do desktop; a disponibilidade real é responsabilidade do provedor.

Transcrição: OpenAI, Groq, Gemini Transcribe, Cloudflare (Whisper, Whisper Turbo, Nova-3), OpenRouter (incluindo Fish Audio), Cohere, Mistral, OpenCode Console, Deepgram Nova-3/Multilingual/Flux, e reconhecimento nativo do Android (substitui a opção Windows Local, cujo serviço não existe no Android). O reconhecimento Android pode depender do serviço de reconhecimento instalado, inclusive de rede.

Login ChatGPT: selecione ChatGPT (login oficial) em Visão, toque Continuar com ChatGPT, autorize no navegador e volte ao aplicativo. Carregue os modelos do plano e selecione um. A autorização usa PKCE e retorno 127.0.0.1, valida assinatura e identidade, guarda credenciais criptografadas e não usa credenciais de outros apps; há seleção de contas, renovação e desconexão. O acesso depende da elegibilidade do plano e da autorização da OpenAI.

Ainda não portados: OpenCode local com pareamento, Earlybird, Parakeet/Nemotron locais e seleção automática de provedor. Estes modos aparecem explicitamente como indisponíveis/em adaptação quando aplicável; não há troca escondida para outro modelo. A escolha do fluxo de login e o teste dos modelos locais exigem desenvolvimento/teste separado.

## Privacidade

- Chaves criptografadas via Android Keystore; sem logs de credenciais, backup ou servidor de controle remoto.
- As capturas visuais opcionais são enviadas apenas para o endpoint escolhido, somente após um comando explícito. A árvore dos controles visíveis pode ser enviada para resolver um alvo visual; as chaves ficam separadas por provedor.
- Nenhum aplicativo instalado é excluído da abertura pelo nome. Configurações e apps bancários funcionam com navegação acessível; dados de telas privadas não são enviados a provedores externos. Credenciais e autorizações do sistema não são automatizadas. Não remove permissões do sistema; não modifica outras aplicações. Sem comandos de shell ou ações autônomas.
- Ações de alto impacto (envio, compra, exclusão, permissões, credenciais) não são automatizadas nesta prévia. O sistema não registra a navegação no fundo.
- As APIs externas podem cobrar e possuem políticas de privacidade próprias. Nenhuma conta é necessária para abrir o APK.

## Estado de validação

Compilação nativa com Android SDK 37, target 35, min 30. APK assinado para teste privado. 516 verificações locais: 123 contratos de APIs e 31 verificações de OAuth (PKCE, URL, nonce, assinatura RSA, identidade, escopos, SSE completo), 16 verificações da cápsula e 31 de detecção de fala, arraste e raciocínio (áudio sintético), 17 de escuta contínua, 10 de legenda temporária, 35 de comandos naturais, 44 de comandos de números e Enter, 18 de janela, ação e lançamento, 36 de títulos de cartões, 10 de interrupção por nova fala, 37 de limpeza e ordinais, 38 de gaveta e seletor de apps, 37 de fila e semântica, 8 de leitura visual, 25 de nomes falados. Não foram usadas chaves reais, não há emulador/dispositivo conectado e o lançamento/voz/HyperOS ainda precisam de teste físico. Não é uma publicação estável.

## Build

Java 17; Android SDK build-tools 37.0.0 e plataforma android-37.0; os JARs públicos usados para Flux são incluídos em libs. Defina ANDROID_HOME e JAVA_HOME/PATH, rode ./build.sh. O script cria um certificado de teste local se DIVE_KEYSTORE não for indicado. O certificado privado usado na distribuição de teste não é incluído nos fontes. Para os testes JVM, baixe org.json:json:20240303, defina JSON_JAR e rode ./test.sh.

Licença MIT preservada. Avisos Apache 2.0 das dependências acompanham o APK.

### 0.0.5 — sessão contínua
- Botão flutuante circular de 52 dp (ícone desenhado de 45 dp), sem texto nem botões extras; arraste para mover, toque para pausar/retomar e segure para opções.
- Escuta contínua após consentimento explícito; cada fala termina automaticamente, silêncio é descartado e a captura volta imediatamente, mesmo durante a transcrição e análise anterior. Erros de provedor pausam a escuta. Bloqueio de tela ou Parar na notificação encerra a sessão.
- Sem alterações no identificador, credenciais, permissões existentes ou assinatura de atualização.

### 0.0.6
- Janela de tamanho fixo e ícone desenhado diretamente, independente do tema e tamanho de fonte. Posição inicial restaurada uma vez. Notificação informa escuta/processamento/pausa, inclusive falhas de microfone. Erro de visão não interrompe a escuta.

### 0.0.7
- Legenda temporária de transcrição, junto ao botão flutuante: mostra o texto reconhecido durante 3,5 segundos. Não intercepta toques, acompanha movimento, não grava textos e oculta credenciais/telas protegidas.

### 0.0.8
- Comando natural “pesquisa”, “pesquisar”, “buscar” ou “lupa”: escolhe a busca da tela atual pelo controle acessível; quando não há alvo inequívoco, encaminha ao motor visual configurado e mantém confirmação humana. Nomes curtos de controles visíveis também são reconhecidos.

### 0.0.9
- “Mostrar número”, “mostrar números” e “mostre os números” ativam os marcadores. Diga o número exibido (inclusive números por extenso até 80). Apenas alvos realmente marcados são acionáveis; a referência é revalidada, mesmo se itens não relacionados mudarem.
- “Enviar” equivale a Enter no campo atual (ação do teclado acessível ou botão correspondente). OK sem campo em foco requer confirmação do alvo; operações de segurança, pagamentos, instalação e exclusão continuam bloqueadas.

### 0.0.10
- Seleção da janela real do aplicativo com teclado/legenda presentes, preservando bloqueio de janelas do sistema e telas de credenciais. Alvos acessíveis são revalidados antes de um único toque alternativo caso a ação de clique seja recusada.
- Balão informa o resultado após a transcrição; Privacidade e diagnóstico mostra janela e quantidade de controles, resultado e tempos (sem texto de fala salvo).
- “Abrir a Play Store” usa o pacote oficial do aplicativo instalado, verifica se ele ficou em primeiro plano, e tenta o ícone do launcher apenas se o Android não abriu e a origem não mudou.

### 0.0.11
- Reconhecimento de cartões de aplicativos com títulos e metadados agrupados (por exemplo, Facebook e avaliação em estrelas). Separa o título, agrega rótulos do mesmo controle e evita tocar só na nota ou confundir versões Lite/Pro. Alvos ambíguos recebem destaque para confirmação.

### 0.0.12
- Captura de áudio e execução de comandos têm estados independentes. A próxima fala válida invalida e cancela requisições do comando anterior sem esperar a IA concluir. Respostas e ações atrasadas são descartadas; ações que já ocorreram não são desfeitas.

### 0.0.13
- “Apagar o texto todo”, “limpar campo” e equivalentes removem apenas o conteúdo do campo editável comum em foco, usando ACTION_SET_TEXT com string vazia. Senhas, arquivos, contas e ações de exclusão permanecem protegidos.
- “Primeira opção”, “segunda opção” etc. escolhem as opções visíveis de listas acessíveis na ordem visual. Se a lista for ambígua, consulte o motor visual e confirme o destaque quando necessário.

### 0.0.14
- “Abrir gaveta de apps”: usa a navegação Home e o gesto de abrir a gaveta somente no launcher padrão, verificando marcadores de interface (Pesquisar por apps, Pessoal e Trabalho).
- Tratamento dedicado do seletor de apps duplicados do Xiaomi: identifica o título exato em componente de sistema confiável, duas opções iguais na horizontal e Cancelar, e aguarda escolha explícita “opção 1”/“opção 2”. Não desbloqueia diálogos de permissão, pagamento ou segurança.

### 0.0.15
- Transcrição desacoplada da execução: até dois trabalhos de transcrição e uma fala recente em espera. Apenas texto reconhecido como comando invalida uma ação anterior; silêncio/ruído não cancela a IA. Limite de 16 s por trabalho, falhas transitórias recuperam a escuta, chave/configuração inválida pausa com mensagem. Supressão de ruído/eco quando oferecida pelo Android.
- Reconhecimento semântico da barra de endereços, abas, menu de opções e busca. A barra de endereços é identificada por nome, descrição e identificador do controle, sem confundir com pesquisa em uma página. Estado de autorização de captura visual visível na tela inicial.
- Captura visual revalidada pela janela real (não por mudanças cosméticas na lista), resolução de até 1600 px, estado da imagem e resposta visíveis no diagnóstico. Comando “testar visão” faz uma leitura descritiva da imagem autorizada, sem executar ações.

### 0.0.16
- Nome falado sem verbo deixa de ser descartado quando o item é texto não clicável. Procura títulos visíveis, compara fonética com nomes completos (Muzi da Meta → Muse da Meta), e encaminha alvos curtos plausíveis ao motor visual se não houver correspondência. Correspondências inequívocas podem tocar o rótulo visível; duplicatas são marcadas e aguardam opção 1/2. Não confunde nomes compostos com Lite/Pro ou avaliações, nem toca em Instalar.

### 0.0.17
- Avisos e textos informativos deixam de ser tratados como operações sensíveis por palavras isoladas. O OK da classificação indicativa da Play Store é reconhecido como fechamento de aviso; preserva a proteção de credenciais e operações críticas reais.

### 0.0.18
- Alvos comuns selecionados pela IA são acionados automaticamente após revalidar a tela; OK/Enter comum dispensa segunda confirmação. Opções iguais são numeradas; pontos visuais sem controle verificável mantêm a confirmação. Operações críticas continuam protegidas.

### 0.0.19
- Removida a lista de pacotes proibidos na abertura e navegação. Configurações, apps financeiros e interfaces comuns do sistema podem ser abertos e controlados pelos elementos acessíveis. Telas privadas usam navegação local por voz e números; componentes de autorização e credenciais não são contornados.
