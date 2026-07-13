package org.factoriaf5.mvc.controllers;

import org.factoriaf5.mvc.views.HomeView;

public class HomeController {

    public HomeController() {
        index();
    }
    
    public void index() {
        HomeView.printMenu();
    }

}
