import java.util.ArrayList;
import Lib.*;
public class TestRunnerBankTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int NUM_DEPOSITOR = 2;
        int NUM_WITHDRAWER = 2;
        int VALUE = 100;
        int ROUND = 10000;
        
        //สร้างคนฝาก
        for (int i = 0; i < NUM_DEPOSITOR; i++) {
            Thread x = new Thread(new Depositor(a, VALUE, ROUND));
            t.add(x);

        }
        

        //สั่งทำงาน
        for(Thread thread : t){
            thread.start();
        }
        //ทำงานเสร็จ
        try {
            for(Thread thread : t){
                thread.join();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Expected Value : "+(NUM_DEPOSITOR-NUM_WITHDRAWER)*VALUE*ROUND);
        System.out.println("Real Value : "+a.getBalance());
        }
    }
