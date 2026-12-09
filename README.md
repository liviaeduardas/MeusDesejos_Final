Lívia Silveira - 8436461


# Meus Desejos

Aplicativo Android feito com Jetpack Compose. Ele busca produtos de uma API pública, mostra os detalhes de cada um e permite marcar os itens que já foram comprados.


# Telas

Lista de Desejos: mostra 20 produtos da API com foto, nome, marca e preço. Produtos comprados aparecem riscados, em preto e branco e apagados.

Detalhes do Produto: mostra preço, categoria, disponibilidade e descrição, e permite marcar como comprado.

Itens Comprados: lista os produtos comprados e o total gasto.


#Como executar o projeto

#Versões usadas

Android Studio	Quail 3 = 2026.1.3

Gradle = 9.5.0

Android Gradle Plugin = 9.3.3

Kotlin = 2.2.10

JDK = 25 

compileSdk / minSdk	37 / 33 (Android 13)

As versões das bibliotecas ficam em gradle/libs.versions.toml.


#Passo a passo

Clone o repositório: git clone https://github.com/liviaeduardas/APP_Desejos.git
No Android Studio, vá em File > Open e escolha a pasta APP_Desejos (a raiz do repositório, que contém settings.gradle.kts, gradlew e a pasta app/).
Aguarde o Gradle sincronizar. Na primeira vez ele baixa o JDK 25, o Android SDK 37 e as bibliotecas, então é preciso estar com internet. Se o Android Studio pedir para instalar algum componente, aceite.
Crie ou escolha um emulador com Android 13 (API 33) ou superior, em Tools > Device Manager.
Clique em Run.

O emulador também precisa de internet, porque o app busca os produtos e as fotos online.


#API e chaves

O app usa a API pública DummyJSON (https://dummyjson.com/products?limit=20). Ela não precisa de chave nem de cadastro, então o projeto não tem .env, senhas ou chaves.

Bibliotecas
Jetpack Compose e Material 3: criam toda a interface, sem layouts XML.
Navigation 3: faz a navegação entre as três telas em uma única Activity.
Lifecycle ViewModel: guarda o estado das telas e as ações do usuário.
kotlinx.serialization: converte o JSON da API em data class.
Coil: carrega as fotos dos produtos a partir da internet.
