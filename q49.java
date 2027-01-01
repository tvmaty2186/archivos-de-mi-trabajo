package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q49 {
    public final /* synthetic */ int a = 0;
    public final int b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3936h;

    public q49(e52 e52Var) {
        this.d = e52Var;
        int i2 = e52Var.c;
        this.b = i2;
        this.e = new gl7(32);
        tp3 tp3Var = new tp3(i2, 2, 0L);
        this.f = tp3Var;
        this.g = tp3Var;
        this.f3936h = tp3Var;
    }

    public static tp3 d(tp3 tp3Var, long j, ByteBuffer byteBuffer, int i2) {
        while (j >= tp3Var.c) {
            tp3Var = (tp3) tp3Var.e;
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (tp3Var.c - j));
            nj njVar = (nj) tp3Var.d;
            byteBuffer.put(njVar.a, ((int) (j - tp3Var.b)) + njVar.b, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == tp3Var.c) {
                tp3Var = (tp3) tp3Var.e;
            }
        }
        return tp3Var;
    }

    public static tp3 e(tp3 tp3Var, long j, byte[] bArr, int i2) {
        while (j >= tp3Var.c) {
            tp3Var = (tp3) tp3Var.e;
        }
        int i3 = i2;
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (tp3Var.c - j));
            nj njVar = (nj) tp3Var.d;
            System.arraycopy(njVar.a, ((int) (j - tp3Var.b)) + njVar.b, bArr, i2 - i3, iMin);
            i3 -= iMin;
            j += (long) iMin;
            if (j == tp3Var.c) {
                tp3Var = (tp3) tp3Var.e;
            }
        }
        return tp3Var;
    }

    public static tp3 f(tp3 tp3Var, long j, ByteBuffer byteBuffer, int i2) {
        while (j >= tp3Var.c) {
            tp3Var = (tp3) tp3Var.e;
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (tp3Var.c - j));
            oj ojVar = (oj) tp3Var.d;
            byteBuffer.put(ojVar.a, ((int) (j - tp3Var.b)) + ojVar.b, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == tp3Var.c) {
                tp3Var = (tp3) tp3Var.e;
            }
        }
        return tp3Var;
    }

    public static tp3 g(tp3 tp3Var, long j, byte[] bArr, int i2) {
        while (j >= tp3Var.c) {
            tp3Var = (tp3) tp3Var.e;
        }
        int i3 = i2;
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (tp3Var.c - j));
            oj ojVar = (oj) tp3Var.d;
            System.arraycopy(ojVar.a, ((int) (j - tp3Var.b)) + ojVar.b, bArr, i2 - i3, iMin);
            i3 -= iMin;
            j += (long) iMin;
            if (j == tp3Var.c) {
                tp3Var = (tp3) tp3Var.e;
            }
        }
        return tp3Var;
    }

    public static tp3 h(tp3 tp3Var, j42 j42Var, n21 n21Var, gl7 gl7Var) {
        if (j42Var.e(1073741824)) {
            long j = n21Var.b;
            int iZ = 1;
            gl7Var.C(1);
            tp3 tp3VarE = e(tp3Var, j, gl7Var.a, 1);
            long j2 = j + 1;
            byte b = gl7Var.a[0];
            boolean z = (b & 128) != 0;
            int i2 = b & 127;
            vw1 vw1Var = j42Var.d;
            byte[] bArr = vw1Var.a;
            if (bArr == null) {
                vw1Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            tp3Var = e(tp3VarE, j2, vw1Var.a, i2);
            long j3 = j2 + ((long) i2);
            if (z) {
                gl7Var.C(2);
                tp3Var = e(tp3Var, j3, gl7Var.a, 2);
                j3 += 2;
                iZ = gl7Var.z();
            }
            int[] iArr = vw1Var.d;
            if (iArr == null || iArr.length < iZ) {
                iArr = new int[iZ];
            }
            int[] iArr2 = vw1Var.e;
            if (iArr2 == null || iArr2.length < iZ) {
                iArr2 = new int[iZ];
            }
            if (z) {
                int i3 = iZ * 6;
                gl7Var.C(i3);
                tp3Var = e(tp3Var, j3, gl7Var.a, i3);
                j3 += (long) i3;
                gl7Var.F(0);
                for (int i4 = 0; i4 < iZ; i4++) {
                    iArr[i4] = gl7Var.z();
                    iArr2[i4] = gl7Var.x();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = n21Var.a - ((int) (j3 - n21Var.b));
            }
            aha ahaVar = (aha) n21Var.c;
            int i5 = jya.a;
            byte[] bArr2 = ahaVar.b;
            byte[] bArr3 = vw1Var.a;
            int i6 = ahaVar.a;
            int i7 = ahaVar.c;
            int i8 = ahaVar.d;
            vw1Var.f = iZ;
            vw1Var.d = iArr;
            vw1Var.e = iArr2;
            vw1Var.b = bArr2;
            vw1Var.a = bArr3;
            vw1Var.c = i6;
            vw1Var.g = i7;
            vw1Var.f4425h = i8;
            MediaCodec.CryptoInfo cryptoInfo = vw1Var.f4426i;
            cryptoInfo.numSubSamples = iZ;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i6;
            if (jya.a >= 24) {
                pz pzVar = (pz) vw1Var.j;
                pzVar.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) pzVar.b;
                pattern.set(i7, i8);
                ((MediaCodec.CryptoInfo) pzVar.a).setPattern(pattern);
            }
            long j4 = n21Var.b;
            int i9 = (int) (j3 - j4);
            n21Var.b = j4 + ((long) i9);
            n21Var.a -= i9;
        }
        if (!j42Var.e(268435456)) {
            j42Var.i(n21Var.a);
            return d(tp3Var, n21Var.b, j42Var.e, n21Var.a);
        }
        gl7Var.C(4);
        tp3 tp3VarE2 = e(tp3Var, n21Var.b, gl7Var.a, 4);
        int iX = gl7Var.x();
        n21Var.b += 4;
        n21Var.a -= 4;
        j42Var.i(iX);
        tp3 tp3VarD = d(tp3VarE2, n21Var.b, j42Var.e, iX);
        n21Var.b += (long) iX;
        int i10 = n21Var.a - iX;
        n21Var.a = i10;
        ByteBuffer byteBuffer = j42Var.f3362h;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            j42Var.f3362h = ByteBuffer.allocate(i10);
        } else {
            j42Var.f3362h.clear();
        }
        return d(tp3VarD, n21Var.b, j42Var.f3362h, n21Var.a);
    }

    public static tp3 i(tp3 tp3Var, k42 k42Var, n21 n21Var, hl7 hl7Var) {
        if (k42Var.e(1073741824)) {
            long j = n21Var.b;
            int iV = 1;
            hl7Var.x(1);
            tp3 tp3VarG = g(tp3Var, j, hl7Var.a, 1);
            long j2 = j + 1;
            byte b = hl7Var.a[0];
            boolean z = (b & 128) != 0;
            int i2 = b & 127;
            vw1 vw1Var = k42Var.c;
            byte[] bArr = vw1Var.a;
            if (bArr == null) {
                vw1Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            tp3Var = g(tp3VarG, j2, vw1Var.a, i2);
            long j3 = j2 + ((long) i2);
            if (z) {
                hl7Var.x(2);
                tp3Var = g(tp3Var, j3, hl7Var.a, 2);
                j3 += 2;
                iV = hl7Var.v();
            }
            int[] iArr = vw1Var.d;
            if (iArr == null || iArr.length < iV) {
                iArr = new int[iV];
            }
            int[] iArr2 = vw1Var.e;
            if (iArr2 == null || iArr2.length < iV) {
                iArr2 = new int[iV];
            }
            if (z) {
                int i3 = iV * 6;
                hl7Var.x(i3);
                tp3Var = g(tp3Var, j3, hl7Var.a, i3);
                j3 += (long) i3;
                hl7Var.A(0);
                for (int i4 = 0; i4 < iV; i4++) {
                    iArr[i4] = hl7Var.v();
                    iArr2[i4] = hl7Var.t();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = n21Var.a - ((int) (j3 - n21Var.b));
            }
            bha bhaVar = (bha) n21Var.c;
            int i5 = iya.a;
            byte[] bArr2 = bhaVar.b;
            byte[] bArr3 = vw1Var.a;
            int i6 = bhaVar.a;
            int i7 = bhaVar.c;
            int i8 = bhaVar.d;
            vw1Var.f = iV;
            vw1Var.d = iArr;
            vw1Var.e = iArr2;
            vw1Var.b = bArr2;
            vw1Var.a = bArr3;
            vw1Var.c = i6;
            vw1Var.g = i7;
            vw1Var.f4425h = i8;
            MediaCodec.CryptoInfo cryptoInfo = vw1Var.f4426i;
            cryptoInfo.numSubSamples = iV;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i6;
            if (iya.a >= 24) {
                j8c j8cVar = (j8c) vw1Var.j;
                j8cVar.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) j8cVar.b;
                pattern.set(i7, i8);
                ((MediaCodec.CryptoInfo) j8cVar.a).setPattern(pattern);
            }
            long j4 = n21Var.b;
            int i9 = (int) (j3 - j4);
            n21Var.b = j4 + ((long) i9);
            n21Var.a -= i9;
        }
        if (!k42Var.e(268435456)) {
            k42Var.i(n21Var.a);
            return f(tp3Var, n21Var.b, k42Var.d, n21Var.a);
        }
        hl7Var.x(4);
        tp3 tp3VarG2 = g(tp3Var, n21Var.b, hl7Var.a, 4);
        int iT = hl7Var.t();
        n21Var.b += 4;
        n21Var.a -= 4;
        k42Var.i(iT);
        tp3 tp3VarF = f(tp3VarG2, n21Var.b, k42Var.d, iT);
        n21Var.b += (long) iT;
        int i10 = n21Var.a - iT;
        n21Var.a = i10;
        ByteBuffer byteBuffer = k42Var.g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            k42Var.g = ByteBuffer.allocate(i10);
        } else {
            k42Var.g.clear();
        }
        return f(tp3VarF, n21Var.b, k42Var.g, n21Var.a);
    }

    public void a(tp3 tp3Var) {
        if (((nj) tp3Var.d) == null) {
            return;
        }
        e52 e52Var = (e52) this.d;
        synchronized (e52Var) {
            tp3 tp3Var2 = tp3Var;
            while (tp3Var2 != null) {
                try {
                    nj[] njVarArr = (nj[]) e52Var.g;
                    int i2 = e52Var.f;
                    e52Var.f = i2 + 1;
                    nj njVar = (nj) tp3Var2.d;
                    njVar.getClass();
                    njVarArr[i2] = njVar;
                    e52Var.e--;
                    tp3Var2 = (tp3) tp3Var2.e;
                    if (tp3Var2 == null || ((nj) tp3Var2.d) == null) {
                        tp3Var2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            e52Var.notifyAll();
        }
        tp3Var.d = null;
        tp3Var.e = null;
    }

    public final void b(long j) {
        tp3 tp3Var;
        tp3 tp3Var2;
        switch (this.a) {
            case 0:
                if (j == -1) {
                    return;
                }
                while (true) {
                    tp3Var = (tp3) this.f;
                    if (j < tp3Var.c) {
                        break;
                    }
                    e52 e52Var = (e52) this.d;
                    nj njVar = (nj) tp3Var.d;
                    synchronized (e52Var) {
                        nj[] njVarArr = (nj[]) e52Var.g;
                        int i2 = e52Var.f;
                        e52Var.f = i2 + 1;
                        njVarArr[i2] = njVar;
                        e52Var.e--;
                        e52Var.notifyAll();
                    }
                    tp3 tp3Var3 = (tp3) this.f;
                    tp3Var3.d = null;
                    tp3 tp3Var4 = (tp3) tp3Var3.e;
                    tp3Var3.e = null;
                    this.f = tp3Var4;
                }
                if (((tp3) this.g).b < tp3Var.b) {
                    this.g = tp3Var;
                    return;
                }
                return;
            default:
                if (j == -1) {
                    return;
                }
                while (true) {
                    tp3Var2 = (tp3) this.f;
                    if (j < tp3Var2.c) {
                        break;
                    }
                    e52 e52Var2 = (e52) this.d;
                    oj ojVar = (oj) tp3Var2.d;
                    synchronized (e52Var2) {
                        oj[] ojVarArr = (oj[]) e52Var2.g;
                        int i3 = e52Var2.f;
                        e52Var2.f = i3 + 1;
                        ojVarArr[i3] = ojVar;
                        e52Var2.e--;
                        e52Var2.notifyAll();
                    }
                    tp3 tp3Var5 = (tp3) this.f;
                    tp3Var5.d = null;
                    tp3 tp3Var6 = (tp3) tp3Var5.e;
                    tp3Var5.e = null;
                    this.f = tp3Var6;
                }
                if (((tp3) this.g).b < tp3Var2.b) {
                    this.g = tp3Var2;
                    return;
                }
                return;
        }
    }

    public final int c(int i2) {
        nj njVar;
        oj ojVar;
        switch (this.a) {
            case 0:
                tp3 tp3Var = (tp3) this.f3936h;
                if (((nj) tp3Var.d) == null) {
                    e52 e52Var = (e52) this.d;
                    synchronized (e52Var) {
                        try {
                            int i3 = e52Var.e + 1;
                            e52Var.e = i3;
                            int i4 = e52Var.f;
                            if (i4 > 0) {
                                nj[] njVarArr = (nj[]) e52Var.g;
                                int i5 = i4 - 1;
                                e52Var.f = i5;
                                njVar = njVarArr[i5];
                                njVar.getClass();
                                ((nj[]) e52Var.g)[e52Var.f] = null;
                            } else {
                                nj njVar2 = new nj(new byte[e52Var.c], 0);
                                nj[] njVarArr2 = (nj[]) e52Var.g;
                                if (i3 > njVarArr2.length) {
                                    e52Var.g = (nj[]) Arrays.copyOf(njVarArr2, njVarArr2.length * 2);
                                }
                                njVar = njVar2;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    tp3 tp3Var2 = new tp3(this.b, 2, ((tp3) this.f3936h).c);
                    tp3Var.d = njVar;
                    tp3Var.e = tp3Var2;
                }
                return Math.min(i2, (int) (((tp3) this.f3936h).c - this.c));
            default:
                tp3 tp3Var3 = (tp3) this.f3936h;
                if (((oj) tp3Var3.d) == null) {
                    e52 e52Var2 = (e52) this.d;
                    synchronized (e52Var2) {
                        try {
                            int i6 = e52Var2.e + 1;
                            e52Var2.e = i6;
                            int i7 = e52Var2.f;
                            if (i7 > 0) {
                                oj[] ojVarArr = (oj[]) e52Var2.g;
                                int i8 = i7 - 1;
                                e52Var2.f = i8;
                                ojVar = ojVarArr[i8];
                                ojVar.getClass();
                                ((oj[]) e52Var2.g)[e52Var2.f] = null;
                            } else {
                                oj ojVar2 = new oj(new byte[e52Var2.c], 0);
                                oj[] ojVarArr2 = (oj[]) e52Var2.g;
                                if (i6 > ojVarArr2.length) {
                                    e52Var2.g = (oj[]) Arrays.copyOf(ojVarArr2, ojVarArr2.length * 2);
                                }
                                ojVar = ojVar2;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    tp3 tp3Var4 = new tp3(this.b, 3, ((tp3) this.f3936h).c);
                    tp3Var3.d = ojVar;
                    tp3Var3.e = tp3Var4;
                }
                return Math.min(i2, (int) (((tp3) this.f3936h).c - this.c));
        }
    }

    public q49(e52 e52Var, byte b) {
        this.d = e52Var;
        int i2 = e52Var.c;
        this.b = i2;
        this.e = new hl7(32);
        tp3 tp3Var = new tp3(i2, 3, 0L);
        this.f = tp3Var;
        this.g = tp3Var;
        this.f3936h = tp3Var;
    }
}
