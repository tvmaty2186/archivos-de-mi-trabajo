package com.tapjoy.internal;

import com.tapjoy.TJPurchases;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f1 {
    public final String a;
    public final Double b;
    public final Long c;
    public final Double d;
    public final Integer e;

    public f1() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        TJPurchases tJPurchases = TJPurchases.INSTANCE;
        this.a = tJPurchases.getPurchaseCurrency();
        this.b = tJPurchases.getPurchaseTotalPrice();
        this.c = tJPurchases.getPurchaseLastTime();
        this.d = tJPurchases.getPurchaseLastPrice();
        this.e = tJPurchases.getPurchaseTotalCount();
    }
}
