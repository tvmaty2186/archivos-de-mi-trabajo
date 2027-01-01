package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yw0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final LinkedHashMap e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4666i;

    public yw0(String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, String str5, String str6, String str7, String str8) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = linkedHashMap;
        this.f = str5;
        this.g = str6;
        this.f4665h = str7;
        this.f4666i = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw0)) {
            return false;
        }
        yw0 yw0Var = (yw0) obj;
        return this.a.equals(yw0Var.a) && this.b.equals(yw0Var.b) && this.c.equals(yw0Var.c) && this.d.equals(yw0Var.d) && this.e.equals(yw0Var.e) && Intrinsics.b(this.f, yw0Var.f) && this.g.equals(yw0Var.g) && Intrinsics.b(this.f4665h, yw0Var.f4665h) && Intrinsics.b(this.f4666i, yw0Var.f4666i);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31;
        String str = this.f;
        int iD = y02.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.g);
        String str2 = this.f4665h;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f4666i;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("CMSReactLaunchParams(biz=", this.a, ", entry=", this.b, ", comp=");
        dv9.x(sbO, this.c, ", minVersion=", this.d, ", extras=");
        sbO.append(this.e);
        sbO.append(", metroHost=");
        sbO.append(this.f);
        sbO.append(", metroModule=");
        dv9.x(sbO, this.g, ", pageName=", this.f4665h, ", sceneName=");
        return dv9.l(sbO, this.f4666i, ")");
    }
}
