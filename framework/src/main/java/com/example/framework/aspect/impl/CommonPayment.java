package com.example.framework.aspect.impl;

import com.example.framework.aspect.CommonPaymentInterface;

public class CommonPayment implements CommonPaymentInterface {
    public void pay() {
        System.out.println("个人名义或者公司名义都可以走这个支付通道");
    }
}
