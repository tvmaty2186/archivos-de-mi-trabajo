package defpackage;

import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class w98 implements x49 {
    public final int a;
    public final /* synthetic */ aa8 b;

    public w98(aa8 aa8Var, int i2) {
        this.b = aa8Var;
        this.a = i2;
    }

    @Override // defpackage.x49
    public final int f(b72 b72Var, k42 k42Var, int i2) {
        int i3;
        aa8 aa8Var = this.b;
        int i4 = this.a;
        if (aa8Var.q()) {
            return -3;
        }
        aa8Var.m(i4);
        v49 v49Var = aa8Var.s[i4];
        boolean z = aa8Var.K;
        v49Var.getClass();
        boolean z2 = (i2 & 2) != 0;
        n21 n21Var = v49Var.b;
        synchronized (v49Var) {
            try {
                k42Var.e = false;
                int i5 = v49Var.s;
                i3 = -5;
                if (i5 != v49Var.p) {
                    ox3 ox3Var = ((s49) v49Var.c.f(v49Var.q + i5)).a;
                    if (z2 || ox3Var != v49Var.g) {
                        v49Var.k(ox3Var, b72Var);
                    } else {
                        int iH = v49Var.h(v49Var.s);
                        if (v49Var.j(iH)) {
                            k42Var.b = v49Var.m[iH];
                            long j = v49Var.n[iH];
                            k42Var.f = j;
                            if (j < v49Var.t) {
                                k42Var.a(Integer.MIN_VALUE);
                            }
                            n21Var.a = v49Var.l[iH];
                            n21Var.b = v49Var.k[iH];
                            n21Var.c = v49Var.o[iH];
                            i3 = -4;
                        } else {
                            k42Var.e = true;
                            i3 = -3;
                        }
                    }
                } else if (z || v49Var.w) {
                    k42Var.b = 4;
                    i3 = -4;
                } else {
                    ox3 ox3Var2 = v49Var.z;
                    if (ox3Var2 == null || (!z2 && ox3Var2 == v49Var.g)) {
                        i3 = -3;
                    } else {
                        v49Var.k(ox3Var2, b72Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 == -4 && !k42Var.e(4)) {
            boolean z3 = (i2 & 1) != 0;
            if ((i2 & 4) == 0) {
                q49 q49Var = v49Var.a;
                n21 n21Var2 = v49Var.b;
                if (z3) {
                    q49.i((tp3) q49Var.g, k42Var, n21Var2, (hl7) q49Var.e);
                } else {
                    q49Var.g = q49.i((tp3) q49Var.g, k42Var, n21Var2, (hl7) q49Var.e);
                }
            }
            if (!z3) {
                v49Var.s++;
            }
        }
        if (i3 == -3) {
            aa8Var.n(i4);
        }
        return i3;
    }

    @Override // defpackage.x49
    public final boolean isReady() {
        aa8 aa8Var = this.b;
        return !aa8Var.q() && aa8Var.s[this.a].i(aa8Var.K);
    }

    @Override // defpackage.x49
    public final void maybeThrowError() throws IOException {
        int i2 = this.a;
        aa8 aa8Var = this.b;
        v49 v49Var = aa8Var.s[i2];
        gz6 gz6Var = v49Var.f4352h;
        if (gz6Var != null && gz6Var.H() == 1) {
            DrmSession$DrmSessionException drmSession$DrmSessionExceptionC = v49Var.f4352h.C();
            drmSession$DrmSessionExceptionC.getClass();
            throw drmSession$DrmSessionExceptionC;
        }
        mna mnaVar = aa8Var.k;
        int iJ = aa8Var.d.j(aa8Var.B);
        IOException iOException = (IOException) mnaVar.d;
        if (iOException != null) {
            throw iOException;
        }
        mw5 mw5Var = (mw5) mnaVar.b;
        if (mw5Var != null) {
            if (iJ == Integer.MIN_VALUE) {
                iJ = mw5Var.b;
            }
            IOException iOException2 = mw5Var.d;
            if (iOException2 != null && mw5Var.e > iJ) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.x49
    public final int skipData(long j) {
        int iG;
        aa8 aa8Var = this.b;
        int i2 = this.a;
        boolean z = false;
        if (aa8Var.q()) {
            return 0;
        }
        aa8Var.m(i2);
        v49 v49Var = aa8Var.s[i2];
        boolean z2 = aa8Var.K;
        synchronized (v49Var) {
            int iH = v49Var.h(v49Var.s);
            int i3 = v49Var.s;
            int i4 = v49Var.p;
            if ((i3 != i4) && j >= v49Var.n[iH]) {
                if (j <= v49Var.v || !z2) {
                    iG = v49Var.g(iH, i4 - i3, j, true);
                    if (iG == -1) {
                    }
                } else {
                    iG = i4 - i3;
                }
            }
            iG = 0;
        }
        synchronized (v49Var) {
            if (iG >= 0) {
                try {
                    if (v49Var.s + iG <= v49Var.p) {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            jna.d(z);
            v49Var.s += iG;
        }
        if (iG == 0) {
            aa8Var.n(i2);
        }
        return iG;
    }
}
