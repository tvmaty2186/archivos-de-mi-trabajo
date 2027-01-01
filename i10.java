package defpackage;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i10 {
    public static final ArrayDeque g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f2982h = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public ai c;
    public final AtomicReference d;
    public final pm1 e;
    public boolean f;

    public i10(MediaCodec mediaCodec, HandlerThread handlerThread) {
        pm1 pm1Var = new pm1(1);
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = pm1Var;
        this.d = new AtomicReference();
    }

    public static g10 b() {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new g10();
                }
                return (g10) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (this.f) {
            try {
                ai aiVar = this.c;
                aiVar.getClass();
                aiVar.removeCallbacksAndMessages(null);
                pm1 pm1Var = this.e;
                pm1Var.b();
                ai aiVar2 = this.c;
                aiVar2.getClass();
                aiVar2.obtainMessage(2).sendToTarget();
                synchronized (pm1Var) {
                    while (!pm1Var.b) {
                        pm1Var.wait();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                gha.q(e);
            }
        }
    }
}
