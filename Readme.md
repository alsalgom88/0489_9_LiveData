# 🏋️ App Entrenador — LiveData i MVVM (Android)

## 📘 Context de l’activitat

Aquesta activitat forma part del mòdul **DAM0489 – Programació multimèdia i dispositius mòbils** i té com a objectiu aprendre a utilitzar **LiveData** dins d’una arquitectura **MVVM** en aplicacions Android modernes.

L’activitat es divideix en dues parts:

1. **App guiada (Entrenador)**
   Serveix com a exemple complet per entendre LiveData, ViewModel i el cicle de vida.

2. **App a implementar per l’alumnat (Temps / Meteo)**
   L’alumnat haurà d’aplicar els mateixos conceptes en una app diferent.

---

## 🎯 Objectius d’aprenentatge

Amb aquesta activitat l’alumnat ha de ser capaç de:

* Entendre què és **LiveData** i per a què serveix
* Utilitzar **LiveData i MutableLiveData** correctament
* Implementar l’arquitectura **MVVM**
* Crear un **Model reactiu** que emet dades automàticament
* Transformar dades al **ViewModel**
* Observar dades des de la **Vista**
* Respectar el **cicle de vida** d’Android

---

## 🧠 Breu teoria: LiveData i MVVM

### LiveData

LiveData és una classe d’Android Jetpack que permet treballar amb **dades observables i conscients del cicle de vida**.

Característiques principals:

* Notifica canvis només quan la Vista està activa
* Evita errors de cicle de vida
* Permet programació reactiva

### MVVM

L’arquitectura MVVM separa clarament responsabilitats:

* **Model** → genera les dades
* **ViewModel** → prepara i transforma les dades
* **Vista (Fragment)** → observa i mostra la informació

Flux de dades:

```
Model → ViewModel → Vista
```

---

## 🏗️ Què fa l’app de l’Entrenador

L’app simula un **entrenador de gimnàs** que:

* Canvia d’exercici automàticament
* Mostra el número de repeticions
* Indica quan cal fer un canvi d’exercici

Cada segon, el Model genera una ordre com:

```
EJERCICI2:3
EJERCICI2:2
EJERCICI2:1
EJERCICI2:CANVI
```

Aquestes ordres:

* s’emeten mitjançant LiveData
* es transformen al ViewModel
* s’observen des del Fragment

---

## 📁 Estructura del projecte

```
app/
├── java/com/example/entrenadorlivedata/
│   ├── Entrenador.kt              # Model (LiveData reactiu)
│   ├── EntrenadorViewModel.kt     # ViewModel (transformacions)
│   └── EntrenadorFragment.kt      # Vista (UI)
│
├── res/
│   ├── layout/
│   │   ├── activity_main.xml
│   │   └── fragment_entrenador.xml
│   │
│   ├── navigation/
│   │   └── nav_graph.xml
│   │
│   └── drawable/
│       ├── e1.gif
│       ├── e2.gif
│       ├── e3.gif
│       └── e4.gif
│
└── build.gradle (Module: app)
```

---

## 🧩 Explicació dels components principals

### 🧠 Entrenador.kt (Model)

* Extén `LiveData<String>`
* Genera dades automàticament cada segon
* Utilitza `onActive()` i `onInactive()`
* Només funciona si hi ha observadors

### 🧠 EntrenadorViewModel.kt

* Observa el LiveData del Model
* Transforma les ordres en:

  * imatges d’exercicis
  * text de repetició
* No conté cap referència a la UI

### 🖼️ EntrenadorFragment.kt

* Observa el LiveData del ViewModel
* Actualitza la interfície gràfica
* No conté lògica de negoci

---

## 🖼️ Recursos gràfics (imatges)

### D’on surten les imatges?

Les imatges (o GIFs) dels exercicis **no les proporciona Android**.
Cal afegir-les manualment a la carpeta:

```
res/drawable/
```

### Opcions recomanades:

* GIFs d’exercicis de gimnàs (flexions, sentadilles, etc.)
* Imatges lliures de drets (PNG o JPG)

### Bancs d’imatges gratuïts:

* [https://www.pixabay.com](https://www.pixabay.com)
* [https://www.pexels.com](https://www.pexels.com)
* [https://www.giphy.com](https://www.giphy.com) (GIFs)

📌 **Important**:
Les imatges han de tenir noms simples, per exemple:

```
e1.gif, e2.gif, e3.gif, e4.gif
```

---

## 🧪 Què ha d’implementar l’alumnat (segona part)

Un cop completada l’app de l’Entrenador, l’alumnat ha de crear **una nova app** seguint el mateix patró.

### Exemple: App del temps

* **Model**

  * Emet cada segon: `"sol"`, `"núvols"`, `"pluja"`, `"vent"`

* **ViewModel**

  * Transforma el text en una imatge (`R.drawable.sol`, etc.)

* **Vista**

  * Mostra la imatge corresponent

📌 **No es pot reutilitzar la lògica de la Vista directament**
📌 **Cal crear un nou Model i un nou ViewModel**

---

## ✅ Criteris d’avaluació

Es valorarà especialment:

* Ús correcte de LiveData
* Separació clara Model / ViewModel / Vista
* Transformacions al ViewModel
* Respecte del cicle de vida
* Funcionament correcte de l’app
* Codi net i estructurat

---

## 🧑‍🏫 Observacions finals

* El codi base està en **Kotlin**
* La interfície es fa amb **XML**
* No s’utilitza Jetpack Compose
* Aquesta pràctica és base per a continguts més avançats

---

## 🚀 Extensions opcionals

* Afegir botó iniciar / parar
* Afegir animacions
* Afegir sons
* Millorar la UI

---

## 🖼️ Gestió d’imatges amb Glide

### Què és Glide?

**Glide** és una llibreria d’Android de codi obert desenvolupada per **Bumptech** que permet **carregar i mostrar imatges de manera eficient** en aplicacions Android.

Repositori oficial:
👉 [https://github.com/bumptech/glide](https://github.com/bumptech/glide)

Glide està optimitzada per:

* carregar imatges grans o GIFs
* gestionar memòria automàticament
* evitar errors de rendiment (*OutOfMemoryError*)
* treballar amb el cicle de vida d’Android

---

### Per què utilitzem Glide en aquesta activitat?

En aquesta pràctica:

* es mostren **imatges o GIFs d’exercicis**
* les imatges canvien freqüentment
* les imatges poden tenir animacions (GIF)

Utilitzar Glide ens permet:

* carregar imatges de `res/drawable` de forma segura
* mostrar GIFs sense codi addicional
* simplificar molt el codi de la Vista
* evitar gestionar manualment memòria o threads

📌 **No és recomanable carregar imatges directament amb `setImageResource()` quan treballem amb GIFs o canvis freqüents.**

---

### Afegir Glide al projecte

A `build.gradle (Module: app)`:

```gradle
dependencies {

    implementation "com.github.bumptech.glide:glide:4.16.0"
    kapt "com.github.bumptech.glide:compiler:4.16.0"
}
```

📌 Assegura’t que tens activat `kapt`:

```gradle
plugins {
    id 'kotlin-kapt'
}
```

Després:

* sincronitza el projecte (**Sync Now**)

---

### Com funciona Glide (idea bàsica)

Glide segueix aquest patró:

```
Glide.with(context)
     .load(imatge)
     .into(imageView)
```

On:

* **context** → Fragment, Activity o View
* **imatge** → recurs drawable, URL, fitxer, etc.
* **imageView** → ImageView on es mostrarà la imatge

Glide s’encarrega de:

* carregar la imatge
* gestionar memòria
* aturar càrregues quan la Vista desapareix

---

### Ús de Glide a la Vista (Fragment)

En aquesta activitat, Glide s’utilitza dins del **Fragment**, observant el LiveData del ViewModel.

Exemple real de la pràctica:

```kotlin
viewModel.exerciciLiveData.observe(viewLifecycleOwner) { imatge ->
    Glide.with(this)
        .load(imatge)
        .into(binding.ivExercici)
}
```

📌 En aquest cas:

* `imatge` és un identificador `R.drawable.e1`, `R.drawable.e2`, etc.
* Glide carrega automàticament PNG, JPG o GIF
* Si és un GIF, Glide l’anima automàticament

---

### D’on surten les imatges?

Les imatges **no venen amb Android**.
Cal afegir-les manualment a:

```
res/drawable/
```

Exemple:

```
e1.gif
e2.gif
e3.gif
e4.gif
```

Aquestes imatges representen:

* diferents exercicis
* o, en la pràctica de l’alumnat, estats del temps

---

### Fonts recomanades d’imatges (lliures de drets)

* **Pixabay** → [https://pixabay.com](https://pixabay.com)
* **Pexels** → [https://www.pexels.com](https://www.pexels.com)
* **Giphy** (GIFs) → [https://www.giphy.com](https://www.giphy.com)

📌 Important:

* utilitzar imatges lliures de drets
* evitar imatges massa grans
* noms de fitxer simples i clars

---

### Bones pràctiques amb Glide

✔️ Utilitzar `Glide.with(this)` dins de Fragments
✔️ Carregar imatges des de LiveData
✔️ Evitar guardar referències manuals a imatges
✔️ Deixar que Glide gestioni memòria i cicle de vida

❌ No carregar imatges manualment amb threads
❌ No utilitzar Glide fora del cicle de vida adequat

---

### Glide dins de MVVM

És important remarcar que:

* **Glide només s’utilitza a la Vista**
* El ViewModel **mai** carrega imatges
* El ViewModel només retorna **identificadors de recursos**

Això manté:

* separació de responsabilitats
* arquitectura neta
* codi mantenible

---

## 🔗 Enllaços útils

* Documentació oficial Glide
  👉 [https://github.com/bumptech/glide](https://github.com/bumptech/glide)

* Guia bàsica d’ús
  👉 [https://bumptech.github.io/glide/](https://bumptech.github.io/glide/)

---

## 🔍 Errors comuns amb Glide (i com evitar-los)

En aquesta activitat, Glide és clau per mostrar imatges i GIFs correctament. A continuació es descriuen **els errors més habituals** que solen cometre els estudiants i **com solucionar-los**.

---

### ❌ Error 1: Utilitzar `setImageResource()` en lloc de Glide

**Símptoma:**

* Els GIFs no s’animen
* Canvis d’imatge bruscos
* Pitjor rendiment

```kotlin
// ❌ Incorrecte
binding.ivExercici.setImageResource(R.drawable.e1)
```

**Per què és un error?**

* `setImageResource()` no gestiona GIFs animats
* No gestiona memòria ni cache
* No té en compte el cicle de vida

**Solució correcta:**

```kotlin
// ✅ Correcte
Glide.with(this)
    .load(R.drawable.e1)
    .into(binding.ivExercici)
```

---

### ❌ Error 2: Utilitzar Glide fora del cicle de vida correcte

**Símptoma:**

* Crashes aleatoris
* Missatges com *“Fragment not attached to a context”*

```kotlin
// ❌ Incorrecte
Glide.with(requireActivity())
    .load(imatge)
    .into(binding.ivExercici)
```

**Per què és un error?**

* El Fragment pot no estar adjunt
* Es poden generar fuites de memòria

**Solució correcta:**

```kotlin
// ✅ Correcte
Glide.with(this) // Fragment
    .load(imatge)
    .into(binding.ivExercici)
```

📌 Glide utilitza el Fragment per gestionar automàticament el cicle de vida.

---

### ❌ Error 3: Utilitzar Glide dins del ViewModel

**Símptoma:**

* Dependències Android al ViewModel
* Arquitectura MVVM incorrecta

```kotlin
// ❌ Incorrecte (MAI fer això)
Glide.with(context)
    .load(R.drawable.e1)
```

**Per què és un error?**

* El ViewModel **no ha de conèixer la UI**
* Trenca la separació de responsabilitats

**Solució correcta:**

* El ViewModel només retorna **identificadors de recursos**
* Glide s’utilitza **només a la Vista**

---

### ❌ Error 4: No observar LiveData i carregar imatges manualment

**Símptoma:**

* La UI no s’actualitza automàticament
* Codi repetit

```kotlin
// ❌ Incorrecte
val imatge = viewModel.exerciciLiveData.value
Glide.with(this).load(imatge).into(binding.ivExercici)
```

**Per què és un error?**

* No es reben actualitzacions
* Es perd l’avantatge de LiveData

**Solució correcta:**

```kotlin
// ✅ Correcte
viewModel.exerciciLiveData.observe(viewLifecycleOwner) { imatge ->
    Glide.with(this).load(imatge).into(binding.ivExercici)
}
```

---

### ❌ Error 5: Imatges massa grans o mal optimitzades

**Símptoma:**

* App lenta
* Consum excessiu de memòria

**Per què és un error?**

* GIFs molt grans penalitzen el rendiment
* Dispositius amb poca memòria poden fallar

**Bones pràctiques:**

* Utilitzar imatges optimitzades
* Evitar resolucions excessives
* Preferir GIFs curts i lleugers

---

### ❌ Error 6: No afegir correctament les imatges a `res/drawable`

**Símptoma:**

* Error de compilació
* `Unresolved reference: R.drawable.xxx`

**Causes habituals:**

* Nom de fitxer amb majúscules
* Espais o caràcters especials
* Extensió incorrecta

**Noms correctes:**

```
e1.gif
sol.png
pluja.gif
```

**Noms incorrectes:**

```
E1.gif
Sol imatge.png
pluja-final!!.gif
```

---

### ❌ Error 7: No sincronitzar el projecte després d’afegir Glide

**Símptoma:**

* `Unresolved reference: Glide`

**Solució:**

1. Afegir la dependència a `build.gradle`
2. Clicar **Sync Now**
3. Esperar que Gradle acabi correctament

---

### ❌ Error 8: Intentar carregar imatges des de threads manuals

**Símptoma:**

* Codi complex
* Errors innecessaris

```kotlin
// ❌ Incorrecte
Thread {
    // carregar imatge manualment
}.start()
```

**Per què és un error?**

* Glide ja gestiona threads
* No cal codi manual

**Solució:**
👉 Deixar tota la gestió d’imatges a Glide.

---

## ✅ Resum de bones pràctiques amb Glide

✔️ Utilitzar Glide només a la Vista
✔️ Observar LiveData per carregar imatges
✔️ Utilitzar `Glide.with(this)` dins del Fragment
✔️ Afegir imatges correctament a `res/drawable`
✔️ Deixar que Glide gestioni memòria i cicle de vida

---

## 🧑‍🏫 Nota docent

Aquesta secció és especialment útil per:

* evitar errors recurrents
* millorar la qualitat del codi
* reforçar l’arquitectura MVVM
* preparar l’alumnat per projectes més grans

---

---

## Posada en marxa

| Component | Versió configurada |
|---|---|
| Android SDK (target) | 36 |
| Android SDK mínim | 24 |
| Kotlin | 2.0.21 |
| Android Gradle Plugin | 8.13.2 |
| Gradle Wrapper | 8.13 |

1. Clona el repositori amb `git clone https://github.com/alsalgom88/0489_9_LiveData.git`.
2. Obre la carpeta del projecte amb Android Studio.
3. Instal·la l’SDK indicat i sincronitza el projecte amb Gradle. Utilitza un JDK compatible amb l’Android Gradle Plugin.
4. Selecciona un emulador o dispositiu compatible i executa la configuració `app`.

Per comprovar la compilació des del directori arrel:

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

A Windows, substitueix `./gradlew` per `gradlew.bat`. Les versions provenen dels fitxers de configuració del repositori; la compilació s’ha de verificar localment.

## Estructura i bones pràctiques

- `app/src/main/`: codi i recursos de l’aplicació.
- `app/build.gradle.kts`: configuració del mòdul Android.
- `gradle/libs.versions.toml`: catàleg de dependències.
- No pugis credencials, claus de signatura ni configuracions locals amb dades personals.

## Recursos relacionats

Consulta la [col·lecció de projectes del mòdul 0489](https://github.com/alsalgom88?tab=repositories&q=0489) i la [documentació oficial d’Android](https://developer.android.com/).
