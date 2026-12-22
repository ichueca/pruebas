package org.zabalburu;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class PruebaDate {
    public static void main(String[] args) throws ParseException {
        Date d = new Date();
        System.out.println(d);
        DateFormat df = new SimpleDateFormat("dd' de 'MMMM' de 'yyyy' ('EEEE')'");
        System.out.println(df.format(d));

        double numero = 12345.6789;
        NumberFormat nf = NumberFormat.getPercentInstance();
        nf.setMinimumFractionDigits(2);
        System.out.println(nf.format(0.12345));
        

        df = DateFormat.getDateInstance(); // dd/MM/yyyy
        System.out.println(df.parse("12 dic 26"));

    }
}
