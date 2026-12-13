# Spear Swap (Fabric, Minecraft 1.21.11, nur Client)

Solange ein Speer in der Haupthand liegt, sind Angriff (Linksklick) und Benutzen (Rechtsklick) vertauscht.

| Mit Speer | Ergebnis |
|---|---|
| Linksklick halten | Sturmangriff (Charge) |
| Rechtsklick | Stoß (Jab), mit Lunge inklusive Vorstoß |

Ohne Speer in der Haupthand bleibt alles normal.

## Bauen

Voraussetzung: JDK 21 (z. B. Temurin 21) und Internet beim ersten Build.

Windows, in PowerShell im Projektordner:

    .\gradlew.bat build

Linux / macOS:

    chmod +x gradlew
    ./gradlew build

Ergebnis: `build/libs/spearswap-1.0.0.jar`

### Ohne lokales Java (GitHub Actions)

Projekt in ein GitHub-Repository hochladen (inklusive `.github/workflows/build.yml`),
dann unter "Actions" den Lauf öffnen und das Artefakt `spearswap-jar` herunterladen.

## Installation im NoRisk Client

Im NoRisk Launcher das Fabric-1.21.11-Profil öffnen und die Jar per Drag-and-drop
bei den Mods hinzufügen (oder in den `mods`-Ordner des Profils kopieren).
Die Mod nutzt selbst keine Fabric-API-Funktionen.

## Verhalten, das du kennen solltest

- Mit Speer in der Haupthand liegt auch alles andere, was sonst auf Rechtsklick liegt, auf Linksklick:
  Türen und Truhen öffnen, mit Dorfbewohnern handeln, Reittiere besteigen, Schild oder Essen aus der Nebenhand.
- Ein Speer nur in der Nebenhand löst keinen Tausch aus, sonst wäre die Waffe in der Haupthand betroffen.
- Wechselst du bei gedrückter Maustaste auf den Speer, gilt sofort die vertauschte Funktion dieser Taste.
- Getauscht werden die Aktionen "Angreifen" und "Benutzen", auch wenn du sie umbelegt hast.

## Speer-Erkennung anpassen

Datei `src/main/java/de/spearswap/SpearDetector.java`. Ein Item zählt, wenn es

1. im Tag `#minecraft:spears` steht (Holz, Stein, Kupfer, Eisen, Gold, Diamant, Netherit), oder
2. beide Komponenten `kinetic_weapon` und `piercing_weapon` besitzt (speerartige Items aus Mods/Datapacks).

Lunge, Seltenheit und Name werden nicht geprüft.

Ein bestimmtes Mod-Item ohne Tag und Komponenten ergänzt du so (in `isSpear`):

    Registries.ITEM.getId(stack.getItem()).equals(Identifier.of("modid", "itemname"))

mit `import net.minecraft.registry.Registries;`.

Den Tag `#c:tools/spear` der Fabric API solltest du nicht verwenden: er enthält den Dreizack.

## Mappings

Das Projekt nutzt Yarn. Bei Umstellung auf Mojang-Mappings heißen die Namen anders, z. B.
`MinecraftClient` = `Minecraft`, `handleInputEvents` = `handleKeybinds`,
`KeyBinding` = `KeyMapping`, `attackKey` / `useKey` = `keyAttack` / `keyUse`.
Ab Minecraft 26.1 braucht es eine neue Portierung.

## Multiplayer

Die Mod läuft nur im Client und sendet die normalen Vanilla-Aktionen. Server können
eingabeverändernde Mods trotzdem per Regelwerk verbieten. Vor dem Einsatz die Serverregeln prüfen.
Auf Servern mit älterer Spielversion gibt es keine echten Speere; dort greift die Mod in der Regel nicht.
