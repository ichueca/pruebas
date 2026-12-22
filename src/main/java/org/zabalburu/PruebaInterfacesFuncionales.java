package org.zabalburu;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PruebaInterfacesFuncionales {
    public static void main(String[] args) {
        Consumer<String> saludo = (str) -> System.out.println("Hola %s".formatted(str));

        saludo.accept("Juan");
        saludo.accept("Ana");
        saludo.accept("Carlos");


        Supplier<String> hoyStr = () -> LocalDate.now()
            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("Hoy es %s".formatted(hoyStr.get()));

        Predicate<LocalDate> haVencido = (fecha) -> fecha.isBefore(LocalDate.now());

        System.out.println(haVencido.test(LocalDate.of(2026,12, 13)));
        System.out.println(haVencido.test(LocalDate.of(2026,12, 21)));

        Supplier<Integer> dados = () -> (int) (Math.random()*6+1);

        for (int i = 0; i < 8; i++) {
            System.out.print(dados.get() + " ");
        }
        System.out.println();

        Function<LocalDate,String> fechaFormat = (fecha) -> 
            fecha.format(DateTimeFormatter.ofPattern( "EEEE', 'dd' de 'MMMM' de 'yyyy"));

        Function<String,LocalDate> fechaParse = (fechaStr) -> LocalDate.parse(fechaStr, 
            DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println(fechaFormat.apply(LocalDate.of(2010,1,3)));
        LocalDate ld = fechaParse.apply("03/11/2025");

    }
}
