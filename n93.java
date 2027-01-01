package defpackage;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n93 implements ll5 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final ll5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f3711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ih7 f3712i;
    public int j;

    public n93(Object obj, ll5 ll5Var, int i2, int i3, Map map, Class cls, Class cls2, ih7 ih7Var) {
        in7.q(obj, "Argument must not be null");
        this.b = obj;
        in7.q(ll5Var, "Signature must not be null");
        this.g = ll5Var;
        this.c = i2;
        this.d = i3;
        in7.q(map, "Argument must not be null");
        this.f3711h = map;
        in7.q(cls, "Resource class must not be null");
        this.e = cls;
        in7.q(cls2, "Transcode class must not be null");
        this.f = cls2;
        in7.q(ih7Var, "Argument must not be null");
        this.f3712i = ih7Var;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof n93) {
            n93 n93Var = (n93) obj;
            if (this.b.equals(n93Var.b) && this.g.equals(n93Var.g) && this.d == n93Var.d && this.c == n93Var.c && this.f3711h.equals(n93Var.f3711h) && this.e.equals(n93Var.e) && this.f.equals(n93Var.f) && this.f3712i.equals(n93Var.f3712i)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = this.f3711h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.f3712i.b.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.f3711h + ", options=" + this.f3712i + '}';
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
