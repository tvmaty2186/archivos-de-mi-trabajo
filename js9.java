package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class js9 extends ofa {
    public final gl7 j = new gl7();
    public final b31 k = new b31(2);
    public sda l;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // defpackage.ofa
    public final uj6 h(yj6 yj6Var, ByteBuffer byteBuffer) {
        tj6 ns9Var;
        long j;
        long j2;
        gl7 gl7Var = this.j;
        b31 b31Var = this.k;
        sda sdaVar = this.l;
        if (sdaVar != null) {
            long j3 = yj6Var.j;
            synchronized (sdaVar) {
                j2 = sdaVar.b;
            }
            if (j3 != j2) {
                sda sdaVar2 = new sda(yj6Var.g);
                this.l = sdaVar2;
                sdaVar2.a(yj6Var.g - yj6Var.j);
            }
        } else {
            sda sdaVar3 = new sda(yj6Var.g);
            this.l = sdaVar3;
            sdaVar3.a(yj6Var.g - yj6Var.j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        gl7Var.D(bArrArray, iLimit);
        b31Var.p(bArrArray, iLimit);
        b31Var.t(39);
        long jI = (((long) b31Var.i(1)) << 32) | ((long) b31Var.i(32));
        b31Var.t(20);
        int i2 = b31Var.i(12);
        int i3 = b31Var.i(8);
        gl7Var.G(14);
        if (i3 == 0) {
            ns9Var = new ns9();
        } else if (i3 != 255) {
            int i4 = 16;
            if (i3 == 4) {
                int iT = gl7Var.t();
                ArrayList arrayList = new ArrayList(iT);
                for (int i5 = 0; i5 < iT; i5++) {
                    gl7Var.v();
                    boolean z = (gl7Var.t() & 128) != 0;
                    ArrayList arrayList2 = new ArrayList();
                    if (!z) {
                        int iT2 = gl7Var.t();
                        boolean z2 = (iT2 & 64) != 0;
                        boolean z3 = (iT2 & 32) != 0;
                        if (z2) {
                            gl7Var.v();
                        }
                        if (!z2) {
                            int iT3 = gl7Var.t();
                            ArrayList arrayList3 = new ArrayList(iT3);
                            for (int i6 = 0; i6 < iT3; i6++) {
                                gl7Var.t();
                                gl7Var.v();
                                arrayList3.add(new kl4(16));
                            }
                            arrayList2 = arrayList3;
                        }
                        if (z3) {
                            gl7Var.t();
                            gl7Var.v();
                        }
                        gl7Var.z();
                        gl7Var.t();
                        gl7Var.t();
                    }
                    arrayList.add(new l31(arrayList2));
                }
                ns9Var = new qs9(arrayList);
            } else if (i3 == 5) {
                sda sdaVar4 = this.l;
                gl7Var.v();
                boolean z4 = (gl7Var.t() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z4) {
                    j = C.TIME_UNSET;
                } else {
                    int iT4 = gl7Var.t();
                    boolean z5 = (iT4 & 64) != 0;
                    boolean z6 = (iT4 & 32) != 0;
                    boolean z7 = (iT4 & 16) != 0;
                    long jB = (!z5 || z7) ? C.TIME_UNSET : k78.b(jI, gl7Var);
                    if (!z5) {
                        int iT5 = gl7Var.t();
                        ArrayList arrayList4 = new ArrayList(iT5);
                        for (int i7 = 0; i7 < iT5; i7++) {
                            gl7Var.t();
                            sdaVar4.b(!z7 ? k78.b(jI, gl7Var) : C.TIME_UNSET);
                            arrayList4.add(new k53(i4));
                        }
                        list = arrayList4;
                    }
                    if (z6) {
                        gl7Var.t();
                        gl7Var.v();
                    }
                    gl7Var.z();
                    gl7Var.t();
                    gl7Var.t();
                    j = jB;
                }
                ns9Var = new ms9(list, j, sdaVar4.b(j));
            } else if (i3 != 6) {
                ns9Var = null;
            } else {
                sda sdaVar5 = this.l;
                long jB2 = k78.b(jI, gl7Var);
                ns9Var = new k78(jB2, sdaVar5.b(jB2), 1);
            }
        } else {
            long jV = gl7Var.v();
            int i8 = i2 - 4;
            gl7Var.e(new byte[i8], 0, i8);
            ns9Var = new k78(jV, jI, 0);
        }
        return ns9Var == null ? new uj6(new tj6[0]) : new uj6(ns9Var);
    }
}
