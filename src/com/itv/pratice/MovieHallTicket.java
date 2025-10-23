package com.itv.pratice;

public class MovieHallTicket {

    private static MovieHallTicket ticket;

    private MovieHallTicket(){

    }
    public static synchronized  MovieHallTicket  getInstance(){
        if(ticket==null){
            return ticket=new MovieHallTicket();

        }
        else{
            return ticket;
        }
    }


}
