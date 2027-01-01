package defpackage;

import com.applovin.impl.o2;
import com.applovin.impl.s8;
import com.applovin.impl.sdk.l;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m5c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ l b;

    public /* synthetic */ m5c(int i2, l lVar) {
        this.a = i2;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.N0();
                break;
            case 1:
                lVar.O0();
                break;
            case 2:
                lVar.L0();
                break;
            case 3:
                lVar.M0();
                break;
            case 4:
                o2.a(lVar);
                break;
            case 5:
                s8.d(lVar);
                break;
            default:
                s8.e(lVar);
                break;
        }
    }
}
