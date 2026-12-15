package org.rolyayu.stockservice.exceptions;

import lombok.RequiredArgsConstructor;

import java.util.Collection;

@RequiredArgsConstructor
public class NotEnoughProductsException extends ReserveException {
    private final Collection<String> arts;

    @Override
    public String formatMessage() {
        return "";
    }
}
