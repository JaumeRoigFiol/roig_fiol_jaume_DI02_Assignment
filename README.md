# Rellotge digital

Segona pràctica de Desenvolupament d’Interfícies · Jaume Roig Fiol

Component JavaBeans per a formularis Swing. El rellotge mostra l’hora local i pot emetre un esdeveniment d’alarma cada dia a l’hora configurada.

## Executar el formulari

Amb Java 17 o posterior, des de la carpeta del projecte:

```sh
java -jar dist/rellotge-digital.jar
```

La casella **Format de 24 hores** canvia la visualització immediatament. El formulari proposa el minut següent per facilitar la prova. Escriviu el missatge, deixau marcada la casella **Activar l’alarma** i pitjau **Aplica l’alarma**. Quan arribi l’hora, el formulari rebrà l’esdeveniment i obrirà un diàleg amb el text indicat. Per desactivar-la, desmarcau la casella i tornau a aplicar el canvi. L’hora de l’alarma sempre s’introdueix entre 0 i 23.

## Obrir el projecte a NetBeans

Obriu la carpeta que conté el fitxer `pom.xml` com a projecte Maven. La classe principal és `cat.rellotge.demo.FormulariProva`. Per tornar a generar el JAR, executau **Clean and Build** o `mvn clean package`. El resultat queda a `target/rellotge-digital.jar`.

## Afegir el rellotge a un altre formulari

1. Obriu un formulari Swing en vista de disseny. Al gestor de la paleta de components, triau **Add from JAR** i seleccionau `dist/rellotge-digital.jar`.
2. Seleccionau `cat.rellotge.component.RellotgeDigital` i la categoria on el voleu desar. Arrossegau-lo des de la paleta al formulari.
3. Assegurau-vos que el JAR figura també a les dependències del projecte receptor. En un projecte Java amb Ant es pot afegir des de **Libraries → Add JAR/Folder**.
4. A **Properties**, configurau les propietats del rellotge. A **Events**, el gestor de `alarmaActivada` pot llegir el text amb `evt.getMissatge()`.

| Propietat | Tipus | Funció |
| --- | --- | --- |
| format24Hores | boolean | Format de 24 hores si és cert, o de 12 hores amb AM/PM. |
| alarmaActiva | boolean | Activa o desactiva l’avís. |
| horaAlarma | int | Hora de 0 a 23. |
| minutAlarma | int | Minut de 0 a 59. |
| missatgeAlarma | String | Text que rebrà el formulari. |

També es pot afegir directament des de codi Swing:

```java
RellotgeDigital rellotge = new RellotgeDigital();
rellotge.setFormat24Hores(false);
rellotge.setHoraAlarma(17);
rellotge.setMinutAlarma(30);
rellotge.setMissatgeAlarma("Comença la classe");
rellotge.addAlarmaListener(e ->
    JOptionPane.showMessageDialog(this, e.getMissatge()));
rellotge.setAlarmaActiva(true);
panell.add(rellotge);
```

L’exemple pressuposa un formulari amb un panell anomenat `panell` i les importacions `cat.rellotge.component.RellotgeDigital` i `javax.swing.JOptionPane`.
