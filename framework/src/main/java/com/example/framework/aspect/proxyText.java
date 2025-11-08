package com.example.framework.aspect;

import com.example.framework.aspect.impl.*;
import com.example.framework.aspect.jdkproxy.AlipayInvocationHandler;
import com.example.framework.aspect.jdkproxy.JdkDynamicProxyUtil;

public class proxyText {
    public static void main(String[] args) {
//        ToBPayment toBPayment = new ToBPaymentImpl();
//        ToBPayment toBPayment1 = new AlipayToB(toBPayment);
//        toBPayment1.pay();
//        ToCPayment toCPayment = new ToCPaymentImpl();
//        ToCPayment toCPayment1 = new AlipayToC(toCPayment);
//        toCPayment1.pay();
        CommonPaymentInterface commonPayment = new CommonPayment();
        CommonPaymentInterface commonPayment1 = (CommonPaymentInterface) JdkDynamicProxyUtil.newProxyInstance(commonPayment, new AlipayInvocationHandler(commonPayment));
        commonPayment1.pay();
    }
}
