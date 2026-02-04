QA Automation – OpenCart | Guest Checkout E2E

Este repositorio contiene la implementación del Ejercicio #2 de la prueba
técnica de QA Automation, donde se automatiza un flujo End-To-End (E2E)
de compra como invitado (Guest Checkout) sobre la aplicación OpenCart.

SUT (System Under Test):
http://opencart.abstracta.us/

------------------------------------------------------------
OBJETIVO DEL EJERCICIO
------------------------------------------------------------
Validar mediante automatización el correcto funcionamiento del proceso
de compra en OpenCart, cubriendo los siguientes escenarios:

- Agregar dos productos al carrito de compras.
- Visualizar el carrito.
- Completar el proceso de checkout como invitado.
- Finalizar la compra hasta la confirmación del pedido.
- Validar el mensaje final de confirmación:
  "Your order has been placed!"

------------------------------------------------------------
TECNOLOGÍAS UTILIZADAS
------------------------------------------------------------
- Java 11
- Maven
- Serenity BDD
- Serenity Screenplay Pattern
- Cucumber (BDD)
- Selenium WebDriver
- Chrome Browser

------------------------------------------------------------
ESTRUCTURA DEL PROYECTO
------------------------------------------------------------
src
 └── test
     ├── java
     │   └── com.sofka.qa
     │       ├── runners
     │       │   └── CucumberTest.java
     │       ├── stepdefinitions
     │       │   └── CheckoutGuestStepDefinitions.java
     │       ├── tasks
     │       │   ├── OpenOpenCart.java
     │       │   ├── AddTwoProducts.java
     │       │   ├── ViewCart.java
     │       │   └── CompleteGuestCheckout.java
     │       ├── ui
     │       │   ├── HomePage.java
     │       │   ├── CartPage.java
     │       │   ├── CheckoutPage.java
     │       │   └── ConfirmationPage.java
     │       └── questions
     │           └── OrderPlacedMessage.java
     └── resources
         └── features
             └── checkout_guest.feature

------------------------------------------------------------
PRERREQUISITOS
------------------------------------------------------------
- Java JDK 11 instalado y configurado en el PATH
- Maven instalado y configurado
- Google Chrome instalado
- Acceso a internet

------------------------------------------------------------
INSTRUCCIONES DE EJECUCIÓN
------------------------------------------------------------
1. Clonar el repositorio desde GitHub.
2. Abrir una terminal en la raíz del proyecto.
3. Ejecutar el siguiente comando:

   mvn clean test

------------------------------------------------------------
RESULTADO ESPERADO
------------------------------------------------------------
- Se abrirá el navegador Chrome automáticamente.
- Se agregarán dos productos al carrito.
- Se visualizará el carrito de compras.
- Se completará el checkout como invitado.
- Se finalizará la compra.
- Se validará el mensaje:
  "Your order has been placed!"

------------------------------------------------------------
REPORTE DE EJECUCIÓN
------------------------------------------------------------
Una vez finalizada la ejecución, el reporte Serenity puede encontrarse en:

target/site/serenity/index.html

Este reporte contiene:
- Evidencias visuales de la ejecución
- Detalle de escenarios
- Resultados de cada paso
