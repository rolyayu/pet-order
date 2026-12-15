package org.rolyayu.stockservice.exceptions;

public abstract class ReserveException extends Exception{
    public abstract String formatMessage();
}
