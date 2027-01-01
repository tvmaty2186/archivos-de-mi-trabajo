package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class or7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3836i;
    public long j;
    public boolean k;
    public final boolean l;

    public or7(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, int i3, long j, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.f3835h = i2;
        this.f3836i = i3;
        this.j = j;
        this.k = z;
        this.l = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof or7)) {
            return false;
        }
        or7 or7Var = (or7) obj;
        return Intrinsics.b(this.a, or7Var.a) && this.b.equals(or7Var.b) && this.c.equals(or7Var.c) && this.d.equals(or7Var.d) && this.e.equals(or7Var.e) && this.f.equals(or7Var.f) && this.g.equals(or7Var.g) && this.f3835h == or7Var.f3835h && this.f3836i == or7Var.f3836i && this.j == or7Var.j && this.k == or7Var.k && this.l == or7Var.l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.l) + qub.a(y02.c(ij6.d(this.f3836i, ij6.d(this.f3835h, y02.d(y02.d(y02.d(y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31), 31), 31, this.j), 31, this.k);
    }

    public final String toString() {
        long j = this.j;
        boolean z = this.k;
        StringBuilder sbO = dv9.o("PlantGrassSeriesDetailHeaderUiModel(playListId=", this.a, ", title=", this.b, ", ownerName=");
        dv9.x(sbO, this.c, ", ownerAvatarUrl=", this.d, ", description=");
        dv9.x(sbO, this.e, ", shareText=", this.f, ", shareUrl=");
        yz0.l(this.f3835h, this.g, ", watchedCount=", ", totalCount=", sbO);
        sbO.append(this.f3836i);
        sbO.append(", savedCount=");
        sbO.append(j);
        sbO.append(", isCollected=");
        sbO.append(z);
        sbO.append(", isDescriptionExpanded=");
        sbO.append(this.l);
        sbO.append(")");
        return sbO.toString();
    }
}
