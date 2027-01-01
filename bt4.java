package defpackage;

import android.graphics.drawable.Animatable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class bt4 extends kd0 {
    public final n32 b;
    public long c = -1;

    public bt4(n32 n32Var) {
        this.b = n32Var;
    }

    @Override // defpackage.kd0, defpackage.pr1
    public final void o(String str, Object obj, Animatable animatable) {
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        n32 n32Var = this.b;
        n32Var.s = jCurrentTimeMillis;
        n32Var.invalidateSelf();
    }

    @Override // defpackage.kd0, defpackage.pr1
    public final void q(Object obj, String str) {
        str.getClass();
        this.c = System.currentTimeMillis();
    }
}
