package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tb7 implements ll5 {
    public final Object b;

    public tb7(Object obj) {
        in7.q(obj, "Argument must not be null");
        this.b = obj;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof tb7) {
            return this.b.equals(((tb7) obj).b);
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(ll5.a));
    }
}
