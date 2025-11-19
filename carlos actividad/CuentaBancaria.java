public class CuentaBancaria {

private String numeroCuenta;
private String titular;
private double saldo;



public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
this.numeroCuenta = numeroCuenta;
this.titular = titular;
this.saldo = saldo;
}



public String getNumeroCuenta() {
return numeroCuenta;
}


public void setNumeroCuenta(String numeroCuenta) {
this.numeroCuenta = numeroCuenta;
}


public String getTitular() {
return titular;
}


public void setTitular(String titular) {
this.titular = titular;
}


public double getSaldo() {
return saldo;
}


public void setSaldo(double saldo) {
this.saldo = saldo;
}



public void depositar(double monto) {
if (monto > 0) {
saldo += monto;
}
}



public void retirar(double monto) {
if (monto > 0 && monto <= saldo) {
saldo -= monto;
}
}



public void mostrarDatos() {
System.out.println("Número de cuenta: " + numeroCuenta);
System.out.println("Titular: " + titular);
System.out.println("Saldo: " + saldo);
}
}



