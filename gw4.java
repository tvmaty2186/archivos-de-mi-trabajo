package defpackage;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gw4 {
    public final String a;
    public final String b;
    public final long c;
    public final JSONObject d;
    public final en5 e;
    public final JSONArray f;
    public final boolean g;

    public gw4(String str, String str2, long j, JSONObject jSONObject, en5 en5Var, JSONArray jSONArray, boolean z) {
        str.getClass();
        str2.getClass();
        jSONObject.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = jSONObject;
        this.e = en5Var;
        this.f = jSONArray;
        this.g = z;
    }

    public final boolean a() {
        return this.g;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final long d() {
        return this.c;
    }

    public final JSONObject e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw4)) {
            return false;
        }
        gw4 gw4Var = (gw4) obj;
        return Intrinsics.b(this.a, gw4Var.a) && Intrinsics.b(this.b, gw4Var.b) && this.c == gw4Var.c && Intrinsics.b(this.d, gw4Var.d) && Intrinsics.b(this.e, gw4Var.e) && Intrinsics.b(this.f, gw4Var.f) && this.g == gw4Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31;
        en5 en5Var = this.e;
        int iHashCode2 = (iHashCode + (en5Var == null ? 0 : en5Var.hashCode())) * 31;
        JSONArray jSONArray = this.f;
        return Boolean.hashCode(this.g) + ((iHashCode2 + (jSONArray != null ? jSONArray.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Incident(id=");
        sb.append(this.a);
        sb.append(", launchId=");
        sb.append(this.b);
        sb.append(", occurredAtMs=");
        sb.append(this.c);
        sb.append(", record=");
        sb.append(this.d);
        sb.append(", lag=");
        sb.append(this.e);
        sb.append(", resources=");
        sb.append(this.f);
        sb.append(", existingOnly=");
        return v10.k(sb, this.g, ')');
    }
}
