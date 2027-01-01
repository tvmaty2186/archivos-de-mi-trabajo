package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.g0;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qp3 implements bi3 {
    public fi3 e;
    public cha f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public uj6 f3983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public wp3 f3984i;
    public int j;
    public int k;
    public op3 l;
    public int m;
    public long n;
    public final byte[] a = new byte[42];
    public final gl7 b = new gl7(new byte[32768], 0);
    public final boolean c = false;
    public final sp3 d = new sp3(0);
    public int g = 0;

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.e = fi3Var;
        this.f = fi3Var.track(0, 1);
        fi3Var.endTracks();
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        wp3 wp3Var;
        m99 na0Var;
        long j;
        long j2;
        boolean zF;
        int i2 = this.g;
        boolean z = true;
        int i3 = 0;
        if (i2 == 0) {
            boolean z2 = !this.c;
            di3Var.resetPeekPosition();
            long peekPosition = di3Var.getPeekPosition();
            uj6 uj6VarI = f6c.I(di3Var, z2);
            di3Var.skipFully((int) (di3Var.getPeekPosition() - peekPosition));
            this.f3983h = uj6VarI;
            this.g = 1;
            return 0;
        }
        byte[] bArr = this.a;
        int i4 = 2;
        if (i2 == 1) {
            di3Var.peekFully(bArr, 0, bArr.length);
            di3Var.resetPeekPosition();
            this.g = 2;
            return 0;
        }
        int i5 = 4;
        int i6 = 3;
        if (i2 == 2) {
            gl7 gl7Var = new gl7(4);
            di3Var.readFully(gl7Var.a, 0, 4);
            if (gl7Var.v() != 1716281667) {
                throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
            }
            this.g = 3;
            return 0;
        }
        int i7 = 7;
        int i8 = 6;
        if (i2 == 3) {
            byte b = 0;
            wp3 wp3Var2 = this.f3984i;
            boolean z3 = false;
            while (!z3) {
                di3Var.resetPeekPosition();
                byte[] bArr2 = new byte[i5];
                byte b2 = b;
                b31 b31Var = new b31(bArr2, i5, i4, b2);
                di3Var.peekFully(bArr2, b2, i5);
                boolean zH = b31Var.h();
                int i9 = b31Var.i(i7);
                int i10 = b31Var.i(24) + i5;
                if (i9 == 0) {
                    byte[] bArr3 = new byte[38];
                    di3Var.readFully(bArr3, b2, 38);
                    wp3Var2 = new wp3(bArr3, i5, b2);
                } else {
                    if (wp3Var2 == null) {
                        gx8.c();
                        return 0;
                    }
                    uj6 uj6Var = (uj6) wp3Var2.m;
                    if (i9 == i6) {
                        gl7 gl7Var2 = new gl7(i10);
                        di3Var.readFully(gl7Var2.a, b2, i10);
                        wp3Var2 = new wp3(wp3Var2.b, wp3Var2.c, wp3Var2.d, wp3Var2.e, wp3Var2.f, wp3Var2.f4508h, wp3Var2.f4509i, wp3Var2.k, f6c.L(gl7Var2), (uj6) wp3Var2.m);
                    } else {
                        if (i9 == i5) {
                            gl7 gl7Var3 = new gl7(i10);
                            di3Var.readFully(gl7Var3.a, 0, i10);
                            gl7Var3.G(i5);
                            uj6 uj6VarC = jx6.C(Arrays.asList((String[]) jx6.D(gl7Var3, false, false).a));
                            if (uj6Var != null) {
                                uj6VarC = uj6Var.b(uj6VarC);
                            }
                            wp3Var = new wp3(wp3Var2.b, wp3Var2.c, wp3Var2.d, wp3Var2.e, wp3Var2.f, wp3Var2.f4508h, wp3Var2.f4509i, wp3Var2.k, (b72) wp3Var2.l, uj6VarC);
                        } else if (i9 == i8) {
                            gl7 gl7Var4 = new gl7(i10);
                            di3Var.readFully(gl7Var4.a, 0, i10);
                            gl7Var4.G(4);
                            uj6 uj6Var2 = new uj6(ImmutableList.of(zp7.b(gl7Var4)));
                            if (uj6Var != null) {
                                uj6Var2 = uj6Var.b(uj6Var2);
                            }
                            wp3Var = new wp3(wp3Var2.b, wp3Var2.c, wp3Var2.d, wp3Var2.e, wp3Var2.f, wp3Var2.f4508h, wp3Var2.f4509i, wp3Var2.k, (b72) wp3Var2.l, uj6Var2);
                        } else {
                            di3Var.skipFully(i10);
                        }
                        wp3Var2 = wp3Var;
                    }
                }
                int i11 = jya.a;
                this.f3984i = wp3Var2;
                z3 = zH;
                i4 = 2;
                i5 = 4;
                i6 = 3;
                i7 = 7;
                i8 = 6;
                b = 0;
            }
            this.f3984i.getClass();
            this.j = Math.max(this.f3984i.d, 6);
            b bVarE = this.f3984i.e(bArr, this.f3983h);
            cha chaVar = this.f;
            mx3 mx3VarA = bVarE.a();
            mx3VarA.l = rk6.p(MimeTypes.AUDIO_FLAC);
            dv9.t(mx3VarA, chaVar);
            cha chaVar2 = this.f;
            this.f3984i.c();
            chaVar2.getClass();
            this.g = 4;
            return 0;
        }
        long j3 = 0;
        if (i2 == 4) {
            di3Var.resetPeekPosition();
            gl7 gl7Var5 = new gl7(2);
            di3Var.peekFully(gl7Var5.a, 0, 2);
            int iZ = gl7Var5.z();
            if ((iZ >> 2) != 16382) {
                di3Var.resetPeekPosition();
                throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
            }
            di3Var.resetPeekPosition();
            this.k = iZ;
            fi3 fi3Var = this.e;
            int i12 = jya.a;
            long position = di3Var.getPosition();
            long length = di3Var.getLength();
            this.f3984i.getClass();
            wp3 wp3Var3 = this.f3984i;
            if (((b72) wp3Var3.l) != null) {
                na0Var = new na0(wp3Var3, position, 1);
                i3 = 0;
            } else if (length == -1 || wp3Var3.k <= 0) {
                i3 = 0;
                na0Var = new na0(wp3Var3.c());
            } else {
                int i13 = this.k;
                int i14 = wp3Var3.d;
                l52 l52Var = new l52(wp3Var3, 28);
                mp3 mp3Var = new mp3(wp3Var3, i13);
                long jC = wp3Var3.c();
                long j4 = wp3Var3.k;
                int i15 = wp3Var3.e;
                if (i15 > 0) {
                    j = ((((long) i15) + ((long) i14)) / 2) + 1;
                } else {
                    int i16 = wp3Var3.b;
                    j = 64 + (((((i16 != wp3Var3.c || i16 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i16) * ((long) wp3Var3.f4508h)) * ((long) wp3Var3.f4509i)) / 8);
                }
                op3 op3Var = new op3(l52Var, mp3Var, jC, j4, position, length, j, Math.max(6, i14));
                this.l = op3Var;
                na0Var = (hl0) op3Var.c;
            }
            fi3Var.f(na0Var);
            this.g = 5;
            return i3;
        }
        if (i2 != 5) {
            g0.e();
            return 0;
        }
        this.f.getClass();
        this.f3984i.getClass();
        op3 op3Var2 = this.l;
        if (op3Var2 != null && ((jl0) op3Var2.e) != null) {
            return op3Var2.t(di3Var, sp3Var);
        }
        if (this.n == -1) {
            wp3 wp3Var4 = this.f3984i;
            di3Var.resetPeekPosition();
            di3Var.advancePeekPosition(1);
            byte[] bArr4 = new byte[1];
            di3Var.peekFully(bArr4, 0, 1);
            boolean z4 = (bArr4[0] & 1) == 1;
            di3Var.advancePeekPosition(2);
            i7 = z4 ? 7 : 6;
            gl7 gl7Var6 = new gl7(i7);
            byte[] bArr5 = gl7Var6.a;
            int i17 = 0;
            while (i17 < i7) {
                int iA = di3Var.a(i17, i7 - i17, bArr5);
                if (iA == -1) {
                    break;
                }
                i17 += iA;
            }
            gl7Var6.E(i17);
            di3Var.resetPeekPosition();
            try {
                long jA = gl7Var6.A();
                if (!z4) {
                    jA *= (long) wp3Var4.c;
                }
                j3 = jA;
            } catch (NumberFormatException unused) {
                z = false;
            }
            if (!z) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            this.n = j3;
        } else {
            gl7 gl7Var7 = this.b;
            int i18 = gl7Var7.c;
            if (i18 < 32768) {
                int i19 = di3Var.read(gl7Var7.a, i18, 32768 - i18);
                z = i19 == -1;
                if (!z) {
                    gl7Var7.E(i18 + i19);
                } else if (gl7Var7.a() == 0) {
                    long j5 = this.n * 1000000;
                    wp3 wp3Var5 = this.f3984i;
                    int i20 = jya.a;
                    this.f.c(j5 / ((long) wp3Var5.f), 1, this.m, 0, null);
                    return -1;
                }
            } else {
                z = false;
            }
            int i21 = gl7Var7.b;
            int i22 = this.m;
            int i23 = this.j;
            if (i22 < i23) {
                gl7Var7.G(Math.min(i23 - i22, gl7Var7.a()));
            }
            this.f3984i.getClass();
            int i24 = gl7Var7.b;
            while (true) {
                int i25 = gl7Var7.c - 16;
                sp3 sp3Var2 = this.d;
                if (i24 > i25) {
                    if (z) {
                        while (true) {
                            int i26 = gl7Var7.c;
                            if (i24 <= i26 - this.j) {
                                gl7Var7.F(i24);
                                try {
                                    zF = bxb.f(gl7Var7, this.f3984i, this.k, sp3Var2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zF = false;
                                }
                                if (gl7Var7.b > gl7Var7.c) {
                                    zF = false;
                                }
                                if (zF) {
                                    gl7Var7.F(i24);
                                    j2 = sp3Var2.b;
                                    break;
                                }
                                i24++;
                            } else {
                                gl7Var7.F(i26);
                            }
                        }
                    } else {
                        gl7Var7.F(i24);
                    }
                    j2 = -1;
                    break;
                }
                gl7Var7.F(i24);
                if (bxb.f(gl7Var7, this.f3984i, this.k, sp3Var2)) {
                    gl7Var7.F(i24);
                    j2 = sp3Var2.b;
                    break;
                }
                i24++;
            }
            int i27 = gl7Var7.b - i21;
            gl7Var7.F(i21);
            this.f.a(gl7Var7, i27, 0);
            int i28 = this.m + i27;
            this.m = i28;
            if (j2 != -1) {
                long j6 = this.n * 1000000;
                wp3 wp3Var6 = this.f3984i;
                int i29 = jya.a;
                this.f.c(j6 / ((long) wp3Var6.f), 1, i28, 0, null);
                this.m = 0;
                this.n = j2;
            }
            int length2 = gl7Var7.a.length - gl7Var7.c;
            if (gl7Var7.a() < 16 && length2 < 16) {
                int iA2 = gl7Var7.a();
                byte[] bArr6 = gl7Var7.a;
                System.arraycopy(bArr6, gl7Var7.b, bArr6, 0, iA2);
                gl7Var7.F(0);
                gl7Var7.E(iA2);
            }
        }
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        f6c.I(di3Var, false);
        gl7 gl7Var = new gl7(4);
        ((y72) di3Var).peekFully(gl7Var.a, 0, 4, false);
        return gl7Var.v() == 1716281667;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            op3 op3Var = this.l;
            if (op3Var != null) {
                op3Var.C(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.C(0);
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
