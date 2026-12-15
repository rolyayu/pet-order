package org.rolyayu.stockservice.exceptions;

import lombok.RequiredArgsConstructor;

import java.util.Collection;

@RequiredArgsConstructor
public class IncorrectQuantityTypesException extends ReserveException {
    private final Collection<String> arts;

    @Override
    public String formatMessage() {
        return "";
    }
}
