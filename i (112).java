package com.applovin.impl.mediation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ com.applovin.impl.mediation.ads.a.InterfaceC0023a d;

    public /* synthetic */ i(com.applovin.impl.mediation.ads.a.InterfaceC0023a interfaceC0023a, int i2, String str, int i3) {
        this.a = i3;
        this.d = interfaceC0023a;
        this.b = i2;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        int i3 = this.b;
        com.applovin.impl.mediation.ads.a.InterfaceC0023a interfaceC0023a = this.d;
        switch (i2) {
            case 0:
                ((d.b) interfaceC0023a).a(i3, str);
                break;
            default:
                ((e.b) interfaceC0023a).a(i3, str);
                break;
        }
    }
}
