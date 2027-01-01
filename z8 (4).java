package com.applovin.impl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z8(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((r8.a) obj).b();
                break;
            case 1:
                ((s2.a) obj).a();
                break;
            case 2:
                ((u5.c) obj).a();
                break;
            default:
                ((y1.h) obj).a();
                break;
        }
    }
}
