package defpackage;

import com.google.common.primitives.a;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.hls.SampleQueueMappingException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jk4 implements w49 {
    public final int a;
    public final nk4 b;
    public int c = -1;

    public jk4(nk4 nk4Var, int i2) {
        this.b = nk4Var;
        this.a = i2;
    }

    @Override // defpackage.w49
    public final int a(j72 j72Var, j42 j42Var, int i2) {
        b bVar;
        if (this.c == -3) {
            j42Var.a(4);
            return -4;
        }
        if (c()) {
            int i3 = this.c;
            nk4 nk4Var = this.b;
            ArrayList arrayList = nk4Var.n;
            if (!nk4Var.r()) {
                int i4 = 0;
                if (!arrayList.isEmpty()) {
                    int i5 = 0;
                    loop0: while (i5 < arrayList.size() - 1) {
                        int i6 = ((rj4) arrayList.get(i5)).k;
                        int length = nk4Var.v.length;
                        for (int i7 = 0; i7 < length; i7++) {
                            if (nk4Var.N[i7] && nk4Var.v[i7].x() == i6) {
                                break loop0;
                            }
                        }
                        i5++;
                    }
                    jya.T(arrayList, 0, i5);
                    rj4 rj4Var = (rj4) arrayList.get(0);
                    b bVar2 = rj4Var.d;
                    if (!bVar2.equals(nk4Var.G)) {
                        nk4Var.k.b(nk4Var.b, bVar2, rj4Var.e, rj4Var.f, rj4Var.g);
                    }
                    nk4Var.G = bVar2;
                }
                if (arrayList.isEmpty() || ((rj4) arrayList.get(0)).K) {
                    int iY = nk4Var.v[i3].y(j72Var, j42Var, i2, nk4Var.T);
                    if (iY == -5) {
                        b bVarD = (b) j72Var.c;
                        bVarD.getClass();
                        if (i3 == nk4Var.B) {
                            int iB = a.b(nk4Var.v[i3].x());
                            while (i4 < arrayList.size() && ((rj4) arrayList.get(i4)).k != iB) {
                                i4++;
                            }
                            if (i4 < arrayList.size()) {
                                bVar = ((rj4) arrayList.get(i4)).d;
                            } else {
                                bVar = nk4Var.F;
                                bVar.getClass();
                            }
                            bVarD = bVarD.d(bVar);
                        }
                        j72Var.c = bVarD;
                    }
                    return iY;
                }
            }
        }
        return -3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final void b() {
        bxb.h(this.c == -1);
        nk4 nk4Var = this.b;
        nk4Var.e();
        nk4Var.K.getClass();
        int[] iArr = nk4Var.K;
        int i2 = this.a;
        int i3 = iArr[i2];
        if (i3 != -1) {
            boolean[] zArr = nk4Var.N;
            if (zArr[i3]) {
                i3 = -2;
            } else {
                zArr[i3] = true;
            }
        } else if (nk4Var.J.contains(nk4Var.I.a(i2))) {
            i3 = -3;
        } else {
            i3 = -2;
        }
        this.c = i3;
    }

    public final boolean c() {
        int i2 = this.c;
        return (i2 == -1 || i2 == -3 || i2 == -2) ? false : true;
    }

    @Override // defpackage.w49
    public final boolean isReady() {
        if (this.c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i2 = this.c;
        nk4 nk4Var = this.b;
        return !nk4Var.r() && nk4Var.v[i2].t(nk4Var.T);
    }

    @Override // defpackage.w49
    public final void maybeThrowError() throws IOException {
        int i2 = this.c;
        nk4 nk4Var = this.b;
        if (i2 == -2) {
            nk4Var.e();
            throw new SampleQueueMappingException(nk4Var.I.a(this.a).d[0].n);
        }
        if (i2 == -1) {
            nk4Var.t();
        } else if (i2 != -3) {
            nk4Var.t();
            nk4Var.v[i2].v();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // defpackage.w49
    public final int skipData(long j) {
        Object next;
        Object objE;
        if (!c()) {
            return 0;
        }
        int i2 = this.c;
        nk4 nk4Var = this.b;
        if (nk4Var.r()) {
            return 0;
        }
        mk4 mk4Var = nk4Var.v[i2];
        int iR = mk4Var.r(j, nk4Var.T);
        ArrayList arrayList = nk4Var.n;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                objE = next;
            } else {
                objE = null;
            }
        } else if (arrayList.isEmpty()) {
            objE = null;
        } else {
            objE = yz0.e(1, arrayList);
        }
        rj4 rj4Var = (rj4) objE;
        if (rj4Var != null && !rj4Var.K) {
            iR = Math.min(iR, rj4Var.e(i2) - mk4Var.p());
        }
        mk4Var.C(iR);
        return iR;
    }
}
