// Interfaz común
interface PaymentMethod {
    String pay(double amount);
}

// Clases externas (simuladas)
class CreditCardAPI {
    public String charge(double amount) {
        return "💳 Pagado " + amount + " con Tarjeta de Crédito";
    }
}

class PayPalSDK {
    public String sendPayment(double amount) {
        return "💲 Pagado " + amount + " con PayPal";
    }
}

class CryptoGateway {
    public String transfer(double amount) {
        return "🪙 Pagado " + amount + " con Criptomonedas";
    }
}

// Adaptadores
class CardAdapter implements PaymentMethod {
    private CreditCardAPI api = new CreditCardAPI();

    public String pay(double amount) {
        return api.charge(amount);
    }
}

class PayPalAdapter implements PaymentMethod {
    private PayPalSDK sdk = new PayPalSDK();

    public String pay(double amount) {
        return sdk.sendPayment(amount);
    }
}

class CryptoAdapter implements PaymentMethod {
    private CryptoGateway gateway = new CryptoGateway();

    public String pay(double amount) {
        return gateway.transfer(amount);
    }
}

// Main
public class AdapterDemo {
    public static void main(String[] args) {
        PaymentMethod[] pagos = {
                new CardAdapter(),
                new PayPalAdapter(),
                new CryptoAdapter()
        };

        for (PaymentMethod metodo : pagos) {
            System.out.println(metodo.pay(100));
        }
    }
}
