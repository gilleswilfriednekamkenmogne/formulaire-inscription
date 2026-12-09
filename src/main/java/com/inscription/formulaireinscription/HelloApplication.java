package com.inscription.formulaireinscription;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class HelloApplication extends Application {

    // Composants utilisés par valider() et effacer()
    private TextField champNom;
    private TextField champPrenom;
    private TextField champEmail;
    private TextField champTelephone;
    private RadioButton radioMasculin;
    private RadioButton radioFeminin;
    private ComboBox<String> comboActivite;
    private Label messageErreur;

    @Override
    public void start(Stage fenetre) {

        // ----- Titre -----
        Label titre = new Label("Formulaire d'inscription");
        titre.setGraphic(new FontIcon(FontAwesomeSolid.USER_PLUS));
        titre.getStyleClass().add("titre");

        Label sousTitre = new Label("Renseignez vos informations pour rejoindre une activité");
        sousTitre.getStyleClass().add("sous-titre");

        // ----- Champs de saisie -----
        champNom = new TextField();
        champNom.setPromptText("Ex : TCHOUA");

        champPrenom = new TextField();
        champPrenom.setPromptText("Ex : Alain");

        champEmail = new TextField();
        champEmail.setPromptText("Ex : alain@gmail.com");

        champTelephone = new TextField();
        champTelephone.setPromptText("Ex : 699000000");

        // ----- Sexe : deux boutons radio reliés par un groupe -----
        radioMasculin = new RadioButton("Masculin");
        radioFeminin = new RadioButton("Féminin");
        ToggleGroup groupeSexe = new ToggleGroup();
        radioMasculin.setToggleGroup(groupeSexe);
        radioFeminin.setToggleGroup(groupeSexe);

        HBox boiteSexe = new HBox(25);
        boiteSexe.setAlignment(Pos.CENTER_LEFT);
        boiteSexe.getChildren().addAll(radioMasculin, radioFeminin);

        // ----- Activité : liste déroulante -----
        comboActivite = new ComboBox<>();
        comboActivite.getItems().addAll("Informatique", "Sport", "Musique", "Art", "Lecture");
        comboActivite.setPromptText("Choisir une activité");
        comboActivite.setMaxWidth(Double.MAX_VALUE);

        // ----- Grille : étiquettes à gauche, champs à droite -----
        GridPane grille = new GridPane();
        grille.setHgap(15);
        grille.setVgap(16);

        // La colonne de droite prend toute la place restante
        ColumnConstraints colonneGauche = new ColumnConstraints();
        colonneGauche.setMinWidth(110);
        ColumnConstraints colonneDroite = new ColumnConstraints();
        colonneDroite.setHgrow(Priority.ALWAYS);
        grille.getColumnConstraints().addAll(colonneGauche, colonneDroite);

        grille.add(creerEtiquette("Nom", FontAwesomeSolid.USER), 0, 0);
        grille.add(champNom, 1, 0);
        grille.add(creerEtiquette("Prénom", FontAwesomeSolid.ID_CARD), 0, 1);
        grille.add(champPrenom, 1, 1);
        grille.add(creerEtiquette("E-mail", FontAwesomeSolid.ENVELOPE), 0, 2);
        grille.add(champEmail, 1, 2);
        grille.add(creerEtiquette("Téléphone", FontAwesomeSolid.PHONE), 0, 3);
        grille.add(champTelephone, 1, 3);
        grille.add(creerEtiquette("Sexe", FontAwesomeSolid.VENUS_MARS), 0, 4);
        grille.add(boiteSexe, 1, 4);
        grille.add(creerEtiquette("Activité", FontAwesomeSolid.CLIPBOARD_LIST), 0, 5);
        grille.add(comboActivite, 1, 5);

        // ----- Message d'erreur (caché au départ) -----
        messageErreur = new Label();
        messageErreur.setWrapText(true);
        messageErreur.setMaxWidth(Double.MAX_VALUE);
        messageErreur.getStyleClass().add("message-erreur");
        messageErreur.setVisible(false);
        messageErreur.setManaged(false);

        // ----- Boutons -----
        Button boutonValider = new Button("Valider");
        boutonValider.setGraphic(new FontIcon(FontAwesomeSolid.CHECK));
        boutonValider.getStyleClass().add("bouton-principal");
        boutonValider.setOnAction(e -> valider());

        Button boutonEffacer = new Button("Effacer");
        boutonEffacer.setGraphic(new FontIcon(FontAwesomeSolid.ERASER));
        boutonEffacer.getStyleClass().add("bouton-secondaire");
        boutonEffacer.setOnAction(e -> effacer());

        HBox boiteBoutons = new HBox(12);
        boiteBoutons.setAlignment(Pos.CENTER_RIGHT);
        boiteBoutons.getChildren().addAll(boutonValider, boutonEffacer);

        // ----- Assemblage -----
        VBox carte = new VBox(20);
        carte.getStyleClass().add("carte");
        carte.setMaxWidth(540);
        carte.setMaxHeight(Region.USE_PREF_SIZE);
        carte.getChildren().addAll(titre, sousTitre, grille, messageErreur, boiteBoutons);

        StackPane racine = new StackPane(carte);
        racine.getStyleClass().add("fond");
        racine.setPadding(new Insets(30));

        Scene scene = new Scene(racine, 680, 700);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        fenetre.setTitle("Formulaire d'inscription");
        fenetre.setScene(scene);
        fenetre.show();
    }

    // ----- Clic sur Valider -----
    private void valider() {
        // 1. Lire les informations saisies
        String nom = champNom.getText().trim();
        String prenom = champPrenom.getText().trim();
        String email = champEmail.getText().trim();
        String telephone = champTelephone.getText().trim();
        String activite = comboActivite.getValue();

        // 2. Vérifier les champs obligatoires
        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty()) {
            afficherErreur("Veuillez remplir le nom, le prénom et l'adresse e-mail.");
            return;
        }

        // 3. Vérifier que l'e-mail contient @
        if (!email.contains("@")) {
            afficherErreur("L'adresse e-mail doit contenir le caractère @.");
            return;
        }

        // 4. Tout est correct : on cache l'erreur
        messageErreur.setVisible(false);
        messageErreur.setManaged(false);

        // 5. Préparer les textes des champs facultatifs
        String sexe = "Non précisé";
        if (radioMasculin.isSelected()) {
            sexe = "Masculin";
        } else if (radioFeminin.isSelected()) {
            sexe = "Féminin";
        }
        if (telephone.isEmpty()) {
            telephone = "Non précisé";
        }
        if (activite == null) {
            activite = "Non précisée";
        }

        // 6. Ouvrir la fenêtre de confirmation
        ouvrirFenetreConfirmation(nom, prenom, email, telephone, sexe, activite);
    }

    // ----- Clic sur Effacer -----
    private void effacer() {
        champNom.clear();
        champPrenom.clear();
        champEmail.clear();
        champTelephone.clear();
        radioMasculin.setSelected(false);
        radioFeminin.setSelected(false);
        comboActivite.setValue(null);

        messageErreur.setVisible(false);
        messageErreur.setManaged(false);
    }

    private void afficherErreur(String texte) {
        messageErreur.setText(texte);
        messageErreur.setVisible(true);
        messageErreur.setManaged(true);
    }

    // ----- Deuxième fenêtre : confirmation -----
    private void ouvrirFenetreConfirmation(String nom, String prenom, String email,
                                           String telephone, String sexe, String activite) {

        Stage fenetre = new Stage();

        Label titre = new Label("Informations enregistrées");
        titre.setGraphic(new FontIcon(FontAwesomeSolid.CHECK_CIRCLE));
        titre.getStyleClass().add("titre-succes");

        Label bienvenue = new Label("Bienvenue " + prenom + " !");
        bienvenue.getStyleClass().add("sous-titre");

        GridPane infos = new GridPane();
        infos.setHgap(20);
        infos.setVgap(12);
        infos.getStyleClass().add("infos");
        ajouterLigne(infos, 0, "Nom", nom);
        ajouterLigne(infos, 1, "Prénom", prenom);
        ajouterLigne(infos, 2, "E-mail", email);
        ajouterLigne(infos, 3, "Téléphone", telephone);
        ajouterLigne(infos, 4, "Sexe", sexe);
        ajouterLigne(infos, 5, "Activité", activite);

        Button boutonFermer = new Button("Fermer");
        boutonFermer.setGraphic(new FontIcon(FontAwesomeSolid.TIMES));
        boutonFermer.getStyleClass().add("bouton-principal");
        boutonFermer.setOnAction(e -> fenetre.close());

        HBox boiteBouton = new HBox(boutonFermer);
        boiteBouton.setAlignment(Pos.CENTER_RIGHT);

        VBox carte = new VBox(20);
        carte.getStyleClass().add("carte");
        carte.setMaxWidth(400);
        carte.setMaxHeight(Region.USE_PREF_SIZE);
        carte.getChildren().addAll(titre, bienvenue, infos, boiteBouton);

        StackPane racine = new StackPane(carte);
        racine.getStyleClass().add("fond");
        racine.setPadding(new Insets(30));

        Scene scene = new Scene(racine, 460, 560);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        fenetre.setTitle("Inscription enregistrée");
        fenetre.setScene(scene);
        fenetre.initModality(Modality.APPLICATION_MODAL);
        fenetre.showAndWait();
    }

    // Ajoute une ligne "intitulé : valeur" dans une grille
    private void ajouterLigne(GridPane grille, int ligne, String intitule, String valeur) {
        Label etiquette = new Label(intitule);
        etiquette.getStyleClass().add("intitule");

        Label contenu = new Label(valeur);
        contenu.getStyleClass().add("valeur");

        grille.add(etiquette, 0, ligne);
        grille.add(contenu, 1, ligne);
    }

    // Crée une étiquette avec une icône
    private Label creerEtiquette(String texte, FontAwesomeSolid icone) {
        Label etiquette = new Label(texte);
        etiquette.setGraphic(new FontIcon(icone));
        etiquette.getStyleClass().add("etiquette-champ");
        return etiquette;
    }

    public static void main(String[] args) {
        launch();
    }
}