package defpackage;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.config.ExtrasKt;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class qx7 implements cha {
    public final u49 a;
    public final j72 b = new j72(16, false);
    public final yj6 c = new yj6(1);
    public long d = C.TIME_UNSET;
    public final /* synthetic */ rx7 e;

    public qx7(rx7 rx7Var, e52 e52Var) {
        this.e = rx7Var;
        this.a = new u49(e52Var, null, null);
    }

    @Override // defpackage.cha
    public final void a(gl7 gl7Var, int i2, int i3) {
        this.a.a(gl7Var, i2, 0);
    }

    @Override // defpackage.cha
    public final int b(q12 q12Var, int i2, boolean z) {
        return this.a.b(q12Var, i2, z);
    }

    @Override // defpackage.cha
    public final void c(long j, int i2, int i3, int i4, aha ahaVar) {
        long jF;
        long jR;
        this.a.c(j, i2, i3, i4, ahaVar);
        while (this.a.t(false)) {
            yj6 yj6Var = this.c;
            yj6Var.g();
            if (this.a.y(this.b, yj6Var, 0, false) == -4) {
                yj6Var.j();
            } else {
                yj6Var = null;
            }
            if (yj6Var != null) {
                long j2 = yj6Var.g;
                uj6 uj6VarG = this.e.c.g(yj6Var);
                if (uj6VarG != null) {
                    vc3 vc3Var = (vc3) uj6VarG.a[0];
                    String str = vc3Var.a;
                    String str2 = vc3Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || ExtrasKt.KISS_TYPE_COMIC_STR.equals(str2))) {
                        try {
                            jR = jya.R(jya.p(vc3Var.e));
                        } catch (ParserException unused) {
                            jR = -9223372036854775807L;
                        }
                        if (jR != C.TIME_UNSET) {
                            px7 px7Var = new px7(j2, jR);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, px7Var));
                        }
                    }
                }
            }
        }
        u49 u49Var = this.a;
        q49 q49Var = u49Var.a;
        synchronized (u49Var) {
            int i5 = u49Var.s;
            jF = i5 == 0 ? -1L : u49Var.f(i5);
        }
        q49Var.b(jF);
    }

    @Override // defpackage.cha
    public final void d(b bVar) {
        this.a.d(bVar);
    }
}
