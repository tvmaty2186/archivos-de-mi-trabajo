package defpackage;

import android.content.Context;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class o34 implements v2a {
    public final Context a;
    public final String b;
    public final c09 c;
    public final boolean d;
    public final boolean e;
    public final Lazy f;
    public boolean g;

    public o34(Context context, String str, c09 c09Var, boolean z, boolean z2) {
        context.getClass();
        c09Var.getClass();
        this.a = context;
        this.b = str;
        this.c = c09Var;
        this.d = z;
        this.e = z2;
        this.f = a.b(new jx1(this, 22));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Lazy lazy = this.f;
        if (lazy.isInitialized()) {
            ((androidx.sqlite.db.framework.a) lazy.getValue()).close();
        }
    }

    @Override // defpackage.v2a
    public final String getDatabaseName() {
        return this.b;
    }

    @Override // defpackage.v2a
    public final s2a getWritableDatabase() {
        return ((androidx.sqlite.db.framework.a) this.f.getValue()).a(true);
    }

    @Override // defpackage.v2a
    public final void setWriteAheadLoggingEnabled(boolean z) {
        Lazy lazy = this.f;
        if (lazy.isInitialized()) {
            ((androidx.sqlite.db.framework.a) lazy.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.g = z;
    }
}
