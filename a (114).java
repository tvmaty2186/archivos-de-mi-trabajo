package io.bidmachine.analytics.internal.m;

import android.content.Context;
import defpackage.ij6;
import defpackage.y02;
import io.bidmachine.analytics.internal.p008g.c;
import io.bidmachine.analytics.internal.p008g.g;
import io.bidmachine.analytics.internal.p008g.h;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends io.bidmachine.analytics.internal.p010i.a implements io.bidmachine.analytics.internal.p009h.b, io.bidmachine.analytics.internal.p009h.a {
    private final io.bidmachine.analytics.internal.p002a.a d;
    private io.bidmachine.analytics.internal.p009h.b e;
    private String f;
    private C0433a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f3125h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f3126i = new LinkedHashMap();
    private b j;

    public a(io.bidmachine.analytics.internal.p002a.a aVar) {
        this.d = aVar;
    }

    private final void b(io.bidmachine.analytics.internal.p008g.a aVar, b bVar) {
        Float f;
        g gVarG;
        String str = this.f;
        if (str == null || (f = bVar.f()) == null) {
            return;
        }
        float fFloatValue = f.floatValue();
        if (fFloatValue > 0.0f && (gVarG = bVar.g()) != null) {
            this.d.c().d().a(new c(bVar.d(), str, bVar.h(), aVar, fFloatValue, gVarG));
        }
    }

    private final void c(io.bidmachine.analytics.internal.p008g.a aVar, b bVar) {
        b bVarA;
        b bVarA2;
        synchronized (this.f3125h) {
            try {
                b bVar2 = this.j;
                boolean zB = Intrinsics.b(bVar2 != null ? bVar2.d() : null, bVar.d());
                b bVar3 = this.j;
                if (zB) {
                    bVarA = b.a(bVar, null, 0L, bVar3 != null ? bVar3.b() : 0, null, null, null, null, false, 251, null);
                } else {
                    bVarA = b.a(bVar, null, 0L, (bVar3 != null ? bVar3.b() : 0) + 1, null, null, null, null, false, 251, null);
                }
                this.j = bVarA;
                b bVar4 = (b) this.f3126i.get(aVar);
                Map map = this.f3126i;
                if (bVar4 == null) {
                    bVarA2 = b.a(bVar, null, 0L, 1, null, null, null, null, false, 251, null);
                } else {
                    bVarA2 = Intrinsics.b(bVar.d(), bVar4.d()) ? b.a(bVar, null, 0L, bVar4.b(), null, null, null, null, false, 251, null) : b.a(bVar, null, 0L, bVar4.b() + 1, null, null, null, null, false, 251, null);
                }
                map.put(aVar, bVarA2);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void b(io.bidmachine.analytics.internal.i.a.b bVar) {
        this.f = bVar.c();
        this.e = bVar.a();
        io.bidmachine.analytics.internal.p010i.a.InterfaceC0429a interfaceC0429aB = bVar.b();
        C0433a c0433a = interfaceC0429aB instanceof C0433a ? (C0433a) interfaceC0429aB : null;
        this.g = c0433a;
        if (c0433a != null) {
            Result.m805boximpl(this.d.c().d().a(c0433a.a()));
        }
    }

    public abstract b b(Map map);

    public abstract io.bidmachine.analytics.internal.p008g.a c(Map map);

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void f(Context context) {
        synchronized (this.f3125h) {
            this.f3126i.clear();
            this.j = null;
            Unit unit = Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.m.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0433a implements io.bidmachine.analytics.internal.p010i.a.InterfaceC0429a {
        private final String a;
        private final long b;

        private C0433a(String str, long j) {
            this.a = str;
            this.b = j;
        }

        public final long a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }

        public /* synthetic */ C0433a(String str, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j);
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.b
    public void a(Map map) {
        b bVarB;
        a();
        io.bidmachine.analytics.internal.p009h.b bVar = this.e;
        if (bVar != null) {
            bVar.a(map);
        }
        io.bidmachine.analytics.internal.p008g.a aVarC = c(map);
        if (aVarC == null || (bVarB = b(map)) == null) {
            return;
        }
        a(aVarC, bVarB);
    }

    private final void a(io.bidmachine.analytics.internal.p008g.a aVar, b bVar) {
        c(aVar, bVar);
        b(aVar, bVar);
    }

    public final b b() {
        b bVar;
        synchronized (this.f3125h) {
            bVar = this.j;
        }
        return bVar;
    }

    @Override // io.bidmachine.analytics.internal.p009h.b
    public void a(h hVar) {
        io.bidmachine.analytics.internal.p009h.b bVar = this.e;
        if (bVar != null) {
            bVar.a(hVar);
        }
    }

    public final b a(io.bidmachine.analytics.internal.p008g.a aVar) {
        b bVar;
        synchronized (this.f3125h) {
            bVar = (b) this.f3126i.get(aVar);
        }
        return bVar;
    }

    @Override // io.bidmachine.analytics.internal.p009h.a
    public Object a(String str) {
        C0433a c0433a;
        String strB;
        if (!Intrinsics.b(str, "iaa") || (c0433a = this.g) == null || (strB = c0433a.b()) == null) {
            return null;
        }
        Object objA = this.d.c().d().a(strB);
        Boolean bool = (Boolean) (Result.m812isFailureimpl(objA) ? null : objA);
        a();
        return bool;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        private final String a;
        private final long b;
        private final int c;
        private final Float d;
        private final g e;
        private final String f;
        private final String g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f3127h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Float f3128i;

        public /* synthetic */ b(String str, long j, int i2, Float f, g gVar, String str2, String str3, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? UUID.randomUUID().toString() : str, j, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : f, (i3 & 16) != 0 ? null : gVar, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? false : z);
        }

        public static /* synthetic */ b a(b bVar, String str, long j, int i2, Float f, g gVar, String str2, String str3, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = bVar.a;
            }
            if ((i3 & 2) != 0) {
                j = bVar.b;
            }
            if ((i3 & 4) != 0) {
                i2 = bVar.c;
            }
            if ((i3 & 8) != 0) {
                f = bVar.d;
            }
            if ((i3 & 16) != 0) {
                gVar = bVar.e;
            }
            if ((i3 & 32) != 0) {
                str2 = bVar.f;
            }
            if ((i3 & 64) != 0) {
                str3 = bVar.g;
            }
            if ((i3 & 128) != 0) {
                z = bVar.f3127h;
            }
            String str4 = str3;
            boolean z2 = z;
            return bVar.a(str, j, i2, f, gVar, str2, str4, z2);
        }

        public final int b() {
            return this.c;
        }

        public final Float c() {
            return this.f3128i;
        }

        public final String d() {
            return this.a;
        }

        public final String e() {
            return this.f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.b(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c && Intrinsics.b(this.d, bVar.d) && this.e == bVar.e && Intrinsics.b(this.f, bVar.f) && Intrinsics.b(this.g, bVar.g) && this.f3127h == bVar.f3127h;
        }

        public final Float f() {
            return this.d;
        }

        public final g g() {
            return this.e;
        }

        public final long h() {
            return this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [int] */
        /* JADX WARN: Type inference failed for: r4v2, types: [int] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        public int hashCode() {
            int iD = ij6.d(this.c, y02.c(this.a.hashCode() * 31, 31, this.b), 31);
            Float f = this.d;
            int iHashCode = (iD + (f == null ? 0 : f.hashCode())) * 31;
            g gVar = this.e;
            int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
            String str = this.f;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.g;
            int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z = this.f3127h;
            ?? r4 = z;
            if (z) {
                r4 = 1;
            }
            return iHashCode4 + r4;
        }

        public final boolean i() {
            return this.f3127h;
        }

        public String toString() {
            return super.toString();
        }

        public final b a(String str, long j, int i2, Float f, g gVar, String str2, String str3, boolean z) {
            return new b(str, j, i2, f, gVar, str2, str3, z);
        }

        public final String a() {
            return this.g;
        }

        public b(String str, long j, int i2, Float f, g gVar, String str2, String str3, boolean z) {
            this.a = str;
            this.b = j;
            this.c = i2;
            this.d = f;
            this.e = gVar;
            this.f = str2;
            this.g = str3;
            this.f3127h = z;
            this.f3128i = f != null ? Float.valueOf(f.floatValue() * 1000.0f) : null;
        }
    }
}
