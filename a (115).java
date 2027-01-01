package io.bidmachine.analytics.internal.t;

import defpackage.k86;
import defpackage.l86;
import defpackage.y02;
import java.text.ParseException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public static final C0452a c = new C0452a(null);
    private final Regex a = new Regex("^(\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}\\.\\d{3}) ([A-Z])\\/(\\S+)\\(\\s*(\\d+)\\): (.*)$");
    private final i b = new i();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        private final long a;
        private final String b;
        private final String c;
        private final String d;

        public b(long j, String str, String str2, String str3) {
            this.a = j;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        public final String a() {
            return this.c;
        }

        public final String b() {
            return this.d;
        }

        public final String c() {
            return this.b;
        }

        public final long d() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && Intrinsics.b(this.b, bVar.b) && Intrinsics.b(this.c, bVar.c) && Intrinsics.b(this.d, bVar.d);
        }

        public int hashCode() {
            return this.d.hashCode() + y02.d(y02.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        }

        public String toString() {
            return super.toString();
        }
    }

    public final b a(String str) throws ParseException {
        MatchResult matchResultFind$default = Regex.find$default(this.a, str, 0, 2, null);
        if (matchResultFind$default == null) {
            return null;
        }
        l86 l86Var = (l86) matchResultFind$default.a().a;
        String str2 = (String) ((k86) l86Var.c()).get(1);
        String str3 = (String) ((k86) l86Var.c()).get(2);
        String str4 = (String) ((k86) l86Var.c()).get(3);
        String str5 = (String) ((k86) l86Var.c()).get(5);
        Long lA = this.b.a(str2);
        return new b(lA != null ? lA.longValue() : 0L, str4, str3, str5);
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.t.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C0452a {
        public /* synthetic */ C0452a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0452a() {
        }
    }
}
