package com.example.framework.aspect.impl;

import com.example.framework.aspect.ToCPayment;

public class ToCPaymentImpl implements ToCPayment {
    @Override
    public void pay() {
        System.out.println("以公司的名义进行支付");
    }
}
