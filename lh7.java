package defpackage;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lh7 extends gy9 {
    public static final byte[] p = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] q = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean o;

    public static boolean g(gl7 gl7Var, byte[] bArr) {
        if (gl7Var.a() < bArr.length) {
            return false;
        }
        int i2 = gl7Var.b;
        byte[] bArr2 = new byte[bArr.length];
        gl7Var.e(bArr2, 0, bArr.length);
        gl7Var.F(i2);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.gy9
    public final long b(gl7 gl7Var) {
        byte[] bArr = gl7Var.a;
        return (((long) this.f) * hw6.f0(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // defpackage.gy9
    public final boolean d(gl7 gl7Var, long j, ah6 ah6Var) {
        if (g(gl7Var, p)) {
            byte[] bArrCopyOf = Arrays.copyOf(gl7Var.a, gl7Var.c);
            int i2 = bArrCopyOf[9] & 255;
            ArrayList arrayListN = hw6.N(bArrCopyOf);
            if (((b) ah6Var.b) == null) {
                mx3 mx3Var = new mx3();
                mx3Var.l = rk6.p("audio/ogg");
                mx3Var.m = rk6.p(MimeTypes.AUDIO_OPUS);
                mx3Var.C = i2;
                mx3Var.D = 48000;
                mx3Var.p = arrayListN;
                ah6Var.b = new b(mx3Var);
                return true;
            }
        } else {
            if (!g(gl7Var, q)) {
                bxb.n((b) ah6Var.b);
                return false;
            }
            bxb.n((b) ah6Var.b);
            if (!this.o) {
                this.o = true;
                gl7Var.G(8);
                uj6 uj6VarC = jx6.C(ImmutableList.copyOf((String[]) jx6.D(gl7Var, false, false).a));
                if (uj6VarC != null) {
                    mx3 mx3VarA = ((b) ah6Var.b).a();
                    mx3VarA.k = uj6VarC.b(((b) ah6Var.b).l);
                    ah6Var.b = new b(mx3VarA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // defpackage.gy9
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.o = false;
        }
    }
}
