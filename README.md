# Cashback Reward Engine

Moteur de calcul de cashback développé en **Java** en appliquant la méthodologie **Test Driven Development (TDD)**.

L'objectif est de calculer le montant de cashback accordé à un client après une transaction bancaire, tout en respectant plusieurs règles métier et des contraintes de plafonnement.

---

# Objectifs pédagogiques

Ce projet permet de pratiquer :

- Test Driven Development (RED → GREEN → REFACTOR)
- JUnit 5
- AssertJ
- Mockito
- Les Records Java
- Les Enums
- BigDecimal
- Injection de dépendances
- Mock des dépendances externes
- Vérification des interactions (`verify`)
- Refactoring progressif

---

# Technologies

- Java 21
- Maven
- JUnit 5
- AssertJ
- Mockito

---

# Structure du projet

```
src
├── main
│   └── java
│       └── lydevtech.cashbackcalculator
│           ├── CashbackRewardEngine.java
│           ├── Customer.java
│           ├── MonthlyLimitPort.java
│           ├── Transaction.java
│           └── TransactionCategory.java
│
└── test
    └── java
        └── lydevtech.cashbackcalculator
            └── CashbackRewardEngineTest.java
```

---

# Règles métier

## Règle 1 : Cashback standard

Le cashback standard est de :

```
1 % du montant de la transaction
```

Exemple :

| Montant | Cashback |
|----------|-----------|
|100 000 FCFA|1000 FCFA|

---

## Règle 2 : Mois anniversaire

Si la transaction est effectuée durant le mois d'anniversaire du client :

```
Cashback = 2 %
```

Exemple :

|Montant|Cashback|
|--------|---------|
|100 000 FCFA|2000 FCFA|

---

## Règle 3 : Transaction à l'étranger

Toute transaction à l'étranger applique :

```
500 FCFA de frais
```

Ces frais sont déduits du cashback.

Exemple :

```
Cashback brut : 1000

Frais : 500

Cashback final : 500
```

---

## Règle 4 : Cashback jamais négatif

Le cashback ne peut jamais être inférieur à :

```
0 FCFA
```

Exemple :

```
Cashback : 200

Frais : 500

Résultat : 0
```

---

## Règle 5 : Supermarché

Les achats dans la catégorie :

```
SUPERMARCHE
```

sont plafonnés à :

```
1000 FCFA
```

Même durant le mois anniversaire.

Exemple :

```
Montant : 200 000

2 %

=

4000

↓

Plafond

↓

1000
```

---

## Règle 6 : Plafond mensuel

Chaque utilisateur dispose d'un plafond mensuel de :

```
10 000 FCFA
```

Le moteur interroge un service externe :

```java
MonthlyLimitPort
```

pour connaître le cashback déjà obtenu.

Exemple :

```
Déjà gagné :

9800

Cashback calculé :

1000

↓

Reste disponible

200

↓

Cashback final

200
```

---

# Architecture

Le moteur dépend d'un port :

```java
public interface MonthlyLimitPort {

    BigDecimal cashbackAlreadyEarned(String customerId);

}
```

Cette dépendance est simulée avec **Mockito**.

---

# Démarche TDD

Chaque fonctionnalité a été développée selon le cycle :

```
RED

↓

GREEN

↓

REFACTOR
```

---

# Étapes du développement

## Niveau 1

✔ Cashback standard de 1 %

---

## Niveau 2

✔ Cashback à 2 % pendant le mois anniversaire

---

## Niveau 3

✔ Frais fixes pour les transactions à l'étranger

---

## Niveau 4

✔ Protection contre un cashback négatif

---

## Niveau 5

✔ Plafond des achats en supermarché

---

## Niveau 6

✔ Plafond mensuel via un service externe

---

## Niveau 7

✔ Vérification de l'appel au service avec Mockito

---

# Tests réalisés

Les tests couvrent les scénarios suivants :

- Cashback standard
- Cashback anniversaire
- Frais internationaux
- Cashback minimum à zéro
- Plafond supermarché
- Plafond mensuel
- Vérification de l'appel à MonthlyLimitPort

---

# Exemple d'utilisation

```java
MonthlyLimitPort monthlyLimitPort = ...

CashbackRewardEngine engine =
        new CashbackRewardEngine(monthlyLimitPort);

Customer customer = new Customer(
        "123",
        LocalDate.of(1998, 7, 15)
);

Transaction transaction = new Transaction(
        new BigDecimal("100000"),
        false,
        TransactionCategory.RESTAURANT,
        LocalDate.now()
);

BigDecimal cashback =
        engine.calculate(transaction, customer);
```

---

# Principes appliqués

- Une règle métier = un test
- Une règle métier = une méthode privée
- Aucun accès direct à une base de données
- Dépendances injectées
- Tests unitaires indépendants
- Refactoring après chaque GREEN

---

# Organisation du moteur

Le calcul suit une chaîne de traitements :

```
Détermination du taux

↓

Application des frais étrangers

↓

Application du plafond Supermarché

↓

Application du plafond mensuel

↓

Retour du cashback
```

---

# Auteur

Projet réalisé dans le cadre d'un TP d'apprentissage du **Test Driven Development (TDD)** afin de mettre en pratique la conception pilotée par les tests, le refactoring progressif et les tests unitaires avec Mockito.