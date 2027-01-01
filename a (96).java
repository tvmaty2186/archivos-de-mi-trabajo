package io.bidmachine.analytics.internal.q;

import defpackage.oz;
import defpackage.px8;
import defpackage.y02;
import io.bidmachine.analytics.internal.I.e;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.p002a.f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private volatile boolean a;
    private U b;
    private final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    private final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    private final e e = new e();
    private final Lazy f = kotlin.a.b(new X());
    private final Lazy g = kotlin.a.b(new Y());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Lazy f3131h = kotlin.a.b(new Z());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lazy f3132i = kotlin.a.b(new a0());
    public static final T j = new T(null);
    private static final Lazy k = kotlin.a.b(C3085f.a);
    private static final Lazy l = kotlin.a.b(C3088i.a);
    private static final Lazy m = kotlin.a.b(C3084e.a);
    private static final Lazy n = kotlin.a.b(C3087h.a);
    private static final Lazy o = kotlin.a.b(H.a);
    private static final Lazy p = kotlin.a.b(R.a);
    private static final Lazy q = kotlin.a.b(C3103x.a);
    private static final Lazy r = kotlin.a.b(C3105z.a);
    private static final Lazy s = kotlin.a.b(C3094o.a);
    private static final Lazy t = kotlin.a.b(L.a);
    private static final Lazy u = kotlin.a.b(M.a);
    private static final Lazy v = kotlin.a.b(N.a);
    private static final Lazy w = kotlin.a.b(O.a);
    private static final Lazy x = kotlin.a.b(Q.a);
    private static final Lazy y = kotlin.a.b(P.a);
    private static final Lazy z = kotlin.a.b(S.a);
    private static final Lazy A = kotlin.a.b(G.a);
    private static final Lazy B = kotlin.a.b(D.a);
    private static final Lazy C = kotlin.a.b(F.a);
    private static final Lazy D = kotlin.a.b(C3104y.a);
    private static final Lazy E = kotlin.a.b(C3101v.a);
    private static final Lazy F = kotlin.a.b(A.a);
    private static final Lazy G = kotlin.a.b(C3102w.a);
    private static final Lazy H = kotlin.a.b(C3099t.a);
    private static final Lazy I = kotlin.a.b(C3100u.a);
    private static final Lazy J = kotlin.a.b(B.a);
    private static final Lazy K = kotlin.a.b(J.a);
    private static final Lazy L = kotlin.a.b(C.a);
    private static final Lazy M = kotlin.a.b(E.a);
    private static final Lazy N = kotlin.a.b(I.a);
    private static final Lazy O = kotlin.a.b(C3098s.a);
    private static final Lazy P = kotlin.a.b(C3097r.a);
    private static final Lazy Q = kotlin.a.b(C3095p.a);
    private static final Lazy R = kotlin.a.b(K.a);
    private static final Lazy S = kotlin.a.b(C3096q.a);
    private static final Lazy T = kotlin.a.b(C3091l.a);
    private static final Lazy U = kotlin.a.b(C3090k.a);
    private static final Lazy V = kotlin.a.b(C3089j.a);
    private static final Lazy W = kotlin.a.b(C3092m.a);
    private static final Lazy X = kotlin.a.b(C3093n.a);
    private static final Lazy Y = kotlin.a.b(C3086g.a);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class A extends Lambda implements Function0 {
        public static final A a = new A();

        public A() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZJJXZkJ3T0V2Z==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class B extends Lambda implements Function0 {
        public static final B a = new B();

        public B() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("MnclRXZtFmchBlcl5GdyFGU0V2Z=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C extends Lambda implements Function0 {
        public static final C a = new C();

        public C() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YpJHU0V2Z=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class D extends Lambda implements Function0 {
        public static final D a = new D();

        public D() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("klEdjVHZvJHU0V2Z");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class E extends Lambda implements Function0 {
        public static final E a = new E();

        public E() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("l1WaUV2chh2YyVHU0V2Z");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class F extends Lambda implements Function0 {
        public static final F a = new F();

        public F() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gblt2bUV2chh2YyVHU0V2Z==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class G extends Lambda implements Function0 {
        public static final G a = new G();

        public G() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZ15WZ2VmU0V2Z==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class H extends Lambda implements Function0 {
        public static final H a = new H();

        public H() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gbvl2cyVmVrR2U0V2Z==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class I extends Lambda implements Function0 {
        public static final I a = new I();

        public I() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lJXd0Fmbnl2U0V2Z");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class J extends Lambda implements Function0 {
        public static final J a = new J();

        public J() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("1t2U0V2Z");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class K extends Lambda implements Function0 {
        public static final K a = new K();

        public K() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lNmc192U0V2Z");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class L extends Lambda implements Function0 {
        public static final L a = new L();

        public L() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UGZvNEazFGa=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class M extends Lambda implements Function0 {
        public static final M a = new M();

        public M() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("cmbpJHdT9Gd=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class N extends Lambda implements Function0 {
        public static final N a = new N();

        public N() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UWduVmdlJFZBt2YhJHd=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class O extends Lambda implements Function0 {
        public static final O a = new O();

        public O() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("42bpRHcpJ3YzJWdTVmcvR3U5FGbQt2YhJHd=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class P extends Lambda implements Function0 {
        public static final P a = new P();

        public P() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZzFGajJXdQVmcvR3U5FGbQt2YhJHVk5WQ5ZWayVmd==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Q extends Lambda implements Function0 {
        public static final Q a = new Q();

        public Q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2chh2YyVHUlJ3b0NVehxGU5ZWayVmd=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class R extends Lambda implements Function0 {
        public static final R a = new R();

        public R() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZp9mck5WY==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class S extends Lambda implements Function0 {
        public static final S a = new S();

        public S() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            T t = a.j;
            return oz.Q(new String[]{t.M(), t.L()});
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class U {
        private final Object a;
        private final Field b;
        private final Object c;
        private final Object d;

        public U(Object obj, Field field, Object obj2, Object obj3) {
            this.a = obj;
            this.b = field;
            this.c = obj2;
            this.d = obj3;
        }

        public final Field a() {
            return this.b;
        }

        public final Object b() {
            return this.c;
        }

        public final Object c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof U)) {
                return false;
            }
            U u = (U) obj;
            return Intrinsics.b(this.a, u.a) && Intrinsics.b(this.b, u.b) && Intrinsics.b(this.c, u.c) && Intrinsics.b(this.d, u.d);
        }

        public int hashCode() {
            return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface W {
        void a(V v);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class X extends Lambda implements Function0 {
        public X() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            a aVar = a.this;
            try {
                e eVar = aVar.e;
                T t = a.j;
                Class clsA = eVar.a(t.b());
                if (clsA == null) {
                    return null;
                }
                Object objA = e.a(aVar.e, clsA, t.t(), (List) null, 4, (Object) null);
                return objA == null ? e.a(aVar.e, clsA, t.v(), (List) null, 4, (Object) null) : objA;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Y extends Lambda implements Function0 {
        public Y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(a.this.P() != null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Z extends Lambda implements Function0 {
        public Z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            Object objA;
            a aVar = a.this;
            try {
                e eVar = aVar.e;
                T t = a.j;
                Class clsA = eVar.a(t.d());
                if (clsA == null || (objA = e.a(aVar.e, clsA, t.D(), (List) null, 4, (Object) null)) == null) {
                    return null;
                }
                return objA.toString();
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class C0447a implements InvocationHandler {
        private final Object a;

        public C0447a(Object obj) {
            this.a = obj;
        }

        private final Object a(Object obj, Method method, Object[] objArr) {
            if (Intrinsics.b(method.getDeclaringClass(), Object.class)) {
                String name = method.getName();
                T t = a.j;
                if (Intrinsics.b(name, t.k())) {
                    return Boolean.valueOf(obj == (objArr != null ? oz.B(0, objArr) : null));
                }
                if (Intrinsics.b(name, t.H())) {
                    return Integer.valueOf(System.identityHashCode(obj));
                }
                if (Intrinsics.b(name, t.I())) {
                    return String.valueOf(System.identityHashCode(obj));
                }
                return null;
            }
            if (objArr != null) {
                String name2 = method.getName();
                T t2 = a.j;
                if (Intrinsics.b(name2, t2.J())) {
                    Object objB = oz.B(0, objArr);
                    if (objB != null && a.this.a((Class) objB.getClass()) && !a.this.c.isEmpty()) {
                        a aVar = a.this;
                        aVar.a(aVar.a(objB));
                    }
                } else if (Intrinsics.b(name2, t2.K())) {
                    Object objB2 = oz.B(0, objArr);
                    if (objB2 != null && a.this.a((Class) objB2.getClass()) && !a.this.d.isEmpty()) {
                        a aVar2 = a.this;
                        aVar2.a((V) aVar2.b(objB2));
                    }
                } else if (t2.O().contains(name2)) {
                    Object objB3 = oz.B(0, objArr);
                    if (!a.this.d.isEmpty() && objB3 != null && a.this.a((Class) objB3.getClass())) {
                        a aVar3 = a.this;
                        aVar3.a((V) aVar3.c(objB3));
                    }
                }
            }
            Object obj2 = this.a;
            return objArr == null ? method.invoke(obj2, null) : method.invoke(obj2, Arrays.copyOf(objArr, objArr.length));
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            try {
                System.nanoTime();
                Object objA = a(obj, method, objArr);
                System.nanoTime();
                return objA;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a0 extends Lambda implements Function0 {
        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke() {
            String strQ = a.this.Q();
            if (strQ == null) {
                return null;
            }
            return f.d.a(d.u(strQ, a.j.N(), "", false));
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3081b {
        private final Object a;
        private final Field b;
        private final Object c;

        public C3081b(Object obj, Field field, Object obj2) {
            this.a = obj;
            this.b = field;
            this.c = obj2;
        }

        public final Field a() {
            return this.b;
        }

        public final Object b() {
            return this.c;
        }

        public final Object c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3081b)) {
                return false;
            }
            C3081b c3081b = (C3081b) obj;
            return Intrinsics.b(this.a, c3081b.a) && Intrinsics.b(this.b, c3081b.b) && Intrinsics.b(this.c, c3081b.c);
        }

        public int hashCode() {
            return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3082c {
        private final String a;
        private final String b;
        private final String c;
        private final Double d;
        private final Map e;

        public C3082c(String str, String str2, String str3, Double d, Map map) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = d;
            this.e = map;
        }

        public final String a() {
            return this.c;
        }

        public final Map b() {
            return this.e;
        }

        public final String c() {
            return this.b;
        }

        public final String d() {
            return this.a;
        }

        public final Double e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3082c)) {
                return false;
            }
            C3082c c3082c = (C3082c) obj;
            return Intrinsics.b(this.a, c3082c.a) && Intrinsics.b(this.b, c3082c.b) && Intrinsics.b(this.c, c3082c.c) && Intrinsics.b(this.d, c3082c.d) && Intrinsics.b(this.e, c3082c.e);
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Double d = this.d;
            return this.e.hashCode() + ((iHashCode3 + (d != null ? d.hashCode() : 0)) * 31);
        }

        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC3083d {
        void a(C3082c c3082c);
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3084e extends Lambda implements Function0 {
        public static final C3084e a = new C3084e();

        public C3084e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("yVGbk5WYIlHdpZXa0NWY");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3085f extends Lambda implements Function0 {
        public static final C3085f a = new C3085f();

        public C3085f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("0NXdqRWQusGZz5CdzVnakFmLt92Y");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3086g extends Lambda implements Function0 {
        public static final C3086g a = new C3086g();

        public C3086g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("usGZz5CdzVnakFmLt92Y");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3087h extends Lambda implements Function0 {
        public static final C3087h a = new C3087h();

        public C3087h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AbpRXVusGZz5CdzVnakFmLt92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3088i extends Lambda implements Function0 {
        public static final C3088i a = new C3088i();

        public C3088i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gclxGZuFGS5RXa2lGdjFUSusGZz5CdzVnakFmLt92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3089j extends Lambda implements Function0 {
        public static final C3089j a = new C3089j();

        public C3089j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("Qnb192YfNnbvl2czVmcw1WafRWY=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3090k extends Lambda implements Function0 {
        public static final C3090k a = new C3090k();

        public C3090k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("Qnbl1WZjFGbw9VZ15WZ2VmcfRWY=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3091l extends Lambda implements Function0 {
        public static final C3091l a = new C3091l();

        public C3091l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("0lmb19VZ15WZ2VmcfRWY");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3092m extends Lambda implements Function0 {
        public static final C3092m a = new C3092m();

        public C3092m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("z1WYyFGcft2YhJGbsF2Y");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3093n extends Lambda implements Function0 {
        public static final C3093n a = new C3093n();

        public C3093n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("MXbhJXYw9lcl5GdyFGc=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3094o extends Lambda implements Function0 {
        public static final C3094o a = new C3094o();

        public C3094o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("zxWY1FXZ");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3095p extends Lambda implements Function0 {
        public static final C3095p a = new C3095p();

        public C3095p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("05WdvN0cu9WazNXZyBXbJRWQ0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3096q extends Lambda implements Function0 {
        public static final C3096q a = new C3096q();

        public C3096q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("way92d0VmTlVnblZXZSRWQ0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3097r extends Lambda implements Function0 {
        public static final C3097r a = new C3097r();

        public C3097r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("05WZtV2YhxGUlVnblZXZSRWQ0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3098s extends Lambda implements Function0 {
        public static final C3098s a = new C3098s();

        public C3098s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("Adp5WVlVnblZXZSRWQ0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3099t extends Lambda implements Function0 {
        public static final C3099t a = new C3099t();

        public C3099t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZJt2YhJGbsF2Q0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3100u extends Lambda implements Function0 {
        public static final C3100u a = new C3100u();

        public C3100u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("zJXZ0VWbhJXYQt2YhJGbsF2Q0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3101v extends Lambda implements Function0 {
        public static final C3101v a = new C3101v();

        public C3101v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("k3YuVmcyV3Q0V2Z=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3102w extends Lambda implements Function0 {
        public static final C3102w a = new C3102w();

        public C3102w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("klkbvlGdhNWasBXdkVGR0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3103x extends Lambda implements Function0 {
        public static final C3103x a = new C3103x();

        public C3103x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lNmbhR3culEdsVXYmVGR0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3104y extends Lambda implements Function0 {
        public static final C3104y a = new C3104y();

        public C3104y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gblt2bURnblZXR0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3105z extends Lambda implements Function0 {
        public static final C3105z a = new C3105z();

        public C3105z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YuFGdz5WS0V2Z=");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object P() {
        return this.f.getValue();
    }

    private final synchronized boolean V() {
        boolean zT;
        try {
            if (S()) {
                zT = T();
            } else {
                W();
                zT = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3082c a(Object obj) {
        e eVar = this.e;
        T t2 = j;
        Object objA = e.a(eVar, obj, t2.C(), (List) null, 4, (Object) null);
        Number number = objA instanceof Number ? (Number) objA : null;
        Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objA2 = e.a(this.e, obj, t2.o(), (List) null, 4, (Object) null);
        if (objA2 != null) {
            linkedHashMap.put(t2.h(), objA2);
        }
        Object objA3 = e.a(this.e, obj, t2.n(), (List) null, 4, (Object) null);
        if (objA3 != null) {
            linkedHashMap.put(t2.g(), objA3);
        }
        Object objA4 = e.a(this.e, obj, t2.l(), (List) null, 4, (Object) null);
        if (objA4 != null) {
            linkedHashMap.put(t2.f(), objA4);
        }
        Object objA5 = e.a(this.e, obj, t2.q(), (List) null, 4, (Object) null);
        Map map = objA5 instanceof Map ? (Map) objA5 : null;
        if (map != null) {
            linkedHashMap.put(t2.i(), map);
        }
        Object objA6 = e.a(this.e, obj, t2.x(), (List) null, 4, (Object) null);
        Map map2 = objA6 instanceof Map ? (Map) objA6 : null;
        if (map2 != null) {
            linkedHashMap.put(t2.j(), map2);
        }
        Object objA7 = e.a(this.e, obj, t2.G(), (List) null, 4, (Object) null);
        String string = objA7 != null ? objA7.toString() : null;
        Object objA8 = e.a(this.e, obj, t2.m(), (List) null, 4, (Object) null);
        String string2 = objA8 != null ? objA8.toString() : null;
        Object objA9 = e.a(this.e, obj, t2.r(), (List) null, 4, (Object) null);
        return new C3082c(string, string2, objA9 != null ? objA9.toString() : null, dValueOf, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V.C0446a b(Object obj) {
        e eVar = this.e;
        T t2 = j;
        Object objA = e.a(eVar, obj, t2.y(), (List) null, 4, (Object) null);
        Object objA2 = e.a(this.e, obj, t2.A(), (List) null, 4, (Object) null);
        Object objA3 = e.a(this.e, obj, t2.F(), (List) null, 4, (Object) null);
        String string = objA3 != null ? objA3.toString() : null;
        Object objA4 = e.a(this.e, obj, t2.B(), (List) null, 4, (Object) null);
        String string2 = objA4 != null ? objA4.toString() : null;
        Number number = objA instanceof Number ? (Number) objA : null;
        Long lValueOf = number != null ? Long.valueOf(number.longValue()) : null;
        Object objA5 = e.a(this.e, obj, t2.r(), (List) null, 4, (Object) null);
        String string3 = objA5 != null ? objA5.toString() : null;
        Object objA6 = e.a(this.e, obj, t2.w(), (List) null, 4, (Object) null);
        String string4 = objA6 != null ? objA6.toString() : null;
        Object objA7 = e.a(this.e, obj, t2.E(), (List) null, 4, (Object) null);
        String string5 = objA7 != null ? objA7.toString() : null;
        Number number2 = objA2 instanceof Number ? (Number) objA2 : null;
        Long lValueOf2 = number2 != null ? Long.valueOf(number2.longValue()) : null;
        Object objA8 = e.a(this.e, obj, t2.q(), (List) null, 4, (Object) null);
        Map map = objA8 instanceof Map ? (Map) objA8 : null;
        Object objA9 = e.a(this.e, obj, t2.x(), (List) null, 4, (Object) null);
        return new V.C0446a(string, string2, lValueOf, string3, string4, string5, lValueOf2, map, objA9 instanceof Map ? (Map) objA9 : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V.b c(Object obj) {
        e eVar = this.e;
        T t2 = j;
        Object objA = e.a(eVar, obj, t2.C(), (List) null, 4, (Object) null);
        Number number = objA instanceof Number ? (Number) objA : null;
        Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        Object objA2 = e.a(this.e, obj, t2.z(), (List) null, 4, (Object) null);
        String string = objA2 != null ? objA2.toString() : null;
        Object objA3 = e.a(this.e, obj, t2.B(), (List) null, 4, (Object) null);
        String string2 = objA3 != null ? objA3.toString() : null;
        Object objA4 = e.a(this.e, obj, t2.u(), (List) null, 4, (Object) null);
        String string3 = objA4 != null ? objA4.toString() : null;
        Object objA5 = e.a(this.e, obj, t2.r(), (List) null, 4, (Object) null);
        String string4 = objA5 != null ? objA5.toString() : null;
        Object objA6 = e.a(this.e, obj, t2.w(), (List) null, 4, (Object) null);
        String string5 = objA6 != null ? objA6.toString() : null;
        Object objA7 = e.a(this.e, obj, t2.s(), (List) null, 4, (Object) null);
        String string6 = objA7 != null ? objA7.toString() : null;
        Object objA8 = e.a(this.e, obj, t2.p(), (List) null, 4, (Object) null);
        String string7 = objA8 != null ? objA8.toString() : null;
        Object objA9 = e.a(this.e, obj, t2.q(), (List) null, 4, (Object) null);
        Map map = objA9 instanceof Map ? (Map) objA9 : null;
        Object objA10 = e.a(this.e, obj, t2.x(), (List) null, 4, (Object) null);
        return new V.b(string, string2, string3, dValueOf, string4, string5, string6, string7, map, objA10 instanceof Map ? (Map) objA10 : null);
    }

    private final C3081b d(Object obj) {
        Object objH;
        Field declaredField;
        Object obj2;
        Class clsA = this.e.a(j.e());
        if (clsA == null) {
            return null;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null && !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(j.a());
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null) {
                try {
                    declaredField.setAccessible(true);
                    Unit unit = Unit.a;
                } catch (Throwable unused2) {
                }
                try {
                    obj2 = declaredField.get(obj);
                } catch (Throwable unused3) {
                    obj2 = null;
                }
                if (obj2 != null && clsA.isAssignableFrom(obj2.getClass())) {
                    return new C3081b(obj, declaredField, obj2);
                }
                return null;
            }
        }
        for (Field field : this.e.b(obj.getClass())) {
            if (clsA.isAssignableFrom(field.getType())) {
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(field.get(obj));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m812isFailureimpl(objH)) {
                    objH = null;
                }
                if (objH != null) {
                    return new C3081b(obj, field, objH);
                }
            }
        }
        return null;
    }

    public final String Q() {
        return (String) this.f3131h.getValue();
    }

    public final f R() {
        return (f) this.f3132i.getValue();
    }

    public final boolean S() {
        return (this.c.isEmpty() && this.d.isEmpty()) ? false : true;
    }

    public final synchronized boolean T() {
        Object objM806constructorimpl;
        if (this.a) {
            return true;
        }
        Object objP = P();
        if (objP == null) {
            return false;
        }
        Class clsA = this.e.a(j.e());
        if (clsA == null) {
            return false;
        }
        C3081b c3081bD = d(objP);
        if (c3081bD == null) {
            return false;
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(clsA.getClassLoader(), new Class[]{clsA}, new C0447a(c3081bD.b()));
        try {
            px8 px8Var = Result.Companion;
            c3081bD.a().setAccessible(true);
            c3081bD.a().set(c3081bD.c(), objNewProxyInstance);
            objM806constructorimpl = Result.m806constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objM806constructorimpl)) {
            objM806constructorimpl = bool;
        }
        if (!((Boolean) objM806constructorimpl).booleanValue()) {
            return false;
        }
        this.b = new U(c3081bD.c(), c3081bD.a(), c3081bD.b(), objNewProxyInstance);
        this.a = true;
        return true;
    }

    public final boolean U() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    public final synchronized void W() {
        U u2 = this.b;
        if (u2 == null) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            u2.a().setAccessible(true);
            u2.a().set(u2.c(), u2.b());
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            Result.m806constructorimpl(new Result.Failure(th));
        }
        this.b = null;
        this.a = false;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class T {
        public /* synthetic */ T(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set O() {
            return (Set) a.z.getValue();
        }

        public final String A() {
            return (String) a.M.getValue();
        }

        public final String B() {
            return (String) a.C.getValue();
        }

        public final String C() {
            return (String) a.A.getValue();
        }

        public final String D() {
            return (String) a.o.getValue();
        }

        public final String E() {
            return (String) a.N.getValue();
        }

        public final String F() {
            return (String) a.K.getValue();
        }

        public final String G() {
            return (String) a.R.getValue();
        }

        public final String H() {
            return (String) a.t.getValue();
        }

        public final String I() {
            return (String) a.u.getValue();
        }

        public final String J() {
            return (String) a.v.getValue();
        }

        public final String K() {
            return (String) a.w.getValue();
        }

        public final String L() {
            return (String) a.y.getValue();
        }

        public final String M() {
            return (String) a.x.getValue();
        }

        public final String N() {
            return (String) a.p.getValue();
        }

        public final String a() {
            return (String) a.m.getValue();
        }

        public final String b() {
            return (String) a.k.getValue();
        }

        public final String c() {
            return (String) a.Y.getValue();
        }

        public final String d() {
            return (String) a.n.getValue();
        }

        public final String e() {
            return (String) a.l.getValue();
        }

        public final String f() {
            return (String) a.V.getValue();
        }

        public final String g() {
            return (String) a.U.getValue();
        }

        public final String h() {
            return (String) a.T.getValue();
        }

        public final String i() {
            return (String) a.W.getValue();
        }

        public final String j() {
            return (String) a.X.getValue();
        }

        public final String k() {
            return (String) a.s.getValue();
        }

        public final String l() {
            return (String) a.Q.getValue();
        }

        public final String m() {
            return (String) a.S.getValue();
        }

        public final String n() {
            return (String) a.P.getValue();
        }

        public final String o() {
            return (String) a.O.getValue();
        }

        public final String p() {
            return (String) a.H.getValue();
        }

        public final String q() {
            return (String) a.I.getValue();
        }

        public final String r() {
            return (String) a.E.getValue();
        }

        public final String s() {
            return (String) a.G.getValue();
        }

        public final String t() {
            return (String) a.q.getValue();
        }

        public final String u() {
            return (String) a.D.getValue();
        }

        public final String v() {
            return (String) a.r.getValue();
        }

        public final String w() {
            return (String) a.F.getValue();
        }

        public final String x() {
            return (String) a.J.getValue();
        }

        public final String y() {
            return (String) a.L.getValue();
        }

        public final String z() {
            return (String) a.B.getValue();
        }

        private T() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class V {

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.a$V$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0446a extends V {
            private final String a;
            private final String b;
            private final Long c;
            private final String d;
            private final String e;
            private final String f;
            private final Long g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final Map f3133h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private final Map f3134i;

            public C0446a(String str, String str2, Long l, String str3, String str4, String str5, Long l2, Map map, Map map2) {
                super(null);
                this.a = str;
                this.b = str2;
                this.c = l;
                this.d = str3;
                this.e = str4;
                this.f = str5;
                this.g = l2;
                this.f3133h = map;
                this.f3134i = map2;
            }

            public final Map a() {
                return this.f3133h;
            }

            public final String b() {
                return this.d;
            }

            public final String c() {
                return this.e;
            }

            public final Map d() {
                return this.f3134i;
            }

            public final Long e() {
                return this.c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0446a)) {
                    return false;
                }
                C0446a c0446a = (C0446a) obj;
                return Intrinsics.b(this.a, c0446a.a) && Intrinsics.b(this.b, c0446a.b) && Intrinsics.b(this.c, c0446a.c) && Intrinsics.b(this.d, c0446a.d) && Intrinsics.b(this.e, c0446a.e) && Intrinsics.b(this.f, c0446a.f) && Intrinsics.b(this.g, c0446a.g) && Intrinsics.b(this.f3133h, c0446a.f3133h) && Intrinsics.b(this.f3134i, c0446a.f3134i);
            }

            public final Long f() {
                return this.g;
            }

            public final String g() {
                return this.b;
            }

            public final String h() {
                return this.f;
            }

            public int hashCode() {
                String str = this.a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.b;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Long l = this.c;
                int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
                String str3 = this.d;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.e;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                Long l2 = this.g;
                int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
                Map map = this.f3133h;
                int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
                Map map2 = this.f3134i;
                return iHashCode8 + (map2 != null ? map2.hashCode() : 0);
            }

            public final String i() {
                return this.a;
            }

            public String toString() {
                return super.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class b extends V {
            private final String a;
            private final String b;
            private final String c;
            private final Double d;
            private final String e;
            private final String f;
            private final String g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final String f3135h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private final Map f3136i;
            private final Map j;

            public b(String str, String str2, String str3, Double d, String str4, String str5, String str6, String str7, Map map, Map map2) {
                super(null);
                this.a = str;
                this.b = str2;
                this.c = str3;
                this.d = d;
                this.e = str4;
                this.f = str5;
                this.g = str6;
                this.f3135h = str7;
                this.f3136i = map;
                this.j = map2;
            }

            public final String a() {
                return this.f3135h;
            }

            public final Map b() {
                return this.f3136i;
            }

            public final String c() {
                return this.e;
            }

            public final String d() {
                return this.g;
            }

            public final String e() {
                return this.c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.b(this.a, bVar.a) && Intrinsics.b(this.b, bVar.b) && Intrinsics.b(this.c, bVar.c) && Intrinsics.b(this.d, bVar.d) && Intrinsics.b(this.e, bVar.e) && Intrinsics.b(this.f, bVar.f) && Intrinsics.b(this.g, bVar.g) && Intrinsics.b(this.f3135h, bVar.f3135h) && Intrinsics.b(this.f3136i, bVar.f3136i) && Intrinsics.b(this.j, bVar.j);
            }

            public final String f() {
                return this.f;
            }

            public final Map g() {
                return this.j;
            }

            public final String h() {
                return this.a;
            }

            public int hashCode() {
                String str = this.a;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.b;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.c;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Double d = this.d;
                int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
                String str4 = this.e;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.g;
                int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.f3135h;
                int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
                Map map = this.f3136i;
                int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
                Map map2 = this.j;
                return iHashCode9 + (map2 != null ? map2.hashCode() : 0);
            }

            public final String i() {
                return this.b;
            }

            public final Double j() {
                return this.d;
            }

            public String toString() {
                return super.toString();
            }
        }

        public /* synthetic */ V(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private V() {
        }
    }

    public final boolean a(InterfaceC3083d interfaceC3083d) {
        this.c.add(interfaceC3083d);
        return V();
    }

    public final boolean a(W w2) {
        this.d.add(w2);
        return V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(C3082c c3082c) {
        Object objH;
        for (InterfaceC3083d interfaceC3083d : this.c) {
            try {
                px8 px8Var = Result.Companion;
                interfaceC3083d.a(c3082c);
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result.m809exceptionOrNullimpl(objH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(V v2) {
        Object objH;
        for (W w2 : this.d) {
            try {
                px8 px8Var = Result.Companion;
                w2.a(v2);
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result.m809exceptionOrNullimpl(objH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(Class cls) {
        return cls != null && d.y(cls.getName(), j.c(), false);
    }

    public final void b(InterfaceC3083d interfaceC3083d) {
        this.c.remove(interfaceC3083d);
        V();
    }

    public final void b(W w2) {
        this.d.remove(w2);
        V();
    }
}
