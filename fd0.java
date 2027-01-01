package defpackage;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fd0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WeakReference b;

    public /* synthetic */ fd0(WeakReference weakReference, Object obj, int i2) {
        this.a = i2;
        this.b = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        WeakReference weakReference = this.b;
        switch (i2) {
            case 0:
                hd0 hd0Var = (hd0) weakReference.get();
                if (hd0Var != null) {
                    wi wiVar = hd0Var.c;
                    if (!(wiVar != null ? Intrinsics.b(wiVar.H, Boolean.TRUE) : false)) {
                        hd0Var.l();
                        break;
                    }
                }
                break;
            default:
                je0 je0Var = (je0) weakReference.get();
                if (je0Var != null) {
                    wi wiVar2 = je0Var.e;
                    if (!(wiVar2 != null ? Intrinsics.b(wiVar2.H, Boolean.TRUE) : false)) {
                        je0Var.e();
                        break;
                    }
                }
                break;
        }
    }
}
