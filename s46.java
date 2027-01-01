package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class s46 {
    public final y62 a;
    public final long b;
    public final t46 c;
    public final u46 d;
    public final long e;
    public final long f;
    public final long g;

    public s46(y62 y62Var, long j, t46 t46Var, u46 u46Var) {
        t46Var.getClass();
        this.a = y62Var;
        this.b = j;
        this.c = t46Var;
        this.d = u46Var;
        this.e = SystemClock.uptimeMillis();
        this.f = SystemClock.elapsedRealtime();
        this.g = System.currentTimeMillis();
    }
}
