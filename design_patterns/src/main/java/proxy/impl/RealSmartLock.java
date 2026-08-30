package proxy.impl;

import proxy.api.SmartLock;

public class RealSmartLock implements SmartLock {
    @Override
    public void unlock(String pincode) {
        System.out.println("Замок успешно открыт.");
    }
}
