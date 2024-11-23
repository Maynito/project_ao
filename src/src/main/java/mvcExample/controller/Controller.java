package mvcExample.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import mvcExample.model.Model;
import mvcExample.view.View;

public class Controller {

    private View view;
    private Model model;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;
        initializeViewActions();
    }

    private void initializeViewActions() {
        view.setPlayButtonAction();

        view.setQuitButtonAction();

        view.setRulesButtonAction();
    }

}
