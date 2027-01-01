package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class cc6 extends tg0 {
    public static final byte[] B0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public final ad7 A;
    public boolean A0;
    public b B;
    public b C;
    public ab6 D;
    public ab6 E;
    public uf3 F;
    public MediaCrypto G;
    public final long H;
    public float I;
    public float J;
    public rb6 K;
    public b L;
    public MediaFormat M;
    public boolean N;
    public float O;
    public ArrayDeque P;
    public MediaCodecRenderer$DecoderInitializationException Q;
    public yb6 R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public long Z;
    public long a0;
    public int b0;
    public int c0;
    public ByteBuffer d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public int k0;
    public int l0;
    public int m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public long q0;
    public final pb6 r;
    public long r0;
    public final a23 s;
    public boolean s0;
    public final float t;
    public boolean t0;
    public final j42 u;
    public boolean u0;
    public final j42 v;
    public boolean v0;
    public final j42 w;
    public ExoPlaybackException w0;
    public final gi0 x;
    public i42 x0;
    public final MediaCodec.BufferInfo y;
    public bc6 y0;
    public final ArrayDeque z;
    public long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cc6(int i2, pb6 pb6Var, float f) {
        super(i2);
        a23 a23Var = a23.e;
        this.r = pb6Var;
        this.s = a23Var;
        this.t = f;
        this.u = new j42(0);
        this.v = new j42(0);
        this.w = new j42(2);
        gi0 gi0Var = new gi0(2);
        gi0Var.l = 32;
        this.x = gi0Var;
        this.y = new MediaCodec.BufferInfo();
        this.I = 1.0f;
        this.J = 1.0f;
        this.H = C.TIME_UNSET;
        this.z = new ArrayDeque();
        this.y0 = bc6.e;
        gi0Var.i(0);
        gi0Var.e.order(ByteOrder.nativeOrder());
        ad7 ad7Var = new ad7(0, (boolean) (0 == true ? 1 : 0));
        ad7Var.d = e30.a;
        ad7Var.c = 0;
        ad7Var.b = 2;
        this.A = ad7Var;
        this.O = -1.0f;
        this.S = 0;
        this.k0 = 0;
        this.b0 = -1;
        this.c0 = -1;
        this.a0 = C.TIME_UNSET;
        this.q0 = C.TIME_UNSET;
        this.r0 = C.TIME_UNSET;
        this.z0 = C.TIME_UNSET;
        this.Z = C.TIME_UNSET;
        this.l0 = 0;
        this.m0 = 0;
        this.x0 = new i42(0 == true ? 1 : 0);
    }

    public abstract n42 A(yb6 yb6Var, b bVar, b bVar2);

    public MediaCodecDecoderException B(IllegalStateException illegalStateException, yb6 yb6Var) {
        return new MediaCodecDecoderException(illegalStateException, yb6Var);
    }

    public final void C() {
        this.i0 = false;
        this.x.g();
        this.w.g();
        this.h0 = false;
        this.g0 = false;
        ad7 ad7Var = this.A;
        ad7Var.getClass();
        ad7Var.d = e30.a;
        ad7Var.c = 0;
        ad7Var.b = 2;
    }

    public final boolean D() {
        if (!this.n0) {
            r0();
            return true;
        }
        this.l0 = 1;
        if (this.U) {
            this.m0 = 3;
            return false;
        }
        this.m0 = 2;
        return true;
    }

    public final boolean E(long j, long j2) throws ExoPlaybackException {
        boolean z;
        MediaCodec.BufferInfo bufferInfo;
        boolean zE0;
        int iD;
        rb6 rb6Var = this.K;
        rb6Var.getClass();
        int i2 = this.c0;
        MediaCodec.BufferInfo bufferInfo2 = this.y;
        if (i2 < 0) {
            if (this.V && this.o0) {
                try {
                    iD = rb6Var.d(bufferInfo2);
                } catch (IllegalStateException unused) {
                    d0();
                    if (this.t0) {
                        g0();
                    }
                }
            } else {
                iD = rb6Var.d(bufferInfo2);
            }
            if (iD < 0) {
                if (iD == -2) {
                    this.p0 = true;
                    rb6 rb6Var2 = this.K;
                    rb6Var2.getClass();
                    MediaFormat mediaFormatF = rb6Var2.f();
                    if (this.S != 0 && mediaFormatF.getInteger(TJAdUnitConstants.String.WIDTH) == 32 && mediaFormatF.getInteger(TJAdUnitConstants.String.HEIGHT) == 32) {
                        this.X = true;
                        return true;
                    }
                    this.M = mediaFormatF;
                    this.N = true;
                    return true;
                }
                if (this.Y && (this.s0 || this.l0 == 2)) {
                    d0();
                }
                long j3 = this.Z;
                if (j3 != C.TIME_UNSET) {
                    long j4 = j3 + 100;
                    this.g.getClass();
                    if (j4 < System.currentTimeMillis()) {
                        d0();
                        return false;
                    }
                }
                return false;
            }
            if (this.X) {
                this.X = false;
                rb6Var.n(iD);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                d0();
                return false;
            }
            this.c0 = iD;
            ByteBuffer byteBufferM = rb6Var.m(iD);
            this.d0 = byteBufferM;
            if (byteBufferM != null) {
                byteBufferM.position(bufferInfo2.offset);
                this.d0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            long j5 = bufferInfo2.presentationTimeUs;
            this.e0 = j5 < this.l;
            long j6 = this.r0;
            this.f0 = j6 != C.TIME_UNSET && j6 <= j5;
            s0(j5);
        }
        if (this.V && this.o0) {
            try {
                ByteBuffer byteBuffer = this.d0;
                int i3 = this.c0;
                int i4 = bufferInfo2.flags;
                long j7 = bufferInfo2.presentationTimeUs;
                boolean z2 = this.e0;
                boolean z3 = this.f0;
                b bVar = this.C;
                bVar.getClass();
                z = false;
                bufferInfo = bufferInfo2;
                try {
                    zE0 = e0(j, j2, rb6Var, byteBuffer, i3, i4, 1, j7, z2, z3, bVar);
                } catch (IllegalStateException unused2) {
                    d0();
                    if (!this.t0) {
                        return z;
                    }
                    g0();
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            bufferInfo = bufferInfo2;
            ByteBuffer byteBuffer2 = this.d0;
            int i5 = this.c0;
            int i6 = bufferInfo.flags;
            long j8 = bufferInfo.presentationTimeUs;
            boolean z4 = this.e0;
            boolean z5 = this.f0;
            b bVar2 = this.C;
            bVar2.getClass();
            zE0 = e0(j, j2, rb6Var, byteBuffer2, i5, i6, 1, j8, z4, z5, bVar2);
        }
        if (!zE0) {
            return z;
        }
        a0(bufferInfo.presentationTimeUs);
        boolean z6 = (bufferInfo.flags & 4) != 0 ? true : z;
        if (!z6 && this.o0 && this.f0) {
            this.g.getClass();
            this.Z = System.currentTimeMillis();
        }
        this.c0 = -1;
        this.d0 = null;
        if (!z6) {
            return 1;
        }
        d0();
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0193  */
    /* JADX WARN: Code duplicated, block: B:101:0x0199  */
    /* JADX WARN: Code duplicated, block: B:110:0x008f A[EDGE_INSN: B:110:0x008f->B:33:0x008f BREAK  A[LOOP:0: B:30:0x006d->B:32:0x007a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[LOOP:0: B:30:0x006d->B:32:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x0109  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x0118  */
    /* JADX WARN: Code duplicated, block: B:78:0x011c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:85:0x0139  */
    /* JADX WARN: Code duplicated, block: B:87:0x0141  */
    /* JADX WARN: Code duplicated, block: B:88:0x0152  */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:97:0x0185  */
    public final boolean F() throws ExoPlaybackException {
        int iPosition;
        j72 j72Var;
        int iT;
        boolean zE;
        long j;
        int iJ;
        int i2;
        ArrayDeque arrayDeque;
        vw1 vw1Var;
        int i3;
        b bVar;
        rb6 rb6Var = this.K;
        if (rb6Var != null && this.l0 != 2 && !this.s0) {
            int i4 = this.b0;
            j42 j42Var = this.v;
            if (i4 < 0) {
                int iL = rb6Var.l();
                this.b0 = iL;
                if (iL >= 0) {
                    j42Var.e = rb6Var.g(iL);
                    j42Var.g();
                    if (this.l0 == 1) {
                        if (!this.Y) {
                            this.o0 = true;
                            rb6Var.e(this.b0, 0, 0L, 4);
                            this.b0 = -1;
                            j42Var.e = null;
                        }
                        this.l0 = 2;
                        return false;
                    }
                    if (this.W) {
                        this.W = false;
                        ByteBuffer byteBuffer = j42Var.e;
                        byteBuffer.getClass();
                        byteBuffer.put(B0);
                        rb6Var.e(this.b0, 38, 0L, 0);
                        this.b0 = -1;
                        j42Var.e = null;
                        this.n0 = true;
                        return true;
                    }
                    if (this.k0 == 1) {
                        i3 = 0;
                        while (true) {
                            bVar = this.L;
                            bVar.getClass();
                            if (i3 < bVar.q.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.L.q.get(i3);
                            ByteBuffer byteBuffer2 = j42Var.e;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr);
                            i3++;
                        }
                        this.k0 = 2;
                    }
                    ByteBuffer byteBuffer3 = j42Var.e;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    j72Var = this.c;
                    j72Var.j();
                    try {
                        iT = t(j72Var, j42Var, 0);
                        if (iT == -3) {
                            if (h()) {
                                this.r0 = this.q0;
                                return false;
                            }
                        } else {
                            if (iT == -5) {
                                if (this.k0 == 2) {
                                    j42Var.g();
                                    this.k0 = 1;
                                }
                                X(j72Var);
                                return true;
                            }
                            if (j42Var.e(4)) {
                                if (this.n0 && !j42Var.e(1)) {
                                    j42Var.g();
                                    if (this.k0 == 2) {
                                        this.k0 = 1;
                                        return true;
                                    }
                                } else if (!m0(j42Var)) {
                                    zE = j42Var.e(1073741824);
                                    if (zE) {
                                        vw1Var = j42Var.d;
                                        if (iPosition == 0) {
                                            vw1Var.getClass();
                                        } else {
                                            if (vw1Var.d == null) {
                                                int[] iArr = new int[1];
                                                vw1Var.d = iArr;
                                                vw1Var.f4426i.numBytesOfClearData = iArr;
                                            }
                                            int[] iArr2 = vw1Var.d;
                                            iArr2[0] = iArr2[0] + iPosition;
                                        }
                                    }
                                    j = j42Var.g;
                                    if (this.u0) {
                                        arrayDeque = this.z;
                                        if (arrayDeque.isEmpty()) {
                                            dda ddaVar = this.y0.d;
                                            b bVar2 = this.B;
                                            bVar2.getClass();
                                            ddaVar.a(j, bVar2);
                                        } else {
                                            dda ddaVar2 = ((bc6) arrayDeque.peekLast()).d;
                                            b bVar3 = this.B;
                                            bVar3.getClass();
                                            ddaVar2.a(j, bVar3);
                                        }
                                        this.u0 = false;
                                    }
                                    this.q0 = Math.max(this.q0, j);
                                    if (h() || j42Var.e(536870912)) {
                                        this.r0 = this.q0;
                                    }
                                    j42Var.j();
                                    if (j42Var.e(268435456)) {
                                        O(j42Var);
                                    }
                                    c0(j42Var);
                                    iJ = J(j42Var);
                                    i2 = this.b0;
                                    if (zE) {
                                        rb6Var.q(i2, j42Var.d, j, iJ);
                                    } else {
                                        ByteBuffer byteBuffer4 = j42Var.e;
                                        byteBuffer4.getClass();
                                        rb6Var.e(i2, byteBuffer4.limit(), j, iJ);
                                    }
                                    this.b0 = -1;
                                    j42Var.e = null;
                                    this.n0 = true;
                                    this.k0 = 0;
                                    this.x0.d++;
                                    return true;
                                }
                                return true;
                            }
                            this.r0 = this.q0;
                            if (this.k0 == 2) {
                                j42Var.g();
                                this.k0 = 1;
                            }
                            this.s0 = true;
                            if (!this.n0) {
                                d0();
                                return false;
                            }
                            if (!this.Y) {
                                this.o0 = true;
                                rb6Var.e(this.b0, 0, 0L, 4);
                                this.b0 = -1;
                                j42Var.e = null;
                                return false;
                            }
                        }
                    } catch (DecoderInputBuffer$InsufficientCapacityException e) {
                        U(e);
                        f0(0);
                        G();
                        return true;
                    }
                }
            } else {
                if (this.l0 == 1) {
                    if (!this.Y) {
                        this.o0 = true;
                        rb6Var.e(this.b0, 0, 0L, 4);
                        this.b0 = -1;
                        j42Var.e = null;
                    }
                    this.l0 = 2;
                    return false;
                }
                if (this.W) {
                    this.W = false;
                    ByteBuffer byteBuffer5 = j42Var.e;
                    byteBuffer5.getClass();
                    byteBuffer5.put(B0);
                    rb6Var.e(this.b0, 38, 0L, 0);
                    this.b0 = -1;
                    j42Var.e = null;
                    this.n0 = true;
                    return true;
                }
                if (this.k0 == 1) {
                    i3 = 0;
                    while (true) {
                        bVar = this.L;
                        bVar.getClass();
                        if (i3 < bVar.q.size()) {
                            break;
                            break;
                        }
                        byte[] bArr2 = (byte[]) this.L.q.get(i3);
                        ByteBuffer byteBuffer6 = j42Var.e;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr2);
                        i3++;
                    }
                    this.k0 = 2;
                }
                ByteBuffer byteBuffer7 = j42Var.e;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                j72Var = this.c;
                j72Var.j();
                iT = t(j72Var, j42Var, 0);
                if (iT == -3) {
                    if (h()) {
                        this.r0 = this.q0;
                        return false;
                    }
                } else {
                    if (iT == -5) {
                        if (this.k0 == 2) {
                            j42Var.g();
                            this.k0 = 1;
                        }
                        X(j72Var);
                        return true;
                    }
                    if (j42Var.e(4)) {
                        if (this.n0) {
                            if (!m0(j42Var)) {
                                zE = j42Var.e(1073741824);
                                if (zE) {
                                    vw1Var = j42Var.d;
                                    if (iPosition == 0) {
                                        vw1Var.getClass();
                                    } else {
                                        if (vw1Var.d == null) {
                                            int[] iArr3 = new int[1];
                                            vw1Var.d = iArr3;
                                            vw1Var.f4426i.numBytesOfClearData = iArr3;
                                        }
                                        int[] iArr4 = vw1Var.d;
                                        iArr4[0] = iArr4[0] + iPosition;
                                    }
                                }
                                j = j42Var.g;
                                if (this.u0) {
                                    arrayDeque = this.z;
                                    if (arrayDeque.isEmpty()) {
                                        dda ddaVar3 = ((bc6) arrayDeque.peekLast()).d;
                                        b bVar4 = this.B;
                                        bVar4.getClass();
                                        ddaVar3.a(j, bVar4);
                                    } else {
                                        dda ddaVar4 = this.y0.d;
                                        b bVar5 = this.B;
                                        bVar5.getClass();
                                        ddaVar4.a(j, bVar5);
                                    }
                                    this.u0 = false;
                                }
                                this.q0 = Math.max(this.q0, j);
                                if (h()) {
                                    this.r0 = this.q0;
                                } else {
                                    this.r0 = this.q0;
                                }
                                j42Var.j();
                                if (j42Var.e(268435456)) {
                                    O(j42Var);
                                }
                                c0(j42Var);
                                iJ = J(j42Var);
                                i2 = this.b0;
                                if (zE) {
                                    rb6Var.q(i2, j42Var.d, j, iJ);
                                } else {
                                    ByteBuffer byteBuffer8 = j42Var.e;
                                    byteBuffer8.getClass();
                                    rb6Var.e(i2, byteBuffer8.limit(), j, iJ);
                                }
                                this.b0 = -1;
                                j42Var.e = null;
                                this.n0 = true;
                                this.k0 = 0;
                                this.x0.d++;
                                return true;
                            }
                        } else if (!m0(j42Var)) {
                            zE = j42Var.e(1073741824);
                            if (zE) {
                                vw1Var = j42Var.d;
                                if (iPosition == 0) {
                                    vw1Var.getClass();
                                } else {
                                    if (vw1Var.d == null) {
                                        int[] iArr5 = new int[1];
                                        vw1Var.d = iArr5;
                                        vw1Var.f4426i.numBytesOfClearData = iArr5;
                                    }
                                    int[] iArr6 = vw1Var.d;
                                    iArr6[0] = iArr6[0] + iPosition;
                                }
                            }
                            j = j42Var.g;
                            if (this.u0) {
                                arrayDeque = this.z;
                                if (arrayDeque.isEmpty()) {
                                    dda ddaVar5 = ((bc6) arrayDeque.peekLast()).d;
                                    b bVar6 = this.B;
                                    bVar6.getClass();
                                    ddaVar5.a(j, bVar6);
                                } else {
                                    dda ddaVar6 = this.y0.d;
                                    b bVar7 = this.B;
                                    bVar7.getClass();
                                    ddaVar6.a(j, bVar7);
                                }
                                this.u0 = false;
                            }
                            this.q0 = Math.max(this.q0, j);
                            if (h()) {
                                this.r0 = this.q0;
                            } else {
                                this.r0 = this.q0;
                            }
                            j42Var.j();
                            if (j42Var.e(268435456)) {
                                O(j42Var);
                            }
                            c0(j42Var);
                            iJ = J(j42Var);
                            i2 = this.b0;
                            if (zE) {
                                rb6Var.q(i2, j42Var.d, j, iJ);
                            } else {
                                ByteBuffer byteBuffer9 = j42Var.e;
                                byteBuffer9.getClass();
                                rb6Var.e(i2, byteBuffer9.limit(), j, iJ);
                            }
                            this.b0 = -1;
                            j42Var.e = null;
                            this.n0 = true;
                            this.k0 = 0;
                            this.x0.d++;
                            return true;
                        }
                        return true;
                    }
                    this.r0 = this.q0;
                    if (this.k0 == 2) {
                        j42Var.g();
                        this.k0 = 1;
                    }
                    this.s0 = true;
                    if (!this.n0) {
                        d0();
                        return false;
                    }
                    if (!this.Y) {
                        this.o0 = true;
                        rb6Var.e(this.b0, 0, 0L, 4);
                        this.b0 = -1;
                        j42Var.e = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void G() {
        try {
            rb6 rb6Var = this.K;
            bxb.n(rb6Var);
            rb6Var.flush();
        } finally {
            i0();
        }
    }

    public final boolean H() {
        if (this.K == null) {
            return false;
        }
        int i2 = this.m0;
        if (i2 == 3 || ((this.T && !this.p0) || (this.U && this.o0))) {
            g0();
            return true;
        }
        if (i2 == 2) {
            int i3 = jya.a;
            bxb.m(i3 >= 23);
            if (i3 >= 23) {
                try {
                    r0();
                } catch (ExoPlaybackException e) {
                    te6.K0("Failed to update the DRM session, releasing the codec instead.", e);
                    g0();
                    return true;
                }
            }
        }
        G();
        return false;
    }

    public final List I(boolean z) {
        b bVar = this.B;
        bVar.getClass();
        a23 a23Var = this.s;
        ArrayList arrayListM = M(a23Var, bVar, z);
        if (!arrayListM.isEmpty() || !z) {
            return arrayListM;
        }
        ArrayList arrayListM2 = M(a23Var, bVar, false);
        if (!arrayListM2.isEmpty()) {
            te6.J0("Drm session requires secure decoder for " + bVar.n + ", but no secure decoder available. Trying to proceed with " + arrayListM2 + ".");
        }
        return arrayListM2;
    }

    public int J(j42 j42Var) {
        return 0;
    }

    public boolean K() {
        return false;
    }

    public abstract float L(float f, b[] bVarArr);

    public abstract ArrayList M(a23 a23Var, b bVar, boolean z);

    public abstract p52 N(yb6 yb6Var, b bVar, MediaCrypto mediaCrypto, float f);

    public abstract void O(j42 j42Var);

    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    public final void P(yb6 yb6Var, MediaCrypto mediaCrypto) {
        float fL;
        int i2;
        b bVar = this.B;
        bVar.getClass();
        String str = yb6Var.a;
        int i3 = jya.a;
        if (i3 < 23) {
            fL = -1.0f;
        } else {
            float f = this.J;
            b[] bVarArr = this.j;
            bVarArr.getClass();
            fL = L(f, bVarArr);
        }
        float f2 = fL > this.t ? fL : -1.0f;
        this.g.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p52 p52VarN = N(yb6Var, bVar, mediaCrypto, f2);
        if (i3 >= 31) {
            zx7 zx7Var = this.f;
            zx7Var.getClass();
            tl.p(p52VarN, zx7Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            rb6 rb6VarD = this.r.d(p52VarN);
            this.K = rb6VarD;
            rb6VarD.o(new iy4(this));
            Trace.endSection();
            this.g.getClass();
            float f3 = f2;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!yb6Var.e(bVar)) {
                String strC = b.c(bVar);
                Locale locale = Locale.US;
                te6.J0("Format exceeds selected codec's capabilities [" + strC + ", " + str + "]");
            }
            this.R = yb6Var;
            this.O = f3;
            this.L = bVar;
            if (i3 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i2 = 2;
                } else if (i3 < 24) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if (i3 < 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                i2 = 0;
            } else {
                String str3 = Build.DEVICE;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            }
            this.S = i2;
            this.T = i3 == 29 && "c2.android.aac.decoder".equals(str);
            this.U = i3 <= 23 && "OMX.google.vorbis.decoder".equals(str);
            this.V = i3 == 21 && "OMX.google.aac.decoder".equals(str);
            String str4 = yb6Var.a;
            this.Y = (i3 <= 25 && "OMX.rk.video_decoder.avc".equals(str4)) || (i3 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str4) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str4) || "OMX.bcm.vdec.avc.tunnel".equals(str4) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str4) || "OMX.bcm.vdec.hevc.tunnel".equals(str4) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str4))) || (("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && yb6Var.f) || K());
            this.K.getClass();
            if (this.f4197h == 2) {
                this.g.getClass();
                this.a0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.x0.b++;
            V(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean Q(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        b bVar = this.C;
        return bVar == null || !Objects.equals(bVar.n, MimeTypes.AUDIO_OPUS) || j - j2 > 80000;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void R() throws ExoPlaybackException {
        b bVar;
        ab6 ab6Var;
        if (this.K != null || this.g0 || (bVar = this.B) == null) {
            return;
        }
        String str = bVar.n;
        if (this.E == null && o0(bVar)) {
            C();
            boolean zEquals = MimeTypes.AUDIO_AAC.equals(str);
            gi0 gi0Var = this.x;
            if (zEquals || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                gi0Var.getClass();
                gi0Var.l = 32;
            } else {
                gi0Var.getClass();
                gi0Var.l = 1;
            }
            this.g0 = true;
            return;
        }
        k0(this.E);
        if (this.D == null) {
            try {
                ab6Var = this.D;
                if (ab6Var != null && (ab6Var.D() == 3 || this.D.D() == 4)) {
                    ab6 ab6Var2 = this.D;
                    bxb.n(str);
                    ab6Var2.getClass();
                }
                S(this.G, false);
            } catch (MediaCodecRenderer$DecoderInitializationException e) {
                throw d(e, bVar, false, 4001);
            }
        } else {
            bxb.m(this.G == null);
            ab6 ab6Var3 = this.D;
            ab6Var3.getClass();
            boolean z = h34.a;
            if (ab6Var3.y() != null) {
                ab6Var = this.D;
                if (ab6Var != null) {
                    ab6 ab6Var4 = this.D;
                    bxb.n(str);
                    ab6Var4.getClass();
                }
                S(this.G, false);
            }
        }
        MediaCrypto mediaCrypto = this.G;
        if (mediaCrypto == null || this.K != null) {
            return;
        }
        mediaCrypto.release();
        this.G = null;
    }

    public final void S(MediaCrypto mediaCrypto, boolean z) throws MediaCodecRenderer$DecoderInitializationException {
        b bVar = this.B;
        bVar.getClass();
        if (this.P == null) {
            try {
                List listI = I(z);
                this.P = new ArrayDeque();
                ArrayList arrayList = (ArrayList) listI;
                if (!arrayList.isEmpty()) {
                    this.P.add((yb6) arrayList.get(0));
                }
                this.Q = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(bVar, e, z, -49998);
            }
        }
        if (this.P.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(bVar, (Throwable) null, z, -49999);
        }
        ArrayDeque arrayDeque = this.P;
        arrayDeque.getClass();
        while (this.K == null) {
            yb6 yb6Var = (yb6) arrayDeque.peekFirst();
            yb6Var.getClass();
            if (!T(bVar) || !n0(yb6Var)) {
                return;
            }
            try {
                P(yb6Var, mediaCrypto);
            } catch (Exception e2) {
                te6.K0("Failed to initialize decoder: " + yb6Var, e2);
                arrayDeque.removeFirst();
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(bVar, e2, z, yb6Var);
                U(mediaCodecRenderer$DecoderInitializationException);
                if (this.Q == null) {
                    this.Q = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.Q = this.Q.copyWithFallbackException(mediaCodecRenderer$DecoderInitializationException);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.Q;
                }
            }
        }
        this.P = null;
    }

    public boolean T(b bVar) {
        return true;
    }

    public abstract void U(Exception exc);

    public abstract void V(String str, long j, long j2);

    public abstract void W(String str);

    /* JADX WARN: Code duplicated, block: B:43:0x0095  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public n42 X(j72 j72Var) throws ExoPlaybackException {
        b bVar;
        int i2;
        boolean z = true;
        this.u0 = true;
        b bVar2 = (b) j72Var.c;
        bVar2.getClass();
        String str = bVar2.n;
        if (str == null) {
            throw d(new IllegalArgumentException("Sample MIME type is null."), bVar2, false, 4005);
        }
        if (!str.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1) || bVar2.q.isEmpty()) {
            bVar = bVar2;
        } else {
            mx3 mx3VarA = bVar2.a();
            mx3VarA.p = null;
            bVar = new b(mx3VarA);
        }
        ab6 ab6Var = (ab6) j72Var.b;
        ab6 ab6Var2 = this.E;
        this.E = ab6Var;
        this.B = bVar;
        if (this.g0) {
            this.i0 = true;
            return null;
        }
        rb6 rb6Var = this.K;
        if (rb6Var == null) {
            this.P = null;
            R();
            return null;
        }
        yb6 yb6Var = this.R;
        yb6Var.getClass();
        b bVar3 = this.L;
        bVar3.getClass();
        if (this.D != this.E) {
            if (this.n0) {
                this.l0 = 1;
                this.m0 = 3;
            } else {
                g0();
                R();
            }
            return new n42(yb6Var.a, bVar3, bVar, 0, 128);
        }
        boolean z2 = this.E != this.D;
        bxb.m(!z2 || jya.a >= 23);
        n42 n42VarA = A(yb6Var, bVar3, bVar);
        int i3 = n42VarA.d;
        if (i3 != 0) {
            i2 = 16;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        g0.e();
                        return null;
                    }
                    if (q0(bVar)) {
                        this.L = bVar;
                        if (z2 && !D()) {
                            i2 = 2;
                        }
                    }
                } else if (q0(bVar)) {
                    this.j0 = true;
                    this.k0 = 1;
                    int i4 = this.S;
                    if (i4 != 2 && (i4 != 1 || bVar.u != bVar3.u || bVar.v != bVar3.v)) {
                        z = false;
                    }
                    this.W = z;
                    this.L = bVar;
                    if (z2 && !D()) {
                        i2 = 2;
                    }
                }
            } else if (q0(bVar)) {
                this.L = bVar;
                if (z2) {
                    if (!D()) {
                        i2 = 2;
                    }
                } else if (this.n0) {
                    this.l0 = 1;
                    if (this.U) {
                        this.m0 = 3;
                        i2 = 2;
                    } else {
                        this.m0 = 1;
                    }
                }
            }
            if (i3 != 0) {
                return (this.K == rb6Var || this.m0 == 3) ? new n42(yb6Var.a, bVar3, bVar, 0, i2) : n42VarA;
            }
            return n42VarA;
        }
        if (this.n0) {
            this.l0 = 1;
            this.m0 = 3;
        } else {
            g0();
            R();
        }
        i2 = 0;
        if (i3 != 0) {
            if (this.K == rb6Var) {
            }
        }
        return n42VarA;
    }

    public abstract void Y(b bVar, MediaFormat mediaFormat);

    public void a0(long j) {
        this.z0 = j;
        while (true) {
            ArrayDeque arrayDeque = this.z;
            if (arrayDeque.isEmpty() || j < ((bc6) arrayDeque.peek()).a) {
                return;
            }
            bc6 bc6Var = (bc6) arrayDeque.poll();
            bc6Var.getClass();
            l0(bc6Var);
            b0();
        }
    }

    public abstract void b0();

    public final void d0() throws ExoPlaybackException {
        int i2 = this.m0;
        if (i2 == 1) {
            G();
            return;
        }
        if (i2 == 2) {
            G();
            r0();
        } else if (i2 != 3) {
            this.t0 = true;
            h0();
        } else {
            g0();
            R();
        }
    }

    public abstract boolean e0(long j, long j2, rb6 rb6Var, ByteBuffer byteBuffer, int i2, int i3, int i4, long j3, boolean z, boolean z2, b bVar);

    public final boolean f0(int i2) throws ExoPlaybackException {
        j72 j72Var = this.c;
        j72Var.j();
        j42 j42Var = this.u;
        j42Var.g();
        int iT = t(j72Var, j42Var, i2 | 4);
        if (iT == -5) {
            X(j72Var);
            return true;
        }
        if (iT != -4 || !j42Var.e(4)) {
            return false;
        }
        this.s0 = true;
        d0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0() {
        try {
            rb6 rb6Var = this.K;
            if (rb6Var != null) {
                rb6Var.release();
                this.x0.c++;
                yb6 yb6Var = this.R;
                yb6Var.getClass();
                W(yb6Var.a);
            }
            this.K = null;
            try {
                MediaCrypto mediaCrypto = this.G;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.G = null;
                k0(null);
                j0();
            }
        } catch (Throwable th) {
            this.K = null;
            try {
                MediaCrypto mediaCrypto2 = this.G;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.G = null;
                k0(null);
                j0();
            }
        }
    }

    public abstract void h0();

    public void i0() {
        this.b0 = -1;
        this.v.e = null;
        this.c0 = -1;
        this.d0 = null;
        this.a0 = C.TIME_UNSET;
        this.o0 = false;
        this.Z = C.TIME_UNSET;
        this.n0 = false;
        this.W = false;
        this.X = false;
        this.e0 = false;
        this.f0 = false;
        this.q0 = C.TIME_UNSET;
        this.r0 = C.TIME_UNSET;
        this.z0 = C.TIME_UNSET;
        this.l0 = 0;
        this.m0 = 0;
        this.k0 = this.j0 ? 1 : 0;
    }

    public final void j0() {
        i0();
        this.w0 = null;
        this.P = null;
        this.R = null;
        this.L = null;
        this.M = null;
        this.N = false;
        this.p0 = false;
        this.O = -1.0f;
        this.S = 0;
        this.T = false;
        this.U = false;
        this.V = false;
        this.Y = false;
        this.j0 = false;
        this.k0 = 0;
    }

    @Override // defpackage.tg0
    public boolean k() {
        boolean zIsReady;
        if (this.B == null) {
            return false;
        }
        if (h()) {
            zIsReady = this.n;
        } else {
            w49 w49Var = this.f4198i;
            w49Var.getClass();
            zIsReady = w49Var.isReady();
        }
        if (zIsReady || this.c0 >= 0) {
            return true;
        }
        if (this.a0 == C.TIME_UNSET) {
            return false;
        }
        this.g.getClass();
        return SystemClock.elapsedRealtime() < this.a0;
    }

    public final void k0(ab6 ab6Var) {
        ab6 ab6Var2 = this.D;
        this.D = ab6Var;
    }

    @Override // defpackage.tg0
    public void l() {
        this.B = null;
        l0(bc6.e);
        this.z.clear();
        H();
    }

    public final void l0(bc6 bc6Var) {
        this.y0 = bc6Var;
        if (bc6Var.c != C.TIME_UNSET) {
            this.A0 = true;
            Z();
        }
    }

    public boolean m0(j42 j42Var) {
        return false;
    }

    @Override // defpackage.tg0
    public void n(long j, boolean z) throws ExoPlaybackException {
        this.s0 = false;
        this.t0 = false;
        this.v0 = false;
        if (this.g0) {
            this.x.g();
            this.w.g();
            this.h0 = false;
            ad7 ad7Var = this.A;
            ad7Var.getClass();
            ad7Var.d = e30.a;
            ad7Var.c = 0;
            ad7Var.b = 2;
        } else if (H()) {
            R();
        }
        if (this.y0.d.h() > 0) {
            this.u0 = true;
        }
        this.y0.d.b();
        this.z.clear();
    }

    public boolean n0(yb6 yb6Var) {
        return true;
    }

    public boolean o0(b bVar) {
        return false;
    }

    public abstract int p0(a23 a23Var, b bVar);

    public final boolean q0(b bVar) throws ExoPlaybackException {
        if (jya.a >= 23 && this.K != null && this.m0 != 3 && this.f4197h != 0) {
            float f = this.J;
            bVar.getClass();
            b[] bVarArr = this.j;
            bVarArr.getClass();
            float fL = L(f, bVarArr);
            float f2 = this.O;
            if (f2 != fL) {
                if (fL == -1.0f) {
                    if (this.n0) {
                        this.l0 = 1;
                        this.m0 = 3;
                        return false;
                    }
                    g0();
                    R();
                    return false;
                }
                if (f2 != -1.0f || fL > this.t) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fL);
                    rb6 rb6Var = this.K;
                    rb6Var.getClass();
                    rb6Var.b(bundle);
                    this.O = fL;
                }
            }
        }
        return true;
    }

    public final void r0() {
        ab6 ab6Var = this.E;
        ab6Var.getClass();
        ab6Var.x();
        k0(this.E);
        this.l0 = 0;
        this.m0 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // defpackage.tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(io.bidmachine.media3.common.b[] r13, long r14, long r16, defpackage.xe6 r18) {
        /*
            r12 = this;
            bc6 r13 = r12.y0
            long r0 = r13.c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L1e
            bc6 r4 = new bc6
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.l0(r4)
            return
        L1e:
            java.util.ArrayDeque r13 = r12.z
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L52
            long r0 = r12.q0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L36
            long r4 = r12.z0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L52
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L52
        L36:
            bc6 r5 = new bc6
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.l0(r5)
            bc6 r13 = r12.y0
            long r13 = r13.c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L51
            r12.b0()
        L51:
            return
        L52:
            bc6 r5 = new bc6
            long r6 = r12.q0
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc6.s(io.bidmachine.media3.common.b[], long, long, xe6):void");
    }

    public final void s0(long j) {
        b bVar = (b) this.y0.d.f(j);
        if (bVar == null && this.A0 && this.M != null) {
            bVar = (b) this.y0.d.e();
        }
        if (bVar != null) {
            this.C = bVar;
        } else if (!this.N || this.C == null) {
            return;
        }
        b bVar2 = this.C;
        bVar2.getClass();
        Y(bVar2, this.M);
        this.N = false;
        this.A0 = false;
    }

    @Override // defpackage.tg0
    public void u(long j, long j2) throws ExoPlaybackException {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.v0) {
            this.v0 = false;
            d0();
        }
        ExoPlaybackException exoPlaybackException = this.w0;
        if (exoPlaybackException != null) {
            this.w0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.t0) {
                h0();
                return;
            }
            if (this.B != null || f0(2)) {
                R();
                if (this.g0) {
                    Trace.beginSection("bypassRender");
                    while (z(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.K != null) {
                    this.g.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (E(j, j2)) {
                        long j3 = this.H;
                        if (j3 != C.TIME_UNSET) {
                            this.g.getClass();
                            z2 = SystemClock.elapsedRealtime() - jElapsedRealtime < j3;
                        }
                        if (!z2) {
                            break;
                        }
                    }
                    while (F()) {
                        long j4 = this.H;
                        if (j4 != C.TIME_UNSET) {
                            this.g.getClass();
                            z = SystemClock.elapsedRealtime() - jElapsedRealtime < j4;
                        }
                        if (!z) {
                            break;
                        }
                    }
                    Trace.endSection();
                } else {
                    i42 i42Var = this.x0;
                    int i2 = i42Var.e;
                    w49 w49Var = this.f4198i;
                    w49Var.getClass();
                    i42Var.e = i2 + w49Var.skipData(j - this.k);
                    f0(1);
                }
                synchronized (this.x0) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw d(e, this.B, false, jya.w(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z4 = e2 instanceof MediaCodec.CodecException;
            if (!z4) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            U(e2);
            if (z4 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z3 = true;
            }
            if (z3) {
                g0();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionB = B(e2, this.R);
            throw d(mediaCodecDecoderExceptionB, this.B, z3, mediaCodecDecoderExceptionB.errorCode == 1101 ? 4006 : 4003);
        }
    }

    @Override // defpackage.tg0
    public void w(float f, float f2) throws ExoPlaybackException {
        this.I = f;
        this.J = f2;
        q0(this.L);
    }

    @Override // defpackage.tg0
    public final int x(b bVar) throws ExoPlaybackException {
        try {
            return p0(this.s, bVar);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw d(e, bVar, false, 4002);
        }
    }

    @Override // defpackage.tg0
    public final int y() {
        return 8;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02e5  */
    public final boolean z(long j, long j2) throws ExoPlaybackException {
        gi0 gi0Var;
        int length;
        ByteBuffer byteBuffer;
        bxb.m(!this.t0);
        gi0 gi0Var2 = this.x;
        if (gi0Var2.l()) {
            ByteBuffer byteBuffer2 = gi0Var2.e;
            int i2 = this.c0;
            int i3 = gi0Var2.k;
            long j3 = gi0Var2.g;
            boolean zQ = Q(this.l, gi0Var2.j);
            boolean zE = gi0Var2.e(4);
            b bVar = this.C;
            bVar.getClass();
            gi0Var = gi0Var2;
            if (!e0(j, j2, null, byteBuffer2, i2, 0, i3, j3, zQ, zE, bVar)) {
                return false;
            }
            a0(gi0Var.j);
            gi0Var.g();
        } else {
            gi0Var = gi0Var2;
        }
        if (this.s0) {
            this.t0 = true;
            return false;
        }
        boolean z = this.h0;
        j42 j42Var = this.w;
        if (z) {
            bxb.m(gi0Var.k(j42Var));
            this.h0 = false;
        }
        if (this.i0) {
            if (gi0Var.l()) {
                return true;
            }
            C();
            this.i0 = false;
            R();
            if (!this.g0) {
                return false;
            }
        }
        bxb.m(!this.s0);
        j72 j72Var = this.c;
        j72Var.j();
        j42Var.g();
        while (true) {
            j42Var.g();
            int iT = t(j72Var, j42Var, 0);
            if (iT == -5) {
                X(j72Var);
                break;
            }
            if (iT != -4) {
                if (iT != -3) {
                    g0.e();
                    return false;
                }
                if (!h()) {
                    break;
                }
                this.r0 = this.q0;
                break;
            }
            if (j42Var.e(4)) {
                this.s0 = true;
                this.r0 = this.q0;
                break;
            }
            this.q0 = Math.max(this.q0, j42Var.g);
            if (h() || this.v.e(536870912)) {
                this.r0 = this.q0;
            }
            byte[] bArr = null;
            if (this.u0) {
                b bVar2 = this.B;
                bVar2.getClass();
                this.C = bVar2;
                if (Objects.equals(bVar2.n, MimeTypes.AUDIO_OPUS) && !this.C.q.isEmpty()) {
                    byte[] bArr2 = (byte[]) this.C.q.get(0);
                    int i4 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                    mx3 mx3VarA = this.C.a();
                    mx3VarA.F = i4;
                    this.C = new b(mx3VarA);
                }
                Y(this.C, null);
                this.u0 = false;
            }
            j42Var.j();
            b bVar3 = this.C;
            if (bVar3 == null || !Objects.equals(bVar3.n, MimeTypes.AUDIO_OPUS)) {
                gi0Var = gi0Var;
            } else {
                if (j42Var.e(268435456)) {
                    j42Var.c = this.C;
                    O(j42Var);
                }
                if (this.l - j42Var.g <= 80000) {
                    List list = this.C.q;
                    ad7 ad7Var = this.A;
                    ad7Var.getClass();
                    j42Var.e.getClass();
                    if (j42Var.e.limit() - j42Var.e.position() == 0) {
                        gi0Var = gi0Var;
                    } else {
                        if (ad7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                            bArr = (byte[]) list.get(0);
                        }
                        ByteBuffer byteBuffer3 = j42Var.e;
                        int iPosition = byteBuffer3.position();
                        int iLimit = byteBuffer3.limit();
                        int i5 = iLimit - iPosition;
                        int i6 = (i5 + 255) / 255;
                        int i7 = i6 + 27 + i5;
                        if (ad7Var.b == 2) {
                            length = bArr != null ? bArr.length + 28 : 47;
                            i7 = length + 44 + i7;
                        } else {
                            length = 0;
                        }
                        if (((ByteBuffer) ad7Var.d).capacity() < i7) {
                            ad7Var.d = ByteBuffer.allocate(i7).order(ByteOrder.LITTLE_ENDIAN);
                        } else {
                            ((ByteBuffer) ad7Var.d).clear();
                        }
                        ByteBuffer byteBuffer4 = (ByteBuffer) ad7Var.d;
                        if (ad7Var.b == 2) {
                            if (bArr != null) {
                                ad7.e(byteBuffer4, 0L, 0, 1, true);
                                byteBuffer = byteBuffer4;
                                byteBuffer.put(r34.l(bArr.length));
                                byteBuffer.put(bArr);
                                byteBuffer.putInt(22, jya.n(byteBuffer.arrayOffset(), bArr.length + 28, 0, byteBuffer.array()));
                                byteBuffer.position(bArr.length + 28);
                            } else {
                                byteBuffer = byteBuffer4;
                                byteBuffer.put(ad7.e);
                            }
                            byteBuffer.put(ad7.f);
                        } else {
                            gi0Var = gi0Var;
                            byteBuffer = byteBuffer4;
                        }
                        int iF0 = ad7Var.c + ((int) ((hw6.f0(byteBuffer3.get(0), byteBuffer3.limit() > 1 ? byteBuffer3.get(1) : (byte) 0) * 48000) / 1000000));
                        ad7Var.c = iF0;
                        ad7.e(byteBuffer, iF0, ad7Var.b, i6, false);
                        for (int i8 = 0; i8 < i6; i8++) {
                            if (i5 >= 255) {
                                byteBuffer.put((byte) -1);
                                i5 -= 255;
                            } else {
                                byteBuffer.put((byte) i5);
                                i5 = 0;
                            }
                        }
                        while (iPosition < iLimit) {
                            byteBuffer.put(byteBuffer3.get(iPosition));
                            iPosition++;
                        }
                        byteBuffer3.position(byteBuffer3.limit());
                        byteBuffer.flip();
                        if (ad7Var.b == 2) {
                            byteBuffer.putInt(length + 66, jya.n(byteBuffer.arrayOffset() + length + 44, byteBuffer.limit() - byteBuffer.position(), 0, byteBuffer.array()));
                        } else {
                            byteBuffer.putInt(22, jya.n(byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position(), 0, byteBuffer.array()));
                        }
                        ad7Var.b++;
                        ad7Var.d = byteBuffer;
                        j42Var.g();
                        j42Var.i(((ByteBuffer) ad7Var.d).remaining());
                        j42Var.e.put((ByteBuffer) ad7Var.d);
                        j42Var.j();
                    }
                } else {
                    gi0Var = gi0Var;
                }
            }
            if (gi0Var.l()) {
                long j4 = this.l;
                gi0Var = gi0Var;
                if (Q(j4, gi0Var.j) == Q(j4, j42Var.g)) {
                }
                this.h0 = true;
                break;
            }
            gi0Var = gi0Var;
            if (!gi0Var.k(j42Var)) {
                this.h0 = true;
                break;
            }
        }
        if (gi0Var.l()) {
            gi0Var.j();
        }
        return gi0Var.l() || this.s0 || this.i0;
    }

    public void Z() {
    }

    public void c0(j42 j42Var) {
    }
}
