package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n {
    public final String a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final String e;
    public final String f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f3690h;

    public n(String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, List list, Boolean bool4) {
        this.a = str;
        this.b = bool;
        this.c = bool2;
        this.d = bool3;
        this.e = str2;
        this.f = str3;
        this.g = list;
        this.f3690h = bool4;
    }

    public static n a(n nVar, String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, List list, Boolean bool4, int i2) {
        if ((i2 & 1) != 0) {
            str = nVar.a;
        }
        String str4 = str;
        if ((i2 & 2) != 0) {
            bool = nVar.b;
        }
        Boolean bool5 = bool;
        if ((i2 & 4) != 0) {
            bool2 = nVar.c;
        }
        Boolean bool6 = bool2;
        if ((i2 & 8) != 0) {
            bool3 = nVar.d;
        }
        Boolean bool7 = bool3;
        if ((i2 & 16) != 0) {
            str2 = nVar.e;
        }
        String str5 = str2;
        if ((i2 & 32) != 0) {
            str3 = nVar.f;
        }
        return new n(str4, bool5, bool6, bool7, str5, str3, (i2 & 64) != 0 ? nVar.g : list, (i2 & 128) != 0 ? nVar.f3690h : bool4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.b(this.a, nVar.a) && Intrinsics.b(this.b, nVar.b) && Intrinsics.b(this.c, nVar.c) && Intrinsics.b(this.d, nVar.d) && Intrinsics.b(this.e, nVar.e) && Intrinsics.b(this.f, nVar.f) && Intrinsics.b(this.g, nVar.g) && Intrinsics.b(this.f3690h, nVar.f3690h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.c;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.d;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.g;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool4 = this.f3690h;
        return iHashCode7 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        return "PublisherPrivacySettings(gdprConsentString=" + this.a + ", subjectToGdpr=" + this.b + ", consentGranted=" + this.c + ", coppa=" + this.d + ", ccpa=" + this.e + ", gppString=" + this.f + ", gppIds=" + this.g + ", nonPersonalized=" + this.f3690h + ')';
    }
}
