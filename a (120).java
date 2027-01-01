package io.bidmachine.analytics.internal.p011j;

import android.content.Context;
import io.bidmachine.analytics.internal.p008g.h;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends io.bidmachine.analytics.internal.p010i.a implements io.bidmachine.analytics.internal.p009h.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f3123i = new e(null);
    private static final Lazy j = kotlin.a.b(C0430a.a);
    private static final Lazy k = kotlin.a.b(b.a);
    private static final Lazy l = kotlin.a.b(d.a);
    private static final Lazy m = kotlin.a.b(c.a);
    private final io.bidmachine.analytics.internal.p002a.a d;
    private io.bidmachine.analytics.internal.p010i.b e;
    private io.bidmachine.analytics.internal.p009h.b f;
    private final Lazy g = kotlin.a.b(new g());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Lazy f3124h = kotlin.a.b(new f());

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0430a extends Lambda implements Function0 {
        public static final C0430a a = new C0430a();

        public C0430a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("rR2c");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function0 {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("gclZ3XrR2c==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("qRWY");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function0 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.b("mNXY");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function0 {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.a invoke() {
            return a.this.d.b().a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function0 {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.b invoke() {
            return a.this.d.b().b();
        }
    }

    public a(io.bidmachine.analytics.internal.p002a.a aVar) {
        this.d = aVar;
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(io.bidmachine.analytics.internal.i.a.b bVar) {
        Map mapD;
        io.bidmachine.analytics.internal.p010i.a.InterfaceC0429a interfaceC0429aB = bVar.b();
        this.e = interfaceC0429aB instanceof io.bidmachine.analytics.internal.p010i.b ? (io.bidmachine.analytics.internal.p010i.b) interfaceC0429aB : null;
        this.f = bVar.a();
        io.bidmachine.analytics.internal.q.b bVarI = i();
        io.bidmachine.analytics.internal.p010i.b bVar2 = this.e;
        if (bVar2 == null || (mapD = bVar2.a()) == null) {
            mapD = kotlin.collections.b.d();
        }
        bVarI.b(mapD);
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void e(Context context) {
        if (k()) {
            m();
        }
        if (j()) {
            l();
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void f(Context context) {
        System.nanoTime();
        if (k()) {
            o();
        }
        System.nanoTime();
        a();
        System.nanoTime();
        if (j()) {
            n();
        }
        System.nanoTime();
        a();
    }

    public final String g() {
        String string;
        io.bidmachine.analytics.internal.p002a.f fVarZ0 = i().z0();
        return (fVarZ0 == null || (string = fVarZ0.toString()) == null) ? i().y0() : string;
    }

    public final io.bidmachine.analytics.internal.q.a h() {
        return (io.bidmachine.analytics.internal.q.a) this.f3124h.getValue();
    }

    public final io.bidmachine.analytics.internal.q.b i() {
        return (io.bidmachine.analytics.internal.q.b) this.g.getValue();
    }

    public final boolean j() {
        io.bidmachine.analytics.internal.p010i.b bVar = this.e;
        if (h().U()) {
            return bVar == null || bVar.a(h().R());
        }
        return false;
    }

    public final boolean k() {
        io.bidmachine.analytics.internal.p010i.b bVar = this.e;
        if (i().C0()) {
            return bVar == null || bVar.b(i().z0());
        }
        return false;
    }

    public abstract void l();

    public abstract void m();

    public abstract void n();

    public abstract void o();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e {
        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return (String) a.j.getValue();
        }

        public final String b() {
            return (String) a.k.getValue();
        }

        public final String c() {
            return (String) a.m.getValue();
        }

        public final String d() {
            return (String) a.l.getValue();
        }

        private e() {
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
    }

    public final String f() {
        String string;
        io.bidmachine.analytics.internal.p002a.f fVarR = h().R();
        return (fVarR == null || (string = fVarR.toString()) == null) ? h().Q() : string;
    }

    @Override // io.bidmachine.analytics.internal.p009h.b
    public void a(Map map) {
        a();
        io.bidmachine.analytics.internal.p009h.b bVar = this.f;
        if (bVar != null) {
            bVar.a(map);
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.b
    public void a(h hVar) {
        io.bidmachine.analytics.internal.p009h.b bVar = this.f;
        if (bVar != null) {
            bVar.a(hVar);
        }
    }

    public final Map a(String str, String str2) {
        e eVar = f3123i;
        LinkedHashMap linkedHashMapI = kotlin.collections.b.i(new Pair(eVar.a(), str));
        if (str2 != null) {
            linkedHashMapI.put(eVar.b(), str2);
        }
        return linkedHashMapI;
    }
}
