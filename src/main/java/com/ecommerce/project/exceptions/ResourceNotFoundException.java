package com.ecommerce.project.exceptions;

public class ResourceNotFoundException extends RuntimeException{
     String resourceName;
     String field;
     String filedName;
     long fieldId;

     public ResourceNotFoundException() {}

    public ResourceNotFoundException( String resourceName, String field, String filedName) {
        super(String.format("%s not found with %s :%s",resourceName,field,filedName));
        this.resourceName = resourceName;
        this.field = field;
        this.filedName = filedName;
    }

    public ResourceNotFoundException( String field, String resourceName,long fieldId) {
        super(String.format("%s not found with %s :%d",resourceName,field,fieldId));
        this.field = field;
        this.resourceName = resourceName;
        this.fieldId = fieldId;

    }

}
