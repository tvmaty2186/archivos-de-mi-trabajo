package com.appsflyer.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((AFa1tSDK.AFa1ySDK) obj).AFAdRevenueData();
            default:
                return ((AFc1eSDK) obj).o_();
        }
    }
}
