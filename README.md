# Meus Desejos

Aplicativo Android feito com Jetpack Compose. Ele mostra uma lista de produtos baixada de uma API pública,
permite ver os detalhes de cada produto e marcar os itens que já foram comprados.

## Objetivo do aplicativo

O app funciona como uma lista de desejos. As telas são:

1. **Lista de Desejos:** carrega 20 produtos da API DummyJSON e mostra foto, nome, marca e preço.
   Produtos comprados aparecem com nome riscado, foto em preto e branco e card apagado.
2. **Detalhes do Produto:** mostra preço, preço antigo (quando há desconto), categoria, disponibilidade e descrição.
   Aqui o usuário marca o produto como comprado.
3. **Itens Comprados:** lista só os produtos comprados e o total gasto.

## Como executar o projeto

### Versões usadas

| Ferramenta | Versão |
|---|---|
| Android Studio | Quail 3 (2026.1.3) |
| Android Gradle Plugin (AGP) | 9.3.3 |
| Gradle (wrapper do projeto) | 9.5.0 |
| Kotlin | 2.2.10 |
| JDK (JVM) | 25 (baixado automaticamente pelo Gradle) |
| compileSdk / targetSdk | 37 |
| minSdk | 33 (Android 13) |

As versões estão em `gradle/libs.versions.toml`, `gradle/wrapper/gradle-wrapper.properties`,
`gradle/gradle-daemon-jvm.properties` e `app/build.gradle.kts`.

### Requisitos
- Android Studio Quail 3 (2026.1.3) ou mais recente.
- **Conexão com a internet**: na primeira abertura (Gradle, JDK 25, SDK Platform 37 e bibliotecas) e para o app buscar os produtos e as fotos.
- Emulador ou dispositivo com **Android 13 (API 33) ou superior**, com acesso à internet.

### Passo a passo
1. Baixe o projeto: `git clone https://github.com/liviaeduardas/APP_Desejos.git`
2. Abra o Android Studio e selecione **File > Open**. Escolha a pasta **`APP_Desejos`**,
   que é a raiz do repositório clonado (a pasta que contém `settings.gradle.kts`, `gradlew` e a pasta `app/`).
   Não abra a pasta `app/` sozinha.
3. Aguarde o Gradle sincronizar (pode demorar alguns minutos na primeira vez).
4. Se o Android Studio pedir para instalar algum componente (por exemplo, o Android SDK Platform 37), clique em **Install/Accept**.
5. Crie ou selecione um emulador em **Tools > Device Manager** (Android 13 ou superior).
6. Clique em **Run ▶**. A primeira tela exibida é a Lista de Desejos.

### Chaves e senhas
A API usada (DummyJSON) é pública e **não exige chave de API nem cadastro**. O projeto não tem arquivo `.env`,
chaves ou senhas, e o app não escreve dados de rede no Logcat.

## API utilizada

[DummyJSON](https://dummyjson.com): `GET https://dummyjson.com/products?limit=20`.
Os preços chegam em dólar (por isso aparecem como US$). Alguns campos, como `brand`, podem não vir
para todos os produtos.

## Bibliotecas utilizadas

- **Jetpack Compose (BOM 2026.02.01) e Material 3:** interface do app, sem layouts XML.
- **Activity Compose 1.13.0:** `setContent` e `enableEdgeToEdge` na única `Activity`.
- **Navigation 3 (navigation3-ui 1.2.1):** navegação entre as 3 telas com `NavDisplay` e uma pilha de rotas.
- **Lifecycle ViewModel Compose 2.10.0:** `ViewModel` que guarda o estado das telas.
- **kotlinx.serialization 1.8.0:** converte o JSON da API em `data class` (`@Serializable`).
- **Coil 3.3.0 (coil-compose e coil-network-okhttp):** carrega as fotos dos produtos a partir da URL.
- **AndroidX Core KTX 1.19.1:** funções auxiliares do Kotlin para Android.

## Decisões técnicas

- **Uma única `Activity` (`MainActivity`)** com três telas em Compose, ligadas pelo Navigation 3 (`AppRoute`).
- **`ViewModel` (`WishlistViewModel`):** baixa os produtos, guarda quais foram comprados e responde às ações do usuário.
  Um único `ViewModel` é compartilhado pelas três telas.
- **Coroutines:** `viewModelScope.launch` chama `DummyJson.downloadProducts()`, que usa `withContext(Dispatchers.IO)`
  para a chamada de rede não travar a tela.
- **Estados da operação assíncrona (`SuspendState`):** `LoadingState` (bolinha girando), `ErrorState` (mensagem e botão
  "Tentar novamente"), `SuccessState` (lista) e lista vazia (mensagem). A tela de itens comprados também tem estado vazio.
- **Lista:** `LazyColumn` nas telas de lista.
- **Valores opcionais:** `brand`, `category`, `description`, `availability`, `imageUrl` e `oldPriceInCents` são nuláveis
  (`String?`, `Int?`) e só aparecem na tela quando existem (`?.let`).
- **Serialização:** `DummyJson.ProductDto` (`@Serializable`) representa o JSON da API e é convertido em `Product`
  (modelo do app, imutável) por `toProduct()`. Campos que o app não usa são ignorados (`ignoreUnknownKeys`).
- **Preço em centavos (`Int`):** `priceInCents` evita erros de arredondamento do `Double`; `formatPrice` converte para texto.
- **Nomes:** variáveis em `camelCase` e em inglês; arquivos da pasta `res` em `snake_case`.

## Estrutura principal do projeto

- `MainActivity.kt`: única `Activity`, `NavDisplay` e as rotas (`AppRoute`).
- `WishlistViewModel.kt`: estado das telas e ações do usuário.
- `dummyjson/DummyJson.kt`: chamada à API, modelos do JSON (DTO) e conversão para `Product`.
- `models/`: `Product` (modelo do app) e `SuspendState` (carregando, erro, sucesso).
- `ui/composables/`: `ProductListPage`, `ProductDetailPage`, `PurchasedPage` e `ProductImage`.
- `ui/theme/`: cores, tipografia e tema do app.
- `PriceFormatter.kt`: converte centavos em texto de preço.
