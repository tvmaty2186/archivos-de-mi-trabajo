package io.bidmachine.analytics.internal.p002a;

import android.content.Context;
import defpackage.sca;
import defpackage.w5a;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final Context a;
    private final Lazy b = kotlin.a.b(new b());
    private final Lazy c = kotlin.a.b(new c());
    private final Lazy d = kotlin.a.b(new C0424a());
    private final Lazy e = kotlin.a.b(d.a);

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0424a extends Lambda implements Function0 {
        public C0424a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.p002a.b invoke() {
            return new io.bidmachine.analytics.internal.p002a.b(a.this.c().f());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.p002a.c invoke() {
            return new io.bidmachine.analytics.internal.p002a.c(a.this.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function0 {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.p002a.d invoke() {
            return new io.bidmachine.analytics.internal.p002a.d(a.this.a());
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
        public final w5a invoke() {
            return new w5a();
        }
    }

    public a(Context context) {
        this.a = context.getApplicationContext();
    }

    public final Context a() {
        return this.a;
    }

    public final io.bidmachine.analytics.internal.p002a.b b() {
        return (io.bidmachine.analytics.internal.p002a.b) this.d.getValue();
    }

    public final io.bidmachine.analytics.internal.p002a.c c() {
        return (io.bidmachine.analytics.internal.p002a.c) this.b.getValue();
    }

    public final io.bidmachine.analytics.internal.p002a.d d() {
        return (io.bidmachine.analytics.internal.p002a.d) this.c.getValue();
    }

    public final sca e() {
        return (sca) this.e.getValue();
    }
}
