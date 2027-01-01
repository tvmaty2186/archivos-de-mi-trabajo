package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v13 {
    public final int a;
    public final ye6 b;
    public final CopyOnWriteArrayList c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v13(int i2) {
        this(new CopyOnWriteArrayList(), 0, null);
        switch (i2) {
            case 1:
                this(new CopyOnWriteArrayList(), 0, null);
                break;
            default:
                break;
        }
    }

    public long a(long j) {
        long jG = iya.G(j);
        return jG == C.TIME_UNSET ? C.TIME_UNSET : jG;
    }

    public void b(yd6 yd6Var) {
        for (jf6 jf6Var : this.c) {
            iya.B(jf6Var.a, new bw4(this, 10, jf6Var.b, yd6Var));
        }
    }

    public void c(fw5 fw5Var, yd6 yd6Var) {
        for (jf6 jf6Var : this.c) {
            iya.B(jf6Var.a, new df6(this, jf6Var.b, fw5Var, yd6Var, 1));
        }
    }

    public void d(fw5 fw5Var, yd6 yd6Var) {
        for (jf6 jf6Var : this.c) {
            iya.B(jf6Var.a, new df6(this, jf6Var.b, fw5Var, yd6Var, 0));
        }
    }

    public void e(fw5 fw5Var, yd6 yd6Var, IOException iOException, boolean z) {
        for (jf6 jf6Var : this.c) {
            iya.B(jf6Var.a, new ff6(this, jf6Var.b, fw5Var, yd6Var, iOException, z, 0));
        }
    }

    public void f(fw5 fw5Var, yd6 yd6Var) {
        for (jf6 jf6Var : this.c) {
            iya.B(jf6Var.a, new df6(this, jf6Var.b, fw5Var, yd6Var, 2));
        }
    }

    public /* synthetic */ v13(CopyOnWriteArrayList copyOnWriteArrayList, int i2, ye6 ye6Var) {
        this.c = copyOnWriteArrayList;
        this.a = i2;
        this.b = ye6Var;
    }
}
