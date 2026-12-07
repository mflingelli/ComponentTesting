# TestNG

- TestNG ist ein von [JUnit](https://junit.org/junit5/) inspiriertes Test-Framework.
- Es bietet verschiedene Funktionen wie
  - datengesteuertes Testen,
  - Unterstützung von Parametrisierung,
  - parallele Testfallausführung und
  - Testfallgruppierung

## Funktionen

- Verschiedene Arten von Assertions (Überprüfungen)
- Parallele Testdurchführung
- Die Fähigkeit, Tests voneinander abhängig zu machen
- Priorisierung von Tests
- Gruppierung von Tests
- Datengesteuertes Testen
- Berichterstattung
- Parametrisierung

## Vorteile

- Durch die Möglichkeit, Tests parallel auszuführen, kann die Gesamtdauer der Testausführung verkürzt werden.
- Es kann problemlos in CI (Continuous Integration)/CD (Continuous Delivery)-Tools integriert werden.
- Tests können von anderen Tests abhängig gemacht werden.
- Es besteht keine Notwendigkeit, die Daten zu kodieren. Dies kann mit verschiedenen Anmerkungen wie `@DataProvider`
oder `@Parameter` usw. geschehen.
- Durch Gruppierung von Tests können verschiedene Testsuiten erstellt werden, z. B. Sanity, Smoke, Regression usw.

## Annotationen

Reihenfolge, in der die mit Anmerkungen annotierten Methoden ausgeführt werden:

- `@BeforeSuite`
- `@BeforeTest`
- `@BeforeClass`
- `@BeforeMethod`
- `@Test`
- `@AfterMethod`
- `@AfterClass`
- `@AfterTest`
- `@AfterSuite`


### `@AfterClass`

Wird ausgeführt, nachdem alle Testmethoden in der aktuellen Klasse ausgeführt wurden.

Ein Beispiel ist in der Klasse [de.flingelli.training.GitHubConnectorTest](../src/test/java/de/flingelli/training/GitHubConnectorTest.java) zu finden:

```
@AfterClass
public void stopServer() {
    mockServer.stop();
}
```

### `@AfterGroups`

- Die Liste der Gruppen, nach denen diese Konfigurationsmethode ausgeführt wird.
- Diese Methode wird garantiert kurz nach dem Aufruf der letzten Testmethode ausgeführt, die zu einer dieser Gruppen gehört.

### `@AfterMethod`

Wird nach jeder Testmethode ausgeführt.

### `@AfterTest`

Wird ausgeführt, nachdem alle Testmethoden ausgeführt wurden, die zu den Klassen innerhalb des `<test>`-Tags gehören.

### `@AfterSuite`

Wird ausgeführt, nachdem alle Tests in dieser Suite ausgeführt wurden.

### `@BeforeClass`

Wird ausgeführt, bevor die erste Testmethode in der aktuellen Klasse aufgerufen wird.

Ein Beispiel ist in der Klasse [de.flingelli.training.GitHubConnectorTest](../src/test/java/de/flingelli/training/GitHubConnectorTest.java) zu finden:

```
@BeforeClass
public void startServer() throws IOException {
    mockServer = ClientAndServer.startClientAndServer(50080);
}
```

### `@BeforeGroups`

- Die Liste der Gruppen, vor denen diese Konfigurationsmethode ausgeführt wird. 
- Diese Methode wird garantiert kurz vor dem Aufruf der ersten Testmethode ausgeführt, die zu einer dieser Gruppen gehört.

Ein Beispiel ist in der Klasse [de.flingelli.training.AnnotationTest](../src/test/java/de/flingelli/training/AnnotationTest.java) zu finden:
```
@BeforeGroups(
    groups = {"Annotations"},
    description = "This method is called before the first call of method of this group.")
public void initSimpleMathBeforeGroups() {
    simpleMathBeforeGroups = new SimpleMaths();
}
```

### `@BeforeMethod`

Wird vor jeder Testmethode ausgeführt.

Ein Beispiel ist in der Klasse [de.flingelli.training.AnnotationTest](../src/test/java/de/flingelli/training/AnnotationTest.java) zu finden:
```
@BeforeMethod(description = "This method is called before every test call.")
public void initSimpleMathBeforeMethod() {
    simpleMathBeforeMethod = new SimpleMath();
}
```

### `@BeforeSuite`

Wird ausgeführt, bevor alle Tests in dieser Suite ausgeführt wurden.

### `@BeforeTest`

Wird ausgeführt, bevor eine Testmethode ausgeführt wird, die zu den Klassen innerhalb des `<test>`-Tags gehört.

### `@Test`

- Markiert eine Klasse oder Methode als Testmethode.
- Bei Verwendung auf Klassenebene werden alle öffentlichen Methoden einer Klasse als Testmethoden betrachtet, 
auch wenn sie nicht mit Annotationen versehen sind.

Ein Beispiel ist in der Klasse [de.flingelli.training.AnnotationTest](../src/test/java/de/flingelli/training/AnnotationTest.java) zu finden:
```
@Test(groups = {"Arithmetic"}, expectedExceptions = ArithmeticException.class)
public void testDivideZero() {
    new SimpleMath().divide(15, 0);
}
```

### `@DataProvider`

- Markiert eine Methode als datenbereitstellende Methode für Testmethoden.
- Die Methode muss ein Array oder Doppelarray von Objekten als Daten zurückgeben: `Object[]` oder `Object[][]`

Ein Beispiel ist in der Klasse [de.flingelli.training.GeometryTest](../src/test/java/de/flingelli/training/GeometryTest.java) zu finden:
```
@DataProvider(name = "radius")
public Object[] getRadius() {
    return new Object[][] {{10.0, 314.159}, {20.0, 1256.637}};
}

@Test(groups = {"de.flingelli.training.Geometry"}, dataProvider = "radius")
public void getCircleAreaRadiusFromDataProvider(double radius, double expected) {
    Assert.assertEquals(new de.flingelli.training.Geometry().getCircleArea(radius), expected, 0.005);
}
```

### `@Parameters`

Übergabe der Parameter aus einer XML-Datei an den Test.

Ein Beispiel ist in der Klasse [de.flingelli.training.ParametersTest](../src/test/java/de/flingelli/training/ParametersTest.java) zu finden:
```
@Parameters({"a", "b"})
@Test
public void testAdd(int x, int y) {
   Assert.assertEquals(new SimpleMath().add(x, y), x + y);
}
```

Die dazugehörige XML-Datei [testng.xml](../testng.xml) zu finden:
```
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="Suite">
    <test name="Testing with parameters">
        <parameter name="a" value="1"/>
        <parameter name="b" value="2"/>
        <parameter name="radius" value="10"/>
        <classes>
            <class name="de.flingelli.training.ParametersTest"/>
        </classes>
    </test>
</suite>
```

## Konfiguration über testng.xml

Die Struktur der `testng.xml` wird maßgeblich durch die TestNG-DTD bestimmt. Ein Suite-Szenario besteht im Kern aus hierarchisch aufgebauten Suiten, Tests, Gruppen, Paketen und Klassen.

### `<suite>`-Tag

Das Hauptelement (Root-Element) der XML-Konfiguration. Es definiert eine logische Testsuite, die aus mehreren Tests und globalen Parametern bestehen kann.

Wichtige Attribute:
- `name` (Erforderlich): Der Name der Suite, wie er im Testbericht erscheint.
- `junit` (Standard: `false`): Bestimmt, ob TestNG im JUnit-Kompatibilitätsmodus ausgeführt werden soll.
- `parallel` (Standard: `none`): Erlaubt die parallele Ausführung von Tests über Threads. Mögliche Werte sind:
  - `none`, 
  - `methods`, 
  - `tests`, 
  - `classes` oder 
  - `instances`.
- `thread-count` (Standard: `5`): Definiert die Anzahl der Threads, wenn die parallele Ausführung aktiviert ist.
- `configfailurepolicy` (Standard: `skip`): Definiert, ob nach dem Fehlschlagen einer Konfigurationsmethode (z. B. `@BeforeClass`) nachfolgende Schritte übersprungen (`skip`) oder fortgesetzt (`continue`) werden sollen.

### `<test>`-Tag

Ein Kind-Element von <suite>. Es definiert ein konkretes Test-Szenario und fasst die zu testenden Java-Klassen, Pakete sowie spezifische Parameter zusammen.

Wichtige Attribute:
- name (Erforderlich): Eindeutiger Name des Testabschnitts für die Berichterstattung.
- enabled (Standard: true): Aktiviert oder deaktiviert diesen spezifischen Test-Tag.
- preserve-order (Standard: "true"): Wenn aktiviert, werden die darin definierten Klassen strikt in der Reihenfolge ausgeführt, in der sie in der XML-Datei deklariert sind.
- time-out: Setzt eine maximale Zeitspanne (in Millisekunden), nach der eine Methode oder der gesamte Test abgebrochen wird.