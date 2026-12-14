package org.rolyayu.stockservice.exceptions;

import lombok.RequiredArgsConstructor;

import java.util.Collection;

@RequiredArgsConstructor
public class NotEnoughProductsException extends Exception {
    private final Collection<String> arts;

}
