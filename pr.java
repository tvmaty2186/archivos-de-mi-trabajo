package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class pr {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f3904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3905i;
    public final String j;
    public final long k;
    public final String l;

    public pr(String str, String str2, String str3, String str4, String str5, String str6, Long l, Integer num, String str7, String str8, long j, String str9) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = l;
        this.f3904h = num;
        this.f3905i = str7;
        this.j = str8;
        this.k = j;
        this.l = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr)) {
            return false;
        }
        pr prVar = (pr) obj;
        return Intrinsics.b(this.a, prVar.a) && this.b.equals(prVar.b) && this.c.equals(prVar.c) && this.d.equals(prVar.d) && Intrinsics.b(this.e, prVar.e) && Intrinsics.b(this.f, prVar.f) && Intrinsics.b(this.g, prVar.g) && Intrinsics.b(this.f3904h, prVar.f3904h) && this.f3905i.equals(prVar.f3905i) && this.j.equals(prVar.j) && this.k == prVar.k && Intrinsics.b(this.l, prVar.l);
    }

    public final int hashCode() {
        int iD = y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.g;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.f3904h;
        int iC = y02.c(y02.d(y02.d((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f3905i), 31, this.j), 31, this.k);
        String str3 = this.l;
        return iC + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApmHostMetadata(channelId=");
        sb.append(this.a);
        sb.append(", deviceId=");
        sb.append(this.b);
        sb.append(", userId=");
        sb.append(this.c);
        sb.append(", page=");
        sb.append(this.d);
        sb.append(", installId=");
        sb.append(this.e);
        sb.append(", appVersion=");
        sb.append(this.f);
        sb.append(", buildId=");
        sb.append(this.g);
        sb.append(", networkType=");
        sb.append(this.f3904h);
        sb.append(", activateId=");
        sb.append(this.f3905i);
        sb.append(", adId=");
        sb.append(this.j);
        sb.append(", identifier=");
        sb.append(this.k);
        sb.append(", language=");
        return ij6.i(')', this.l, sb);
    }
}
