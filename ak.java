package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ak {
    public final long a;
    public final lda b;
    public final int c;
    public final xe6 d;
    public final long e;
    public final lda f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xe6 f70h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f71i;
    public final long j;

    public ak(long j, lda ldaVar, int i2, xe6 xe6Var, long j2, lda ldaVar2, int i3, xe6 xe6Var2, long j3, long j4) {
        this.a = j;
        this.b = ldaVar;
        this.c = i2;
        this.d = xe6Var;
        this.e = j2;
        this.f = ldaVar2;
        this.g = i3;
        this.f70h = xe6Var2;
        this.f71i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ak.class != obj.getClass()) {
            return false;
        }
        ak akVar = (ak) obj;
        return this.a == akVar.a && this.c == akVar.c && this.e == akVar.e && this.g == akVar.g && this.f71i == akVar.f71i && this.j == akVar.j && this.b.equals(akVar.b) && Objects.equals(this.d, akVar.d) && Objects.equals(this.f, akVar.f) && Objects.equals(this.f70h, akVar.f70h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.f70h, Long.valueOf(this.f71i), Long.valueOf(this.j));
    }
}
