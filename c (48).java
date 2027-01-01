package io.bidmachine.analytics.internal.t;

import android.content.Context;
import io.bidmachine.analytics.ReaderConfig;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c extends io.bidmachine.analytics.internal.r.a {
    public static final b k = new b(null);
    private final io.bidmachine.analytics.internal.p002a.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Function1 f3143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f3144i;
    private final Lazy j;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke(e eVar) {
            return new d(eVar, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.t.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0454c extends Lambda implements Function0 {
        public C0454c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke() {
            return (d) c.this.f3143h.invoke(c.this.e());
        }
    }

    public c(io.bidmachine.analytics.internal.p002a.a aVar, Function1 function1) {
        this.g = aVar;
        this.f3143h = function1;
        this.f3144i = "alog";
        this.j = kotlin.a.b(new C0454c());
    }

    private final d d() {
        return (d) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e e() {
        return this.g.d().b();
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.p009h.d
    /* JADX INFO: renamed from: a */
    public void b(io.bidmachine.analytics.internal.r.a.C0450a c0450a) {
        super.b(c0450a);
        d().a(c0450a);
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.p009h.d
    public void f(Context context) {
        d().b();
        super.f(context);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public String a() {
        return this.f3144i;
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.p009h.d
    public void e(Context context) {
        super.e(context);
        d().a();
    }

    @Override // io.bidmachine.analytics.internal.r.a
    public Object a(ReaderConfig.Rule rule, Continuation continuation) {
        return d().a(rule);
    }

    public /* synthetic */ c(io.bidmachine.analytics.internal.p002a.a aVar, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i2 & 2) != 0 ? a.a : function1);
    }
}
