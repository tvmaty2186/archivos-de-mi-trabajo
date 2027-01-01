package com.appsflyer.internal;

import android.app.Activity;
import android.content.Context;
import android.hardware.SensorEvent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                AFb1lSDK.getCurrencyIso4217Code((AFb1lSDK) obj2, (Activity) obj);
                break;
            case 1:
                ((AFa1tSDK) obj2).getMediationNetwork((AFh1rSDK) obj);
                break;
            case 2:
                ((AFj1pSDK) obj2).F_((SensorEvent) obj);
                break;
            case 3:
                AFj1uSDK.getMonetizationNetwork((AFj1uSDK) obj2, (Context) obj);
                break;
            case 4:
                ((AFj1vSDK) obj2).getMonetizationNetwork((Context) obj);
                break;
            default:
                AFj1zSDK.AFAdRevenueData((AFj1zSDK) obj2, (Context) obj);
                break;
        }
    }
}
