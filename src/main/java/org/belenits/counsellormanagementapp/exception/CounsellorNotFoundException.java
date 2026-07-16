package org.belenits.counsellormanagementapp.exception;

public class CounsellorNotFoundException extends RuntimeException{
    public CounsellorNotFoundException(String message){
        super(message);
    }
}
