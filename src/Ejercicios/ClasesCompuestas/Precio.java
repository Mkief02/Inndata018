package Ejercicios.ClasesCompuestas;

public class Precio {

    private String mxn;
    private String usd;
    private String cny;

    public Precio(String mxn, String usd, String cny) {
        this.mxn = mxn;
        this.usd = usd;
        this.cny = cny;
    }

    public String getMxn() {
        return mxn;
    }

    public void setMxn(String mxn) {
        this.mxn = mxn;
    }

    public String getUsd() {
        return usd;
    }

    public void setUsd(String usd) {
        this.usd = usd;
    }

    public String getCny() {
        return cny;
    }

    public void setCny(String cny) {
        this.cny = cny;
    }

}
