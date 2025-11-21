package defence;

import Controller.ControlRoom;
import view.controller;
import view.helicopter;
import view.submarine;
import view.tank;

public class demo {
    
    public static void main (String args[]){
       ControlRoom controlroom = new ControlRoom();
       controlroom.addObserver(new controller(controlroom));
       controlroom.addObserver(new helicopter(controlroom));
       controlroom.addObserver(new tank(controlroom));
       controlroom.addObserver(new submarine(controlroom));
       
       
    }
    
    
}            