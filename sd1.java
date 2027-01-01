package defpackage;

import androidx.compose.ui.graphics.painter.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sd1 extends a {
    public final long g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public od1 f4119i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4118h = 1.0f;
    public final long j = mm9.c;

    public sd1(long j) {
        this.g = j;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean b(float f) {
        this.f4118h = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean e(od1 od1Var) {
        this.f4119i = od1Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sd1) {
            return kd1.b(this.g, ((sd1) obj).g);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final long h() {
        return this.j;
    }

    public final int hashCode() {
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        return Long.hashCode(this.g);
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final void i(h03 h03Var) {
        h03Var.getClass();
        h03.k(h03Var, this.g, 0L, this.f4118h, this.f4119i, 86);
    }

    public final String toString() {
        return "ColorPainter(color=" + ((Object) kd1.h(this.g)) + ')';
    }
}
