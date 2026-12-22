# Forest Simulator 3D — projeto inicial

Este é o primeiro esqueleto Android do projeto. Ele ainda **não é o jogo 3D**:
serve para validar que o pipeline de compilação gera um APK instalável.

## Tecnologias
- Kotlin: atividade Android mínima (sem JavaScript).
- Dependências Android do Google Filament 1.82.0: base para renderização 3D e importação GLB.
- Gradle 8.9 + Android Gradle Plugin 8.7.3.
- GitHub Actions: compilação na nuvem.

## Como gerar o APK usando somente o celular
1. Extraia este ZIP.
2. Crie um repositório no GitHub chamado `ForestSimulator3D`.
3. Envie todos os arquivos e pastas extraídos para a raiz do repositório.
4. Abra a aba **Actions** do repositório.
5. Se necessário, permita executar GitHub Actions.
6. Selecione **Build Android APK** e toque em **Run workflow**.
7. Quando terminar, abra a execução concluída e baixe o artefato `ForestSimulator3D-debug`.
8. Extraia o APK do artefato e instale no Android.

## Próxima etapa
Depois de confirmar que o APK abre, implementar uma cena Filament real:
- SurfaceView e ciclo de renderização;
- câmera 3D;
- iluminação;
- carregamento de um modelo GLB;
- controles touch.

## Observações
- O projeto usa `minSdk 26` (Android 8.0). O Android 13 atende a esse requisito.
- O APK debug é para testes, não é uma versão de publicação na Play Store.
- A compilação pode precisar de ajustes se alguma dependência mudar. O primeiro build na nuvem é justamente nosso teste de integração.
