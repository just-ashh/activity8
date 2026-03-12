package com.angelclaire.model;

public class Grade {
    private String subject;
    private float prelims;
    private float midterm;
    private float finals;
    
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setPrelims(float prelims) {
        this.prelims = prelims;
    }

    public void setMidterm(float midterm) {
        this.midterm = midterm;
    }

    public void setFinals(float finals) {
        this.finals = finals;
    }

    public String getSubject() {
        return subject;
    }

    public float getPrelims() {
        return prelims;
    }

    public float getMidterm() {
        return midterm;
    }

    public float getFinals() {
        return finals;
    }

    public Grade(String subject, float prelims, float midterm, float finals) {
        this.subject = subject;
        this.prelims = prelims;
        this.midterm = midterm;
        this.finals = finals;
    }

@Override
    public String toString(){
        return String.format("""
                Subject: %s
                Prelims: %.2f
                Midterm: %.2f
                Finals: %.2f
                """, subject, prelims, midterm, finals);
    }


}
