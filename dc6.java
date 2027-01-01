package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.g0;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer$InsufficientCapacityException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tapjoy.TJAdUnitConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class dc6 extends ug0 {
    public static final byte[] D0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public ox3 A;
    public long A0;
    public gz6 B;
    public long B0;
    public gz6 C;
    public int C0;
    public MediaCrypto D;
    public boolean E;
    public final long F;
    public float G;
    public float H;
    public sb6 I;
    public ox3 J;
    public MediaFormat K;
    public boolean L;
    public float M;
    public ArrayDeque N;
    public MediaCodecRenderer$DecoderInitializationException O;
    public xb6 P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public iw0 b0;
    public long c0;
    public int d0;
    public int e0;
    public ByteBuffer f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public final qb6 m;
    public int m0;
    public final a23 n;
    public int n0;
    public final float o;
    public int o0;
    public final k42 p;
    public boolean p0;
    public final k42 q;
    public boolean q0;
    public final k42 r;
    public boolean r0;
    public final hi0 s;
    public long s0;
    public final dda t;
    public long t0;
    public final ArrayList u;
    public boolean u0;
    public final MediaCodec.BufferInfo v;
    public boolean v0;
    public final long[] w;
    public boolean w0;
    public final long[] x;
    public boolean x0;
    public final long[] y;
    public ExoPlaybackException y0;
    public ox3 z;
    public i42 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc6(int i2, qb6 qb6Var, float f) {
        super(i2);
        a23 a23Var = a23.f;
        this.m = qb6Var;
        this.n = a23Var;
        this.o = f;
        this.p = new k42(0);
        this.q = new k42(0);
        this.r = new k42(2);
        hi0 hi0Var = new hi0(2);
        hi0Var.k = 32;
        this.s = hi0Var;
        this.t = new dda(1);
        this.u = new ArrayList();
        this.v = new MediaCodec.BufferInfo();
        this.G = 1.0f;
        this.H = 1.0f;
        this.F = C.TIME_UNSET;
        this.w = new long[10];
        this.x = new long[10];
        this.y = new long[10];
        this.A0 = C.TIME_UNSET;
        e0(C.TIME_UNSET);
        hi0Var.i(0);
        hi0Var.d.order(ByteOrder.nativeOrder());
        this.M = -1.0f;
        this.Q = 0;
        this.m0 = 0;
        this.d0 = -1;
        this.e0 = -1;
        this.c0 = C.TIME_UNSET;
        this.s0 = C.TIME_UNSET;
        this.t0 = C.TIME_UNSET;
        this.n0 = 0;
        this.o0 = 0;
    }

    public final boolean A() throws ExoPlaybackException {
        if (!this.p0) {
            j0();
            return true;
        }
        this.n0 = 1;
        if (this.S || this.U) {
            this.o0 = 3;
            return false;
        }
        this.o0 = 2;
        return true;
    }

    public final boolean B(long j, long j2) throws ExoPlaybackException {
        boolean z;
        MediaCodec.BufferInfo bufferInfo;
        boolean zX;
        int iD;
        boolean z2;
        int i2 = this.e0;
        MediaCodec.BufferInfo bufferInfo2 = this.v;
        if (i2 < 0) {
            if (this.V && this.q0) {
                try {
                    iD = this.I.d(bufferInfo2);
                } catch (IllegalStateException unused) {
                    W();
                    if (this.v0) {
                        Z();
                    }
                }
            } else {
                iD = this.I.d(bufferInfo2);
            }
            if (iD < 0) {
                if (iD != -2) {
                    if (this.a0 && (this.u0 || this.n0 == 2)) {
                        W();
                        return false;
                    }
                    return false;
                }
                this.r0 = true;
                MediaFormat mediaFormatF = this.I.f();
                if (this.Q != 0 && mediaFormatF.getInteger(TJAdUnitConstants.String.WIDTH) == 32 && mediaFormatF.getInteger(TJAdUnitConstants.String.HEIGHT) == 32) {
                    this.Z = true;
                    return true;
                }
                if (this.X) {
                    mediaFormatF.setInteger("channel-count", 1);
                }
                this.K = mediaFormatF;
                this.L = true;
                return true;
            }
            if (this.Z) {
                this.Z = false;
                this.I.A(iD, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                W();
                return false;
            }
            this.e0 = iD;
            ByteBuffer byteBufferM = this.I.m(iD);
            this.f0 = byteBufferM;
            if (byteBufferM != null) {
                byteBufferM.position(bufferInfo2.offset);
                this.f0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.W && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0) {
                long j3 = this.s0;
                if (j3 != C.TIME_UNSET) {
                    bufferInfo2.presentationTimeUs = j3;
                }
            }
            long j4 = bufferInfo2.presentationTimeUs;
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z2 = false;
                    break;
                }
                if (((Long) arrayList.get(i3)).longValue() == j4) {
                    arrayList.remove(i3);
                    z2 = true;
                    break;
                }
                i3++;
            }
            this.g0 = z2;
            long j5 = this.t0;
            long j6 = bufferInfo2.presentationTimeUs;
            this.h0 = j5 == j6;
            k0(j6);
        }
        if (this.V && this.q0) {
            try {
                z = false;
                bufferInfo = bufferInfo2;
                try {
                    zX = X(j, j2, this.I, this.f0, this.e0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.g0, this.h0, this.A);
                } catch (IllegalStateException unused2) {
                    W();
                    if (!this.v0) {
                        return z;
                    }
                    Z();
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            bufferInfo = bufferInfo2;
            zX = X(j, j2, this.I, this.f0, this.e0, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.g0, this.h0, this.A);
        }
        if (!zX) {
            return z;
        }
        T(bufferInfo.presentationTimeUs);
        boolean z3 = (bufferInfo.flags & 4) != 0 ? true : z;
        this.e0 = -1;
        this.f0 = null;
        if (!z3) {
            return 1;
        }
        W();
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0188  */
    /* JADX WARN: Code duplicated, block: B:106:0x0190  */
    /* JADX WARN: Code duplicated, block: B:108:0x019a  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01af A[LOOP:2: B:113:0x01ad->B:114:0x01af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:120:0x020c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0215  */
    /* JADX WARN: Code duplicated, block: B:126:0x0222  */
    /* JADX WARN: Code duplicated, block: B:129:0x023f  */
    /* JADX WARN: Code duplicated, block: B:132:0x024b A[Catch: CryptoException -> 0x0250, TRY_ENTER, TryCatch #1 {CryptoException -> 0x0250, blocks: (B:132:0x024b, B:136:0x0252), top: B:148:0x0249 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0252 A[Catch: CryptoException -> 0x0250, TRY_LEAVE, TryCatch #1 {CryptoException -> 0x0250, blocks: (B:132:0x024b, B:136:0x0252), top: B:148:0x0249 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[LOOP:0: B:30:0x0072->B:32:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0 A[Catch: CryptoException -> 0x00f2, TRY_LEAVE, TryCatch #0 {CryptoException -> 0x00f2, blocks: (B:58:0x00da, B:61:0x00e0), top: B:146:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x0116  */
    /* JADX WARN: Code duplicated, block: B:76:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0120  */
    /* JADX WARN: Code duplicated, block: B:78:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x0149  */
    /* JADX WARN: Code duplicated, block: B:90:0x0152  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0174  */
    /* JADX WARN: Code duplicated, block: B:97:0x0178  */
    public final boolean C() throws ExoPlaybackException {
        vw1 vw1Var;
        int iPosition;
        b72 b72Var;
        int iP;
        boolean zE;
        long jMax;
        iw0 iw0Var;
        sb6 sb6Var;
        int i2;
        ox3 ox3Var;
        ByteBuffer byteBuffer;
        int i3;
        int i4;
        int iQ;
        ByteBuffer byteBuffer2;
        int iPosition2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        sb6 sb6Var2 = this.I;
        if (sb6Var2 != null && this.n0 != 2 && !this.u0) {
            int i10 = this.d0;
            k42 k42Var = this.q;
            if (i10 < 0) {
                int iL = sb6Var2.l();
                this.d0 = iL;
                if (iL >= 0) {
                    k42Var.d = this.I.g(iL);
                    k42Var.g();
                    if (this.n0 == 1) {
                        if (!this.a0) {
                            this.q0 = true;
                            this.I.e(this.d0, 0, 0L, 4);
                            this.d0 = -1;
                            k42Var.d = null;
                        }
                        this.n0 = 2;
                        return false;
                    }
                    if (this.Y) {
                        this.Y = false;
                        k42Var.d.put(D0);
                        this.I.e(this.d0, 38, 0L, 0);
                        this.d0 = -1;
                        k42Var.d = null;
                        this.p0 = true;
                        return true;
                    }
                    if (this.m0 == 1) {
                        for (i9 = 0; i9 < this.J.n.size(); i9++) {
                            k42Var.d.put((byte[]) this.J.n.get(i9));
                        }
                        this.m0 = 2;
                    }
                    ByteBuffer byteBuffer3 = k42Var.d;
                    vw1Var = k42Var.c;
                    iPosition = byteBuffer3.position();
                    b72Var = this.b;
                    b72Var.o();
                    try {
                        iP = p(b72Var, k42Var, 0);
                        if (f()) {
                            this.t0 = this.s0;
                        }
                        if (iP != -3) {
                            if (iP == -5) {
                                if (this.m0 == 2) {
                                    k42Var.g();
                                    this.m0 = 1;
                                }
                                Q(b72Var);
                                return true;
                            }
                            if (k42Var.e(4)) {
                                if (!this.p0 || k42Var.e(1)) {
                                    zE = k42Var.e(1073741824);
                                    if (zE) {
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
                                    if (this.R && !zE) {
                                        byteBuffer2 = k42Var.d;
                                        iPosition2 = byteBuffer2.position();
                                        i5 = 0;
                                        i6 = 0;
                                        while (true) {
                                            i7 = i5 + 1;
                                            if (i7 >= iPosition2) {
                                                byteBuffer2.clear();
                                                break;
                                            }
                                            i8 = byteBuffer2.get(i5) & 255;
                                            if (i6 == 3) {
                                                if (i8 == 1 && (byteBuffer2.get(i7) & 31) == 7) {
                                                    ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
                                                    byteBufferDuplicate.position(i5 - 3);
                                                    byteBufferDuplicate.limit(iPosition2);
                                                    byteBuffer2.position(0);
                                                    byteBuffer2.put(byteBufferDuplicate);
                                                    break;
                                                }
                                            } else if (i8 == 0) {
                                                i6++;
                                            }
                                            if (i8 != 0) {
                                                i6 = 0;
                                            }
                                            i5 = i7;
                                        }
                                        if (k42Var.d.position() != 0) {
                                            this.R = false;
                                        }
                                    }
                                    jMax = k42Var.f;
                                    iw0Var = this.b0;
                                    if (iw0Var != null) {
                                        ox3Var = this.z;
                                        if (iw0Var.c == 0) {
                                            iw0Var.b = jMax;
                                        }
                                        if (!iw0Var.a) {
                                            byteBuffer = k42Var.d;
                                            byteBuffer.getClass();
                                            i4 = 0;
                                            for (i3 = 0; i3 < 4; i3++) {
                                                i4 = (i4 << 8) | (byteBuffer.get(i3) & 255);
                                            }
                                            iQ = mq5.Q(i4);
                                            if (iQ == -1) {
                                                iw0Var.a = true;
                                                iw0Var.c = 0L;
                                                iw0Var.b = k42Var.f;
                                                hw6.u0();
                                                jMax = k42Var.f;
                                            } else {
                                                jMax = Math.max(0L, ((iw0Var.c - 529) * 1000000) / ox3Var.z) + iw0Var.b;
                                                iw0Var.c += (long) iQ;
                                            }
                                        }
                                        long j = this.s0;
                                        iw0 iw0Var2 = this.b0;
                                        ox3 ox3Var2 = this.z;
                                        iw0Var2.getClass();
                                        this.s0 = Math.max(j, Math.max(0L, ((iw0Var2.c - 529) * 1000000) / ox3Var2.z) + iw0Var2.b);
                                    }
                                    if (k42Var.e(Integer.MIN_VALUE)) {
                                        this.u.add(Long.valueOf(jMax));
                                    }
                                    if (this.w0) {
                                        this.t.a(jMax, this.z);
                                        this.w0 = false;
                                    }
                                    this.s0 = Math.max(this.s0, jMax);
                                    k42Var.j();
                                    if (k42Var.e(268435456)) {
                                        J(k42Var);
                                    }
                                    V(k42Var);
                                    sb6Var = this.I;
                                    i2 = this.d0;
                                    try {
                                        if (zE) {
                                            sb6Var.C(i2, vw1Var, jMax);
                                        } else {
                                            sb6Var.e(i2, k42Var.d.limit(), jMax, 0);
                                        }
                                        this.d0 = -1;
                                        k42Var.d = null;
                                        this.p0 = true;
                                        this.m0 = 0;
                                        this.z0.d++;
                                        return true;
                                    } catch (MediaCodec.CryptoException e) {
                                        throw c(e, this.z, false, iya.l(e.getErrorCode()));
                                    }
                                }
                                k42Var.g();
                                if (this.m0 == 2) {
                                    this.m0 = 1;
                                    return true;
                                }
                                return true;
                            }
                            if (this.m0 == 2) {
                                k42Var.g();
                                this.m0 = 1;
                            }
                            this.u0 = true;
                            if (!this.p0) {
                                W();
                                return false;
                            }
                            try {
                                if (this.a0) {
                                    this.q0 = true;
                                    this.I.e(this.d0, 0, 0L, 4);
                                    this.d0 = -1;
                                    k42Var.d = null;
                                    return false;
                                }
                            } catch (MediaCodec.CryptoException e2) {
                                throw c(e2, this.z, false, iya.l(e2.getErrorCode()));
                            }
                        }
                    } catch (DecoderInputBuffer$InsufficientCapacityException e3) {
                        N(e3);
                        Y(0);
                        D();
                        return true;
                    }
                }
            } else {
                if (this.n0 == 1) {
                    if (!this.a0) {
                        this.q0 = true;
                        this.I.e(this.d0, 0, 0L, 4);
                        this.d0 = -1;
                        k42Var.d = null;
                    }
                    this.n0 = 2;
                    return false;
                }
                if (this.Y) {
                    this.Y = false;
                    k42Var.d.put(D0);
                    this.I.e(this.d0, 38, 0L, 0);
                    this.d0 = -1;
                    k42Var.d = null;
                    this.p0 = true;
                    return true;
                }
                if (this.m0 == 1) {
                    while (i9 < this.J.n.size()) {
                        k42Var.d.put((byte[]) this.J.n.get(i9));
                    }
                    this.m0 = 2;
                }
                ByteBuffer byteBuffer4 = k42Var.d;
                vw1Var = k42Var.c;
                iPosition = byteBuffer4.position();
                b72Var = this.b;
                b72Var.o();
                iP = p(b72Var, k42Var, 0);
                if (f()) {
                    this.t0 = this.s0;
                }
                if (iP != -3) {
                    if (iP == -5) {
                        if (this.m0 == 2) {
                            k42Var.g();
                            this.m0 = 1;
                        }
                        Q(b72Var);
                        return true;
                    }
                    if (k42Var.e(4)) {
                        if (this.p0) {
                            zE = k42Var.e(1073741824);
                            if (zE) {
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
                            if (this.R) {
                                byteBuffer2 = k42Var.d;
                                iPosition2 = byteBuffer2.position();
                                i5 = 0;
                                i6 = 0;
                                while (true) {
                                    i7 = i5 + 1;
                                    if (i7 >= iPosition2) {
                                        byteBuffer2.clear();
                                        break;
                                    }
                                    i8 = byteBuffer2.get(i5) & 255;
                                    if (i6 == 3) {
                                        if (i8 == 1) {
                                            ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
                                            byteBufferDuplicate2.position(i5 - 3);
                                            byteBufferDuplicate2.limit(iPosition2);
                                            byteBuffer2.position(0);
                                            byteBuffer2.put(byteBufferDuplicate2);
                                            break;
                                        }
                                    } else if (i8 == 0) {
                                        i6++;
                                    }
                                    if (i8 != 0) {
                                        i6 = 0;
                                    }
                                    i5 = i7;
                                }
                                if (k42Var.d.position() != 0) {
                                    this.R = false;
                                }
                            }
                            jMax = k42Var.f;
                            iw0Var = this.b0;
                            if (iw0Var != null) {
                                ox3Var = this.z;
                                if (iw0Var.c == 0) {
                                    iw0Var.b = jMax;
                                }
                                if (!iw0Var.a) {
                                    byteBuffer = k42Var.d;
                                    byteBuffer.getClass();
                                    i4 = 0;
                                    while (i3 < 4) {
                                        i4 = (i4 << 8) | (byteBuffer.get(i3) & 255);
                                    }
                                    iQ = mq5.Q(i4);
                                    if (iQ == -1) {
                                        iw0Var.a = true;
                                        iw0Var.c = 0L;
                                        iw0Var.b = k42Var.f;
                                        hw6.u0();
                                        jMax = k42Var.f;
                                    } else {
                                        jMax = Math.max(0L, ((iw0Var.c - 529) * 1000000) / ox3Var.z) + iw0Var.b;
                                        iw0Var.c += (long) iQ;
                                    }
                                }
                                long j2 = this.s0;
                                iw0 iw0Var3 = this.b0;
                                ox3 ox3Var3 = this.z;
                                iw0Var3.getClass();
                                this.s0 = Math.max(j2, Math.max(0L, ((iw0Var3.c - 529) * 1000000) / ox3Var3.z) + iw0Var3.b);
                            }
                            if (k42Var.e(Integer.MIN_VALUE)) {
                                this.u.add(Long.valueOf(jMax));
                            }
                            if (this.w0) {
                                this.t.a(jMax, this.z);
                                this.w0 = false;
                            }
                            this.s0 = Math.max(this.s0, jMax);
                            k42Var.j();
                            if (k42Var.e(268435456)) {
                                J(k42Var);
                            }
                            V(k42Var);
                            sb6Var = this.I;
                            i2 = this.d0;
                            if (zE) {
                                sb6Var.C(i2, vw1Var, jMax);
                            } else {
                                sb6Var.e(i2, k42Var.d.limit(), jMax, 0);
                            }
                            this.d0 = -1;
                            k42Var.d = null;
                            this.p0 = true;
                            this.m0 = 0;
                            this.z0.d++;
                            return true;
                        }
                        zE = k42Var.e(1073741824);
                        if (zE) {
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
                        if (this.R) {
                            byteBuffer2 = k42Var.d;
                            iPosition2 = byteBuffer2.position();
                            i5 = 0;
                            i6 = 0;
                            while (true) {
                                i7 = i5 + 1;
                                if (i7 >= iPosition2) {
                                    byteBuffer2.clear();
                                    break;
                                }
                                i8 = byteBuffer2.get(i5) & 255;
                                if (i6 == 3) {
                                    if (i8 == 1) {
                                        ByteBuffer byteBufferDuplicate3 = byteBuffer2.duplicate();
                                        byteBufferDuplicate3.position(i5 - 3);
                                        byteBufferDuplicate3.limit(iPosition2);
                                        byteBuffer2.position(0);
                                        byteBuffer2.put(byteBufferDuplicate3);
                                        break;
                                    }
                                } else if (i8 == 0) {
                                    i6++;
                                }
                                if (i8 != 0) {
                                    i6 = 0;
                                }
                                i5 = i7;
                            }
                            if (k42Var.d.position() != 0) {
                                this.R = false;
                            }
                        }
                        jMax = k42Var.f;
                        iw0Var = this.b0;
                        if (iw0Var != null) {
                            ox3Var = this.z;
                            if (iw0Var.c == 0) {
                                iw0Var.b = jMax;
                            }
                            if (!iw0Var.a) {
                                byteBuffer = k42Var.d;
                                byteBuffer.getClass();
                                i4 = 0;
                                while (i3 < 4) {
                                    i4 = (i4 << 8) | (byteBuffer.get(i3) & 255);
                                }
                                iQ = mq5.Q(i4);
                                if (iQ == -1) {
                                    iw0Var.a = true;
                                    iw0Var.c = 0L;
                                    iw0Var.b = k42Var.f;
                                    hw6.u0();
                                    jMax = k42Var.f;
                                } else {
                                    jMax = Math.max(0L, ((iw0Var.c - 529) * 1000000) / ox3Var.z) + iw0Var.b;
                                    iw0Var.c += (long) iQ;
                                }
                            }
                            long j3 = this.s0;
                            iw0 iw0Var4 = this.b0;
                            ox3 ox3Var4 = this.z;
                            iw0Var4.getClass();
                            this.s0 = Math.max(j3, Math.max(0L, ((iw0Var4.c - 529) * 1000000) / ox3Var4.z) + iw0Var4.b);
                        }
                        if (k42Var.e(Integer.MIN_VALUE)) {
                            this.u.add(Long.valueOf(jMax));
                        }
                        if (this.w0) {
                            this.t.a(jMax, this.z);
                            this.w0 = false;
                        }
                        this.s0 = Math.max(this.s0, jMax);
                        k42Var.j();
                        if (k42Var.e(268435456)) {
                            J(k42Var);
                        }
                        V(k42Var);
                        sb6Var = this.I;
                        i2 = this.d0;
                        if (zE) {
                            sb6Var.C(i2, vw1Var, jMax);
                        } else {
                            sb6Var.e(i2, k42Var.d.limit(), jMax, 0);
                        }
                        this.d0 = -1;
                        k42Var.d = null;
                        this.p0 = true;
                        this.m0 = 0;
                        this.z0.d++;
                        return true;
                        return true;
                    }
                    if (this.m0 == 2) {
                        k42Var.g();
                        this.m0 = 1;
                    }
                    this.u0 = true;
                    if (!this.p0) {
                        W();
                        return false;
                    }
                    if (this.a0) {
                        this.q0 = true;
                        this.I.e(this.d0, 0, 0L, 4);
                        this.d0 = -1;
                        k42Var.d = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void D() {
        try {
            this.I.flush();
        } finally {
            b0();
        }
    }

    public final boolean E() {
        if (this.I == null) {
            return false;
        }
        int i2 = this.o0;
        if (i2 == 3 || this.S || ((this.T && !this.r0) || (this.U && this.q0))) {
            Z();
            return true;
        }
        if (i2 == 2) {
            int i3 = iya.a;
            jna.h(i3 >= 23);
            if (i3 >= 23) {
                try {
                    j0();
                } catch (ExoPlaybackException e) {
                    hw6.v0("Failed to update the DRM session, releasing the codec instead.", e);
                    Z();
                    return true;
                }
            }
        }
        D();
        return false;
    }

    public boolean F() {
        return false;
    }

    public abstract float G(float f, ox3[] ox3VarArr);

    public abstract ArrayList H(a23 a23Var, ox3 ox3Var, boolean z);

    public abstract ob6 I(xb6 xb6Var, ox3 ox3Var, MediaCrypto mediaCrypto, float f);

    /* JADX WARN: Code duplicated, block: B:114:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    public final void K(xb6 xb6Var, MediaCrypto mediaCrypto) {
        float fG;
        int i2;
        boolean z;
        boolean z2;
        String str = xb6Var.a;
        int i3 = iya.a;
        if (i3 < 23) {
            fG = -1.0f;
        } else {
            float f = this.H;
            ox3[] ox3VarArr = this.f4289h;
            ox3VarArr.getClass();
            fG = G(f, ox3VarArr);
        }
        float f2 = fG > this.o ? fG : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ob6 ob6VarI = I(xb6Var, this.z, mediaCrypto, f2);
        if (i3 >= 31) {
            ay7 ay7Var = this.e;
            ay7Var.getClass();
            ac6.a(ob6VarI, ay7Var);
        }
        try {
            iw6.i("createCodec:" + str);
            this.I = this.m.g(ob6VarI);
            iw6.t();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.P = xb6Var;
            this.M = f2;
            this.J = this.z;
            if (i3 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = iya.d;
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
                String str3 = iya.b;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            }
            this.Q = i2;
            this.R = i3 < 21 && this.J.n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.S = i3 < 18 || (i3 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i3 == 19 && iya.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
            this.T = i3 == 29 && "c2.android.aac.decoder".equals(str);
            if (i3 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
                if (i3 <= 19) {
                    String str4 = iya.b;
                    z = ("hb2000".equals(str4) || "stvm8".equals(str4)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str));
                }
            }
            this.U = z;
            this.V = i3 == 21 && "OMX.google.aac.decoder".equals(str);
            if (i3 < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(iya.c)) {
                String str5 = iya.b;
                if (str5.startsWith("baffin") || str5.startsWith("grand") || str5.startsWith("fortuna") || str5.startsWith("gprimelte") || str5.startsWith("j2y18lte") || str5.startsWith("ms01")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            this.W = z2;
            this.X = i3 <= 18 && this.J.y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
            this.a0 = (i3 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i3 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i3 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || (("Amazon".equals(iya.c) && "AFTS".equals(iya.d) && xb6Var.f) || F()));
            this.I.getClass();
            if ("c2.android.mp3.decoder".equals(str)) {
                this.b0 = new iw0();
            }
            if (this.f == 2) {
                this.c0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.z0.b++;
            O(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            iw6.t();
            throw th;
        }
    }

    public final void L() throws ExoPlaybackException {
        ox3 ox3Var;
        if (this.I != null || this.i0 || (ox3Var = this.z) == null) {
            return;
        }
        if (this.C == null && g0(ox3Var)) {
            ox3 ox3Var2 = this.z;
            z();
            String str = ox3Var2.l;
            boolean zEquals = MimeTypes.AUDIO_AAC.equals(str);
            hi0 hi0Var = this.s;
            if (zEquals || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                hi0Var.getClass();
                hi0Var.k = 32;
            } else {
                hi0Var.getClass();
                hi0Var.k = 1;
            }
            this.i0 = true;
            return;
        }
        d0(this.C);
        String str2 = this.z.l;
        if (this.B != null) {
            if (this.D == null && this.B.C() == null) {
                return;
            }
            if (i34.a) {
                int iH = this.B.H();
                if (iH == 1) {
                    DrmSession$DrmSessionException drmSession$DrmSessionExceptionC = this.B.C();
                    drmSession$DrmSessionExceptionC.getClass();
                    throw c(drmSession$DrmSessionExceptionC, this.z, false, drmSession$DrmSessionExceptionC.errorCode);
                }
                if (iH != 4) {
                    return;
                }
            }
        }
        try {
            M(this.D, this.E);
        } catch (MediaCodecRenderer$DecoderInitializationException e) {
            throw c(e, this.z, false, 4001);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0065 A[SYNTHETIC] */
    public final void M(MediaCrypto mediaCrypto, boolean z) throws MediaCodecRenderer$DecoderInitializationException {
        MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException;
        MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException2;
        if (this.N == null) {
            try {
                a23 a23Var = this.n;
                ArrayList arrayListH = H(a23Var, this.z, z);
                if (arrayListH.isEmpty() && z) {
                    arrayListH = H(a23Var, this.z, false);
                    if (!arrayListH.isEmpty()) {
                        String str = this.z.l;
                        arrayListH.toString();
                        hw6.u0();
                    }
                }
                this.N = new ArrayDeque();
                if (!arrayListH.isEmpty()) {
                    this.N.add((xb6) arrayListH.get(0));
                }
                this.O = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(this.z, e, z, -49998);
            }
        }
        if (this.N.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(this.z, (Throwable) null, z, -49999);
        }
        xb6 xb6Var = (xb6) this.N.peekFirst();
        while (this.I == null) {
            xb6 xb6Var2 = (xb6) this.N.peekFirst();
            if (!f0(xb6Var2)) {
                return;
            }
            try {
                K(xb6Var2, mediaCrypto);
            } catch (Exception e2) {
                if (xb6Var2 != xb6Var) {
                    throw e2;
                }
                try {
                    hw6.u0();
                    Thread.sleep(50L);
                    K(xb6Var2, mediaCrypto);
                } catch (Exception e3) {
                    hw6.v0("Failed to initialize decoder: " + xb6Var2, e3);
                    this.N.removeFirst();
                    mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(this.z, e3, z, xb6Var2);
                    N(mediaCodecRenderer$DecoderInitializationException);
                    mediaCodecRenderer$DecoderInitializationException2 = this.O;
                    if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                        this.O = mediaCodecRenderer$DecoderInitializationException;
                    } else {
                        this.O = mediaCodecRenderer$DecoderInitializationException2.copyWithFallbackException(mediaCodecRenderer$DecoderInitializationException);
                    }
                    if (!this.N.isEmpty()) {
                        throw this.O;
                    }
                }
                hw6.v0("Failed to initialize decoder: " + xb6Var2, e3);
                this.N.removeFirst();
                mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(this.z, e3, z, xb6Var2);
                N(mediaCodecRenderer$DecoderInitializationException);
                mediaCodecRenderer$DecoderInitializationException2 = this.O;
                if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                    this.O = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.O = mediaCodecRenderer$DecoderInitializationException2.copyWithFallbackException(mediaCodecRenderer$DecoderInitializationException);
                }
                if (!this.N.isEmpty()) {
                    throw this.O;
                }
            }
        }
        this.N = null;
    }

    public abstract void N(Exception exc);

    public abstract void O(String str, long j, long j2);

    public abstract void P(String str);

    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    public o42 Q(b72 b72Var) throws ExoPlaybackException {
        boolean z = true;
        this.w0 = true;
        ox3 ox3Var = (ox3) b72Var.c;
        ox3Var.getClass();
        int i2 = 0;
        if (ox3Var.l == null) {
            throw c(new IllegalArgumentException(), ox3Var, false, 4005);
        }
        gz6 gz6Var = (gz6) b72Var.b;
        gz6 gz6Var2 = this.C;
        this.C = gz6Var;
        this.z = ox3Var;
        if (this.i0) {
            this.k0 = true;
            return null;
        }
        sb6 sb6Var = this.I;
        if (sb6Var == null) {
            this.N = null;
            L();
            return null;
        }
        xb6 xb6Var = this.P;
        ox3 ox3Var2 = this.J;
        gz6 gz6Var3 = this.B;
        if (gz6Var3 != gz6Var) {
            if (gz6Var != null && gz6Var3 != null && gz6Var.F().equals(gz6Var3.F()) && iya.a >= 23) {
                UUID uuid = gw0.d;
                if (!uuid.equals(gz6Var3.F())) {
                    uuid.equals(gz6Var.F());
                }
            }
            if (this.p0) {
                this.n0 = 1;
                this.o0 = 3;
            } else {
                Z();
                L();
            }
            return new o42(xb6Var.a, ox3Var2, ox3Var, 0, 128);
        }
        boolean z2 = this.C != this.B;
        jna.h(!z2 || iya.a >= 23);
        o42 o42VarX = x(xb6Var, ox3Var2, ox3Var);
        int i3 = o42VarX.d;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        g0.e();
                        return null;
                    }
                    if (i0(ox3Var)) {
                        this.J = ox3Var;
                        if (z2 && !A()) {
                            i2 = 2;
                        }
                    } else {
                        i2 = 16;
                    }
                } else if (i0(ox3Var)) {
                    this.l0 = true;
                    this.m0 = 1;
                    int i4 = this.Q;
                    if (i4 != 2 && (i4 != 1 || ox3Var.q != ox3Var2.q || ox3Var.r != ox3Var2.r)) {
                        z = false;
                    }
                    this.Y = z;
                    this.J = ox3Var;
                    if (z2 && !A()) {
                        i2 = 2;
                    }
                } else {
                    i2 = 16;
                }
            } else if (i0(ox3Var)) {
                this.J = ox3Var;
                if (z2) {
                    if (!A()) {
                        i2 = 2;
                    }
                } else if (this.p0) {
                    this.n0 = 1;
                    if (this.S || this.U) {
                        this.o0 = 3;
                        i2 = 2;
                    } else {
                        this.o0 = 1;
                    }
                }
            } else {
                i2 = 16;
            }
        } else if (this.p0) {
            this.n0 = 1;
            this.o0 = 3;
        } else {
            Z();
            L();
        }
        if (i3 == 0 || (this.I == sb6Var && this.o0 != 3)) {
            return o42VarX;
        }
        return new o42(xb6Var.a, ox3Var2, ox3Var, 0, i2);
    }

    public abstract void R(ox3 ox3Var, MediaFormat mediaFormat);

    public void T(long j) {
        while (this.C0 != 0) {
            long[] jArr = this.y;
            if (j < jArr[0]) {
                return;
            }
            long[] jArr2 = this.w;
            this.A0 = jArr2[0];
            long[] jArr3 = this.x;
            e0(jArr3[0]);
            int i2 = this.C0 - 1;
            this.C0 = i2;
            System.arraycopy(jArr2, 1, jArr2, 0, i2);
            System.arraycopy(jArr3, 1, jArr3, 0, this.C0);
            System.arraycopy(jArr, 1, jArr, 0, this.C0);
            U();
        }
    }

    public abstract void U();

    public abstract void V(k42 k42Var);

    public final void W() throws ExoPlaybackException {
        int i2 = this.o0;
        if (i2 == 1) {
            D();
            return;
        }
        if (i2 == 2) {
            D();
            j0();
        } else if (i2 != 3) {
            this.v0 = true;
            a0();
        } else {
            Z();
            L();
        }
    }

    public abstract boolean X(long j, long j2, sb6 sb6Var, ByteBuffer byteBuffer, int i2, int i3, int i4, long j3, boolean z, boolean z2, ox3 ox3Var);

    public final boolean Y(int i2) throws ExoPlaybackException {
        b72 b72Var = this.b;
        b72Var.o();
        k42 k42Var = this.p;
        k42Var.g();
        int iP = p(b72Var, k42Var, i2 | 4);
        if (iP == -5) {
            Q(b72Var);
            return true;
        }
        if (iP != -4 || !k42Var.e(4)) {
            return false;
        }
        this.u0 = true;
        W();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        try {
            sb6 sb6Var = this.I;
            if (sb6Var != null) {
                sb6Var.release();
                this.z0.c++;
                P(this.P.a);
            }
            this.I = null;
            try {
                MediaCrypto mediaCrypto = this.D;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.D = null;
                d0(null);
                c0();
            }
        } catch (Throwable th) {
            this.I = null;
            try {
                MediaCrypto mediaCrypto2 = this.D;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.D = null;
                d0(null);
                c0();
            }
        }
    }

    public void b0() {
        this.d0 = -1;
        this.q.d = null;
        this.e0 = -1;
        this.f0 = null;
        this.c0 = C.TIME_UNSET;
        this.q0 = false;
        this.p0 = false;
        this.Y = false;
        this.Z = false;
        this.g0 = false;
        this.h0 = false;
        this.u.clear();
        this.s0 = C.TIME_UNSET;
        this.t0 = C.TIME_UNSET;
        iw0 iw0Var = this.b0;
        if (iw0Var != null) {
            iw0Var.b = 0L;
            iw0Var.c = 0L;
            iw0Var.a = false;
        }
        this.n0 = 0;
        this.o0 = 0;
        this.m0 = this.l0 ? 1 : 0;
    }

    public final void c0() {
        b0();
        this.y0 = null;
        this.b0 = null;
        this.N = null;
        this.P = null;
        this.J = null;
        this.K = null;
        this.L = false;
        this.r0 = false;
        this.M = -1.0f;
        this.Q = 0;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.a0 = false;
        this.l0 = false;
        this.m0 = 0;
        this.E = false;
    }

    public final void d0(gz6 gz6Var) {
        gz6 gz6Var2 = this.B;
        this.B = gz6Var;
    }

    public final void e0(long j) {
        this.B0 = j;
        if (j != C.TIME_UNSET) {
            S();
        }
    }

    public boolean f0(xb6 xb6Var) {
        return true;
    }

    @Override // defpackage.ug0
    public boolean g() {
        return this.v0;
    }

    public boolean g0(ox3 ox3Var) {
        return false;
    }

    @Override // defpackage.ug0
    public boolean h() {
        boolean zIsReady;
        if (this.z == null) {
            return false;
        }
        if (f()) {
            zIsReady = this.k;
        } else {
            x49 x49Var = this.g;
            x49Var.getClass();
            zIsReady = x49Var.isReady();
        }
        if (zIsReady || this.e0 >= 0) {
            return true;
        }
        return this.c0 != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.c0;
    }

    public abstract int h0(a23 a23Var, ox3 ox3Var);

    @Override // defpackage.ug0
    public void i() {
        this.z = null;
        this.A0 = C.TIME_UNSET;
        e0(C.TIME_UNSET);
        this.C0 = 0;
        E();
    }

    public final boolean i0(ox3 ox3Var) throws ExoPlaybackException {
        if (iya.a >= 23 && this.I != null && this.o0 != 3 && this.f != 0) {
            float f = this.H;
            ox3[] ox3VarArr = this.f4289h;
            ox3VarArr.getClass();
            float fG = G(f, ox3VarArr);
            float f2 = this.M;
            if (f2 != fG) {
                if (fG == -1.0f) {
                    if (this.p0) {
                        this.n0 = 1;
                        this.o0 = 3;
                        return false;
                    }
                    Z();
                    L();
                    return false;
                }
                if (f2 != -1.0f || fG > this.o) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fG);
                    this.I.b(bundle);
                    this.M = fG;
                }
            }
        }
        return true;
    }

    public final void j0() throws ExoPlaybackException {
        try {
            MediaCrypto mediaCrypto = this.D;
            this.C.B().getClass();
            mediaCrypto.setMediaDrmSession(null);
            d0(this.C);
            this.n0 = 0;
            this.o0 = 0;
        } catch (MediaCryptoException e) {
            throw c(e, this.z, false, 6006);
        }
    }

    @Override // defpackage.ug0
    public void k(long j, boolean z) throws ExoPlaybackException {
        int i2;
        this.u0 = false;
        this.v0 = false;
        this.x0 = false;
        if (this.i0) {
            this.s.g();
            this.r.g();
            this.j0 = false;
        } else if (E()) {
            L();
        }
        dda ddaVar = this.t;
        synchronized (ddaVar) {
            i2 = ddaVar.e;
        }
        if (i2 > 0) {
            this.w0 = true;
        }
        this.t.b();
        int i3 = this.C0;
        if (i3 != 0) {
            e0(this.x[i3 - 1]);
            this.A0 = this.w[this.C0 - 1];
            this.C0 = 0;
        }
    }

    public final void k0(long j) {
        Object objD;
        Object objG;
        dda ddaVar = this.t;
        synchronized (ddaVar) {
            objD = ddaVar.d(j, true);
        }
        ox3 ox3Var = (ox3) objD;
        if (ox3Var == null && this.L) {
            dda ddaVar2 = this.t;
            synchronized (ddaVar2) {
                objG = ddaVar2.e == 0 ? null : ddaVar2.g();
            }
            ox3Var = (ox3) objG;
        }
        if (ox3Var != null) {
            this.A = ox3Var;
        } else if (!this.L || this.A == null) {
            return;
        }
        R(this.A, this.K);
        this.L = false;
    }

    @Override // defpackage.ug0
    public final void o(ox3[] ox3VarArr, long j, long j2) {
        if (this.B0 == C.TIME_UNSET) {
            jna.h(this.A0 == C.TIME_UNSET);
            this.A0 = j;
            e0(j2);
            return;
        }
        int i2 = this.C0;
        long[] jArr = this.x;
        if (i2 == jArr.length) {
            long j3 = jArr[i2 - 1];
            hw6.u0();
        } else {
            this.C0 = i2 + 1;
        }
        int i3 = this.C0 - 1;
        this.w[i3] = j;
        jArr[i3] = j2;
        this.y[i3] = this.s0;
    }

    @Override // defpackage.ug0
    public final void q(long j, long j2) throws ExoPlaybackException {
        boolean z = false;
        if (this.x0) {
            this.x0 = false;
            W();
        }
        ExoPlaybackException exoPlaybackException = this.y0;
        if (exoPlaybackException != null) {
            this.y0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.v0) {
                a0();
                return;
            }
            if (this.z != null || Y(2)) {
                L();
                if (this.i0) {
                    iw6.i("bypassRender");
                    while (w(j, j2)) {
                    }
                    iw6.t();
                } else if (this.I != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    iw6.i("drainAndFeed");
                    while (B(j, j2)) {
                        long j3 = this.F;
                        if (!(j3 == C.TIME_UNSET || SystemClock.elapsedRealtime() - jElapsedRealtime < j3)) {
                            break;
                        }
                    }
                    while (C()) {
                        long j4 = this.F;
                        if (!(j4 == C.TIME_UNSET || SystemClock.elapsedRealtime() - jElapsedRealtime < j4)) {
                            break;
                        }
                    }
                    iw6.t();
                } else {
                    i42 i42Var = this.z0;
                    int i2 = i42Var.e;
                    x49 x49Var = this.g;
                    x49Var.getClass();
                    i42Var.e = i2 + x49Var.skipData(j - this.f4290i);
                    Y(1);
                }
                synchronized (this.z0) {
                }
            }
        } catch (IllegalStateException e) {
            int i3 = iya.a;
            if (i3 < 21 || !(e instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e;
                }
            }
            N(e);
            if (i3 >= 21) {
                if (e instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e).isRecoverable() : false) {
                    z = true;
                }
            }
            if (z) {
                Z();
            }
            throw c(y(e, this.P), this.z, z, 4003);
        }
    }

    @Override // defpackage.ug0
    public void t(float f, float f2) throws ExoPlaybackException {
        this.G = f;
        this.H = f2;
        i0(this.J);
    }

    @Override // defpackage.ug0
    public final int u(ox3 ox3Var) throws ExoPlaybackException {
        try {
            return h0(this.n, ox3Var);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw c(e, ox3Var, false, 4002);
        }
    }

    @Override // defpackage.ug0
    public final int v() {
        return 8;
    }

    public final boolean w(long j, long j2) throws ExoPlaybackException {
        hi0 hi0Var;
        jna.h(!this.v0);
        hi0 hi0Var2 = this.s;
        int i2 = hi0Var2.j;
        if (i2 > 0) {
            hi0Var = hi0Var2;
            if (!X(j, j2, null, hi0Var2.d, this.e0, 0, i2, hi0Var2.f, hi0Var2.e(Integer.MIN_VALUE), hi0Var2.e(4), this.A)) {
                return false;
            }
            T(hi0Var.f2941i);
            hi0Var.g();
        } else {
            hi0Var = hi0Var2;
        }
        if (this.u0) {
            this.v0 = true;
            return false;
        }
        boolean z = this.j0;
        k42 k42Var = this.r;
        if (z) {
            jna.h(hi0Var.k(k42Var));
            this.j0 = false;
        }
        if (this.k0) {
            if (hi0Var.j > 0) {
                return true;
            }
            z();
            this.k0 = false;
            L();
            if (!this.i0) {
                return false;
            }
        }
        jna.h(!this.u0);
        b72 b72Var = this.b;
        b72Var.o();
        k42Var.g();
        while (true) {
            k42Var.g();
            int iP = p(b72Var, k42Var, 0);
            if (iP == -5) {
                Q(b72Var);
                break;
            }
            if (iP != -4) {
                if (iP == -3) {
                    break;
                }
                g0.e();
                return false;
            }
            if (k42Var.e(4)) {
                this.u0 = true;
                break;
            }
            if (this.w0) {
                ox3 ox3Var = this.z;
                ox3Var.getClass();
                this.A = ox3Var;
                R(ox3Var, null);
                this.w0 = false;
            }
            k42Var.j();
            if (!hi0Var.k(k42Var)) {
                this.j0 = true;
                break;
            }
        }
        if (hi0Var.j > 0) {
            hi0Var.j();
        }
        return hi0Var.j > 0 || this.u0 || this.k0;
    }

    public abstract o42 x(xb6 xb6Var, ox3 ox3Var, ox3 ox3Var2);

    public MediaCodecDecoderException y(IllegalStateException illegalStateException, xb6 xb6Var) {
        return new MediaCodecDecoderException(illegalStateException, xb6Var);
    }

    public final void z() {
        this.k0 = false;
        this.s.g();
        this.r.g();
        this.j0 = false;
        this.i0 = false;
    }

    public void S() {
    }

    public void a0() {
    }

    public void J(k42 k42Var) {
    }
}
