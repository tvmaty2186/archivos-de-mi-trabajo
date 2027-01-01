package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.decoder.DecoderException;
import io.bidmachine.media3.exoplayer.image.ImageDecoderException;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cn0 implements n1a, g42 {
    public final ll9 a;
    public final Object b;
    public final ArrayDeque c;
    public final ArrayDeque d;
    public final j42[] e;
    public final l42[] f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j42 f461i;
    public DecoderException j;
    public boolean k;
    public boolean l;
    public long m;
    public final /* synthetic */ int n;
    public final Object o;

    public cn0(j42[] j42VarArr, l42[] l42VarArr) {
        l42 bn0Var;
        j42 j42Var;
        this.b = new Object();
        this.m = C.TIME_UNSET;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = j42VarArr;
        this.g = j42VarArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < this.g; i3++) {
            j42[] j42VarArr2 = this.e;
            switch (this.n) {
                case 0:
                    j42Var = new j42(1);
                    break;
                default:
                    j42Var = new s1a(1);
                    break;
            }
            j42VarArr2[i3] = j42Var;
        }
        this.f = l42VarArr;
        this.f460h = l42VarArr.length;
        for (int i4 = 0; i4 < this.f460h; i4++) {
            l42[] l42VarArr2 = this.f;
            switch (this.n) {
                case 0:
                    bn0Var = new bn0(this);
                    break;
                default:
                    bn0Var = new g31(this);
                    break;
            }
            l42VarArr2[i4] = bn0Var;
        }
        ll9 ll9Var = new ll9(this, i2);
        this.a = ll9Var;
        ll9Var.start();
    }

    @Override // defpackage.g42
    public final void a(long j) {
        synchronized (this.b) {
            try {
                bxb.m(this.g == this.e.length || this.k);
                this.m = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final DecoderException c(Throwable th) {
        switch (this.n) {
            case 0:
                return new ImageDecoderException("Unexpected decode error", th);
            default:
                return new SubtitleDecoderException("Unexpected decode error", th);
        }
    }

    public final DecoderException d(j42 j42Var, l42 l42Var, boolean z) {
        int i2 = this.n;
        Object obj = this.o;
        switch (i2) {
            case 0:
                bn0 bn0Var = (bn0) l42Var;
                try {
                    ByteBuffer byteBuffer = j42Var.e;
                    byteBuffer.getClass();
                    bxb.m(byteBuffer.hasArray());
                    bxb.h(byteBuffer.arrayOffset() == 0);
                    byte[] bArrArray = byteBuffer.array();
                    int iRemaining = byteBuffer.remaining();
                    ((zg0) obj).getClass();
                    try {
                        try {
                            bn0Var.e = iw6.s(iRemaining, bArrArray);
                            bn0Var.c = j42Var.g;
                            return null;
                        } catch (IOException e) {
                            throw new ImageDecoderException(e);
                        }
                    } catch (ParserException e2) {
                        throw new ImageDecoderException(js1.h(bArrArray.length, iRemaining, ", input length = ", ")", new StringBuilder("Could not decode image data with BitmapFactory. (data.length = ")), e2);
                    }
                } catch (ImageDecoderException e3) {
                    return e3;
                }
            default:
                s1a s1aVar = (s1a) j42Var;
                g31 g31Var = (g31) l42Var;
                try {
                    ByteBuffer byteBuffer2 = s1aVar.e;
                    byteBuffer2.getClass();
                    byte[] bArrArray2 = byteBuffer2.array();
                    int iLimit = byteBuffer2.limit();
                    z1a z1aVar = (z1a) obj;
                    if (z) {
                        z1aVar.reset();
                    }
                    k1a k1aVarM = z1aVar.m(0, iLimit, bArrArray2);
                    long j = s1aVar.g;
                    long j2 = s1aVar.j;
                    g31Var.c = j;
                    g31Var.e = k1aVarM;
                    if (j2 != Long.MAX_VALUE) {
                        j = j2;
                    }
                    g31Var.f = j;
                    g31Var.d = false;
                    return null;
                } catch (SubtitleDecoderException e4) {
                    return e4;
                }
        }
    }

    @Override // defpackage.g42
    public final Object dequeueInputBuffer() {
        j42 j42Var;
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                bxb.m(this.f461i == null);
                int i2 = this.g;
                if (i2 == 0) {
                    j42Var = null;
                } else {
                    j42[] j42VarArr = this.e;
                    int i3 = i2 - 1;
                    this.g = i3;
                    j42Var = j42VarArr[i3];
                }
                this.f461i = j42Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j42Var;
    }

    public final boolean e() {
        boolean z;
        DecoderException decoderExceptionC;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.f460h > 0) {
                        break;
                    }
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l) {
                return false;
            }
            j42 j42Var = (j42) this.c.removeFirst();
            l42[] l42VarArr = this.f;
            int i2 = this.f460h - 1;
            this.f460h = i2;
            l42 l42Var = l42VarArr[i2];
            boolean z2 = this.k;
            this.k = false;
            if (j42Var.e(4)) {
                l42Var.a(4);
            } else {
                l42Var.c = j42Var.g;
                if (j42Var.e(134217728)) {
                    l42Var.a(134217728);
                }
                long j = j42Var.g;
                synchronized (this.b) {
                    long j2 = this.m;
                    z = j2 == C.TIME_UNSET || j >= j2;
                }
                if (!z) {
                    l42Var.d = true;
                }
                try {
                    decoderExceptionC = d(j42Var, l42Var, z2);
                } catch (OutOfMemoryError e) {
                    decoderExceptionC = c(e);
                } catch (RuntimeException e2) {
                    decoderExceptionC = c(e2);
                }
                if (decoderExceptionC != null) {
                    synchronized (this.b) {
                        this.j = decoderExceptionC;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k || l42Var.d) {
                        l42Var.h();
                    } else {
                        this.d.addLast(l42Var);
                    }
                    j42Var.g();
                    j42[] j42VarArr = this.e;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    j42VarArr[i3] = j42Var;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // defpackage.g42
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final l42 dequeueOutputBuffer() {
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (l42) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g42
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                j42 j42Var = this.f461i;
                if (j42Var != null) {
                    j42Var.g();
                    j42[] j42VarArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    j42VarArr[i2] = j42Var;
                    this.f461i = null;
                }
                while (!this.c.isEmpty()) {
                    j42 j42Var2 = (j42) this.c.removeFirst();
                    j42Var2.g();
                    j42[] j42VarArr2 = this.e;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    j42VarArr2[i3] = j42Var2;
                }
                while (!this.d.isEmpty()) {
                    ((l42) this.d.removeFirst()).h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g42
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void b(j42 j42Var) {
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                bxb.h(j42Var == this.f461i);
                this.c.addLast(j42Var);
                if (!this.c.isEmpty() && this.f460h > 0) {
                    this.b.notify();
                }
                this.f461i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(l42 l42Var) {
        synchronized (this.b) {
            l42Var.g();
            l42[] l42VarArr = this.f;
            int i2 = this.f460h;
            this.f460h = i2 + 1;
            l42VarArr[i2] = l42Var;
            if (!this.c.isEmpty() && this.f460h > 0) {
                this.b.notify();
            }
        }
    }

    @Override // defpackage.g42
    public final void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // defpackage.n1a
    public void setPositionUs(long j) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cn0(z1a z1aVar) {
        this(new s1a[2], new g31[2]);
        this.n = 1;
        int i2 = this.g;
        j42[] j42VarArr = this.e;
        bxb.m(i2 == j42VarArr.length);
        for (j42 j42Var : j42VarArr) {
            j42Var.i(1024);
        }
        this.o = z1aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cn0(zg0 zg0Var) {
        this(new j42[1], new bn0[1]);
        this.n = 0;
        this.o = zg0Var;
    }
}
