package edu.eci.arsw.blacklistvalidator;

import edu.eci.arsw.spamkeywordsdatasource.HostBlacklistsDataSourceFacade;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

public class serverSearch extends Thread{
    
    private HostBlacklistsDataSourceFacade blacklist;
    private int a;
    private int b;
    private int vecesEnLista = 0;
    private String ipAddr;
    LinkedList<Integer> blackListOcurrences=new LinkedList<>();
    private AtomicInteger contadorGlobal;
    private Object banderita;


    public serverSearch(HostBlacklistsDataSourceFacade blacklist, int a, int b,AtomicInteger contador,Object bandObject){
        this.blacklist = blacklist;
        this.a = a;
        this.b = b;
        this.contadorGlobal = contador;
        this.banderita = bandObject;
    }

    public serverSearch(HostBlacklistsDataSourceFacade blacklist,String ipaddress,AtomicInteger contador,Object bandObject){
        this.blacklist = blacklist;
        this.ipAddr = ipaddress;
        this.contadorGlobal = contador;
        this.banderita = bandObject;
    }

    @Override
    public void run(){
        busqueda();
    }


    private void busqueda(){
 
        for(int i = a; i <= b; i++){
            if(this.contadorGlobal.get() >= HostBlackListsValidator.BLACK_LIST_ALARM_COUNT ){
                break;
            }

            if(blacklist.isInBlackListServer(i,this.ipAddr)){
                blackListOcurrences.add(i);
                vecesEnLista++;
                this.incrementar();
            }

        }    
    }

    public int ocurrenciasEncontradas(){
        return this.vecesEnLista;
    }

    public LinkedList<Integer> listasEncontradas(){
        return this.blackListOcurrences;
    }
    
    public void setNumeros(int a, int b){
        this.a = a;
        this.b = b;
    }

    private void incrementar(){
        this.contadorGlobal.incrementAndGet();
    }
}
