package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ry1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ uy1 d;

    public /* synthetic */ ry1(uy1 uy1Var, String str, Bundle bundle, int i2) {
        this.a = i2;
        this.d = uy1Var;
        this.b = str;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Bundle bundle = this.c;
        String str = this.b;
        uy1 uy1Var = this.d;
        switch (i2) {
            case 0:
                uy1Var.b.extraCallback(str, bundle);
                break;
            default:
                uy1Var.b.onPostMessage(str, bundle);
                break;
        }
    }
}
