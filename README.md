# delete_app

A new Flutter project.

## Getting Started

This project is a starting point for a Flutter application.

Passo 1: Verificar se o seu LG K10 está Conectado

Desconecte o emulador, plugue o seu LG K10 no cabo USB (com a Depuração USB ativa) e rode no seu PowerShell:

\..\adb.exe devices

Garante que o ID LGM2508DYPPJR4E6IJ apareça listado como device.

Passo 2: Limpar o Gradle e Gerar o APK para o Celular

Como alteramos muito o build.gradle.kts para tentar salvar o emulador, vamos garantir que ele gere um APK limpo e universal para o chip do seu celular físico.

No seu PowerShell externo (com o VS Code fechado), execute a limpeza e o build:

flutter clean ; flutter pub get

Agora, gere o APK oficial:

flutter build apk --debug --android-skip-build-dependency-validation --no-version-check

(Esse comando vai criar o arquivo padrão app-debug.apk compatível com o seu processador ARM).

Passo 3: Instalar no LG K10

Com o build finalizado com sucesso, use o ADB para empurrar o aplicativo para dentro do seu celular de testes:

.\adb.exe -s LGM2508DYPPJR4E6IJ install -r "build\app\outputs\flutter-apk\app-debug.apk"

(Você verá a mensagem Success no terminal).

PASSO CRÍTICO: Ativação e o Teste de Fogo no Celular Físico

    No seu LG K10, abra o menu, vá em Ajustes (Configurações) > Tela Geral > Segurança > Administradores do Dispositivo.

    Marque a caixinha do aplicativo delete_app e clique em Ativar.

    AVISO SÉRIO: Como tiramos as travas do Kotlin, se você abrir o app e clicar no botão vermelho "FORÇAR WIPE AGORA", o seu LG K10 vai desligar no mesmo segundo e vai APAGAR TUDO dele (fotos, contatos, logs, contas), resetando de fábrica.

A few resources to get you started if this is your first Flutter project:

- [Learn Flutter](https://docs.flutter.dev/get-started/learn-flutter)
- [Write your first Flutter app](https://docs.flutter.dev/get-started/codelab)
- [Flutter learning resources](https://docs.flutter.dev/reference/learning-resources)

For help getting started with Flutter development, view the
[online documentation](https://docs.flutter.dev/), which offers tutorials,
samples, guidance on mobile development, and a full API reference.
