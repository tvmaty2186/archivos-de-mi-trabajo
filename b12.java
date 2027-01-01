package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b12 implements ll5 {
    public final ll5 b;
    public final ll5 c;

    public b12(ll5 ll5Var, ll5 ll5Var2) {
        this.b = ll5Var;
        this.c = ll5Var2;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof b12) {
            b12 b12Var = (b12) obj;
            if (this.b.equals(b12Var.b) && this.c.equals(b12Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.b.updateDiskCacheKey(messageDigest);
        this.c.updateDiskCacheKey(messageDigest);
    }
}
