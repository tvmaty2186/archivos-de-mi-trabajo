package io.bidmachine.analytics.internal.q;

import defpackage.cd1;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.hd1;
import defpackage.ij6;
import defpackage.l2c;
import defpackage.nz;
import defpackage.oz;
import defpackage.pn3;
import defpackage.px8;
import defpackage.xla;
import defpackage.y02;
import io.bidmachine.analytics.internal.I.c;
import io.bidmachine.analytics.internal.I.e;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.p002a.f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.d;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    private final io.bidmachine.analytics.internal.J.b a;
    private volatile boolean b;
    private B0 c;
    private final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    private final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    private final e f;
    private final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f3137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Map f3138i;
    private final Lazy j;
    private final Lazy k;
    private final Object l;
    private final Lazy m;
    private final Lazy n;
    private final Lazy o;
    public static final z0 p = new z0(null);
    private static final Lazy q = kotlin.a.b(C3113e.a);
    private static final Lazy r = kotlin.a.b(C3115f.a);
    private static final Lazy s = kotlin.a.b(C3117g.a);
    private static final Lazy t = kotlin.a.b(C3132n0.a);
    private static final Lazy u = kotlin.a.b(C3116f0.a);
    private static final Lazy v = kotlin.a.b(C3110c0.a);
    private static final Lazy w = kotlin.a.b(p0.a);
    private static final Lazy x = kotlin.a.b(q0.a);
    private static final Lazy y = kotlin.a.b(C3118g0.a);
    private static final Lazy z = kotlin.a.b(C3134o0.a);
    private static final Lazy A = kotlin.a.b(C3120h0.a);
    private static final Lazy B = kotlin.a.b(C3114e0.a);
    private static final Lazy C = kotlin.a.b(C3130m0.a);
    private static final Lazy D = kotlin.a.b(C3128l0.a);
    private static final Lazy E = kotlin.a.b(C3122i0.a);
    private static final Lazy F = kotlin.a.b(C3112d0.a);
    private static final Lazy G = kotlin.a.b(C3126k0.a);
    private static final Lazy H = kotlin.a.b(C3124j0.a);
    private static final Lazy I = kotlin.a.b(F.a);
    private static final Lazy J = kotlin.a.b(C3140u.a);
    private static final Lazy K = kotlin.a.b(G.a);
    private static final Lazy L = kotlin.a.b(C3143x.a);
    private static final Lazy M = kotlin.a.b(P.a);
    private static final Lazy N = kotlin.a.b(Q.a);
    private static final Lazy O = kotlin.a.b(Y.a);
    private static final Lazy P = kotlin.a.b(T.a);
    private static final Lazy Q = kotlin.a.b(C3144y.a);
    private static final Lazy R = kotlin.a.b(C3145z.a);
    private static final Lazy S = kotlin.a.b(C3141v.a);
    private static final Lazy T = kotlin.a.b(D.a);
    private static final Lazy U = kotlin.a.b(C3142w.a);
    private static final Lazy V = kotlin.a.b(C3107a0.a);
    private static final Lazy W = kotlin.a.b(R.a);
    private static final Lazy X = kotlin.a.b(H.a);
    private static final Lazy Y = kotlin.a.b(O.a);
    private static final Lazy Z = kotlin.a.b(C.a);
    private static final Lazy a0 = kotlin.a.b(Z.a);
    private static final Lazy b0 = kotlin.a.b(A.a);
    private static final Lazy c0 = kotlin.a.b(W.a);
    private static final Lazy d0 = kotlin.a.b(K.a);
    private static final Lazy e0 = kotlin.a.b(E.a);
    private static final Lazy f0 = kotlin.a.b(X.a);
    private static final Lazy g0 = kotlin.a.b(M.a);
    private static final Lazy h0 = kotlin.a.b(N.a);
    private static final Lazy i0 = kotlin.a.b(V.a);
    private static final Lazy j0 = kotlin.a.b(I.a);
    private static final Lazy k0 = kotlin.a.b(J.a);
    private static final Lazy l0 = kotlin.a.b(U.a);
    private static final Lazy m0 = kotlin.a.b(B.a);
    private static final Lazy n0 = kotlin.a.b(S.a);
    private static final Lazy o0 = kotlin.a.b(L.a);
    private static final Lazy p0 = kotlin.a.b(C3139t.a);
    private static final Lazy q0 = kotlin.a.b(C3138s.a);
    private static final Lazy r0 = kotlin.a.b(x0.a);
    private static final Lazy s0 = kotlin.a.b(y0.a);
    private static final Lazy t0 = kotlin.a.b(w0.a);
    private static final Lazy u0 = kotlin.a.b(C3111d.a);
    private static final Lazy v0 = kotlin.a.b(C3131n.a);
    private static final Lazy w0 = kotlin.a.b(C3137r.a);
    private static final Lazy x0 = kotlin.a.b(C3125k.a);
    private static final Lazy y0 = kotlin.a.b(C3127l.a);
    private static final Lazy z0 = kotlin.a.b(C3135p.a);
    private static final Lazy A0 = kotlin.a.b(C3129m.a);
    private static final Lazy B0 = kotlin.a.b(C3121i.a);
    private static final Lazy C0 = kotlin.a.b(C3136q.a);
    private static final Lazy D0 = kotlin.a.b(C3119h.a);
    private static final Lazy E0 = kotlin.a.b(C3123j.a);
    private static final Lazy F0 = kotlin.a.b(C3133o.a);
    private static final Lazy G0 = kotlin.a.b(s0.a);
    private static final Lazy H0 = kotlin.a.b(t0.a);
    private static final Lazy I0 = kotlin.a.b(r0.a);
    private static final Lazy J0 = kotlin.a.b(C3108b0.a);
    private static final Lazy K0 = kotlin.a.b(u0.a);
    private static final Lazy L0 = kotlin.a.b(v0.a);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class A extends Lambda implements Function0 {
        public static final A a = new A();

        public A() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lNXYoNmc1B3XwBXYf5Wa");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface A0 {

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class a implements A0 {
            private final C3106a a;

            public a(C3106a c3106a) {
                this.a = c3106a;
            }

            public final C3106a a() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.b(this.a, ((a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return super.toString();
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$A0$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0448b implements A0 {
            private final E0 a;

            public C0448b(E0 e0) {
                this.a = e0;
            }

            public final E0 a() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0448b) && Intrinsics.b(this.a, ((C0448b) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return super.toString();
            }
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
            return g.b("EGdhR2XlNXYoNmc1B3XwBXYf5Wa=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class B0 {
        private final List a;
        private final Class b;
        private final Object c;

        public B0(List list, Class cls, Object obj) {
            this.a = list;
            this.b = cls;
            this.c = obj;
        }

        public final List a() {
            return this.a;
        }

        public final Object b() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof B0)) {
                return false;
            }
            B0 b0 = (B0) obj;
            return Intrinsics.b(this.a, b0.a) && Intrinsics.b(this.b, b0.b) && Intrinsics.b(this.c, b0.c);
        }

        public int hashCode() {
            return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        public String toString() {
            return super.toString();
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
            return g.b("l1WYu9VZnF2ajFGc");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class C0 implements InvocationHandler {
        public C0() {
        }

        private final Object a(Object obj, Method method, Object[] objArr) {
            Object objB;
            A0 a0G;
            if (Intrinsics.b(method.getDeclaringClass(), Object.class)) {
                String name = method.getName();
                z0 z0Var = b.p;
                if (Intrinsics.b(name, z0Var.Z())) {
                    return Boolean.valueOf(obj == (objArr != null ? oz.B(0, objArr) : null));
                }
                if (Intrinsics.b(name, z0Var.m0())) {
                    return Integer.valueOf(System.identityHashCode(obj));
                }
                if (Intrinsics.b(name, z0Var.n0())) {
                    return String.valueOf(System.identityHashCode(obj));
                }
                return null;
            }
            int length = method.getParameterTypes().length;
            if ((length != 1 && length != 2) || objArr == null || (objB = oz.B(0, objArr)) == null || !b.this.b((Class) objB.getClass()) || (a0G = b.this.g(objB)) == null || !b.this.f3137h.add(objB)) {
                return null;
            }
            b.this.a(a0G);
            return null;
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
    public static final class D extends Lambda implements Function0 {
        public static final D a = new D();

        public D() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YpJHc=");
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
            return g.b("AdjVHZvJHc==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class E0 {
        private final String a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;
        private final String f;
        private final String g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f3139h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Map f3140i;

        public E0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
            this.f3139h = str8;
            this.f3140i = map;
        }

        public final String a() {
            return this.e;
        }

        public final Map b() {
            return this.f3140i;
        }

        public final String c() {
            return this.d;
        }

        public final String d() {
            return this.b;
        }

        public final String e() {
            return this.f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof E0)) {
                return false;
            }
            E0 e0 = (E0) obj;
            return Intrinsics.b(this.a, e0.a) && Intrinsics.b(this.b, e0.b) && Intrinsics.b(this.c, e0.c) && Intrinsics.b(this.d, e0.d) && Intrinsics.b(this.e, e0.e) && Intrinsics.b(this.f, e0.f) && Intrinsics.b(this.g, e0.g) && Intrinsics.b(this.f3139h, e0.f3139h) && Intrinsics.b(this.f3140i, e0.f3140i);
        }

        public final String f() {
            return this.c;
        }

        public final String g() {
            return this.g;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.d;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.e;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.g;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.f3139h;
            return this.f3140i.hashCode() + ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31);
        }

        public String toString() {
            return super.toString();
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
            return g.b("AZp9FdjVHZvJHc==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface F0 {
        void a(E0 e0);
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
            return g.b("MHZp9FdjVHZvJHc=");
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
            return g.b("lBXe09FdjVHZvJHc");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum H0 {
        AD_REVENUE,
        MANUAL_PURCHASE_VALIDATION,
        PURCHASE_VALIDATE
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
            return g.b("Qelt2XjlGbiVHc==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public /* synthetic */ class I0 {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[H0.values().length];
            try {
                iArr[H0.AD_REVENUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H0.MANUAL_PURCHASE_VALIDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H0.PURCHASE_VALIDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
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
            return g.b("5V2ajlGbiVHc");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class J0 extends Lambda implements Function0 {
        public J0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke() {
            return b.this.f.a(b.p.b());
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
            return g.b("U2chh2YyVHc=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class K0 extends Lambda implements Function1 {
        public K0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(b.this.c(obj));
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
            return g.b("zxWahRXZk9Fbh52bpRXakRWYfV2chh2YyVHc");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class L0 extends Lambda implements Function0 {
        public L0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(b.this.l != null);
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
            return g.b("QY0FGZfV2chh2YyVHc==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class M0 extends Lambda implements Function0 {
        public M0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke() {
            return b.this.f.a(b.p.c());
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
            return g.b("hRXYkV2chh2YyVHc");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class N0 extends Lambda implements Function0 {
        public N0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            Object objA;
            b bVar = b.this;
            try {
                Object obj = bVar.l;
                if (obj == null || (objA = e.a(bVar.f, obj, b.p.k0(), (List) null, 4, (Object) null)) == null) {
                    return null;
                }
                return objA.toString();
            } catch (Throwable unused) {
                return null;
            }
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
            return g.b("QZtlGdfV2chh2YyVHc==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class O0 extends Lambda implements Function0 {
        public O0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke() {
            String strY0 = b.this.y0();
            if (strY0 == null) {
                return null;
            }
            int i2 = 0;
            List listD0 = StringsKt.d0(strY0, new char[]{' '}, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                hd1.s(StringsKt.d0((String) it.next(), new char[]{':'}, 6), arrayList);
            }
            ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                arrayList2.add(StringsKt.x0((String) obj).toString());
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                if (!StringsKt.V((String) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            f.a aVar = f.d;
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                f fVarA = aVar.a((String) obj3);
                if (fVarA != null) {
                    return fVarA;
                }
            }
            return null;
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
            return g.b("4WZr9GdfV2chh2YyVHc=");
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
            return g.b("gblt2bUV2chh2YyVHc==");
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
            return g.b("QZwlHdfV2chh2YyVHc==");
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
        public final String invoke() {
            return g.b("hRXYk9FdwlWZjVmc");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class T extends Lambda implements Function0 {
        public static final T a = new T();

        public T() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZ15WZ2Vmc==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class U extends Lambda implements Function0 {
        public static final U a = new U();

        public U() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("EGdhR2Xnl2c=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class V extends Lambda implements Function0 {
        public static final V a = new V();

        public V() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lJXd0Fmbnl2c");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class W extends Lambda implements Function0 {
        public static final W a = new W();

        public W() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lJWayN2ciV3c");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class X extends Lambda implements Function0 {
        public static final X a = new X();

        public X() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("4WZr9Gd=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Y extends Lambda implements Function0 {
        public static final Y a = new Y();

        public Y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QWaf52bpR3YhNnbhJHd=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Z extends Lambda implements Function0 {
        public static final Z a = new Z();

        public Z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2chh2YyVHcwBXYul2ajFmc0RmbhVGdhRWasFmd=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3106a {
        private final String a;
        private final String b;
        private final String c;
        private final Double d;
        private final Map e;

        public C3106a(String str, String str2, String str3, Double d, Map map) {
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
            if (!(obj instanceof C3106a)) {
                return false;
            }
            C3106a c3106a = (C3106a) obj;
            return Intrinsics.b(this.a, c3106a.a) && Intrinsics.b(this.b, c3106a.b) && Intrinsics.b(this.c, c3106a.c) && Intrinsics.b(this.d, c3106a.d) && Intrinsics.b(this.e, c3106a.e);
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

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3107a0 extends Lambda implements Function0 {
        public static final C3107a0 a = new C3107a0();

        public C3107a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("kVGdhRWasFmd");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0449b {
        void a(C3106a c3106a);
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3108b0 extends Lambda implements Function0 {
        public static final C3108b0 a = new C3108b0();

        public C3108b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            z0 z0Var = b.p;
            return oz.Q(new String[]{z0Var.J(), z0Var.S(), z0Var.F(), z0Var.M(), z0Var.A(), z0Var.w()});
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3110c0 extends Lambda implements Function0 {
        public static final C3110c0 a = new C3110c0();

        public C3110c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("zxWY1FXZ");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3111d extends Lambda implements Function0 {
        public static final C3111d a = new C3111d();

        public C3111d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("4icllHbmNHcwFmLt92Y=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3112d0 extends Lambda implements Function0 {
        public static final C3112d0 a = new C3112d0();

        public C3112d0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("k3YuVmcyV3Q0V2Z=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3113e extends Lambda implements Function0 {
        public static final C3113e a = new C3113e();

        public C3113e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("EGdhRUZ15WZ2VmUkFkRB5icllHbmNHcwFmLt92Y=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3114e0 extends Lambda implements Function0 {
        public static final C3114e0 a = new C3114e0();

        public C3114e0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZk92Q3EjM082cJl3YuVmcyV3Q0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3115f extends Lambda implements Function0 {
        public static final C3115f a = new C3115f();

        public C3115f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("wcslWY0VGRlNXYoNmc1BlRB5icllHbmNHcwFmLt92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3116f0 extends Lambda implements Function0 {
        public static final C3116f0 a = new C3116f0();

        public C3116f0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YuFGdz5WS0V2Z=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3117g extends Lambda implements Function0 {
        public static final C3117g a = new C3117g();

        public C3117g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("IWaMJXZ5xmRzBHcB5icllHbmNHcwFmLt92Y=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3118g0 extends Lambda implements Function0 {
        public static final C3118g0 a = new C3118g0();

        public C3118g0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("way92d0VmTu9Wa0FWakVWT0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3119h extends Lambda implements Function0 {
        public static final C3119h a = new C3119h();

        public C3119h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("IXZwBXYydVZy9GdzlXZLZUQ=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3120h0 extends Lambda implements Function0 {
        public static final C3120h0 a = new C3120h0();

        public C3120h0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("way92d0VmTu9Wa0FmepRXZu9WT0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3121i extends Lambda implements Function0 {
        public static final C3121i a = new C3121i();

        public C3121i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("hRXYEVWduVmdlJFZBZUQ");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3122i0 extends Lambda implements Function0 {
        public static final C3122i0 a = new C3122i0();

        public C3122i0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YpJHU0V2Z=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3123j extends Lambda implements Function0 {
        public static final C3123j a = new C3123j();

        public C3123j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("ilGTyVWesZ0cwBXQ");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3124j0 extends Lambda implements Function0 {
        public static final C3124j0 a = new C3124j0();

        public C3124j0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("klEdjVHZvJHU0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3125k extends Lambda implements Function0 {
        public static final C3125k a = new C3125k();

        public C3125k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QM05WZu9Gct92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$k0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3126k0 extends Lambda implements Function0 {
        public static final C3126k0 a = new C3126k0();

        public C3126k0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gblt2bUV2chh2YyVHU0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3127l extends Lambda implements Function0 {
        public static final C3127l a = new C3127l();

        public C3127l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AN05WZu9Gct92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$l0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3128l0 extends Lambda implements Function0 {
        public static final C3128l0 a = new C3128l0();

        public C3128l0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("lBXeUV2chh2YyVHU0V2Z");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3129m extends Lambda implements Function0 {
        public static final C3129m a = new C3129m();

        public C3129m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("Qew92Y==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$m0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3130m0 extends Lambda implements Function0 {
        public static final C3130m0 a = new C3130m0();

        public C3130m0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZ15WZ2VmU0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3131n extends Lambda implements Function0 {
        public static final C3131n a = new C3131n();

        public C3131n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QHb1FmZlRWew92Y=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$n0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3132n0 extends Lambda implements Function0 {
        public static final C3132n0 a = new C3132n0();

        public C3132n0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gbvl2cyVmVrR2U0V2Z==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3133o extends Lambda implements Function0 {
        public static final C3133o a = new C3133o();

        public C3133o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZ==");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$o0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3134o0 extends Lambda implements Function0 {
        public static final C3134o0 a = new C3134o0();

        public C3134o0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UWdsFmV0V2Z=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3135p extends Lambda implements Function0 {
        public static final C3135p a = new C3135p();

        public C3135p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("zxWY1FXZ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class p0 extends Lambda implements Function0 {
        public static final p0 a = new p0();

        public p0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UGZvNEazFGa=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3136q extends Lambda implements Function0 {
        public static final C3136q a = new C3136q();

        public C3136q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UGZvNEazFGa=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class q0 extends Lambda implements Function0 {
        public static final q0 a = new q0();

        public q0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("cmbpJHdT9Gd=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3137r extends Lambda implements Function0 {
        public static final C3137r a = new C3137r();

        public C3137r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("cmbpJHdT9Gd=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class r0 extends Lambda implements Function0 {
        public static final r0 a = new r0();

        public r0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            z0 z0Var = b.p;
            return oz.Q(new String[]{z0Var.H(), z0Var.Q(), z0Var.w(), z0Var.B(), z0Var.U()});
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3138s extends Lambda implements Function0 {
        public static final C3138s a = new C3138s();

        public C3138s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("klEdjVHZvJHc");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class s0 extends Lambda implements Function0 {
        public static final s0 a = new s0();

        public s0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            z0 z0Var = b.p;
            return oz.Q(new String[]{z0Var.C(), z0Var.D(), z0Var.r(), z0Var.u(), z0Var.M(), z0Var.V(), z0Var.Q(), z0Var.v(), z0Var.w(), z0Var.s(), z0Var.A(), z0Var.X(), z0Var.O(), z0Var.E(), z0Var.L(), z0Var.z()});
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3139t extends Lambda implements Function0 {
        public static final C3139t a = new C3139t();

        public C3139t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("gblt2bUV2chh2YyVHc==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class t0 extends Lambda implements Function0 {
        public static final t0 a = new t0();

        public t0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            z0 z0Var = b.p;
            return oz.Q(new String[]{z0Var.W(), z0Var.u(), z0Var.x(), z0Var.T()});
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3140u extends Lambda implements Function0 {
        public static final C3140u a = new C3140u();

        public C3140u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("AZp9FduVGdu92YfZWY==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class u0 extends Lambda implements Function0 {
        public static final u0 a = new u0();

        public u0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set invoke() {
            z0 z0Var = b.p;
            return oz.Q(new String[]{z0Var.X(), z0Var.V(), z0Var.O(), z0Var.E(), z0Var.C(), z0Var.D(), z0Var.M(), z0Var.r()});
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3141v extends Lambda implements Function0 {
        public static final C3141v a = new C3141v();

        public C3141v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("k3YuVmcyV3YfZWY=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class v0 extends Lambda implements Function0 {
        public static final v0 a = new v0();

        public v0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            f fVar = new f(6, 15, 1);
            z0 z0Var = b.p;
            return kotlin.collections.b.h(new Pair(fVar, cd1.i(z0Var.k(), z0Var.o(), z0Var.d0())), new Pair(new f(6, 15, 2), cd1.i(z0Var.o(), z0Var.h(), z0Var.i(), z0Var.j0())), new Pair(new f(6, 15, 3), cd1.i(z0Var.o(), z0Var.h(), z0Var.i(), z0Var.j0())), new Pair(new f(6, 16, 0), cd1.i(z0Var.m(), z0Var.o(), z0Var.e0())), new Pair(new f(6, 16, 1), cd1.i(z0Var.o(), z0Var.k(), z0Var.e0())), new Pair(new f(6, 16, 2), cd1.i(z0Var.o(), z0Var.k(), z0Var.e0())), new Pair(new f(6, 17, 0), cd1.i(z0Var.j(), z0Var.o(), z0Var.f())), new Pair(new f(6, 17, 1), cd1.i(z0Var.o(), z0Var.j(), z0Var.e0())), new Pair(new f(6, 17, 2), cd1.i(z0Var.n(), z0Var.o(), z0Var.j0())), new Pair(new f(6, 17, 3), cd1.i(z0Var.n(), z0Var.n(), z0Var.e0())), new Pair(new f(6, 17, 4), cd1.i(z0Var.j(), z0Var.m(), z0Var.d0())), new Pair(new f(6, 17, 5), cd1.i(z0Var.j(), z0Var.k(), z0Var.d0())), new Pair(new f(6, 17, 6), cd1.i(z0Var.j(), z0Var.k(), z0Var.d0())), new Pair(new f(6, 18, 0), cd1.i(z0Var.k(), z0Var.m(), z0Var.d0())), new Pair(new f(6, 18, 1), cd1.i(z0Var.k(), z0Var.k(), z0Var.d0())), new Pair(new f(7, 0, 0), cd1.i(z0Var.e(), z0Var.g(), z0Var.l())));
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3142w extends Lambda implements Function0 {
        public static final C3142w a = new C3142w();

        public C3142w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2YpJHcfZWY=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class w0 extends Lambda implements Function0 {
        public static final w0 a = new w0();

        public w0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("FVlTFZVRSRUQ");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3143x extends Lambda implements Function0 {
        public static final C3143x a = new C3143x();

        public C3143x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("U2chh2YyVHcfZWY=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class x0 extends Lambda implements Function0 {
        public static final x0 a = new x0();

        public x0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("40TJRVQElETBZ1XFNVQINkUVB1XMFUVOFUT=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3144y extends Lambda implements Function0 {
        public static final C3144y a = new C3144y();

        public C3144y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("QZ15WZ2VmcfZWY==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class y0 extends Lambda implements Function0 {
        public static final y0 a = new y0();

        public y0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("UEVBRUSMFkVfV0UBh0QSVFU=");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3145z extends Lambda implements Function0 {
        public static final C3145z a = new C3145z();

        public C3145z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return g.b("k3YuVmcyV3Y=");
        }
    }

    public b(io.bidmachine.analytics.internal.J.b bVar) {
        Object objA;
        this.a = bVar;
        e eVar = new e();
        this.f = eVar;
        this.g = new c(eVar, 0, 0, 0, 14, null);
        this.f3137h = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.f3138i = kotlin.collections.b.d();
        this.j = kotlin.a.b(new J0());
        this.k = kotlin.a.b(new M0());
        try {
            z0 z0Var = p;
            Class clsA = eVar.a(z0Var.d());
            objA = clsA == null ? null : e.a(eVar, clsA, z0Var.c0(), (List) null, 4, (Object) null);
        } catch (Throwable unused) {
        }
        this.l = objA;
        this.m = kotlin.a.b(new L0());
        this.n = kotlin.a.b(new N0());
        this.o = kotlin.a.b(new O0());
    }

    private final synchronized boolean D0() {
        boolean zB0;
        try {
            if (A0()) {
                zB0 = B0();
            } else {
                E0();
                zB0 = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zB0;
    }

    private final Map a(Map map) {
        String string;
        String lowerCase;
        if (map == null) {
            return kotlin.collections.b.d();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && (string = key.toString()) != null && (lowerCase = string.toLowerCase(Locale.ROOT)) != null) {
                String strReplace = lowerCase.replace('-', '_');
                strReplace.getClass();
                z0 z0Var = p;
                if (strReplace.equals(z0Var.M()) ? true : strReplace.equals(z0Var.N())) {
                    linkedHashMap.put(z0Var.M(), value);
                } else if (strReplace.equals(z0Var.C()) ? true : strReplace.equals(z0Var.r())) {
                    linkedHashMap.put(z0Var.C(), value);
                } else if (strReplace.equals(z0Var.D())) {
                    String strA = a(value);
                    if (strA != null) {
                        linkedHashMap.put(z0Var.C(), strA);
                    }
                } else if (strReplace.equals(z0Var.O()) ? true : strReplace.equals(z0Var.E())) {
                    linkedHashMap.put(z0Var.O(), value);
                } else if (strReplace.equals(z0Var.A()) ? true : strReplace.equals(z0Var.t())) {
                    linkedHashMap.put(z0Var.A(), value);
                } else if (strReplace.equals(z0Var.w()) ? true : strReplace.equals(z0Var.s())) {
                    linkedHashMap.put(z0Var.w(), value);
                } else if (strReplace.equals(z0Var.J()) ? true : strReplace.equals(z0Var.K())) {
                    linkedHashMap.put(z0Var.J(), value);
                } else if (strReplace.equals(z0Var.R())) {
                    linkedHashMap.put(z0Var.J(), value);
                    if (value instanceof String) {
                        a(linkedHashMap, (String) value);
                    }
                } else if (strReplace.equals(z0Var.S())) {
                    linkedHashMap.put(z0Var.S(), value);
                } else if (strReplace.equals(z0Var.F()) ? true : strReplace.equals(z0Var.G())) {
                    linkedHashMap.put(z0Var.F(), value);
                } else if (strReplace.equals(z0Var.y())) {
                    if (value instanceof Map) {
                        linkedHashMap.putAll(a((Map) value));
                    }
                } else if (strReplace.equals(z0Var.P())) {
                    if (value instanceof Map) {
                        linkedHashMap.putAll(a((Map) value));
                    }
                } else if (strReplace.equals(z0Var.I()) && (value instanceof Map)) {
                    linkedHashMap.putAll(a((Map) value));
                }
            }
        }
        return linkedHashMap;
    }

    private final A0.C0448b b(G0 g1, Set set, boolean z2) {
        String string;
        String strA;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        Map mapA = a(g1, set, z2);
        if (mapA == null) {
            return null;
        }
        Map mapA2 = a(mapA);
        z0 z0Var = p;
        Object obj = mapA2.get(z0Var.M());
        if (obj == null || (string = obj.toString()) == null) {
            Object obj2 = mapA.get(z0Var.M());
            if (obj2 != null) {
                string = obj2.toString();
            } else {
                Object obj3 = mapA.get(z0Var.N());
                string = obj3 != null ? obj3.toString() : null;
            }
        }
        Object obj4 = mapA2.get(z0Var.C());
        if (obj4 == null || (strA = obj4.toString()) == null) {
            Object obj5 = mapA.get(z0Var.C());
            if (obj5 != null) {
                strA = obj5.toString();
            } else {
                strA = a(mapA.get(z0Var.D()));
                if (strA == null) {
                    Object obj6 = mapA.get(z0Var.r());
                    strA = obj6 != null ? obj6.toString() : null;
                }
            }
        }
        Object obj7 = mapA2.get(z0Var.O());
        if (obj7 == null || (string2 = obj7.toString()) == null) {
            Object obj8 = mapA.get(z0Var.O());
            if (obj8 != null) {
                string2 = obj8.toString();
            } else {
                Object obj9 = mapA.get(z0Var.E());
                string2 = obj9 != null ? obj9.toString() : null;
            }
        }
        Object obj10 = mapA2.get(z0Var.A());
        if (obj10 == null || (string3 = obj10.toString()) == null) {
            Object obj11 = mapA.get(z0Var.A());
            if (obj11 != null) {
                string3 = obj11.toString();
            } else {
                Object obj12 = mapA.get(z0Var.v());
                string3 = obj12 != null ? obj12.toString() : null;
            }
        }
        Object obj13 = mapA2.get(z0Var.w());
        if (obj13 == null || (string4 = obj13.toString()) == null) {
            Object obj14 = mapA.get(z0Var.w());
            if (obj14 != null) {
                string4 = obj14.toString();
            } else {
                Object obj15 = mapA.get(z0Var.s());
                string4 = obj15 != null ? obj15.toString() : null;
            }
        }
        Object obj16 = mapA2.get(z0Var.J());
        if (obj16 == null || (string5 = obj16.toString()) == null) {
            Object obj17 = mapA.get(z0Var.J());
            string5 = obj17 != null ? obj17.toString() : null;
        }
        Object obj18 = mapA2.get(z0Var.S());
        if (obj18 == null || (string6 = obj18.toString()) == null) {
            Object obj19 = mapA.get(z0Var.S());
            string6 = obj19 != null ? obj19.toString() : null;
        }
        Object obj20 = mapA2.get(z0Var.F());
        if (obj20 == null || (string8 = obj20.toString()) == null) {
            Object obj21 = mapA.get(z0Var.F());
            string7 = obj21 != null ? obj21.toString() : null;
        } else {
            string7 = string8;
        }
        return new A0.C0448b(new E0(string, strA, string2, string3, string4, string5, string6, string7, mapA));
    }

    private final Map c(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            linkedHashMap.put(String.valueOf(key), entry.getValue());
        }
        return linkedHashMap;
    }

    private final A0.a d(Object obj) {
        String str;
        String string;
        C3109c c3109cI = i(obj);
        Object objA = c3109cI.a();
        if (objA == null) {
            return null;
        }
        e eVar = this.f;
        z0 z0Var = p;
        Object objA2 = e.a(eVar, objA, z0Var.d0(), (List) null, 4, (Object) null);
        if (objA2 != null) {
            Object objA3 = e.a(this.f, objA2, z0Var.l0(), (List) null, 4, (Object) null);
            if (objA3 == null || (string = objA3.toString()) == null) {
                string = objA2.toString();
            }
            str = string;
        } else {
            str = null;
        }
        Object objA4 = e.a(this.f, objA, z0Var.e0(), (List) null, 4, (Object) null);
        String string2 = objA4 != null ? objA4.toString() : null;
        Object objA5 = e.a(this.f, objA, z0Var.b0(), (List) null, 4, (Object) null);
        String string3 = objA5 != null ? objA5.toString() : null;
        Object objA6 = e.a(this.f, objA, z0Var.j0(), (List) null, 4, (Object) null);
        Number number = objA6 instanceof Number ? (Number) objA6 : null;
        Double dValueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        Map mapB = c3109cI.b();
        if (mapB == null) {
            mapB = kotlin.collections.b.d();
        }
        return new A0.a(new C3106a(string2, str, string3, dValueOf, mapB));
    }

    private final A0.C0448b e(Object obj) {
        G0 g0J = j(obj);
        A0.C0448b c0448bA = a(g0J);
        return c0448bA == null ? b(g0J, p.Y(), true) : c0448bA;
    }

    private final A0.C0448b f(Object obj) {
        G0 g0J = j(obj);
        A0.C0448b c0448bB = b(g0J, p.r0(), false);
        return c0448bB == null ? a(g0J) : c0448bB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final A0 g(Object obj) {
        H0 h0H = h(obj);
        int i2 = h0H == null ? -1 : I0.$EnumSwitchMapping$0[h0H.ordinal()];
        if (i2 == -1) {
            return null;
        }
        if (i2 == 1) {
            return d(obj);
        }
        if (i2 == 2) {
            return e(obj);
        }
        if (i2 == 3) {
            return f(obj);
        }
        l2c.g();
        return null;
    }

    private final H0 h(Object obj) {
        String upperCase = obj.toString().toUpperCase(Locale.ROOT);
        z0 z0Var = p;
        if (d.y(upperCase, z0Var.u0(), false)) {
            return H0.MANUAL_PURCHASE_VALIDATION;
        }
        if (d.y(upperCase, z0Var.v0(), false)) {
            return H0.PURCHASE_VALIDATE;
        }
        if (d.y(upperCase, z0Var.t0(), false)) {
            return H0.AD_REVENUE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C3109c i(Object obj) {
        Object obj2;
        C3109c c3109c = new C3109c(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        a(obj, c3109c);
        for (Field field : this.f.b(obj.getClass())) {
            if (!Modifier.isStatic(field.getModifiers())) {
                try {
                    field.setAccessible(true);
                    obj2 = field.get(obj);
                } catch (Throwable unused) {
                    obj2 = null;
                }
                if (obj2 != null) {
                    a(obj2, c3109c);
                }
            }
        }
        return c3109c;
    }

    private final G0 j(Object obj) {
        Object objH;
        Object objM806constructorimpl;
        G0 g1 = new G0(null, null, 0, null, 0, false, 63, null);
        Class clsX0 = x0();
        ArrayDeque arrayDeque = new ArrayDeque();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        arrayDeque.add(new Pair(obj, 0));
        identityHashMap.put(obj, Boolean.TRUE);
        int i2 = 0;
        while (!arrayDeque.isEmpty() && i2 < 600) {
            Pair pair = (Pair) arrayDeque.removeFirst();
            Object objComponent1 = pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            i2++;
            a(objComponent1, g1, clsX0);
            if (iIntValue < 4) {
                c cVar = this.g;
                try {
                    px8 px8Var = Result.Companion;
                    if (objComponent1 instanceof Map) {
                        for (Object obj2 : kotlin.sequences.a.n(kotlin.sequences.a.f(kotlin.sequences.a.m(CollectionsKt.F(((Map) objComponent1).values()), cVar.d)))) {
                            if (!cVar.a(obj2) && obj2 != null && identityHashMap.put(obj2, Boolean.TRUE) == null) {
                                arrayDeque.add(new Pair(obj2, Integer.valueOf(iIntValue + 1)));
                            }
                        }
                    } else if (objComponent1 instanceof Iterable) {
                        for (Object obj3 : kotlin.sequences.a.n(kotlin.sequences.a.f(kotlin.sequences.a.m(new nz((Iterable) objComponent1, 1), cVar.d)))) {
                            if (!cVar.a(obj3) && obj3 != null && identityHashMap.put(obj3, Boolean.TRUE) == null) {
                                arrayDeque.add(new Pair(obj3, Integer.valueOf(iIntValue + 1)));
                            }
                        }
                    } else if (objComponent1 instanceof Object[]) {
                        pn3 pn3Var = new pn3(kotlin.sequences.a.f(kotlin.sequences.a.m(oz.r((Object[]) objComponent1), cVar.d)));
                        while (pn3Var.hasNext()) {
                            Object next = pn3Var.next();
                            if (!cVar.a(next) && next != null && identityHashMap.put(next, Boolean.TRUE) == null) {
                                arrayDeque.add(new Pair(next, Integer.valueOf(iIntValue + 1)));
                            }
                        }
                    } else {
                        for (Field field : cVar.a.b(objComponent1.getClass())) {
                            try {
                                px8 px8Var2 = Result.Companion;
                                objM806constructorimpl = Result.m806constructorimpl(field.get(objComponent1));
                            } catch (Throwable th) {
                                px8 px8Var3 = Result.Companion;
                                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                            }
                            if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                objM806constructorimpl = null;
                            }
                            if (objM806constructorimpl != null && !cVar.a(objM806constructorimpl) && identityHashMap.put(objM806constructorimpl, Boolean.TRUE) == null) {
                                arrayDeque.add(new Pair(objM806constructorimpl, Integer.valueOf(iIntValue + 1)));
                            }
                        }
                    }
                    objH = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    objH = y02.h(th2);
                }
                Result.m809exceptionOrNullimpl(objH);
            }
        }
        return g1;
    }

    private final D0 k(Object obj) {
        List listSplit$default;
        D0 d0B;
        D0 d0B2;
        f fVarZ0 = z0();
        if (fVarZ0 != null) {
            List list = (List) p.s0().get(fVarZ0);
            if (list == null) {
                list = (List) this.f3138i.get(fVarZ0);
            }
            if (list != null && (d0B2 = b(obj, list)) != null) {
                return d0B2;
            }
            String strA = io.bidmachine.analytics.internal.J.b.a(this.a, "af" + fVarZ0, null, 2, null);
            if (strA != null && (listSplit$default = StringsKt__StringsKt.split$default(strA, new String[]{","}, false, 0, 6, null)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listSplit$default) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList != null && (d0B = b(obj, arrayList)) != null) {
                    return d0B;
                }
            }
        }
        return null;
    }

    private final Class w0() {
        return (Class) this.j.getValue();
    }

    private final Class x0() {
        return (Class) this.k.getValue();
    }

    public final boolean A0() {
        return (this.d.isEmpty() && this.e.isEmpty()) ? false : true;
    }

    public final synchronized boolean B0() {
        if (this.b) {
            return true;
        }
        Object obj = this.l;
        if (obj == null) {
            return false;
        }
        this.b = b(obj);
        return this.b;
    }

    public final boolean C0() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final synchronized void E0() {
        Object objM806constructorimpl;
        try {
            B0 b1 = this.c;
            if (b1 != null) {
                try {
                    px8 px8Var = Result.Companion;
                    objM806constructorimpl = Result.m806constructorimpl(Boolean.valueOf(b1.a().remove(b1.b())));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                }
                Result.m805boximpl(objM806constructorimpl);
            }
            this.c = null;
            this.b = false;
            this.f3137h.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final String y0() {
        return (String) this.n.getValue();
    }

    public final f z0() {
        return (f) this.o.getValue();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class G0 {
        private Object a;
        private Map b;
        private int c;
        private Map d;
        private int e;
        private boolean f;

        public /* synthetic */ G0(Object obj, Map map, int i2, Map map2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? null : obj, (i4 & 2) != 0 ? null : map, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? null : map2, (i4 & 16) != 0 ? -1 : i3, (i4 & 32) != 0 ? false : z);
        }

        public final void a(Object obj) {
            this.a = obj;
        }

        public final void b(Map map) {
            this.b = map;
        }

        public final Map c() {
            return this.b;
        }

        public final int d() {
            return this.c;
        }

        public final boolean e() {
            return this.f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof G0)) {
                return false;
            }
            G0 g0 = (G0) obj;
            return Intrinsics.b(this.a, g0.a) && Intrinsics.b(this.b, g0.b) && this.c == g0.c && Intrinsics.b(this.d, g0.d) && this.e == g0.e && this.f == g0.f;
        }

        public final Object f() {
            return this.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [int] */
        /* JADX WARN: Type inference failed for: r4v2, types: [int] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        public int hashCode() {
            Object obj = this.a;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Map map = this.b;
            int iD = ij6.d(this.c, (iHashCode + (map == null ? 0 : map.hashCode())) * 31, 31);
            Map map2 = this.d;
            int iD2 = ij6.d(this.e, (iD + (map2 != null ? map2.hashCode() : 0)) * 31, 31);
            boolean z = this.f;
            ?? r4 = z;
            if (z) {
                r4 = 1;
            }
            return iD2 + r4;
        }

        public String toString() {
            return super.toString();
        }

        public final Map a() {
            return this.d;
        }

        public final void b(int i2) {
            this.c = i2;
        }

        public final void a(Map map) {
            this.d = map;
        }

        public final int b() {
            return this.e;
        }

        public final void a(int i2) {
            this.e = i2;
        }

        public final void a(boolean z) {
            this.f = z;
        }

        public G0(Object obj, Map map, int i2, Map map2, int i3, boolean z) {
            this.a = obj;
            this.b = map;
            this.c = i2;
            this.d = map2;
            this.e = i3;
            this.f = z;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.q.b$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C3109c {
        private Object a;
        private Map b;

        public /* synthetic */ C3109c(Object obj, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : obj, (i2 & 2) != 0 ? null : map);
        }

        public final Object a() {
            return this.a;
        }

        public final Map b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3109c)) {
                return false;
            }
            C3109c c3109c = (C3109c) obj;
            return Intrinsics.b(this.a, c3109c.a) && Intrinsics.b(this.b, c3109c.b);
        }

        public int hashCode() {
            Object obj = this.a;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Map map = this.b;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return super.toString();
        }

        public final void a(Object obj) {
            this.a = obj;
        }

        public final void a(Map map) {
            this.b = map;
        }

        public C3109c(Object obj, Map map) {
            this.a = obj;
            this.b = map;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class z0 {
        public /* synthetic */ z0(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set Y() {
            return (Set) b.J0.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set o0() {
            return (Set) b.I0.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set p0() {
            return (Set) b.G0.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set q0() {
            return (Set) b.H0.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set r0() {
            return (Set) b.K0.getValue();
        }

        public final String A() {
            return (String) b.T.getValue();
        }

        public final String B() {
            return (String) b.e0.getValue();
        }

        public final String C() {
            return (String) b.I.getValue();
        }

        public final String D() {
            return (String) b.K.getValue();
        }

        public final String E() {
            return (String) b.X.getValue();
        }

        public final String F() {
            return (String) b.j0.getValue();
        }

        public final String G() {
            return (String) b.k0.getValue();
        }

        public final String H() {
            return (String) b.d0.getValue();
        }

        public final String I() {
            return (String) b.o0.getValue();
        }

        public final String J() {
            return (String) b.g0.getValue();
        }

        public final String K() {
            return (String) b.h0.getValue();
        }

        public final String L() {
            return (String) b.Y.getValue();
        }

        public final String M() {
            return (String) b.M.getValue();
        }

        public final String N() {
            return (String) b.N.getValue();
        }

        public final String O() {
            return (String) b.W.getValue();
        }

        public final String P() {
            return (String) b.n0.getValue();
        }

        public final String Q() {
            return (String) b.P.getValue();
        }

        public final String R() {
            return (String) b.l0.getValue();
        }

        public final String S() {
            return (String) b.i0.getValue();
        }

        public final String T() {
            return (String) b.c0.getValue();
        }

        public final String U() {
            return (String) b.f0.getValue();
        }

        public final String V() {
            return (String) b.O.getValue();
        }

        public final String W() {
            return (String) b.a0.getValue();
        }

        public final String X() {
            return (String) b.V.getValue();
        }

        public final String Z() {
            return (String) b.v.getValue();
        }

        public final String a() {
            return (String) b.u0.getValue();
        }

        public final String a0() {
            return (String) b.F.getValue();
        }

        public final String b() {
            return (String) b.q.getValue();
        }

        public final String b0() {
            return (String) b.B.getValue();
        }

        public final String c() {
            return (String) b.r.getValue();
        }

        public final String c0() {
            return (String) b.u.getValue();
        }

        public final String d() {
            return (String) b.s.getValue();
        }

        public final String d0() {
            return (String) b.y.getValue();
        }

        public final String e() {
            return (String) b.D0.getValue();
        }

        public final String e0() {
            return (String) b.A.getValue();
        }

        public final String f() {
            return (String) b.B0.getValue();
        }

        public final String f0() {
            return (String) b.E.getValue();
        }

        public final String g() {
            return (String) b.E0.getValue();
        }

        public final String g0() {
            return (String) b.H.getValue();
        }

        public final String h() {
            return (String) b.x0.getValue();
        }

        public final String h0() {
            return (String) b.G.getValue();
        }

        public final String i() {
            return (String) b.y0.getValue();
        }

        public final String i0() {
            return (String) b.D.getValue();
        }

        public final String j() {
            return (String) b.A0.getValue();
        }

        public final String j0() {
            return (String) b.C.getValue();
        }

        public final String k() {
            return (String) b.v0.getValue();
        }

        public final String k0() {
            return (String) b.t.getValue();
        }

        public final String l() {
            return (String) b.F0.getValue();
        }

        public final String l0() {
            return (String) b.z.getValue();
        }

        public final String m() {
            return (String) b.z0.getValue();
        }

        public final String m0() {
            return (String) b.w.getValue();
        }

        public final String n() {
            return (String) b.C0.getValue();
        }

        public final String n0() {
            return (String) b.x.getValue();
        }

        public final String o() {
            return (String) b.w0.getValue();
        }

        public final String p() {
            return (String) b.q0.getValue();
        }

        public final String q() {
            return (String) b.p0.getValue();
        }

        public final String r() {
            return (String) b.J.getValue();
        }

        public final String s() {
            return (String) b.S.getValue();
        }

        public final Map s0() {
            return (Map) b.L0.getValue();
        }

        public final String t() {
            return (String) b.U.getValue();
        }

        public final String t0() {
            return (String) b.t0.getValue();
        }

        public final String u() {
            return (String) b.L.getValue();
        }

        public final String u0() {
            return (String) b.r0.getValue();
        }

        public final String v() {
            return (String) b.Q.getValue();
        }

        public final String v0() {
            return (String) b.s0.getValue();
        }

        public final String w() {
            return (String) b.R.getValue();
        }

        public final String x() {
            return (String) b.b0.getValue();
        }

        public final String y() {
            return (String) b.m0.getValue();
        }

        public final String z() {
            return (String) b.Z.getValue();
        }

        private z0() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class D0 {
        private final Object a;
        private final Field b;
        private final List c;
        private final Class d;
        private final int e;
        private final List f;

        public D0(Object obj, Field field, List list, Class cls, int i2, List list2) {
            this.a = obj;
            this.b = field;
            this.c = list;
            this.d = cls;
            this.e = i2;
            this.f = list2;
        }

        public final List a() {
            return this.f;
        }

        public final Class b() {
            return this.d;
        }

        public final List c() {
            return this.c;
        }

        public final int d() {
            return this.e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof D0)) {
                return false;
            }
            D0 d0 = (D0) obj;
            return Intrinsics.b(this.a, d0.a) && Intrinsics.b(this.b, d0.b) && Intrinsics.b(this.c, d0.c) && Intrinsics.b(this.d, d0.d) && this.e == d0.e && Intrinsics.b(this.f, d0.f);
        }

        public int hashCode() {
            int iD = ij6.d(this.e, (this.d.hashCode() + dv9.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31, 31);
            List list = this.f;
            return iD + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return super.toString();
        }

        public /* synthetic */ D0(Object obj, Field field, List list, Class cls, int i2, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, field, list, cls, i2, (i3 & 32) != 0 ? null : list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(Object obj) {
        return b((Class) (obj != null ? obj.getClass() : null));
    }

    public final void b(Map map) {
        this.f3138i = map;
    }

    public final void b(InterfaceC0449b interfaceC0449b) {
        this.d.remove(interfaceC0449b);
        D0();
    }

    public final void b(F0 f1) {
        this.e.remove(f1);
        D0();
    }

    private final boolean b(Object obj) {
        ArrayList arrayList = new ArrayList();
        D0 d0K = k(obj);
        if (d0K != null) {
            arrayList.add(d0K);
        } else {
            a(obj, arrayList);
        }
        return a((List) arrayList);
    }

    private final D0 b(Object obj, List list) {
        List list2;
        Object next;
        Class clsA;
        int iH = cd1.h(list);
        int i2 = 0;
        Object objA = obj;
        int i3 = 0;
        while (true) {
            e eVar = this.f;
            if (i3 < iH) {
                objA = eVar.a(objA.getClass(), objA, (String) list.get(i3), false);
                if (objA == null) {
                    return null;
                }
                i3++;
            } else {
                Field fieldA = eVar.a((Class) objA.getClass(), (String) CollectionsKt.V(list), false);
                if (fieldA == null || !List.class.isAssignableFrom(fieldA.getType())) {
                    return null;
                }
                try {
                    Object obj2 = fieldA.get(objA);
                    list2 = xla.g(obj2) ? (List) obj2 : null;
                } catch (Throwable unused) {
                }
                if (list2 == null) {
                    return null;
                }
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next != null && c(next)) {
                        break;
                    }
                }
                if (next == null || (clsA = a((Class) next.getClass())) == null || !b(clsA)) {
                    return null;
                }
                if (!list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 != null && clsA.isAssignableFrom(next2.getClass()) && (i2 = i2 + 1) < 0) {
                            cd1.m();
                            throw null;
                        }
                    }
                }
                int i4 = i2;
                if (i4 <= 0) {
                    return null;
                }
                return new D0(objA, fieldA, list2, clsA, i4, null, 32, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(Class cls) {
        return cls != null && d.y(cls.getName(), p.a(), false);
    }

    public final boolean a(InterfaceC0449b interfaceC0449b) {
        this.d.add(interfaceC0449b);
        return D0();
    }

    public final boolean a(F0 f1) {
        this.e.add(f1);
        return D0();
    }

    private final List a(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str.length() != 0) {
            return CollectionsKt.c0(StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null), str2);
        }
        return kotlin.collections.a.b(str2);
    }

    private final void a(Object obj, List list) {
        List list2;
        Object next;
        Class clsA;
        int i2;
        for (Pair pair : this.g.a(obj, ",", new K0())) {
            Object objComponent1 = pair.component1();
            String str = (String) pair.component2();
            for (Field field : this.f.b(objComponent1.getClass())) {
                if (!Modifier.isStatic(field.getModifiers()) && List.class.isAssignableFrom(field.getType())) {
                    try {
                        Object obj2 = field.get(objComponent1);
                        list2 = xla.g(obj2) ? (List) obj2 : null;
                    } catch (Throwable unused) {
                    }
                    if (list2 != null) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (next != null && c(next)) {
                                break;
                            }
                        }
                        if (next != null && (clsA = a((Class) next.getClass())) != null && b(clsA)) {
                            if (list2.isEmpty()) {
                                i2 = 0;
                            } else {
                                int i3 = 0;
                                for (Object obj3 : list2) {
                                    if (obj3 != null && clsA.isAssignableFrom(obj3.getClass()) && (i3 = i3 + 1) < 0) {
                                        cd1.m();
                                        throw null;
                                    }
                                }
                                i2 = i3;
                            }
                            list.add(new D0(objComponent1, field, list2, clsA, i2, a(str, field.getName())));
                        }
                    }
                }
            }
        }
    }

    private final A0.C0448b a(G0 g1) {
        String string;
        String str;
        String strA;
        String str2;
        String string2;
        Object objF = g1.f();
        if (objF == null) {
            return null;
        }
        e eVar = this.f;
        z0 z0Var = p;
        Object objA = e.a(eVar, objF, z0Var.i0(), (List) null, 4, (Object) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mapC = g1.c();
        if (mapC != null) {
            linkedHashMap.putAll(c(mapC));
        }
        linkedHashMap.putAll(a(g1.c()));
        Object objA2 = e.a(this.f, objF, z0Var.f0(), (List) null, 4, (Object) null);
        String string3 = objA2 != null ? objA2.toString() : null;
        Object objA3 = e.a(this.f, objF, z0Var.a0(), (List) null, 4, (Object) null);
        String string4 = objA3 != null ? objA3.toString() : null;
        if (objA != null) {
            Object objA4 = e.a(this.f, objA, z0Var.l0(), (List) null, 4, (Object) null);
            if (objA4 == null || (string2 = objA4.toString()) == null) {
                string2 = objA.toString();
            }
            string = string2;
        } else {
            string = null;
        }
        Object objA5 = e.a(this.f, objF, z0Var.h0(), (List) null, 4, (Object) null);
        if (objA5 == null || (string = objA5.toString()) == null) {
            Object objRemove = linkedHashMap.remove(z0Var.M());
            if (objRemove != null) {
                String string5 = objRemove.toString();
                str = string5;
            } else {
                str = null;
            }
        } else {
            str = string5;
        }
        Object objA6 = e.a(this.f, objF, z0Var.g0(), (List) null, 4, (Object) null);
        if (objA6 == null || (strA = objA6.toString()) == null) {
            strA = a(linkedHashMap.remove(z0Var.C()));
        }
        String str3 = strA;
        if (string != null) {
            str2 = string;
        } else {
            Object objRemove2 = linkedHashMap.remove(z0Var.O());
            if (objRemove2 != null) {
                string = objRemove2.toString();
                str2 = string;
            } else {
                str2 = null;
            }
        }
        if (string3 == null) {
            Object objRemove3 = linkedHashMap.remove(z0Var.A());
            string3 = objRemove3 != null ? objRemove3.toString() : null;
            if (string3 == null) {
                Object objRemove4 = linkedHashMap.remove(z0Var.t());
                string3 = objRemove4 != null ? objRemove4.toString() : null;
            }
        }
        if (string4 == null) {
            Object objRemove5 = linkedHashMap.remove(z0Var.w());
            string4 = objRemove5 != null ? objRemove5.toString() : null;
            if (string4 == null) {
                Object objRemove6 = linkedHashMap.remove(z0Var.s());
                string4 = objRemove6 != null ? objRemove6.toString() : null;
            }
        }
        Object objRemove7 = linkedHashMap.remove(z0Var.J());
        String string6 = objRemove7 != null ? objRemove7.toString() : null;
        Object objRemove8 = linkedHashMap.remove(z0Var.S());
        String string7 = objRemove8 != null ? objRemove8.toString() : null;
        Object objRemove9 = linkedHashMap.remove(z0Var.F());
        return new A0.C0448b(new E0(str, str3, str2, string3, string4, string6, string7, objRemove9 != null ? objRemove9.toString() : null, linkedHashMap));
    }

    private final void a(Map map, String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Throwable unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        z0 z0Var = p;
        String strOptString = jSONObject.optString(z0Var.q(), "");
        if (strOptString.length() <= 0) {
            strOptString = null;
        }
        String strOptString2 = jSONObject.optString(z0Var.p(), "");
        String str2 = strOptString2.length() > 0 ? strOptString2 : null;
        if (strOptString != null && !map.containsKey(z0Var.M())) {
            map.put(z0Var.M(), strOptString);
        }
        if (str2 == null || map.containsKey(z0Var.C())) {
            return;
        }
        map.put(z0Var.C(), str2);
    }

    private final Map a(G0 g1, Set set, boolean z2) {
        Map mapA = g1.a();
        if (mapA == null) {
            return null;
        }
        int iB = g1.b();
        if (iB < 2 && (iB < 1 || !g1.e())) {
            return null;
        }
        int iA = a(mapA, set);
        if (z2 && iA == 0) {
            return null;
        }
        return c(mapA);
    }

    private final void a(Object obj, C3109c c3109c) {
        Object obj2;
        Class clsW0 = w0();
        if (clsW0 != null && b((Class) obj.getClass())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj3 = null;
            for (Field field : this.f.b(obj.getClass())) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        field.setAccessible(true);
                        obj2 = field.get(obj);
                    } catch (Throwable unused) {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        if (clsW0.isInstance(obj2)) {
                            obj3 = obj2;
                        } else if (obj2 instanceof Map) {
                            a(linkedHashMap, (Map) obj2, 255);
                        }
                    }
                }
            }
            if (obj3 == null) {
                return;
            }
            if (c3109c.a() == null) {
                c3109c.a(obj3);
            } else if (c3109c.a() != obj3) {
                return;
            }
            if (c3109c.b() == null && !linkedHashMap.isEmpty()) {
                c3109c.a((Map) linkedHashMap);
            }
        }
    }

    private final void a(Object obj, G0 g1, Class cls) {
        if (obj == null) {
            return;
        }
        if (cls != null && g1.f() == null && cls.isInstance(obj)) {
            g1.a(obj);
        }
        if (obj instanceof String) {
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            if (g1.e() || !p.q0().contains(lowerCase)) {
                return;
            }
            g1.a(true);
            return;
        }
        if (obj instanceof Map) {
            a((Map) obj, g1);
        }
    }

    private final void a(Map map, Map map2, int i2) {
        if (map2.isEmpty() || map.size() >= i2) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str = key instanceof String ? (String) key : null;
            if (str != null && value != null && !map.containsKey(str)) {
                map.put(str, value);
                if (map.size() >= i2) {
                    return;
                }
            }
        }
    }

    private final void a(Map map, G0 g1) {
        String lowerCase;
        String string;
        String lowerCase2;
        String string2;
        if (map.isEmpty()) {
            return;
        }
        if (!g1.e()) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                String str = "";
                if (key == null || (string2 = key.toString()) == null || (lowerCase = string2.toLowerCase(Locale.ROOT)) == null) {
                    lowerCase = "";
                }
                if (value != null && (string = value.toString()) != null && (lowerCase2 = string.toLowerCase(Locale.ROOT)) != null) {
                    str = lowerCase2;
                }
                z0 z0Var = p;
                if (z0Var.q0().contains(lowerCase) || z0Var.q0().contains(str)) {
                    g1.a(true);
                    break;
                }
            }
        }
        if (map.size() <= 256) {
            z0 z0Var2 = p;
            int iA = a(map, z0Var2.p0());
            if (iA > g1.b()) {
                g1.a(iA);
                g1.a(map);
            }
            int iA2 = a(map, z0Var2.o0());
            if (iA2 < 1 || iA2 <= g1.d()) {
                return;
            }
            g1.b(iA2);
            g1.b(map);
        }
    }

    private final String a(Object obj) {
        String string;
        String string2;
        String string3;
        if (obj instanceof Iterable) {
            for (Object obj2 : (Iterable) obj) {
                if (obj2 == null || (string3 = obj2.toString()) == null || string3.length() <= 0) {
                    string3 = null;
                }
                if (string3 != null) {
                    return string3;
                }
            }
        } else if (obj instanceof Object[]) {
            for (Object obj3 : (Object[]) obj) {
                if (obj3 == null || (string2 = obj3.toString()) == null || string2.length() <= 0) {
                    string2 = null;
                }
                if (string2 != null) {
                    return string2;
                }
            }
        } else if (obj != null && (string = obj.toString()) != null && string.length() > 0) {
            return string;
        }
        return null;
    }

    private final int a(Map map, Set set) {
        String string;
        String lowerCase;
        int i2 = 0;
        for (Object obj : map.keySet()) {
            if (obj != null && (string = obj.toString()) != null && (lowerCase = string.toLowerCase(Locale.ROOT)) != null) {
                String strReplace = lowerCase.replace('-', '_');
                strReplace.getClass();
                if (set.contains(strReplace)) {
                    i2++;
                }
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(A0 a1) {
        if (a1 instanceof A0.a) {
            a(((A0.a) a1).a());
        } else if (a1 instanceof A0.C0448b) {
            a(((A0.C0448b) a1).a());
        }
    }

    private final void a(C3106a c3106a) {
        Object objH;
        for (InterfaceC0449b interfaceC0449b : this.d) {
            try {
                px8 px8Var = Result.Companion;
                interfaceC0449b.a(c3106a);
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result.m809exceptionOrNullimpl(objH);
        }
    }

    private final void a(E0 e1) {
        Object objH;
        for (F0 f1 : this.e) {
            try {
                px8 px8Var = Result.Companion;
                f1.a(e1);
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result.m809exceptionOrNullimpl(objH);
        }
    }

    private final Class a(Class cls) {
        for (Class cls2 : this.f.c(cls)) {
            if (b(cls2)) {
                Method[] declaredMethods = cls2.getDeclaredMethods();
                ArrayList arrayList = new ArrayList();
                for (Method method : declaredMethods) {
                    if (Modifier.isAbstract(method.getModifiers()) && Intrinsics.b(method.getReturnType(), Void.TYPE)) {
                        arrayList.add(method);
                    }
                }
                if (arrayList.size() < 2) {
                    continue;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (((Method) obj).getParameterTypes().length == 1) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        if (((Method) obj2).getParameterTypes().length == 2) {
                            arrayList3.add(obj2);
                        }
                    }
                    if (!arrayList2.isEmpty() && !arrayList3.isEmpty()) {
                        int size3 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            Class<?> cls3 = ((Method) obj3).getParameterTypes()[0];
                            if (!cls3.isPrimitive() && b((Class) cls3)) {
                                int size4 = arrayList3.size();
                                int i5 = 0;
                                while (i5 < size4) {
                                    Object obj4 = arrayList3.get(i5);
                                    i5++;
                                    Method method2 = (Method) obj4;
                                    Class<?> cls4 = method2.getParameterTypes()[0];
                                    Class<?> cls5 = method2.getParameterTypes()[1];
                                    if (cls3.equals(cls4) && !cls5.isPrimitive() && b((Class) cls5)) {
                                        return cls2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    private final boolean a(List list) {
        Object obj;
        Object objH;
        f fVarZ0;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iD = ((D0) next).d();
                do {
                    Object next2 = it.next();
                    int iD2 = ((D0) next2).d();
                    if (iD < iD2) {
                        next = next2;
                        iD = iD2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        D0 d1 = (D0) obj;
        if (d1 == null) {
            return false;
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(d1.b().getClassLoader(), new Class[]{d1.b()}, new C0());
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Boolean.valueOf(d1.c().add(objNewProxyInstance)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objH)) {
            objH = bool;
        }
        if (!((Boolean) objH).booleanValue()) {
            return false;
        }
        this.c = new B0(d1.c(), d1.b(), objNewProxyInstance);
        List listA = d1.a();
        if (listA == null || (fVarZ0 = z0()) == null) {
            return true;
        }
        this.a.a("af" + fVarZ0, CollectionsKt.U(listA, ",", null, null, null, 62));
        return true;
    }
}
