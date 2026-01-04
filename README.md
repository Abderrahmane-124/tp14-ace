# TP 14 - Client SOAP Android Kotlin avec KSOAP

Application Android en Kotlin pour la gestion de comptes bancaires via un service web SOAP.

## 📱 Fonctionnalités

- Affichage de la liste des comptes bancaires
- Ajout d'un nouveau compte (solde + type COURANT/EPARGNE)
- Suppression d'un compte avec confirmation
- Communication SOAP avec la bibliothèque **ksoap2**

## 🛠️ Technologies

| Technologie | Version |
|-------------|---------|
| Kotlin | 1.9.21 |
| Android SDK | API 21+ |
| ksoap2-android | 3.6.4 |
| Material Components | 1.11.0 |
| Coroutines | 1.7.3 |

## 📁 Structure du Projet

```
SOAPCompteApp/
├── app/src/main/
│   ├── java/ma/projet/soapclient/
│   │   ├── beans/
│   │   │   ├── Compte.kt          # Data class compte
│   │   │   └── TypeCompte.kt      # Enum COURANT/EPARGNE
│   │   ├── ws/
│   │   │   └── Service.kt         # Client SOAP (ksoap2)
│   │   ├── adapter/
│   │   │   └── CompteAdapter.kt   # RecyclerView Adapter
│   │   └── MainActivity.kt        # Activité principale
│   └── res/layout/
│       ├── activity_main.xml      # Layout principal
│       ├── item.xml               # Item de liste
│       └── popup.xml              # Dialog ajout compte
└── build.gradle.kts               # Dépendances
```

## 🚀 Lancement

### Prérequis

1. **Android Studio** (Arctic Fox ou +)
2. **Backend SOAP** tournant sur `localhost:8082`

### Étapes

1. Ouvrir **Android Studio** → `File` → `Open` → sélectionner `SOAPCompteApp`
2. Attendre la synchronisation Gradle
3. Lancer le backend SOAP sur le port **8082**
4. Run ▶️ sur émulateur ou appareil

> ⚠️ L'app utilise `10.0.2.2:8082` (localhost depuis l'émulateur Android)

## 📡 Configuration SOAP

| Paramètre | Valeur |
|-----------|--------|
| Namespace | `http://ws.soapAcount/` |
| URL | `http://10.0.2.2:8082/services/ws` |
| Méthodes | `getComptes`, `createCompte`, `deleteCompte` |

## Capture d'ecran
<img width="466" height="946" alt="image" src="https://github.com/user-attachments/assets/a7f4215f-899d-433c-aa9d-d7b2a2797f74" />

