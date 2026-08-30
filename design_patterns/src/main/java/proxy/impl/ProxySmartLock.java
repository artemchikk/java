package proxy.impl;

import proxy.api.SmartLock;

public class ProxySmartLock implements SmartLock {
    private static final String CORRECT_PIN = "1234";
    private RealSmartLock realLock;

    @Override
    public void unlock(String pincode) {
        System.out.println("Попытка ввода пин-кода:");
        if (CORRECT_PIN.equals(pincode)) {
            if (realLock == null) {
                realLock = new RealSmartLock();
            }
            realLock.unlock(pincode);
        } else {
            System.out.println("Неверный пин-код.");
        }
    }
}
