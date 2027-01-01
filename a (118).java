package io.bidmachine.analytics.internal.o;

import android.content.Context;
import defpackage.cd1;
import defpackage.js1;
import defpackage.oz;
import defpackage.px8;
import defpackage.u44;
import defpackage.w5a;
import defpackage.zg0;
import io.bidmachine.analytics.internal.p009h.b;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends io.bidmachine.analytics.internal.m.a {
    private final io.bidmachine.analytics.internal.p002a.a k;
    private final Function1 l;
    private final String m;
    private F n;
    public static final A o = new A(null);
    private static final Lazy p = kotlin.a.b(m.a);
    private static final Lazy q = kotlin.a.b(k.a);
    private static final Lazy r = kotlin.a.b(j.a);
    private static final Lazy s = kotlin.a.b(l.a);
    private static final Lazy t = kotlin.a.b(C3063b.a);
    private static final Lazy u = kotlin.a.b(C3064c.a);
    private static final Lazy v = kotlin.a.b(C3066e.a);
    private static final Lazy w = kotlin.a.b(C3065d.a);
    private static final Lazy x = kotlin.a.b(x.a);
    private static final Lazy y = kotlin.a.b(z.a);
    private static final Lazy z = kotlin.a.b(y.a);
    private static final Lazy A = kotlin.a.b(h.a);
    private static final Lazy B = kotlin.a.b(i.a);
    private static final Lazy C = kotlin.a.b(s.a);
    private static final Lazy D = kotlin.a.b(t.a);
    private static final Lazy E = kotlin.a.b(C3067f.a);
    private static final Lazy F = kotlin.a.b(g.a);
    private static final Lazy G = kotlin.a.b(q.a);
    private static final Lazy H = kotlin.a.b(r.a);
    private static final Lazy I = kotlin.a.b(n.a);
    private static final Lazy J = kotlin.a.b(p.a);
    private static final Lazy K = kotlin.a.b(v.a);
    private static final Lazy L = kotlin.a.b(u.a);
    private static final Lazy M = kotlin.a.b(o.a);
    private static final Lazy N = kotlin.a.b(w.a);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class B implements InvocationHandler {
        private final b a;
        private Method b;

        public B(b bVar) {
            this.a = bVar;
        }

        private final JSONObject a(Object obj) {
            try {
                Method method = this.b;
                if (method == null) {
                    method = obj.getClass().getMethod(a.o.n(), null);
                    this.b = method;
                }
                Object objInvoke = method.invoke(obj, null);
                if (objInvoke instanceof JSONObject) {
                    return (JSONObject) objInvoke;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object objB;
            String name = method.getName();
            A a = a.o;
            if (Intrinsics.b(name, a.m())) {
                return Boolean.valueOf(obj == (objArr != null ? oz.B(0, objArr) : null));
            }
            if (Intrinsics.b(name, a.o())) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if (Intrinsics.b(name, a.u())) {
                return a.v();
            }
            if (Intrinsics.b(method.getName(), a.t()) && objArr != null && (objB = oz.B(0, objArr)) != null) {
                try {
                    px8 px8Var = Result.Companion;
                    JSONObject jSONObjectA = a(objB);
                    if (jSONObjectA == null || jSONObjectA.length() <= 0) {
                        this.a.a(new io.bidmachine.analytics.internal.p008g.h("isimp", io.bidmachine.analytics.internal.g.h.a.MONITOR_NO_CONTENT, null, 4, null));
                        return null;
                    }
                    try {
                        this.a.a(io.bidmachine.analytics.internal.I.g.a(jSONObjectA));
                    } catch (Throwable th) {
                        this.a.a(new io.bidmachine.analytics.internal.p008g.h("isimp", io.bidmachine.analytics.internal.g.h.a.MONITOR_BAD_CONTENT, io.bidmachine.analytics.internal.I.g.a(th)));
                    }
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th2);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface E {
        public static final C0439a a = C0439a.a;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$E$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0439a {
            static final /* synthetic */ C0439a a = new C0439a();

            private C0439a() {
            }

            public final E a(b bVar, String str, String str2, String str3, String str4, u44 u44Var) {
                Class<?> cls;
                Class<?> cls2;
                try {
                    cls = Class.forName(str);
                } catch (Throwable unused) {
                    cls = null;
                }
                if (cls == null) {
                    return null;
                }
                try {
                    cls2 = Class.forName(str2);
                } catch (Throwable unused2) {
                    cls2 = null;
                }
                if (cls2 == null) {
                    return null;
                }
                return (E) u44Var.invoke(Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new B(bVar)), cls.getMethod(str3, cls2), cls.getMethod(str4, cls2));
            }
        }

        void a();

        void b();
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0441a extends Lambda implements Function1 {
        public static final C0441a a = new C0441a();

        public C0441a() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final F invoke(b bVar) {
            return new F(bVar, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3063b extends Lambda implements Function0 {
        public static final C3063b a = new C3063b();

        public C3063b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("QkFOTkVS");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3064c extends Lambda implements Function0 {
        public static final C3064c a = new C3064c();

        public C3064c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("SU5URVJTVElUSUFM");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3065d extends Lambda implements Function0 {
        public static final C3065d a = new C3065d();

        public C3065d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("TkFUSVZFQUQ=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3066e extends Lambda implements Function0 {
        public static final C3066e a = new C3066e();

        public C3066e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("UkVXQVJERURfVklERU8=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3067f extends Lambda implements Function0 {
        public static final C3067f a = new C3067f();

        public C3067f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLmlyb25zb3VyY2UubWVkaWF0aW9uc2RrLklyb25Tb3VyY2U=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function0 {
        public static final g a = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLmlyb25zb3VyY2UubWVkaWF0aW9uc2RrLmltcHJlc3Npb25EYXRhLkltcHJlc3Npb25EYXRhTGlzdGVuZXI=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class h extends Lambda implements Function0 {
        public static final h a = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLnVuaXR5M2QubWVkaWF0aW9uLkxldmVsUGxheQ==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class i extends Lambda implements Function0 {
        public static final i a = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLnVuaXR5M2QubWVkaWF0aW9uLmltcHJlc3Npb24uTGV2ZWxQbGF5SW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class j extends Lambda implements Function0 {
        public static final j a = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWRGb3JtYXQ=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class k extends Lambda implements Function0 {
        public static final k a = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWROZXR3b3Jr");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class l extends Lambda implements Function0 {
        public static final l a = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cHJlY2lzaW9u");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class m extends Lambda implements Function0 {
        public static final m a = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cmV2ZW51ZQ==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class n extends Lambda implements Function0 {
        public static final n a = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("ZXF1YWxz");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class o extends Lambda implements Function0 {
        public static final o a = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Z2V0QWxsRGF0YQ==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class p extends Lambda implements Function0 {
        public static final p a = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("aGFzaENvZGU=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class q extends Lambda implements Function0 {
        public static final q a = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWRkSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class r extends Lambda implements Function0 {
        public static final r a = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cmVtb3ZlSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class s extends Lambda implements Function0 {
        public static final s a = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWRkSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class t extends Lambda implements Function0 {
        public static final t a = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cmVtb3ZlSW1wcmVzc2lvbkRhdGFMaXN0ZW5lcg==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class u extends Lambda implements Function0 {
        public static final u a = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("b25JbXByZXNzaW9uU3VjY2Vzcw==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class v extends Lambda implements Function0 {
        public static final v a = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("dG9TdHJpbmc=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class w extends Lambda implements Function0 {
        public static final w a = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("TGlzdGVuZXI=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class x extends Lambda implements Function0 {
        public static final x a = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("QklE");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class y extends Lambda implements Function0 {
        public static final y a = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Q1BN");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class z extends Lambda implements Function0 {
        public static final z a = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("UkFURQ==");
        }
    }

    public a(io.bidmachine.analytics.internal.p002a.a aVar, Function1 function1) {
        super(aVar);
        this.k = aVar;
        this.l = function1;
        this.m = "isimp";
    }

    private final io.bidmachine.analytics.internal.p008g.g d(Map map) {
        String string;
        String upperCase;
        A a = o;
        Object obj = map.get(a.k());
        if (obj == null || (string = obj.toString()) == null || (upperCase = string.toUpperCase(Locale.US)) == null) {
            return io.bidmachine.analytics.internal.p008g.g.ESTIMATED;
        }
        if (upperCase.equals(a.w()) ? true : upperCase.equals(a.y())) {
            return io.bidmachine.analytics.internal.p008g.g.PRECISE;
        }
        return upperCase.equals(a.x()) ? io.bidmachine.analytics.internal.p008g.g.ESTIMATED : io.bidmachine.analytics.internal.p008g.g.ESTIMATED;
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    /* JADX INFO: renamed from: a */
    public void b(io.bidmachine.analytics.internal.i.a.b bVar) {
        super.b(bVar);
        this.n = (F) this.l.invoke(this);
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public io.bidmachine.analytics.internal.m.a.b b(Map map) {
        Object obj;
        String string;
        A a = o;
        Float fA = io.bidmachine.analytics.internal.I.b.a(map.get(a.l()));
        if (fA == null || (obj = map.get(a.j())) == null || (string = obj.toString()) == null) {
            return null;
        }
        ((w5a) this.k.e()).getClass();
        return new io.bidmachine.analytics.internal.m.a.b(null, System.currentTimeMillis(), 0, fA, d(map), string, null, false, 197, null);
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public io.bidmachine.analytics.internal.p008g.a c(Map map) {
        String string;
        String upperCase;
        A a = o;
        Object obj = map.get(a.i());
        if (obj != null && (string = obj.toString()) != null && (upperCase = string.toUpperCase(Locale.US)) != null) {
            if (upperCase.equals(a.a())) {
                return io.bidmachine.analytics.internal.p008g.a.BANNER;
            }
            if (upperCase.equals(a.b())) {
                return io.bidmachine.analytics.internal.p008g.a.INTERSTITIAL;
            }
            if (upperCase.equals(a.d())) {
                return io.bidmachine.analytics.internal.p008g.a.REWARDED;
            }
            if (upperCase.equals(a.c())) {
                return io.bidmachine.analytics.internal.p008g.a.NATIVE;
            }
        }
        return null;
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void e(Context context) {
        F f = this.n;
        if (f != null) {
            f.a();
        }
    }

    @Override // io.bidmachine.analytics.internal.m.a, io.bidmachine.analytics.internal.p009h.d
    public void f(Context context) {
        super.f(context);
        F f = this.n;
        if (f != null) {
            f.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C implements E {
        public static final C0435a e = new C0435a(null);
        private final Object b;
        private final Method c;
        private final Method d;

        public C(Object obj, Method method, Method method2) {
            this.b = obj;
            this.c = method;
            this.d = method2;
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void a() throws IllegalAccessException, InvocationTargetException {
            this.c.invoke(null, this.b);
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void b() throws IllegalAccessException, InvocationTargetException {
            this.d.invoke(null, this.b);
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$C$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0435a {

            /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$C$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public static final class C0436a extends Lambda implements u44 {
                public static final C0436a a = new C0436a();

                public C0436a() {
                    super(3);
                }

                @Override // defpackage.u44
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final E invoke(Object obj, Method method, Method method2) {
                    return new C(obj, method, method2);
                }
            }

            public /* synthetic */ C0435a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final E a(b bVar) {
                E.C0439a c0439a = E.a;
                A a = a.o;
                return c0439a.a(bVar, a.e(), a.f(), a.p(), a.q(), C0436a.a);
            }

            private C0435a() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class D implements E {
        public static final C0437a e = new C0437a(null);
        private final Object b;
        private final Method c;
        private final Method d;

        public D(Object obj, Method method, Method method2) {
            this.b = obj;
            this.c = method;
            this.d = method2;
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void a() throws IllegalAccessException, InvocationTargetException {
            this.c.invoke(null, this.b);
        }

        @Override // io.bidmachine.analytics.internal.o.a.E
        public void b() throws IllegalAccessException, InvocationTargetException {
            this.d.invoke(null, this.b);
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$D$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0437a {

            /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$D$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public static final class C0438a extends Lambda implements u44 {
                public static final C0438a a = new C0438a();

                public C0438a() {
                    super(3);
                }

                @Override // defpackage.u44
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final E invoke(Object obj, Method method, Method method2) {
                    return new D(obj, method, method2);
                }
            }

            public /* synthetic */ C0437a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final E a(b bVar) {
                E.C0439a c0439a = E.a;
                A a = a.o;
                return c0439a.a(bVar, a.g(), a.h(), a.r(), a.s(), C0438a.a);
            }

            private C0437a() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class A {
        public /* synthetic */ A(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return (String) a.t.getValue();
        }

        public final String b() {
            return (String) a.u.getValue();
        }

        public final String c() {
            return (String) a.w.getValue();
        }

        public final String d() {
            return (String) a.v.getValue();
        }

        public final String e() {
            return (String) a.E.getValue();
        }

        public final String f() {
            return (String) a.F.getValue();
        }

        public final String g() {
            return (String) a.A.getValue();
        }

        public final String h() {
            return (String) a.B.getValue();
        }

        public final String i() {
            return (String) a.r.getValue();
        }

        public final String j() {
            return (String) a.q.getValue();
        }

        public final String k() {
            return (String) a.s.getValue();
        }

        public final String l() {
            return (String) a.p.getValue();
        }

        public final String m() {
            return (String) a.I.getValue();
        }

        public final String n() {
            return (String) a.M.getValue();
        }

        public final String o() {
            return (String) a.J.getValue();
        }

        public final String p() {
            return (String) a.G.getValue();
        }

        public final String q() {
            return (String) a.H.getValue();
        }

        public final String r() {
            return (String) a.C.getValue();
        }

        public final String s() {
            return (String) a.D.getValue();
        }

        public final String t() {
            return (String) a.L.getValue();
        }

        public final String u() {
            return (String) a.K.getValue();
        }

        public final String v() {
            return (String) a.N.getValue();
        }

        public final String w() {
            return (String) a.x.getValue();
        }

        public final String x() {
            return (String) a.z.getValue();
        }

        public final String y() {
            return (String) a.y.getValue();
        }

        private A() {
        }
    }

    public /* synthetic */ a(io.bidmachine.analytics.internal.p002a.a aVar, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i2 & 2) != 0 ? C0441a.a : function1);
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public String a() {
        return this.m;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class F {
        private final io.bidmachine.analytics.internal.p009h.b a;
        private final E b;

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.o.a$F$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0440a extends Lambda implements Function0 {
            final /* synthetic */ io.bidmachine.analytics.internal.p009h.b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0440a(io.bidmachine.analytics.internal.p009h.b bVar) {
                super(0);
                this.a = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final E invoke() {
                return D.e.a(this.a);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class b extends Lambda implements Function0 {
            final /* synthetic */ io.bidmachine.analytics.internal.p009h.b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(io.bidmachine.analytics.internal.p009h.b bVar) {
                super(0);
                this.a = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final E invoke() {
                return C.e.a(this.a);
            }
        }

        public F(io.bidmachine.analytics.internal.p009h.b bVar, List list) {
            E e;
            this.a = bVar;
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    e = null;
                    break;
                }
                e = (E) ((Function0) it.next()).invoke();
            } while (e == null);
            if (e != null) {
                this.b = e;
            } else {
                zg0.p("No implementation found for isimp");
                throw null;
            }
        }

        public final void a() {
            this.b.b();
        }

        public final void b() {
            this.b.a();
        }

        public /* synthetic */ F(io.bidmachine.analytics.internal.p009h.b bVar, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i2 & 2) != 0 ? cd1.i(new C0440a(bVar), new b(bVar)) : list);
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
    }
}
