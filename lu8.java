package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class lu8 implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ long b;
    public /* synthetic */ Object c;
    public /* synthetic */ Object d;

    public /* synthetic */ lu8(int i2, long j, Object obj, Object obj2) {
        this.a = i2;
        this.d = obj;
        this.c = obj2;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                jz0 jz0Var = (jz0) this.d;
                uib uibVar = jz0Var.a;
                uibVar.a(this.b, (String) this.c);
                uibVar.b(jz0Var.toString());
                break;
            case 1:
                bfc bfcVar = (bfc) this.c;
                Bundle bundle = (Bundle) this.d;
                long j = this.b;
                if (!TextUtils.isEmpty(((oec) bfcVar.b).j().Q())) {
                    bfcVar.zzj().l.a("Using developer consent only; google app id found");
                } else {
                    bfcVar.Q(bundle, 0, j);
                }
                break;
            default:
                tfc tfcVar = (tfc) this.d;
                tfcVar.T((sfc) this.c, false, this.b);
                tfcVar.f = null;
                xfc xfcVarN = ((oec) tfcVar.b).n();
                xfcVarN.I();
                xfcVarN.N();
                xfcVarN.S(new y7a(xfcVarN, 21, null, z));
                break;
        }
    }

    public /* synthetic */ lu8() {
        this.a = 1;
    }
}
