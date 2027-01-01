package defpackage;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kt9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ nt9 b;

    public /* synthetic */ kt9(nt9 nt9Var, int i2) {
        this.a = i2;
        this.b = nt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i2 = this.a;
        nt9 nt9Var = this.b;
        switch (i2) {
            case 0:
                if (nt9Var.f) {
                    nt9Var.c.e.remove("hang_ms");
                    us usVar = nt9Var.c;
                    vq vqVar = nt9Var.f3754h;
                    if (vqVar == null) {
                        Intrinsics.h("context");
                        throw null;
                    }
                    boolean z = vqVar.l.g.a;
                    vq vqVar2 = nt9Var.f3754h;
                    if (vqVar2 == null) {
                        Intrinsics.h("context");
                        throw null;
                    }
                    usVar.a(SystemClock.elapsedRealtime(), (String) vqVar2.g.invoke(), z);
                    return;
                }
                return;
            default:
                try {
                    vq vqVar3 = nt9Var.f3754h;
                    if (vqVar3 == null) {
                        Intrinsics.h("context");
                        throw null;
                    }
                    if (vqVar3.l.g.a) {
                        if (nt9Var.f) {
                            if (SystemClock.elapsedRealtime() - nt9Var.c.f4316h >= 30000) {
                                us usVar2 = nt9Var.c;
                                vq vqVar4 = nt9Var.f3754h;
                                if (vqVar4 == null) {
                                    Intrinsics.h("context");
                                    throw null;
                                }
                                boolean z2 = vqVar4.l.g.a;
                                vq vqVar5 = nt9Var.f3754h;
                                if (vqVar5 == null) {
                                    Intrinsics.h("context");
                                    throw null;
                                }
                                usVar2.a(SystemClock.elapsedRealtime(), (String) vqVar5.g.invoke(), z2);
                            }
                        } else {
                            nt9Var.e();
                        }
                    }
                    nt9Var.f();
                    return;
                } catch (Throwable th) {
                    nt9Var.f();
                    throw th;
                }
        }
    }
}
