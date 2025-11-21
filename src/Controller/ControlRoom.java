package Controller;

import obs.observer;

public class ControlRoom {
    private observer[] observerArray=new observer[100];
    public int nextIndex=0;
    
    public void addObserver(observer kemthiekak){
        observerArray[nextIndex]=kemthiekak;
        nextIndex++;
        
    }
    
    public void setArea(boolean areaClear){
        for (int i = 0; i < nextIndex; i++) {
            observer ob=observerArray[i];
            ob.areaClear(areaClear);
        }
 
        
    }

    public void sendMessage(String sendMsg) {
        for (int i = 0; i < nextIndex; i++) {
           observer ob=observerArray[i];
           ob.getMsg(sendMsg);
        }
    }

    public void setValue(int value) {
        for (int i = 0; i <nextIndex; i++) {
            observer ob=observerArray[i];
            ob.setPosition(value);
            
        }
    }

    public void sendPrivateMsg(String sendMsg, String defenceName) {
        for (int i = 0; i < nextIndex; i++) {
            observer ob=observerArray[i];
            ob.sendPrivateMsg(defenceName, sendMsg);
            
        }
    }
}
