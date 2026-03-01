module com.example.messagerie {
    // JavaFX
    requires javafx.controls;
    requires javafx.fxml;

    // Hibernate 5 (javax.persistence)
    requires java.sql;
    requires java.naming;
    requires org.hibernate.orm.core;
    requires java.persistence;
    requires jbcrypt;

    // Pour la sérialisation des Packets via Socket
    requires java.base;

    // Ouvre les packages à Hibernate
    opens entity to org.hibernate.orm.core, javafx.base;

    // Ouvre les controllers à JavaFX — OBLIGATOIRE pour les FXML
    opens client.ui to javafx.fxml;

    // Ouvre le package client à JavaFX pour ClientMain
    opens client to javafx.graphics;

    // Exports
    exports client;
    exports server;
    exports common;
    exports entity;
    exports persistence;
    exports server.logger;
    exports server.handler;
    exports server.service;
    exports server.repository;
    exports client.network;
}