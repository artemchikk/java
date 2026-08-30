package proxy.client;

import proxy.api.SmartLock;
import proxy.impl.ProxySmartLock;

public class Main {
    public static void main(String[] args) {
        SmartLock lock = new ProxySmartLock();

        lock.unlock("0000");
        System.out.println();
        lock.unlock("1234");
    }
}
