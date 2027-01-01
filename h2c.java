package defpackage;

import com.tapjoy.internal.c2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h2c implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ c2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ h2c(c2 c2Var, int i2, String str) {
        this.b = c2Var;
        this.d = i2;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        int i3 = this.d;
        String str = this.c;
        c2 c2Var = this.b;
        switch (i2) {
            case 0:
                c2Var.a(i3, str);
                break;
            default:
                c2Var.a(str, i3);
                break;
        }
    }

    public /* synthetic */ h2c(c2 c2Var, String str, int i2) {
        this.b = c2Var;
        this.c = str;
        this.d = i2;
    }
}
