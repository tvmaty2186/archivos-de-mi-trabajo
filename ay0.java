package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ay0 {
    public Long a;
    public String b;
    public String c;
    public final String d;
    public Integer e;
    public String f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f310i;
    public String j;
    public String k;
    public String l;
    public Integer m;
    public String n;
    public String o;
    public String p;

    public ay0(String str, String str2, String str3, String str4, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 8) != 0 ? null : str2;
        str3 = (i2 & 64) != 0 ? null : str3;
        str4 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : str4;
        this.a = null;
        this.b = str;
        this.c = null;
        this.d = str2;
        this.e = null;
        this.f = null;
        this.g = str3;
        this.f309h = null;
        this.f310i = null;
        this.j = null;
        this.k = null;
        this.l = str4;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay0)) {
            return false;
        }
        ay0 ay0Var = (ay0) obj;
        return Intrinsics.b(this.a, ay0Var.a) && Intrinsics.b(this.b, ay0Var.b) && Intrinsics.b(this.c, ay0Var.c) && Intrinsics.b(this.d, ay0Var.d) && Intrinsics.b(this.e, ay0Var.e) && Intrinsics.b(this.f, ay0Var.f) && Intrinsics.b(this.g, ay0Var.g) && Intrinsics.b(this.f309h, ay0Var.f309h) && Intrinsics.b(this.f310i, ay0Var.f310i) && Intrinsics.b(this.j, ay0Var.j) && Intrinsics.b(this.k, ay0Var.k) && Intrinsics.b(this.l, ay0Var.l) && Intrinsics.b(this.m, ay0Var.m) && Intrinsics.b(this.n, ay0Var.n) && Intrinsics.b(this.o, ay0Var.o) && Intrinsics.b(this.p, ay0Var.p);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.f309h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f310i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num4 = this.m;
        int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str9 = this.n;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.o;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.p;
        return iHashCode15 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        Long l = this.a;
        String str = this.b;
        String str2 = this.c;
        Integer num = this.e;
        String str3 = this.f;
        String str4 = this.g;
        Integer num2 = this.f309h;
        String str5 = this.j;
        String str6 = this.k;
        String str7 = this.l;
        Integer num3 = this.m;
        String str8 = this.n;
        String str9 = this.o;
        String str10 = this.p;
        StringBuilder sb = new StringBuilder("Calendar(ACCOUNT_ID=");
        sb.append(l);
        sb.append(", ACCOUNT_NAME=");
        sb.append(str);
        sb.append(", ACCOUNT_TYPE=");
        dv9.x(sb, str2, ", NAME=", this.d, ", DIRTY=");
        sb.append(num);
        sb.append(", MUTATORS=");
        sb.append(str3);
        sb.append(", CALENDAR_DISPLAY_NAME=");
        sb.append(str4);
        sb.append(", CALENDAR_COLOR=");
        sb.append(num2);
        sb.append(", CALENDAR_ACCESS_LEVEL=");
        sb.append(this.f310i);
        sb.append(", CALENDAR_LOCATION=");
        sb.append(str5);
        sb.append(", CALENDAR_TIME_ZONE=");
        dv9.x(sb, str6, ", OWNER_ACCOUNT=", str7, ", MAX_REMINDERS=");
        sb.append(num3);
        sb.append(", ALLOWED_REMINDERS=");
        sb.append(str8);
        sb.append(", ALLOWED_AVAILABILITY=");
        return v10.j(sb, str9, ", ALLOWED_ATTENDEE_TYPES=", str10, ")");
    }
}
