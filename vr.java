package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vr {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public vr(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static vr a(vr vrVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2) {
        if ((i2 & 1) != 0) {
            str = vrVar.a;
        }
        String str8 = str;
        if ((i2 & 2) != 0) {
            str2 = vrVar.b;
        }
        String str9 = str2;
        if ((i2 & 4) != 0) {
            str3 = vrVar.c;
        }
        String str10 = str3;
        if ((i2 & 8) != 0) {
            str4 = vrVar.d;
        }
        String str11 = str4;
        if ((i2 & 16) != 0) {
            str5 = vrVar.e;
        }
        String str12 = str5;
        if ((i2 & 32) != 0) {
            str6 = vrVar.f;
        }
        String str13 = str6;
        if ((i2 & 64) != 0) {
            str7 = vrVar.g;
        }
        vrVar.getClass();
        return new vr(str8, str9, str10, str11, str12, str13, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) obj;
        return Intrinsics.b(this.a, vrVar.a) && Intrinsics.b(this.b, vrVar.b) && Intrinsics.b(this.c, vrVar.c) && Intrinsics.b(this.d, vrVar.d) && Intrinsics.b(this.e, vrVar.e) && Intrinsics.b(this.f, vrVar.f) && Intrinsics.b(this.g, vrVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Overrides(userId=");
        sb.append(this.a);
        sb.append(", deviceId=");
        sb.append(this.b);
        sb.append(", installId=");
        sb.append(this.c);
        sb.append(", activateId=");
        sb.append(this.d);
        sb.append(", adId=");
        sb.append(this.e);
        sb.append(", language=");
        sb.append(this.f);
        sb.append(", channelId=");
        return ij6.i(')', this.g, sb);
    }
}
