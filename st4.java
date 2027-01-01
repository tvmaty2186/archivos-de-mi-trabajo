package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.image.ImageDecoderException;
import io.bidmachine.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class st4 extends tg0 {
    public int A;
    public b B;
    public cn0 C;
    public j42 D;
    public ImageOutput E;
    public Bitmap F;
    public boolean G;
    public n21 H;
    public n21 I;
    public int J;
    public boolean K;
    public final fs4 r;
    public final j42 s;
    public final ArrayDeque t;
    public boolean u;
    public boolean v;
    public rt4 w;
    public long x;
    public long y;
    public int z;

    public st4(fs4 fs4Var) {
        super(4);
        this.r = fs4Var;
        this.E = ImageOutput.a;
        this.s = new j42(0);
        this.w = rt4.c;
        this.t = new ArrayDeque();
        this.y = C.TIME_UNSET;
        this.x = C.TIME_UNSET;
        this.z = 0;
        this.A = 1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115  */
    /* JADX WARN: Code duplicated, block: B:85:0x011a  */
    /* JADX WARN: Code duplicated, block: B:87:0x012b  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    public final boolean A(long j) {
        int i2;
        j42 j42Var;
        int iT;
        ByteBuffer byteBuffer;
        j42 j42Var2;
        boolean z;
        j42 j42Var3;
        long j2;
        boolean z2;
        n21 n21Var;
        boolean z3;
        b bVar;
        boolean z4;
        boolean z5;
        b bVar2;
        int i3;
        j42 j42Var4;
        if (!this.G || this.H == null) {
            j72 j72Var = this.c;
            j72Var.j();
            cn0 cn0Var = this.C;
            if (cn0Var != null && this.z != 3 && !this.u) {
                if (this.D == null) {
                    j42 j42Var5 = (j42) cn0Var.dequeueInputBuffer();
                    this.D = j42Var5;
                    if (j42Var5 != null) {
                        i2 = this.z;
                        j42Var = this.D;
                        if (i2 == 2) {
                            bxb.n(j42Var);
                            this.D.b = 4;
                            cn0 cn0Var2 = this.C;
                            bxb.n(cn0Var2);
                            cn0Var2.b(this.D);
                            this.D = null;
                            this.z = 3;
                            return false;
                        }
                        iT = t(j72Var, j42Var, 0);
                        if (iT != -5) {
                            b bVar3 = (b) j72Var.c;
                            bxb.n(bVar3);
                            this.B = bVar3;
                            this.K = true;
                            this.z = 2;
                            return true;
                        }
                        if (iT != -4) {
                            this.D.j();
                            byteBuffer = this.D.e;
                            if (byteBuffer != null || byteBuffer.remaining() <= 0) {
                                j42Var2 = this.D;
                                bxb.n(j42Var2);
                                if (j42Var2.e(4)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                cn0 cn0Var3 = this.C;
                                bxb.n(cn0Var3);
                                j42 j42Var6 = this.D;
                                bxb.n(j42Var6);
                                cn0Var3.b(j42Var6);
                                this.J = 0;
                            }
                            j42Var3 = this.D;
                            bxb.n(j42Var3);
                            if (j42Var3.e(4)) {
                                this.G = true;
                            } else {
                                int i4 = this.J;
                                j2 = j42Var3.g;
                                n21 n21Var2 = new n21();
                                n21Var2.a = i4;
                                n21Var2.b = j2;
                                this.I = n21Var2;
                                this.J = i4 + 1;
                                if (this.G) {
                                    this.H = this.I;
                                    this.I = null;
                                } else {
                                    if (j2 - 30000 <= j || j > 30000 + j2) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    n21Var = this.H;
                                    if (n21Var != null || n21Var.b > j || j >= j2) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    bVar = this.B;
                                    bxb.n(bVar);
                                    if (bVar.K != -1 || (i3 = (bVar2 = this.B).L) == -1 || i4 == (i3 * bVar2.K) - 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z2 || z3 || z4) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    this.G = z5;
                                    if (z3 || z2) {
                                        this.H = this.I;
                                        this.I = null;
                                    }
                                }
                            }
                            j42Var4 = this.D;
                            bxb.n(j42Var4);
                            if (j42Var4.e(4)) {
                                this.u = true;
                                this.D = null;
                                return false;
                            }
                            long j3 = this.y;
                            j42 j42Var7 = this.D;
                            bxb.n(j42Var7);
                            this.y = Math.max(j3, j42Var7.g);
                            if (z) {
                                this.D = null;
                            } else {
                                j42 j42Var8 = this.D;
                                bxb.n(j42Var8);
                                j42Var8.g();
                            }
                            return !this.G;
                        }
                        if (iT != -3) {
                            g0.e();
                            return false;
                        }
                    }
                } else {
                    i2 = this.z;
                    j42Var = this.D;
                    if (i2 == 2) {
                        bxb.n(j42Var);
                        this.D.b = 4;
                        cn0 cn0Var4 = this.C;
                        bxb.n(cn0Var4);
                        cn0Var4.b(this.D);
                        this.D = null;
                        this.z = 3;
                        return false;
                    }
                    iT = t(j72Var, j42Var, 0);
                    if (iT != -5) {
                        b bVar4 = (b) j72Var.c;
                        bxb.n(bVar4);
                        this.B = bVar4;
                        this.K = true;
                        this.z = 2;
                        return true;
                    }
                    if (iT != -4) {
                        this.D.j();
                        byteBuffer = this.D.e;
                        if (byteBuffer != null) {
                            j42Var2 = this.D;
                            bxb.n(j42Var2);
                            if (j42Var2.e(4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            j42Var2 = this.D;
                            bxb.n(j42Var2);
                            if (j42Var2.e(4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            cn0 cn0Var5 = this.C;
                            bxb.n(cn0Var5);
                            j42 j42Var9 = this.D;
                            bxb.n(j42Var9);
                            cn0Var5.b(j42Var9);
                            this.J = 0;
                        }
                        j42Var3 = this.D;
                        bxb.n(j42Var3);
                        if (j42Var3.e(4)) {
                            this.G = true;
                        } else {
                            int i5 = this.J;
                            j2 = j42Var3.g;
                            n21 n21Var3 = new n21();
                            n21Var3.a = i5;
                            n21Var3.b = j2;
                            this.I = n21Var3;
                            this.J = i5 + 1;
                            if (this.G) {
                                this.H = this.I;
                                this.I = null;
                            } else {
                                if (j2 - 30000 <= j) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                n21Var = this.H;
                                if (n21Var != null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                bVar = this.B;
                                bxb.n(bVar);
                                if (bVar.K != -1) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (z2) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                }
                                this.G = z5;
                                if (z3) {
                                    this.H = this.I;
                                    this.I = null;
                                } else {
                                    this.H = this.I;
                                    this.I = null;
                                }
                            }
                        }
                        j42Var4 = this.D;
                        bxb.n(j42Var4);
                        if (j42Var4.e(4)) {
                            this.u = true;
                            this.D = null;
                            return false;
                        }
                        long j4 = this.y;
                        j42 j42Var10 = this.D;
                        bxb.n(j42Var10);
                        this.y = Math.max(j4, j42Var10.g);
                        if (z) {
                            this.D = null;
                        } else {
                            j42 j42Var11 = this.D;
                            bxb.n(j42Var11);
                            j42Var11.g();
                        }
                        return !this.G;
                    }
                    if (iT != -3) {
                        g0.e();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void B() throws ExoPlaybackException {
        if (this.K) {
            b bVar = this.B;
            bVar.getClass();
            h9c h9cVar = (h9c) this.r;
            int iF = h9cVar.F(bVar);
            if (iF != tg0.a(4, 0, 0, 0) && iF != tg0.a(3, 0, 0, 0)) {
                throw d(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.B, false, 4005);
            }
            cn0 cn0Var = this.C;
            if (cn0Var != null) {
                cn0Var.release();
            }
            this.C = new cn0((zg0) h9cVar.b);
            this.K = false;
        }
    }

    public final void C() {
        this.D = null;
        this.z = 0;
        this.y = C.TIME_UNSET;
        cn0 cn0Var = this.C;
        if (cn0Var != null) {
            cn0Var.release();
            this.C = null;
        }
    }

    @Override // defpackage.tg0
    public final String g() {
        return "ImageRenderer";
    }

    @Override // defpackage.tg0, defpackage.hy7
    public final void handleMessage(int i2, Object obj) {
        if (i2 != 15) {
            return;
        }
        ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
        if (imageOutput == null) {
            imageOutput = ImageOutput.a;
        }
        this.E = imageOutput;
    }

    @Override // defpackage.tg0
    public final boolean i() {
        return this.v;
    }

    @Override // defpackage.tg0
    public final boolean k() {
        int i2 = this.A;
        if (i2 != 3) {
            return i2 == 0 && this.G;
        }
        return true;
    }

    @Override // defpackage.tg0
    public final void l() {
        this.B = null;
        this.w = rt4.c;
        this.t.clear();
        C();
        this.E.a();
    }

    @Override // defpackage.tg0
    public final void m(boolean z, boolean z2) {
        this.A = z2 ? 1 : 0;
    }

    @Override // defpackage.tg0
    public final void n(long j, boolean z) {
        this.A = Math.min(this.A, 1);
        this.v = false;
        this.u = false;
        this.F = null;
        this.H = null;
        this.I = null;
        this.G = false;
        this.D = null;
        cn0 cn0Var = this.C;
        if (cn0Var != null) {
            cn0Var.flush();
        }
        this.t.clear();
    }

    @Override // defpackage.tg0
    public final void o() {
        C();
    }

    @Override // defpackage.tg0
    public final void p() {
        C();
        this.A = Math.min(this.A, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // defpackage.tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(io.bidmachine.media3.common.b[] r5, long r6, long r8, defpackage.xe6 r10) {
        /*
            r4 = this;
            rt4 r5 = r4.w
            long r5 = r5.b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L31
            java.util.ArrayDeque r5 = r4.t
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L26
            long r6 = r4.y
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L31
            long r2 = r4.x
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L26
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L26
            goto L31
        L26:
            rt4 r6 = new rt4
            long r0 = r4.y
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L31:
            rt4 r5 = new rt4
            r5.<init>(r0, r8)
            r4.w = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st4.s(io.bidmachine.media3.common.b[], long, long, xe6):void");
    }

    @Override // defpackage.tg0
    public final void u(long j, long j2) throws ExoPlaybackException {
        if (this.v) {
            return;
        }
        if (this.B == null) {
            j72 j72Var = this.c;
            j72Var.j();
            j42 j42Var = this.s;
            j42Var.g();
            int iT = t(j72Var, j42Var, 2);
            if (iT != -5) {
                if (iT == -4) {
                    bxb.m(j42Var.e(4));
                    this.u = true;
                    this.v = true;
                    return;
                }
                return;
            }
            b bVar = (b) j72Var.c;
            bxb.n(bVar);
            this.B = bVar;
            this.K = true;
        }
        if (this.C == null) {
            B();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (z(j)) {
            }
            while (A(j)) {
            }
            Trace.endSection();
        } catch (ImageDecoderException e) {
            throw d(e, null, false, 4003);
        }
    }

    @Override // defpackage.tg0
    public final int x(b bVar) {
        return ((h9c) this.r).F(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:74:0x013f  */
    public final boolean z(long j) throws ExoPlaybackException {
        boolean z;
        n21 n21Var;
        boolean z2;
        int i2;
        int i3;
        int i4;
        b bVar;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.F;
        if ((bitmap == null || this.H != null) && (this.A != 0 || this.f4197h == 2)) {
            ArrayDeque arrayDeque = this.t;
            if (bitmap == null) {
                bxb.n(this.C);
                bn0 bn0Var = (bn0) this.C.dequeueOutputBuffer();
                if (bn0Var != null) {
                    if (!bn0Var.e(4)) {
                        bxb.o(bn0Var.e, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.F = bn0Var.e;
                        bn0Var.h();
                        if (this.G && this.F != null && this.H != null) {
                            bxb.n(this.B);
                            b bVar2 = this.B;
                            int i5 = bVar2.K;
                            int i6 = bVar2.L;
                            z = ((i5 != 1 && i6 == 1) || i5 == -1 || i6 == -1) ? false : true;
                            n21Var = this.H;
                            if (((Bitmap) n21Var.c) == null) {
                                if (z) {
                                    int i7 = n21Var.a;
                                    bxb.n(this.F);
                                    int width = this.F.getWidth();
                                    b bVar3 = this.B;
                                    bxb.n(bVar3);
                                    int i8 = width / bVar3.K;
                                    int height = this.F.getHeight();
                                    b bVar4 = this.B;
                                    bxb.n(bVar4);
                                    int i9 = height / bVar4.L;
                                    int i10 = this.B.K;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.F, (i7 % i10) * i8, (i7 / i10) * i9, i8, i9);
                                } else {
                                    bitmapCreateBitmap = this.F;
                                    bxb.n(bitmapCreateBitmap);
                                }
                                n21Var.c = bitmapCreateBitmap;
                            }
                            Bitmap bitmap2 = (Bitmap) this.H.c;
                            bxb.n(bitmap2);
                            long j2 = this.H.b;
                            long j3 = j2 - j;
                            if (this.f4197h == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i2 = this.A;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    z2 = true;
                                } else {
                                    if (i2 == 3) {
                                        g0.e();
                                        return false;
                                    }
                                    z2 = false;
                                }
                            }
                            if (!z2 || j3 < 30000) {
                                this.E.onImageAvailable(j2 - this.w.b, bitmap2);
                                n21 n21Var2 = this.H;
                                bxb.n(n21Var2);
                                long j4 = n21Var2.b;
                                this.x = j4;
                                while (!arrayDeque.isEmpty() && j4 >= ((rt4) arrayDeque.peek()).a) {
                                    this.w = (rt4) arrayDeque.removeFirst();
                                }
                                this.A = 3;
                                if (z) {
                                    n21 n21Var3 = this.H;
                                    bxb.n(n21Var3);
                                    i3 = n21Var3.a;
                                    b bVar5 = this.B;
                                    bxb.n(bVar5);
                                    i4 = bVar5.L;
                                    bVar = this.B;
                                    bxb.n(bVar);
                                    if (i3 == (i4 * bVar.K) - 1) {
                                        this.F = null;
                                    }
                                } else {
                                    this.F = null;
                                }
                                this.H = this.I;
                                this.I = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.z == 3) {
                            C();
                            bxb.n(this.B);
                            B();
                            return false;
                        }
                        bn0Var.h();
                        if (arrayDeque.isEmpty()) {
                            this.v = true;
                            return false;
                        }
                    }
                }
            } else if (this.G) {
                bxb.n(this.B);
                b bVar6 = this.B;
                int i11 = bVar6.K;
                int i12 = bVar6.L;
                if (i11 != 1) {
                }
                n21Var = this.H;
                if (((Bitmap) n21Var.c) == null) {
                    if (z) {
                        int i13 = n21Var.a;
                        bxb.n(this.F);
                        int width2 = this.F.getWidth();
                        b bVar7 = this.B;
                        bxb.n(bVar7);
                        int i14 = width2 / bVar7.K;
                        int height2 = this.F.getHeight();
                        b bVar8 = this.B;
                        bxb.n(bVar8);
                        int i15 = height2 / bVar8.L;
                        int i16 = this.B.K;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.F, (i13 % i16) * i14, (i13 / i16) * i15, i14, i15);
                    } else {
                        bitmapCreateBitmap = this.F;
                        bxb.n(bitmapCreateBitmap);
                    }
                    n21Var.c = bitmapCreateBitmap;
                }
                Bitmap bitmap3 = (Bitmap) this.H.c;
                bxb.n(bitmap3);
                long j5 = this.H.b;
                long j6 = j5 - j;
                if (this.f4197h == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i2 = this.A;
                if (i2 != 0) {
                    if (i2 != 1) {
                        z2 = true;
                    } else {
                        if (i2 == 3) {
                            g0.e();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (!z2) {
                }
                this.E.onImageAvailable(j5 - this.w.b, bitmap3);
                n21 n21Var4 = this.H;
                bxb.n(n21Var4);
                long j7 = n21Var4.b;
                this.x = j7;
                while (!arrayDeque.isEmpty()) {
                    this.w = (rt4) arrayDeque.removeFirst();
                }
                this.A = 3;
                if (z) {
                    n21 n21Var5 = this.H;
                    bxb.n(n21Var5);
                    i3 = n21Var5.a;
                    b bVar9 = this.B;
                    bxb.n(bVar9);
                    i4 = bVar9.L;
                    bVar = this.B;
                    bxb.n(bVar);
                    if (i3 == (i4 * bVar.K) - 1) {
                        this.F = null;
                    }
                } else {
                    this.F = null;
                }
                this.H = this.I;
                this.I = null;
                return true;
            }
        }
        return false;
    }
}
