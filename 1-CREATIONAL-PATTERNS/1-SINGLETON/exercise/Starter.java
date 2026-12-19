// Singleton Practice Exercise — starter code. Each sales channel creates its own
// InvoiceNumberGenerator, so the same invoice number is issued twice. Refactor it
// so exactly one generator exists for the whole application.
// See README.md in this folder for the full task and requirements.
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

class InvoiceNumberGenerator {
    private static volatile InvoiceNumberGenerator instance; //volatile-nin burada niyə lazım olduğunu anlamadım.
    private int lastNumber = 1000;

    private InvoiceNumberGenerator() {
        System.out.println("Starting a new invoice sequence after " + lastNumber);
    }

    public static InvoiceNumberGenerator getInstance() {
        if(instance == null){
            synchronized (InvoiceNumberGenerator.class){
                if(instance == null){
                    instance = new InvoiceNumberGenerator();
                }
            }

        }
        return instance;
    }
    public synchronized String next(){
        return "INV-" + (++lastNumber);
    }

}

class WebCheckout {
    private final InvoiceNumberGenerator numberGenerator;
    WebCheckout(InvoiceNumberGenerator numberGenerator){
        this.numberGenerator = numberGenerator;
    }
    public void sell(String customer) {
        System.out.println("Web sale to " + customer + " -> " + numberGenerator.next());
    }
}

class PhoneSalesDesk {
    private final InvoiceNumberGenerator numberGenerator;
    PhoneSalesDesk(InvoiceNumberGenerator numberGenerator){
        this.numberGenerator = numberGenerator;
    }
    public void sell(String customer) {
        System.out.println("Phone sale to " + customer + " -> " + numberGenerator.next());
    }
}

public class Starter {
    public static void main(String[] args) throws InterruptedException{
        System.out.println("Shop is open");
        InvoiceNumberGenerator numberGenerator = InvoiceNumberGenerator.getInstance();
        WebCheckout web = new WebCheckout(numberGenerator);
        PhoneSalesDesk phone = new PhoneSalesDesk(numberGenerator);

        web.sell("Alice");
        phone.sell("Bob");
        web.sell("Carol");
        phone.sell("Dave");

        Set<String> numbers = ConcurrentHashMap.newKeySet();

        Thread[] threads = new Thread[10];

        for (int i = 0; i < threads.length; i++) {

            threads[i] = new Thread(() -> {

                for (int n = 0; n < 100; n++) {
                    numbers.add(numberGenerator.next());
                }

            });

            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println(
                "Unique invoice numbers: " + numbers.size() + " (expected 1000)"
        );

    }
}
