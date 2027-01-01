package defpackage;

import androidx.activity.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yd7 implements wz0 {
    public final vd7 a;
    public final /* synthetic */ b b;

    public yd7(b bVar, vd7 vd7Var) {
        vd7Var.getClass();
        this.b = bVar;
        this.a = vd7Var;
    }

    @Override // defpackage.wz0
    public final void cancel() {
        b bVar = this.b;
        iy iyVar = bVar.b;
        vd7 vd7Var = this.a;
        iyVar.remove(vd7Var);
        if (Intrinsics.b(bVar.c, vd7Var)) {
            vd7Var.a();
            bVar.c = null;
        }
        vd7Var.getClass();
        vd7Var.b.remove(this);
        Function0 function0 = vd7Var.c;
        if (function0 != null) {
            function0.invoke();
        }
        vd7Var.c = null;
    }
}
