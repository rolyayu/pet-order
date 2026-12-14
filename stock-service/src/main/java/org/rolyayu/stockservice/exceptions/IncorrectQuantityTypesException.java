package org.rolyayu.stockservice.exceptions;

import lombok.RequiredArgsConstructor;

import java.util.Collection;

@RequiredArgsConstructor
public class IncorrectQuantityTypesException extends Exception {
    private final Collection<String> arts;
}
