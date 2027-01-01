package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class jy implements s03 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ak3 b;

    public jy(ak3 ak3Var, int i2) {
        this.b = ak3Var;
        this.a = i2;
    }

    @Override // defpackage.s03
    public final Drawable getDrawable() {
        return this.b.c(this.a);
    }

    @Override // defpackage.s03
    public final Drawable m(Drawable drawable) {
        return this.b.d(drawable, this.a);
    }
}
