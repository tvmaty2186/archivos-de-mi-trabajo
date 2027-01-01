package io.bidmachine.analytics.internal.p002a;

import android.content.Context;
import io.bidmachine.analytics.internal.t.e;
import io.bidmachine.analytics.internal.u.g;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    private final Context a;
    private final Lazy b = kotlin.a.b(b.a);
    private final Lazy c = kotlin.a.b(c.a);
    private final Lazy d = kotlin.a.b(a.a);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.s.b invoke() {
            return new io.bidmachine.analytics.internal.s.b();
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
        public final e invoke() {
            return new e(0, 1, null);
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
        public final g invoke() {
            return new g();
        }
    }

    public d(Context context) {
        this.a = context.getApplicationContext();
    }

    public final io.bidmachine.analytics.internal.s.b a() {
        return (io.bidmachine.analytics.internal.s.b) this.d.getValue();
    }

    public final e b() {
        return (e) this.b.getValue();
    }

    public final g c() {
        return (g) this.c.getValue();
    }
}
