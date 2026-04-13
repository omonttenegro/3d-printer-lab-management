package main.java;

import main.resources.LinkedQueue;
/*
 * @author Andre Montengero 63755
 */
public class Printer {

    public static final String EOL = System.lineSeparator();
    private int printerId;
    private int currentTime;
    private LinkedQueue<Job> normal;
    private LinkedQueue<Job> high;
    private int timeToFinishNormal;
    private int timeToFinishHigh;
    private StringBuilder sb;

    /**
     * Constoi uma impressora
     * @param printerId O numero da impressora 
     * @param sb onde o output vai constar
     */
    public Printer(int printerId, StringBuilder sb) {
        this.sb = sb;
        sb.append("[TIME: ").append(currentTime).append("] Printer ").append(printerId).append(" online, ready to take jobs.").append(EOL);
        this.printerId = printerId;
        currentTime = 0;
        normal = new LinkedQueue<Job>();
        high = new LinkedQueue<Job>();
        timeToFinishNormal = 0;
        timeToFinishHigh = 0;
    }

    /**
     * 
     * @return o ID da impressora 
     */
    public int getPrinterId() {
        return printerId;
    }

    /**
     * 
     * @return o tempo atual da impressora 
     */
    public int currentTime() {
        return currentTime;
    }

    /**
     * 
     * @return o tempo que falta para acabar de imprimir os trabalhos de prioridade alta
     */
    public int timeToFinishHigh() {
        return timeToFinishHigh;
    }

    /**
     * 
     * @return o tempo que falta para acabar de imprimir os trabalhos de prioridade normal
     */
    public int timeToFinishNormal() {
        return timeToFinishNormal;
    }

    /**
     * adiciona trabalhos à impressora
     * @param job trabalho a ser adicionado à impressora 
     */
    public void addJob(Job job) {
        job.setStatus(Status.WAITING);
        if(job.getPriority() == Priority.NORMAL) {
            normal.enqueue(job);
            timeToFinishNormal += job.getPrintingDuration();
        }
        else {
            high.enqueue(job);
            timeToFinishHigh += job.getPrintingDuration();
        }
        sb.append("[TIME: ").append(currentTime).append("] Job ").append(job.getModelName())
        .append(" (").append(job.getPriority()).append(") scheduled to printer ").append(printerId)
        .append(", printing will take ").append(job.getPrintingDuration()).append(".").append(EOL);
    }

    /**
     * 
     * @return o trabalho a ser imprimido ou o proximo 
     */
    public Job currentJob() {
        if(!high.isEmpty()) {
            return high.front();
        }
        else if (!normal.isEmpty()){
            return normal.front();
        }
        else {
            return null;
        }
    }

    /**
     * Imprime durante o tempo duration
     * @param duration a duração para a impressora imprimir 
     * @requires {@Code duration <= currentJob.getPrintingDuration}
     */
    public void printCurrentJob(int duration) {
        currentTime += duration;
        if(!isEmpty()) {
            currentJob().setStatus(Status.PRINTING);
            currentJob().setPrintingDuration(currentJob().getPrintingDuration() - duration);
            if(currentJob().getPriority() == Priority.NORMAL) {
                timeToFinishNormal -= duration;
            }
            else {
                timeToFinishHigh -= duration;
            }
            if(currentJob().getPrintingDuration() == 0) {
                currentJob().setStatus(Status.FINISHED);
                sb.append("[TIME: ").append(currentTime).append("] Job ").append(currentJob().getModelName())
                .append(" has finished printing. Total wait time: ").append(currentTime - currentJob().getArrivalTime())
                .append(".").append(EOL);
                if(currentJob().getPriority() == Priority.NORMAL) {
                    normal.dequeue();
                }
                else {
                    high.dequeue();
                }
            }
        }
    }




    /**
     * 
     * Imprime ate acabar de imprimir o proximo trabalho
     */
    public void finishCurrentJob() {
        if(!isEmpty()) {  
            printCurrentJob(currentJob().getPrintingDuration()); 
        }
    }




    /**
     * 
     * @return true se esta vazia e false caso contrario
     */
    public boolean isEmpty() {
        return normal.isEmpty() && high.isEmpty();
    }




    /**
     * faz a impressao ate ao tempo duration
     * @param duration o tempo que a impressora vai imprimir
     */
    public void printForDuration(int duration) { 
        if(!isEmpty()) {
            while(!isEmpty() && currentJob().getPrintingDuration() <= duration) {
                duration -= currentJob().getPrintingDuration();
                finishCurrentJob();
            }
            if(!isEmpty() && duration > 0) {
                printCurrentJob(duration);
            }
        }
        else {
            currentTime += duration;
        }
        
    }

    /**
     * Faz a impressao ate time.
     * @param time o tempo em que a impressora para de imprimir 
     */
    public void printUntilTime(int time) {
        printForDuration(time - currentTime);
    }
}
