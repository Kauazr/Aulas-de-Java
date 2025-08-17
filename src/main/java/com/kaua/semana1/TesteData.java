package com.kaua.semana1;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.time.Month;
import java.time.LocalDateTime;

public class TesteData {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate payday = today.with(TemporalAdjusters.lastDayOfMonth()).minusDays(2);

        System.out.println("Hoje: " + today);
        System.out.println("Dia do pagamento: " + payday);

        LocalDate dateOfBirth = LocalDate.of(2012, Month.MAY, 14);
        LocalDate firstBithday = dateOfBirth.plusYears(1);

        System.out.println("Data de nascimento: " + dateOfBirth);
        System.out.println("Primeiro aniversário: " + firstBithday);

        LocalDateTime hoje = LocalDateTime.now();
        String nome = "Kauã";

        System.out.println("Olá " + nome + " o dia e a hora de hoje é: " + hoje);
    }

}
