@login @smoketest
Feature: Connexion à l'espace administrateur nopCommerce

Background:
    Given Je suis sur la page de connexion de l'administration
    When Je saisis email
    And Je saisis le password
    And Je clique sur le bouton "LOG IN"
    
@login_validCredentia
     Scenario: Connexion réussie avec les identifiants valides
       Then Je devrais être redirigé vers la page du tableau de bord
       
@logout
    Scenario: Je souhaite me deconnecter
     When  je clique sur le menu en haut à gauche
     And   je clique sur logout
     Then  Je me redirige vers la page de connexion "Welcome, please sign in!"