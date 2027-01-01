package defpackage;

import io.bidmachine.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wp9 implements e30 {
    public int b;
    public float c;
    public float d;
    public c30 e;
    public c30 f;
    public c30 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c30 f4512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4513i;
    public up9 j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    @Override // defpackage.e30
    public final c30 a(c30 c30Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (c30Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(c30Var);
        }
        int i2 = this.b;
        if (i2 == -1) {
            i2 = c30Var.a;
        }
        this.e = c30Var;
        c30 c30Var2 = new c30(i2, c30Var.b, 2);
        this.f = c30Var2;
        this.f4513i = true;
        return c30Var2;
    }

    @Override // defpackage.e30
    public final void flush() {
        if (isActive()) {
            c30 c30Var = this.e;
            this.g = c30Var;
            c30 c30Var2 = this.f;
            this.f4512h = c30Var2;
            if (this.f4513i) {
                this.j = new up9(c30Var.a, c30Var.b, this.c, this.d, c30Var2.a);
            } else {
                up9 up9Var = this.j;
                if (up9Var != null) {
                    up9Var.k = 0;
                    up9Var.m = 0;
                    up9Var.o = 0;
                    up9Var.p = 0;
                    up9Var.q = 0;
                    up9Var.r = 0;
                    up9Var.s = 0;
                    up9Var.t = 0;
                    up9Var.u = 0;
                    up9Var.v = 0;
                    up9Var.w = 0.0d;
                }
            }
        }
        this.m = e30.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.e30
    public final ByteBuffer getOutput() {
        up9 up9Var = this.j;
        if (up9Var != null) {
            int i2 = up9Var.b;
            bxb.m(up9Var.m >= 0);
            int i3 = up9Var.m * i2 * 2;
            if (i3 > 0) {
                if (this.k.capacity() < i3) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.l.clear();
                }
                ShortBuffer shortBuffer = this.l;
                bxb.m(up9Var.m >= 0);
                int iMin = Math.min(shortBuffer.remaining() / i2, up9Var.m);
                int i4 = iMin * i2;
                shortBuffer.put(up9Var.l, 0, i4);
                int i5 = up9Var.m - iMin;
                up9Var.m = i5;
                short[] sArr = up9Var.l;
                System.arraycopy(sArr, i4, sArr, 0, i5 * i2);
                this.o += (long) i3;
                this.k.limit(i3);
                this.m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = e30.a;
        return byteBuffer;
    }

    @Override // defpackage.e30
    public final boolean isActive() {
        if (this.f.a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    @Override // defpackage.e30
    public final boolean isEnded() {
        if (this.p) {
            up9 up9Var = this.j;
            if (up9Var != null) {
                bxb.m(up9Var.m >= 0);
                if (up9Var.m * up9Var.b * 2 == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.e30
    public final void queueEndOfStream() {
        up9 up9Var = this.j;
        if (up9Var != null) {
            int i2 = up9Var.k;
            float f = up9Var.c;
            float f2 = up9Var.d;
            double d = f / f2;
            double d2 = up9Var.e * f2;
            int i3 = up9Var.r;
            int i4 = up9Var.m + ((int) ((((((((double) (i2 - i3)) / d) + ((double) i3)) + up9Var.w) + ((double) up9Var.o)) / d2) + 0.5d));
            up9Var.w = 0.0d;
            short[] sArr = up9Var.j;
            int i5 = up9Var.f4308h * 2;
            up9Var.j = up9Var.c(sArr, i2, i5 + i2);
            int i6 = 0;
            while (true) {
                int i7 = up9Var.b;
                if (i6 >= i5 * i7) {
                    break;
                }
                up9Var.j[(i7 * i2) + i6] = 0;
                i6++;
            }
            up9Var.k = i5 + up9Var.k;
            up9Var.f();
            if (up9Var.m > i4) {
                up9Var.m = Math.max(i4, 0);
            }
            up9Var.k = 0;
            up9Var.r = 0;
            up9Var.o = 0;
        }
        this.p = true;
    }

    @Override // defpackage.e30
    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            up9 up9Var = this.j;
            up9Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i2 = up9Var.b;
            int i3 = iRemaining2 / i2;
            short[] sArrC = up9Var.c(up9Var.j, up9Var.k, i3);
            up9Var.j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, up9Var.k * i2, ((i3 * i2) * 2) / 2);
            up9Var.k += i3;
            up9Var.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // defpackage.e30
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        c30 c30Var = c30.e;
        this.e = c30Var;
        this.f = c30Var;
        this.g = c30Var;
        this.f4512h = c30Var;
        ByteBuffer byteBuffer = e30.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.f4513i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
