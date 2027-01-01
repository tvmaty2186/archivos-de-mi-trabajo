package defpackage;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xp9 implements f30 {
    public int b;
    public float c;
    public float d;
    public b30 e;
    public b30 f;
    public b30 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b30 f4578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4579i;
    public vp9 j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    @Override // defpackage.f30
    public final b30 a(b30 b30Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (b30Var.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(b30Var);
        }
        int i2 = this.b;
        if (i2 == -1) {
            i2 = b30Var.a;
        }
        this.e = b30Var;
        b30 b30Var2 = new b30(i2, b30Var.b, 2);
        this.f = b30Var2;
        this.f4579i = true;
        return b30Var2;
    }

    @Override // defpackage.f30
    public final void flush() {
        if (isActive()) {
            b30 b30Var = this.e;
            this.g = b30Var;
            b30 b30Var2 = this.f;
            this.f4578h = b30Var2;
            if (this.f4579i) {
                this.j = new vp9(b30Var.a, b30Var.b, this.c, this.d, b30Var2.a);
            } else {
                vp9 vp9Var = this.j;
                if (vp9Var != null) {
                    vp9Var.k = 0;
                    vp9Var.m = 0;
                    vp9Var.o = 0;
                    vp9Var.p = 0;
                    vp9Var.q = 0;
                    vp9Var.r = 0;
                    vp9Var.s = 0;
                    vp9Var.t = 0;
                    vp9Var.u = 0;
                    vp9Var.v = 0;
                }
            }
        }
        this.m = f30.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.f30
    public final ByteBuffer getOutput() {
        vp9 vp9Var = this.j;
        if (vp9Var != null) {
            int i2 = vp9Var.b;
            int i3 = vp9Var.m * i2 * 2;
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
                int iMin = Math.min(shortBuffer.remaining() / i2, vp9Var.m);
                int i4 = iMin * i2;
                shortBuffer.put(vp9Var.l, 0, i4);
                int i5 = vp9Var.m - iMin;
                vp9Var.m = i5;
                short[] sArr = vp9Var.l;
                System.arraycopy(sArr, i4, sArr, 0, i5 * i2);
                this.o += (long) i3;
                this.k.limit(i3);
                this.m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = f30.a;
        return byteBuffer;
    }

    @Override // defpackage.f30
    public final boolean isActive() {
        if (this.f.a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    @Override // defpackage.f30
    public final boolean isEnded() {
        if (!this.p) {
            return false;
        }
        vp9 vp9Var = this.j;
        return vp9Var == null || (vp9Var.m * vp9Var.b) * 2 == 0;
    }

    @Override // defpackage.f30
    public final void queueEndOfStream() {
        vp9 vp9Var = this.j;
        if (vp9Var != null) {
            int i2 = vp9Var.k;
            float f = vp9Var.c;
            float f2 = vp9Var.d;
            int i3 = vp9Var.m + ((int) ((((i2 / (f / f2)) + vp9Var.o) / (vp9Var.e * f2)) + 0.5f));
            short[] sArr = vp9Var.j;
            int i4 = vp9Var.f4402h * 2;
            vp9Var.j = vp9Var.c(sArr, i2, i4 + i2);
            int i5 = 0;
            while (true) {
                int i6 = vp9Var.b;
                if (i5 >= i4 * i6) {
                    break;
                }
                vp9Var.j[(i6 * i2) + i5] = 0;
                i5++;
            }
            vp9Var.k = i4 + vp9Var.k;
            vp9Var.f();
            if (vp9Var.m > i3) {
                vp9Var.m = i3;
            }
            vp9Var.k = 0;
            vp9Var.r = 0;
            vp9Var.o = 0;
        }
        this.p = true;
    }

    @Override // defpackage.f30
    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            vp9 vp9Var = this.j;
            vp9Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i2 = vp9Var.b;
            int i3 = iRemaining2 / i2;
            short[] sArrC = vp9Var.c(vp9Var.j, vp9Var.k, i3);
            vp9Var.j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, vp9Var.k * i2, ((i3 * i2) * 2) / 2);
            vp9Var.k += i3;
            vp9Var.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // defpackage.f30
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        b30 b30Var = b30.e;
        this.e = b30Var;
        this.f = b30Var;
        this.g = b30Var;
        this.f4578h = b30Var;
        ByteBuffer byteBuffer = f30.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.f4579i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
