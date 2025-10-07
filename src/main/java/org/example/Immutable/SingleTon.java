package org.example.Immutable;

public class SingleTon {

    private static final SingleTon single=null;

    private SingleTon(){
    }

    public static SingleTon getInstance(){
        if(single==null){
            return new SingleTon();
        }else{
            return single;
        }
    }
}
