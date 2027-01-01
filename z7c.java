package defpackage;

import com.applovin.impl.y1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ y1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ z7c(y1 y1Var, String str, int i2) {
        this.a = i2;
        this.b = y1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        y1 y1Var = this.b;
        switch (i2) {
            case 0:
                y1Var.b(str);
                break;
            default:
                y1Var.c(str);
                break;
        }
    }
}
