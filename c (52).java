package io.bidmachine.analytics.internal.p002a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    private final Context a;
    private final Lazy b = kotlin.a.b(new b());
    private final Lazy c = kotlin.a.b(new a());
    private final Lazy d = kotlin.a.b(new d());
    private final Lazy e = kotlin.a.b(new f());
    private final Lazy f = kotlin.a.b(new C0426c());
    private final Lazy g = kotlin.a.b(new e());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SQLiteDatabase invoke() {
            return c.this.c().getWritableDatabase();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.E.a invoke() {
            return new io.bidmachine.analytics.internal.E.a(c.this.a());
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0426c extends Lambda implements Function0 {
        public C0426c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.H.b invoke() {
            return new io.bidmachine.analytics.internal.H.b(c.this.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function0 {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.H.d invoke() {
            io.bidmachine.analytics.internal.H.d dVar = new io.bidmachine.analytics.internal.H.d(c.this.b());
            dVar.b();
            return dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends Lambda implements Function0 {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.J.a invoke() {
            return new io.bidmachine.analytics.internal.J.a(c.this.a(), null, 0, 6, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function0 {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.H.f invoke() {
            io.bidmachine.analytics.internal.H.f fVar = new io.bidmachine.analytics.internal.H.f(c.this.b());
            fVar.b();
            return fVar;
        }
    }

    public c(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SQLiteDatabase b() {
        return (SQLiteDatabase) this.c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.analytics.internal.E.a c() {
        return (io.bidmachine.analytics.internal.E.a) this.b.getValue();
    }

    public final io.bidmachine.analytics.internal.H.a d() {
        return (io.bidmachine.analytics.internal.H.a) this.f.getValue();
    }

    public final io.bidmachine.analytics.internal.H.c e() {
        return (io.bidmachine.analytics.internal.H.c) this.d.getValue();
    }

    public final io.bidmachine.analytics.internal.J.b f() {
        return (io.bidmachine.analytics.internal.J.b) this.g.getValue();
    }

    public final io.bidmachine.analytics.internal.H.e g() {
        return (io.bidmachine.analytics.internal.H.e) this.e.getValue();
    }

    public final Context a() {
        return this.a;
    }
}
