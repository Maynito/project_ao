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
        view.setOnAddTicketAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                throw new UnsupportedOperationException("Add ticket action not yet implemented.");
            }
        });

        view.setOnProcessTicketAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                view.showPopup("Process ticket action not yet implemented.");

                throw new UnsupportedOperationException("Process ticket action not yet implemented.");
            }
        });
    }

}
