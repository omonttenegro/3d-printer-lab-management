package main.java;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/*
 * @author Andre Montengero 63755
 */
public class Lab {

    public static final String EOL = System.lineSeparator();
    private StringBuilder sb;
    private Printer[] printers;

    /**
     * Constroi um um Labiratorio com x impressoras.
     * @param inputFile o ficheiro com o numero de impressoras
     * @param sb onde o output vai constar 
     */
    public Lab(String inputFile, StringBuilder sb) throws FileNotFoundException {
        this.sb = sb;
        try (Scanner sc = new Scanner(new File(inputFile))){
        int numberOfPrinters = sc.nextInt();
        printers = new Printer[numberOfPrinters];
        for (int i = 0; i < numberOfPrinters; i++) {
            Printer p = new Printer(i, this.sb);
            printers[i] = p;
        }
        sc.close();
        }
        
    }





    /**
     * Atribui e imprime todos os trabalhos 
     * @param inputFile o ficheiro com o pedidos de trabalhos 
     * @throws FileNotFoundException 
     */
    public void takeOrders(String inputFile) throws FileNotFoundException {
        try(Scanner sc = new Scanner(new File(inputFile))){
        while (sc.hasNextLine()) {
            String[] partes = sc.nextLine().split(" ");
            Job j = new Job(partes[2],Integer.parseInt(partes[3]),Integer.parseInt(partes[4]), Integer.parseInt(partes[0]),Priority.valueOf(partes[5]));
            processJob(j);
        }
        sb.append("All print jobs have been assigned to a printer!").append(EOL);
        sc.close();
        printAll();
        sb.append("All printing jobs have been processed!");
        }
    }
    
    /**
     * Imprime os restantes trabalhos
     * @param arrival
     */
    private void printUntilArrival(int arrival) {
        int first = firstPrinterToFinishJob();
        while (first != -1 && printers[first].currentJob().getPrintingDuration() + printers[first].currentTime() <= arrival) {                 
            printers[first].finishCurrentJob();
            for (Printer p : printers) {
                p.printUntilTime(printers[first].currentTime());    
            }
            first = firstPrinterToFinishJob(); 
        }
        for (Printer p : printers) {
            p.printUntilTime(arrival);
        }
    }

    /**
     * Imprime os restantes trabalhos
     */
    private void printAll() {
        while (!isPrintingFinished()) {
            int first = firstPrinterToFinishJob();
            printers[first].finishCurrentJob();
            for (Printer p : printers) {
                p.printUntilTime(printers[first].currentTime());

            }

        }
       
    }

    /**
     * Processa os trabalhos 
     * @param job o trabalho a ser processado
     */
    public void processJob(Job job) {
        printUntilArrival(job.getArrivalTime());
        if(job.getPriority() == Priority.NORMAL) {
            printers[firstPrinterToFinish()].addJob(job);
        }
        else {
            printers[firstPrinterToFinishHigh()].addJob(job);
        }
    }





    /**
     * 
     * @return a primeira impressora a acabar a impressao.
     */
    public int firstPrinterToFinish() {
        int first = 0;
        for (Printer p : printers){
            if(p.timeToFinishHigh() + p.timeToFinishNormal() < printers[first].timeToFinishHigh() + printers[first].timeToFinishNormal()) {
                first = p.getPrinterId();
            }
        }   
        return first;
    }




    /**
     * 
     * @return a primeira impressora a acabar de imprimir os trabalhos com alta prioridade
     */
    public int firstPrinterToFinishHigh() {
        int first = 0;
        for (Printer p : printers) {
            if(p.timeToFinishHigh() < printers[first].timeToFinishHigh() || p.timeToFinishHigh() == printers[first].timeToFinishHigh() && p.timeToFinishNormal() < printers[first].timeToFinishNormal()) {
                first = p.getPrinterId();
            } 
        }  
        return first;
    }




    /**
     * 
     * @return a primeira a impressora a imprimir o proximo trabalho
     * @requires tempos das impressoras atuallizados 
     */
    public int firstPrinterToFinishJob() {
        int first = -1;
        int minTime = Integer.MAX_VALUE;
        for (Printer p : printers) {
            if(!p.isEmpty() && p.currentJob().getPrintingDuration() < minTime) {
                minTime = p.currentJob().getPrintingDuration();
                first = p.getPrinterId();
            }
        }
        return first;
    }




    /**
     * 
     * @return verifica se existem trabalhos para serem impressos 
     */
    public boolean isPrintingFinished() {
        boolean isFinished = true;
        for (Printer p: printers)  {
            isFinished = isFinished && p.isEmpty();
        }
        return isFinished;
    }
}
