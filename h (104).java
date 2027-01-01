package com.vungle.ads.internal;

import defpackage.cd1;
import defpackage.fj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class h {
    public static final e a;
    public static final d b;
    public static final g c;
    public static final f d;
    public static final c e;
    public static final b f;
    public static final a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ h[] f2513h;

    static {
        e eVar = new e();
        a = eVar;
        d dVar = new d();
        b = dVar;
        g gVar = new g();
        c = gVar;
        f fVar = new f();
        d = fVar;
        c cVar = new c();
        e = cVar;
        b bVar = new b();
        f = bVar;
        a aVar = new a();
        g = aVar;
        f2513h = new h[]{eVar, dVar, gVar, fVar, cVar, bVar, aVar};
    }

    public /* synthetic */ h(String str, int i2, int i3) {
        this(str, i2);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f2513h.clone();
    }

    public final boolean a() {
        return cd1.i(f, g).contains(this);
    }

    public abstract boolean a(h hVar);

    public final h b(h hVar) {
        hVar.getClass();
        if (this != hVar && !a(hVar)) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Cannot transition from ");
            sbA.append(name());
            sbA.append(" to ");
            sbA.append(hVar.name());
            String string = sbA.toString();
            fj5 fj5Var = s.p;
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AdInternal", "Illegal state transition", new IllegalStateException(string));
        }
        return hVar;
    }

    public h(String str, int i2) {
        super(str, i2);
    }
}
