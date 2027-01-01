package defpackage;

import com.applovin.impl.sdk.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b3c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public /* synthetic */ b3c(e eVar, int i2) {
        this.a = i2;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                eVar.d();
                break;
            default:
                eVar.c();
                break;
        }
    }
}
