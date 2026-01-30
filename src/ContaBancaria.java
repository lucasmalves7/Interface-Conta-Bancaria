public class ContaBancaria {
    private String titular;
    private Double saldo = 0.0;
    private Double depositar;
    private Double sacar;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Double getDepositar() {
        return depositar;
    }

    public void setDepositar(Double depositar) {
        this.depositar = depositar;
    }

    public Double getSacar() {
        return sacar;
    }

    public void setSacar(Double sacar) {
        this.sacar = sacar;
    }

}
