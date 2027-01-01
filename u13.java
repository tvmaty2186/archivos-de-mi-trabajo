package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class u13 {
    public final int a;
    public final xe6 b;
    public final CopyOnWriteArrayList c;

    public /* synthetic */ u13(CopyOnWriteArrayList copyOnWriteArrayList, int i2, xe6 xe6Var) {
        this.c = copyOnWriteArrayList;
        this.a = i2;
        this.b = xe6Var;
    }

    public void a(xo1 xo1Var) {
        for (if6 if6Var : this.c) {
            jya.S(if6Var.a, new oi5(14, xo1Var, if6Var.b));
        }
    }

    public void b(int i2, b bVar, int i3, Object obj, long j) {
        a(new hf6(0, this, new xd6(1, i2, bVar, i3, obj, jya.b0(j), C.TIME_UNSET)));
    }

    public void c(ew5 ew5Var, int i2, int i3, b bVar, int i4, Object obj, long j, long j2) {
        a(new gf6(this, ew5Var, new xd6(i2, i3, bVar, i4, obj, jya.b0(j), jya.b0(j2)), 1));
    }

    public void d(ew5 ew5Var, int i2, int i3, b bVar, int i4, Object obj, long j, long j2) {
        a(new gf6(this, ew5Var, new xd6(i2, i3, bVar, i4, obj, jya.b0(j), jya.b0(j2)), 0));
    }

    public void e(ew5 ew5Var, int i2, int i3, b bVar, int i4, Object obj, long j, long j2, IOException iOException, boolean z) {
        a(new cf6(this, ew5Var, new xd6(i2, i3, bVar, i4, obj, jya.b0(j), jya.b0(j2)), iOException, z));
    }

    public void f(ew5 ew5Var, int i2, IOException iOException, boolean z) {
        e(ew5Var, i2, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, z);
    }

    public void g(ew5 ew5Var, int i2, int i3, b bVar, int i4, Object obj, long j, long j2, int i5) {
        a(new ef6(this, ew5Var, new xd6(i2, i3, bVar, i4, obj, jya.b0(j), jya.b0(j2)), i5));
    }

    public void h(int i2, long j, long j2) {
        xd6 xd6Var = new xd6(1, i2, null, 3, null, jya.b0(j), jya.b0(j2));
        xe6 xe6Var = this.b;
        xe6Var.getClass();
        a(new cd(this, 11, xe6Var, xd6Var));
    }
}
