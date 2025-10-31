package com.hazerta.modelo;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@Getter
@Setter
public class Customer {
    @ToString.Include
    private String id;
    @ToString.Include
    private String nombre;

}
