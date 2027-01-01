package io.bidmachine.analytics.internal.H;

import android.database.sqlite.SQLiteDatabase;
import defpackage.d33;
import io.bidmachine.analytics.internal.I.g;
import java.util.Date;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements io.bidmachine.analytics.internal.H.a {
    private final SQLiteDatabase a;
    private final Lazy b = kotlin.a.b(new a());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.F.a invoke() {
            return new io.bidmachine.analytics.internal.F.a(b.this.a);
        }
    }

    public b(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // io.bidmachine.analytics.internal.H.a
    public Object a(long j) {
        return a().a(g.a(new Date(System.currentTimeMillis() - d33.f(j))));
    }

    private final io.bidmachine.analytics.internal.F.a a() {
        return (io.bidmachine.analytics.internal.F.a) this.b.getValue();
    }

    @Override // io.bidmachine.analytics.internal.H.a
    public Object a(io.bidmachine.analytics.internal.p008g.c cVar) {
        return a().a(io.bidmachine.analytics.internal.G.b.b(cVar));
    }

    @Override // io.bidmachine.analytics.internal.H.a
    public Object a(String str) {
        return a().b(str);
    }
}
