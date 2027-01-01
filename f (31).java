package io.bidmachine.analytics.internal.I;

import defpackage.b46;
import defpackage.ns1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f {
    public static final d g = new d(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final f f3120h = new f(a.a, b.a, c.a);
    private final Function0 a;
    private final Function0 b;
    private final Function0 c;
    private final Lazy d = kotlin.a.b(new g());
    private final Lazy e = kotlin.a.b(new C0423f());
    private final Lazy f = kotlin.a.b(new e());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            pa2 pa2Var = ow2.a;
            return b46.a;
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
        public final ns1 invoke() {
            pa2 pa2Var = ow2.a;
            return u82.b;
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
        public final ns1 invoke() {
            return ow2.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends Lambda implements Function0 {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            return (ns1) f.this.c.invoke();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.I.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0423f extends Lambda implements Function0 {
        public C0423f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            return (ns1) f.this.b.invoke();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function0 {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            return (ns1) f.this.a.invoke();
        }
    }

    public f(Function0 function0, Function0 function1, Function0 function2) {
        this.a = function0;
        this.b = function1;
        this.c = function2;
    }

    public final ns1 b() {
        return (ns1) this.f.getValue();
    }

    public final ns1 c() {
        return (ns1) this.e.getValue();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a() {
            return f.f3120h;
        }

        private d() {
        }
    }
}
