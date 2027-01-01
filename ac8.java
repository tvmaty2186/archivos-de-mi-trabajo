package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ac8 implements bi3 {
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f50h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public op3 f51i;
    public fi3 j;
    public boolean k;
    public final sda a = new sda(0);
    public final gl7 c = new gl7(4096);
    public final SparseArray b = new SparseArray();
    public final wb8 d = new wb8(0);

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.j = fi3Var;
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) {
        char c;
        int i2;
        r53 zc4Var;
        long j;
        bxb.n(this.j);
        long length = di3Var.getLength();
        long j2 = C.TIME_UNSET;
        wb8 wb8Var = this.d;
        if (length != -1) {
            c = 3;
            if (!wb8Var.d) {
                sda sdaVar = wb8Var.b;
                gl7 gl7Var = wb8Var.c;
                if (!wb8Var.f) {
                    long length2 = di3Var.getLength();
                    int iMin = (int) Math.min(Const.REPORT_TIME_INTERVAL, length2);
                    long j3 = length2 - ((long) iMin);
                    if (di3Var.getPosition() != j3) {
                        sp3Var.b = j3;
                        return 1;
                    }
                    gl7Var.C(iMin);
                    di3Var.resetPeekPosition();
                    di3Var.peekFully(gl7Var.a, 0, iMin);
                    int i3 = gl7Var.b;
                    for (int i4 = gl7Var.c - 4; i4 >= i3; i4--) {
                        if (wb8.b(i4, gl7Var.a) == 442) {
                            gl7Var.F(i4 + 4);
                            long jC = wb8.c(gl7Var);
                            if (jC != C.TIME_UNSET) {
                                j2 = jC;
                                break;
                            }
                        }
                    }
                    wb8Var.f4478h = j2;
                    wb8Var.f = true;
                    return 0;
                }
                if (wb8Var.f4478h == C.TIME_UNSET) {
                    wb8Var.a(di3Var);
                    return 0;
                }
                if (wb8Var.e) {
                    long j4 = wb8Var.g;
                    if (j4 == C.TIME_UNSET) {
                        wb8Var.a(di3Var);
                        return 0;
                    }
                    wb8Var.f4479i = sdaVar.c(wb8Var.f4478h) - sdaVar.b(j4);
                    wb8Var.a(di3Var);
                    return 0;
                }
                int iMin2 = (int) Math.min(Const.REPORT_TIME_INTERVAL, di3Var.getLength());
                if (di3Var.getPosition() != 0) {
                    sp3Var.b = 0L;
                    return 1;
                }
                gl7Var.C(iMin2);
                di3Var.resetPeekPosition();
                di3Var.peekFully(gl7Var.a, 0, iMin2);
                int i5 = gl7Var.c;
                for (int i6 = gl7Var.b; i6 < i5 - 3; i6++) {
                    if (wb8.b(i6, gl7Var.a) == 442) {
                        gl7Var.F(i6 + 4);
                        long jC2 = wb8.c(gl7Var);
                        if (jC2 != C.TIME_UNSET) {
                            j = jC2;
                            wb8Var.g = j;
                            wb8Var.e = true;
                            return 0;
                        }
                    }
                }
                j = -9223372036854775807L;
                wb8Var.g = j;
                wb8Var.e = true;
                return 0;
            }
        } else {
            c = 3;
        }
        if (this.k) {
            i2 = 4;
        } else {
            this.k = true;
            long j5 = wb8Var.f4479i;
            if (j5 != C.TIME_UNSET) {
                i2 = 4;
                op3 op3Var = new op3(new h36(5), new ah6(wb8Var.b), j5, j5 + 1, 0L, length, 188L, 1000);
                this.f51i = op3Var;
                this.j.f((hl0) op3Var.c);
            } else {
                i2 = 4;
                this.j.f(new na0(j5));
            }
        }
        op3 op3Var2 = this.f51i;
        if (op3Var2 != null && ((jl0) op3Var2.e) != null) {
            return op3Var2.t(di3Var, sp3Var);
        }
        di3Var.resetPeekPosition();
        long peekPosition = length != -1 ? length - di3Var.getPeekPosition() : -1L;
        if (peekPosition != -1 && peekPosition < 4) {
            return -1;
        }
        gl7 gl7Var2 = this.c;
        if (!di3Var.peekFully(gl7Var2.a, 0, i2, true)) {
            return -1;
        }
        gl7Var2.F(0);
        int iG = gl7Var2.g();
        if (iG == 441) {
            return -1;
        }
        if (iG == 442) {
            di3Var.peekFully(gl7Var2.a, 0, 10);
            gl7Var2.F(9);
            di3Var.skipFully((gl7Var2.t() & 7) + 14);
            return 0;
        }
        if (iG == 443) {
            di3Var.peekFully(gl7Var2.a, 0, 2);
            gl7Var2.F(0);
            di3Var.skipFully(gl7Var2.z() + 6);
            return 0;
        }
        if (((iG & (-256)) >> 8) != 1) {
            di3Var.skipFully(1);
            return 0;
        }
        int i7 = iG & 255;
        SparseArray sparseArray = this.b;
        yb8 yb8Var = (yb8) sparseArray.get(i7);
        if (!this.e) {
            if (yb8Var == null) {
                if (i7 == 189) {
                    zc4Var = new i3("video/mp2p");
                    this.f = true;
                    this.f50h = di3Var.getPosition();
                } else if ((iG & 224) == 192) {
                    zc4Var = new qo6(null, 0, "video/mp2p");
                    this.f = true;
                    this.f50h = di3Var.getPosition();
                } else if ((iG & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    zc4Var = new zc4(null, "video/mp2p");
                    this.g = true;
                    this.f50h = di3Var.getPosition();
                } else {
                    zc4Var = null;
                }
                if (zc4Var != null) {
                    zc4Var.j(this.j, new fla(i7, 256, 0, (byte) 0));
                    yb8Var = new yb8(zc4Var, this.a);
                    sparseArray.put(i7, yb8Var);
                }
            }
            if (di3Var.getPosition() > ((this.f && this.g) ? this.f50h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.e = true;
                this.j.endTracks();
            }
        }
        di3Var.peekFully(gl7Var2.a, 0, 2);
        gl7Var2.F(0);
        int iZ = gl7Var2.z() + 6;
        if (yb8Var == null) {
            di3Var.skipFully(iZ);
            return 0;
        }
        gl7Var2.C(iZ);
        di3Var.readFully(gl7Var2.a, 0, iZ);
        gl7Var2.F(6);
        r53 r53Var = yb8Var.a;
        b31 b31Var = yb8Var.c;
        gl7Var2.e(b31Var.d, 0, 3);
        b31Var.q(0);
        b31Var.t(8);
        yb8Var.d = b31Var.h();
        yb8Var.e = b31Var.h();
        b31Var.t(6);
        gl7Var2.e(b31Var.d, 0, b31Var.i(8));
        b31Var.q(0);
        sda sdaVar2 = yb8Var.b;
        yb8Var.g = 0L;
        if (yb8Var.d) {
            b31Var.t(4);
            long jI = ((long) b31Var.i(3)) << 30;
            b31Var.t(1);
            long jI2 = jI | ((long) (b31Var.i(15) << 15));
            b31Var.t(1);
            long jI3 = jI2 | ((long) b31Var.i(15));
            b31Var.t(1);
            if (!yb8Var.f && yb8Var.e) {
                b31Var.t(4);
                long jI4 = ((long) b31Var.i(3)) << 30;
                b31Var.t(1);
                long jI5 = jI4 | ((long) (b31Var.i(15) << 15));
                b31Var.t(1);
                long jI6 = jI5 | ((long) b31Var.i(15));
                b31Var.t(1);
                sdaVar2.b(jI6);
                yb8Var.f = true;
            }
            yb8Var.g = sdaVar2.b(jI3);
        }
        r53Var.b(4, yb8Var.g);
        r53Var.i(gl7Var2);
        r53Var.k(false);
        gl7Var2.E(gl7Var2.a.length);
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        byte[] bArr = new byte[14];
        y72 y72Var = (y72) di3Var;
        y72Var.peekFully(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            y72Var.b(bArr[13] & 7, false);
            y72Var.peekFully(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        long j3;
        SparseArray sparseArray = this.b;
        sda sdaVar = this.a;
        synchronized (sdaVar) {
            j3 = sdaVar.b;
        }
        boolean z = j3 == C.TIME_UNSET;
        if (!z) {
            long jD = sdaVar.d();
            z = (jD == C.TIME_UNSET || jD == 0 || jD == j2) ? false : true;
        }
        if (z) {
            sdaVar.f(j2);
        }
        op3 op3Var = this.f51i;
        if (op3Var != null) {
            op3Var.C(j2);
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            yb8 yb8Var = (yb8) sparseArray.valueAt(i2);
            yb8Var.f = false;
            yb8Var.a.seek();
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
