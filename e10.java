package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class e10 implements rb6 {
    public final MediaCodec a;
    public final j10 b;
    public final h10 c;
    public final x26 d;
    public boolean e;
    public int f = 0;

    public e10(MediaCodec mediaCodec, HandlerThread handlerThread, h10 h10Var, x26 x26Var) {
        this.a = mediaCodec;
        this.b = new j10(handlerThread);
        this.c = h10Var;
        this.d = x26Var;
    }

    public static void a(e10 e10Var, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i2) {
        x26 x26Var;
        j10 j10Var = e10Var.b;
        MediaCodec mediaCodec = e10Var.a;
        HandlerThread handlerThread = j10Var.b;
        int i3 = 1;
        bxb.m(j10Var.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(j10Var, handler);
        j10Var.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i2);
        Trace.endSection();
        h10 h10Var = e10Var.c;
        HandlerThread handlerThread2 = h10Var.b;
        if (!h10Var.f) {
            handlerThread2.start();
            h10Var.c = new ai(h10Var, handlerThread2.getLooper(), i3);
            h10Var.f = true;
        }
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (jya.a >= 35 && (x26Var = e10Var.d) != null) {
            x26Var.a(mediaCodec);
        }
        e10Var.f = 1;
    }

    public static String i(int i2, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i2 == 1) {
            sb.append("Audio");
        } else if (i2 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i2);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.rb6
    public final void b(Bundle bundle) {
        h10 h10Var = this.c;
        h10Var.c();
        ai aiVar = h10Var.c;
        int i2 = jya.a;
        aiVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // defpackage.rb6
    public final void c(int i2, long j) {
        this.a.releaseOutputBuffer(i2, j);
    }

    @Override // defpackage.rb6
    public final int d(MediaCodec.BufferInfo bufferInfo) {
        this.c.c();
        j10 j10Var = this.b;
        synchronized (j10Var.a) {
            try {
                IllegalStateException illegalStateException = j10Var.n;
                if (illegalStateException != null) {
                    j10Var.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = j10Var.j;
                if (codecException != null) {
                    j10Var.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = j10Var.k;
                if (cryptoException != null) {
                    j10Var.k = null;
                    throw cryptoException;
                }
                if (j10Var.l > 0 || j10Var.m) {
                    return -1;
                }
                pc0 pc0Var = j10Var.e;
                int i2 = pc0Var.a;
                int i3 = pc0Var.b;
                if (i2 == i3) {
                    return -1;
                }
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i4 = ((int[]) pc0Var.d)[i2];
                pc0Var.a = pc0Var.c & (i2 + 1);
                if (i4 >= 0) {
                    bxb.n(j10Var.f3356h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) j10Var.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i4 == -2) {
                    j10Var.f3356h = (MediaFormat) j10Var.g.remove();
                }
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rb6
    public final void e(int i2, int i3, long j, int i4) {
        h10 h10Var = this.c;
        h10Var.c();
        f10 f10VarB = h10.b();
        f10VarB.a = i2;
        f10VarB.b = i3;
        f10VarB.d = j;
        f10VarB.e = i4;
        ai aiVar = h10Var.c;
        int i5 = jya.a;
        aiVar.obtainMessage(1, f10VarB).sendToTarget();
    }

    @Override // defpackage.rb6
    public final MediaFormat f() {
        MediaFormat mediaFormat;
        j10 j10Var = this.b;
        synchronized (j10Var.a) {
            try {
                mediaFormat = j10Var.f3356h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.rb6
    public final void flush() {
        this.c.a();
        this.a.flush();
        j10 j10Var = this.b;
        synchronized (j10Var.a) {
            j10Var.l++;
            Handler handler = j10Var.c;
            int i2 = jya.a;
            handler.post(new z4(j10Var, 16));
        }
        this.a.start();
    }

    @Override // defpackage.rb6
    public final ByteBuffer g(int i2) {
        return this.a.getInputBuffer(i2);
    }

    @Override // defpackage.rb6
    public final void h(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.rb6
    public final int l() {
        this.c.c();
        j10 j10Var = this.b;
        synchronized (j10Var.a) {
            try {
                IllegalStateException illegalStateException = j10Var.n;
                if (illegalStateException != null) {
                    j10Var.n = null;
                    throw illegalStateException;
                }
                MediaCodec.CodecException codecException = j10Var.j;
                if (codecException != null) {
                    j10Var.j = null;
                    throw codecException;
                }
                MediaCodec.CryptoException cryptoException = j10Var.k;
                if (cryptoException != null) {
                    j10Var.k = null;
                    throw cryptoException;
                }
                int i2 = -1;
                if (j10Var.l > 0 || j10Var.m) {
                    return -1;
                }
                pc0 pc0Var = j10Var.d;
                int i3 = pc0Var.a;
                int i4 = pc0Var.b;
                if (!(i3 == i4)) {
                    if (i3 == i4) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i2 = ((int[]) pc0Var.d)[i3];
                    pc0Var.a = (i3 + 1) & pc0Var.c;
                }
                return i2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rb6
    public final ByteBuffer m(int i2) {
        return this.a.getOutputBuffer(i2);
    }

    @Override // defpackage.rb6
    public final void n(int i2) {
        this.a.releaseOutputBuffer(i2, false);
    }

    @Override // defpackage.rb6
    public final boolean o(iy4 iy4Var) {
        j10 j10Var = this.b;
        synchronized (j10Var.a) {
            j10Var.o = iy4Var;
        }
        return true;
    }

    @Override // defpackage.rb6
    public final void p() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.rb6
    public final void q(int i2, vw1 vw1Var, long j, int i3) {
        h10 h10Var = this.c;
        h10Var.c();
        f10 f10VarB = h10.b();
        f10VarB.a = i2;
        f10VarB.b = 0;
        f10VarB.d = j;
        f10VarB.e = i3;
        MediaCodec.CryptoInfo cryptoInfo = f10VarB.c;
        cryptoInfo.numSubSamples = vw1Var.f;
        int[] iArr = vw1Var.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = vw1Var.e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = vw1Var.b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = vw1Var.a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = vw1Var.c;
        if (jya.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(vw1Var.g, vw1Var.f4425h));
        }
        h10Var.c.obtainMessage(2, f10VarB).sendToTarget();
    }

    @Override // defpackage.rb6
    public final void r(rc6 rc6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new b10(this, rc6Var, 0), handler);
    }

    @Override // defpackage.rb6
    public final void release() {
        x26 x26Var;
        x26 x26Var2;
        try {
            if (this.f == 1) {
                h10 h10Var = this.c;
                if (h10Var.f) {
                    h10Var.a();
                    h10Var.b.quit();
                }
                h10Var.f = false;
                j10 j10Var = this.b;
                synchronized (j10Var.a) {
                    j10Var.m = true;
                    j10Var.b.quit();
                    j10Var.a();
                }
            }
            this.f = 2;
            if (this.e) {
                return;
            }
            try {
                int i2 = jya.a;
                if (i2 >= 30 && i2 < 33) {
                    this.a.stop();
                }
            } finally {
                if (jya.a >= 35 && (x26Var2 = this.d) != null) {
                    x26Var2.c(this.a);
                }
                this.a.release();
                this.e = true;
            }
        } catch (Throwable th) {
            if (!this.e) {
                try {
                    int i3 = jya.a;
                    if (i3 >= 30 && i3 < 33) {
                        this.a.stop();
                    }
                } finally {
                    if (jya.a >= 35 && (x26Var = this.d) != null) {
                        x26Var.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                }
            }
            throw th;
        }
    }

    @Override // defpackage.rb6
    public final void setVideoScalingMode(int i2) {
        this.a.setVideoScalingMode(i2);
    }
}
