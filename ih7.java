package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ih7 implements ll5 {
    public final ux0 b = new ux0(0);

    public final Object a(eh7 eh7Var) {
        ux0 ux0Var = this.b;
        return ux0Var.containsKey(eh7Var) ? ux0Var.get(eh7Var) : eh7Var.a;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof ih7) {
            return this.b.equals(((ih7) obj).b);
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + '}';
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        int i2 = 0;
        while (true) {
            ux0 ux0Var = this.b;
            if (i2 >= ux0Var.c) {
                return;
            }
            eh7 eh7Var = (eh7) ux0Var.f(i2);
            Object objK = this.b.k(i2);
            dh7 dh7Var = eh7Var.b;
            if (eh7Var.d == null) {
                eh7Var.d = eh7Var.c.getBytes(ll5.a);
            }
            dh7Var.a(eh7Var.d, objK, messageDigest);
            i2++;
        }
    }
}
