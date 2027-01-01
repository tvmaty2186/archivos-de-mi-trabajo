package io.bidmachine.analytics.internal.p008g;

import defpackage.dv9;
import defpackage.y02;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public static final a g = new a(null);
    private final String a;
    private final String b;
    private final String c;
    private final long d;
    private final Map e;
    private final h f;

    public /* synthetic */ d(String str, String str2, String str3, long j, Map map, h hVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, j, (i2 & 16) != 0 ? b.d() : map, (i2 & 32) != 0 ? null : hVar);
    }

    public static /* synthetic */ d a(d dVar, String str, String str2, String str3, long j, Map map, h hVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dVar.a;
        }
        if ((i2 & 2) != 0) {
            str2 = dVar.b;
        }
        if ((i2 & 4) != 0) {
            str3 = dVar.c;
        }
        if ((i2 & 8) != 0) {
            j = dVar.d;
        }
        if ((i2 & 16) != 0) {
            map = dVar.e;
        }
        if ((i2 & 32) != 0) {
            hVar = dVar.f;
        }
        long j2 = j;
        String str4 = str3;
        return dVar.a(str, str2, str4, j2, map, hVar);
    }

    public final h b() {
        return this.f;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.b(this.a, dVar.a) && Intrinsics.b(this.b, dVar.b) && Intrinsics.b(this.c, dVar.c) && this.d == dVar.d && Intrinsics.b(this.e, dVar.e) && Intrinsics.b(this.f, dVar.f);
    }

    public final long f() {
        return this.d;
    }

    public int hashCode() {
        int iB = dv9.b(this.e, y02.c(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
        h hVar = this.f;
        return iB + (hVar == null ? 0 : hVar.hashCode());
    }

    public String toString() {
        return "MonitorRecord(id=" + this.a + ", name=" + this.b + ", sessionId=" + this.c + ", timestamp=" + this.d + ", data=" + this.e + ", error=" + this.f + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(String str, String str2, String str3, long j, Map map, h hVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = map;
        this.f = hVar;
    }

    public final d a(String str, String str2, String str3, long j, Map map, h hVar) {
        return new d(str, str2, str3, j, map, hVar);
    }

    public final Map a() {
        return this.e;
    }
}
