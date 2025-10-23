package com.itv.pratice;

public class MovieHallTicketSingleTonTest {
    public static void main(String [] args){
        MovieHallTicket ticket1=MovieHallTicket.getInstance();
        MovieHallTicket ticket2=MovieHallTicket.getInstance();
        System.out.println(ticket1.hashCode());
        System.out.println(ticket2.hashCode());
    }
}
