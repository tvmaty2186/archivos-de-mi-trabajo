package defpackage;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class vl9 implements o1a, f42 {
    public final ll9 a;
    public final m42[] f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k42 f4391i;
    public SubtitleDecoderException j;
    public boolean k;
    public boolean l;
    public final Object b = new Object();
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();
    public final k42[] e = new t1a[2];
    public int g = 2;

    public vl9() {
        h31[] h31VarArr = new h31[2];
        int i2 = 0;
        while (true) {
            if (i2 >= this.g) {
                break;
            }
            this.e[i2] = new t1a(1);
            i2++;
        }
        this.f = h31VarArr;
        this.f4390h = 2;
        for (int i3 = 0; i3 < this.f4390h; i3++) {
            this.f[i3] = new h31(this, 2);
        }
        ll9 ll9Var = new ll9(this, 1);
        this.a = ll9Var;
        ll9Var.start();
        int i4 = this.g;
        k42[] k42VarArr = this.e;
        jna.h(i4 == k42VarArr.length);
        for (k42 k42Var : k42VarArr) {
            k42Var.i(1024);
        }
    }

    @Override // defpackage.f42
    public final void a(t1a t1aVar) {
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                jna.d(t1aVar == this.f4391i);
                this.c.addLast(t1aVar);
                if (!this.c.isEmpty() && this.f4390h > 0) {
                    this.b.notify();
                }
                this.f4391i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract l1a b(byte[] bArr, int i2, boolean z);

    public final SubtitleDecoderException c(k42 k42Var, m42 m42Var, boolean z) {
        t1a t1aVar = (t1a) k42Var;
        h31 h31Var = (h31) m42Var;
        try {
            ByteBuffer byteBuffer = t1aVar.d;
            byteBuffer.getClass();
            h31Var.h(t1aVar.f, b(byteBuffer.array(), byteBuffer.limit(), z), t1aVar.f4162i);
            h31Var.b &= Integer.MAX_VALUE;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    public final boolean d() {
        SubtitleDecoderException subtitleDecoderException;
        SubtitleDecoderException subtitleDecoderExceptionC;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.f4390h > 0) {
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
            k42 k42Var = (k42) this.c.removeFirst();
            m42[] m42VarArr = this.f;
            int i2 = this.f4390h - 1;
            this.f4390h = i2;
            m42 m42Var = m42VarArr[i2];
            boolean z = this.k;
            this.k = false;
            if (k42Var.e(4)) {
                m42Var.a(4);
            } else {
                if (k42Var.e(Integer.MIN_VALUE)) {
                    m42Var.a(Integer.MIN_VALUE);
                }
                if (k42Var.e(134217728)) {
                    m42Var.a(134217728);
                }
                try {
                    subtitleDecoderExceptionC = c(k42Var, m42Var, z);
                } catch (OutOfMemoryError e) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e);
                    subtitleDecoderExceptionC = subtitleDecoderException;
                } catch (RuntimeException e2) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e2);
                    subtitleDecoderExceptionC = subtitleDecoderException;
                }
                if (subtitleDecoderExceptionC != null) {
                    synchronized (this.b) {
                        this.j = subtitleDecoderExceptionC;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k || m42Var.e(Integer.MIN_VALUE)) {
                        m42Var.g();
                    } else {
                        this.d.addLast(m42Var);
                    }
                    k42Var.g();
                    k42[] k42VarArr = this.e;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    k42VarArr[i3] = k42Var;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // defpackage.f42
    public final Object dequeueInputBuffer() {
        k42 k42Var;
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                jna.h(this.f4391i == null);
                int i2 = this.g;
                if (i2 == 0) {
                    k42Var = null;
                } else {
                    k42[] k42VarArr = this.e;
                    int i3 = i2 - 1;
                    this.g = i3;
                    k42Var = k42VarArr[i3];
                }
                this.f4391i = k42Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k42Var;
    }

    @Override // defpackage.f42
    public final Object dequeueOutputBuffer() {
        synchronized (this.b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.j;
                if (subtitleDecoderException != null) {
                    throw subtitleDecoderException;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (m42) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.f42
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                k42 k42Var = this.f4391i;
                if (k42Var != null) {
                    k42Var.g();
                    k42[] k42VarArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    k42VarArr[i2] = k42Var;
                    this.f4391i = null;
                }
                while (!this.c.isEmpty()) {
                    k42 k42Var2 = (k42) this.c.removeFirst();
                    k42Var2.g();
                    k42[] k42VarArr2 = this.e;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    k42VarArr2[i3] = k42Var2;
                }
                while (!this.d.isEmpty()) {
                    ((m42) this.d.removeFirst()).g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.f42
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

    @Override // defpackage.o1a
    public final void setPositionUs(long j) {
    }
}
