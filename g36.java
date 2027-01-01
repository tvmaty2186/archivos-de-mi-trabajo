package defpackage;

import com.bumptech.glide.load.engine.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g36 extends e62 {
    public c d;

    @Override // defpackage.e62
    public final int c(Object obj) {
        fw8 fw8Var = (fw8) obj;
        if (fw8Var == null) {
            return 1;
        }
        return fw8Var.getSize();
    }

    @Override // defpackage.e62
    public final void d(Object obj, Object obj2) {
        fw8 fw8Var = (fw8) obj2;
        c cVar = this.d;
        if (cVar == null || fw8Var == null) {
            return;
        }
        cVar.e.y(fw8Var, true);
    }
}
