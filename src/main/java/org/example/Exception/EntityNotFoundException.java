package org.example.Exception;

public class EntityNotFoundException extends RuntimeException{

    public EntityNotFoundException(String id,String entityIdentifier){
        super(String.format("%s Entity not found with this %s id",entityIdentifier,id));
    }
}
