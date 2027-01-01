package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w5c {
    public final String a;
    public final String b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final Boolean g;

    public w5c(String str, String str2, Long l, Long l2, Long l3, Long l4, Boolean bool) {
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = l2;
        this.e = l3;
        this.f = l4;
        this.g = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5c)) {
            return false;
        }
        w5c w5cVar = (w5c) obj;
        return Intrinsics.b(this.a, w5cVar.a) && Intrinsics.b(this.b, w5cVar.b) && Intrinsics.b(this.c, w5cVar.c) && Intrinsics.b(this.d, w5cVar.d) && Intrinsics.b(this.e, w5cVar.e) && Intrinsics.b(this.f, w5cVar.f) && Intrinsics.b(this.g, w5cVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.e;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Boolean bool = this.g;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "InstallInfo(installReferrerUrl=" + this.a + ", installVersion=" + this.b + ", installReferrerClickSec=" + this.c + ", installBeginSec=" + this.d + ", installReferrerClickServerSec=" + this.e + ", installBeginServerSec=" + this.f + ", isGooglePlayInstant=" + this.g + ')';
    }
}
