package defpackage;

import com.applovin.impl.adview.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jxb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ jxb(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.p();
                break;
            case 1:
                aVar.q();
                break;
            case 2:
                aVar.s();
                break;
            case 3:
                aVar.o();
                break;
            default:
                aVar.r();
                break;
        }
    }
}
