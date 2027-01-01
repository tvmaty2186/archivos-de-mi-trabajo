package defpackage;

import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p94 extends mv8 {
    @Override // defpackage.mv8
    public final wu8 c(Class cls) {
        return new o94(this.a, this, cls, this.b);
    }

    @Override // defpackage.mv8
    public final wu8 h() {
        return (o94) super.h();
    }

    @Override // defpackage.mv8
    public final wu8 j() {
        return (o94) c(Drawable.class);
    }

    @Override // defpackage.mv8
    public final wu8 k() {
        return (o94) super.k();
    }

    @Override // defpackage.mv8
    public final wu8 m() {
        return (o94) super.m();
    }

    @Override // defpackage.mv8
    public final wu8 n(Drawable drawable) {
        return (o94) super.n(drawable);
    }

    @Override // defpackage.mv8
    public final wu8 o(File file) {
        return (o94) super.o(file);
    }

    @Override // defpackage.mv8
    public final wu8 p(Integer num) {
        return (o94) super.p(num);
    }

    @Override // defpackage.mv8
    public final wu8 q(Object obj) {
        return (o94) super.q(obj);
    }

    @Override // defpackage.mv8
    public final wu8 r(String str) {
        return (o94) super.r(str);
    }

    @Override // defpackage.mv8
    public final void u(rv8 rv8Var) {
        if (rv8Var instanceof n94) {
            super.u(rv8Var);
        } else {
            super.u(new n94().G(rv8Var));
        }
    }

    public final o94 w(Integer num) {
        return (o94) super.p(num);
    }

    public final o94 x(String str) {
        return (o94) super.r(str);
    }
}
