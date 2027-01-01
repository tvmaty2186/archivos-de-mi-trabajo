package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class kb1 {
    public final String a;
    public final Map b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;

    public kb1(String str, Map map, String str2, String str3, String str4, Long l) {
        map.getClass();
        this.a = str;
        this.b = map;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb1)) {
            return false;
        }
        kb1 kb1Var = (kb1) obj;
        return this.a.equals(kb1Var.a) && Intrinsics.b(this.b, kb1Var.b) && this.c.equals(kb1Var.c) && Intrinsics.b(this.d, kb1Var.d) && Intrinsics.b(this.e, kb1Var.e) && this.f.equals(kb1Var.f);
    }

    public final int hashCode() {
        int iD = y02.d(dv9.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        String str = this.d;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return this.f.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CmImTrackingEvent(name=" + this.a + ", properties=" + this.b + ", subEventName=" + this.c + ", traceId=" + this.d + ", uniqueEventId=" + this.e + ", eventTimeMillis=" + this.f + ')';
    }
}
