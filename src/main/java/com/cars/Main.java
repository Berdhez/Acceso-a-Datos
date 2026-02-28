package com.cars;

import com.cars.config.DataSeeder;
import com.cars.config.HibernateUtil;
import com.cars.ui.MainMenu;

public class Main {

    public static void main(String[] args) {
        DataSeeder.seed();
        new MainMenu().show();
        HibernateUtil.shutdown();
    }
}
