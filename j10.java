package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j10 extends MediaCodec.Callback {
    public final HandlerThread b;
    public Handler c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f3356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f3357i;
    public MediaCodec.CodecException j;
    public MediaCodec.CryptoException k;
    public long l;
    public boolean m;
    public IllegalStateException n;
    public iy4 o;
    public final Object a = new Object();
    public final pc0 d = new pc0();
    public final pc0 e = new pc0();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();

    public j10(HandlerThread handlerThread) {
        this.b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            this.f3357i = (MediaFormat) arrayDeque.getLast();
        }
        pc0 pc0Var = this.d;
        pc0Var.b = pc0Var.a;
        pc0 pc0Var2 = this.e;
        pc0Var2.b = pc0Var2.a;
        this.f.clear();
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.a) {
            this.k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.a) {
            this.j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i2) {
        uf3 uf3Var;
        synchronized (this.a) {
            this.d.a(i2);
            iy4 iy4Var = this.o;
            if (iy4Var != null && (uf3Var = ((cc6) iy4Var.a).F) != null) {
                uf3Var.a();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo) {
        uf3 uf3Var;
        synchronized (this.a) {
            try {
                MediaFormat mediaFormat = this.f3357i;
                if (mediaFormat != null) {
                    this.e.a(-2);
                    this.g.add(mediaFormat);
                    this.f3357i = null;
                }
                this.e.a(i2);
                this.f.add(bufferInfo);
                iy4 iy4Var = this.o;
                if (iy4Var != null && (uf3Var = ((cc6) iy4Var.a).F) != null) {
                    uf3Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.a) {
            this.e.a(-2);
            this.g.add(mediaFormat);
            this.f3357i = null;
        }
    }
}
