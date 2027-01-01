package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mw5 extends Handler implements Runnable {
    public final /* synthetic */ int a;
    public final int b;
    public final long c;
    public IOException d;
    public int e;
    public Thread f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f3673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3674i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw5(Object obj, Looper looper, Object obj2, Object obj3, int i2, long j, int i3) {
        super(looper);
        this.a = i3;
        this.k = obj;
        this.f3674i = obj2;
        this.j = obj3;
        this.b = i2;
        this.c = j;
    }

    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                this.f3673h = z;
                this.d = null;
                if (!hasMessages(1)) {
                    synchronized (this) {
                        try {
                            this.g = true;
                            ((nw5) this.f3674i).cancelLoad();
                            Thread thread = this.f;
                            if (thread != null) {
                                thread.interrupt();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                } else {
                    this.g = true;
                    removeMessages(1);
                    if (!z) {
                        sendEmptyMessage(2);
                    }
                }
                if (z) {
                    ((mna) this.k).b = null;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    kw5 kw5Var = (kw5) this.j;
                    kw5Var.getClass();
                    kw5Var.h((nw5) this.f3674i, jElapsedRealtime, jElapsedRealtime - this.c, true);
                    this.j = null;
                    return;
                }
                return;
            default:
                this.f3673h = z;
                this.d = null;
                if (!hasMessages(0)) {
                    synchronized (this) {
                        try {
                            this.g = true;
                            ((u98) this.f3674i).g = true;
                            Thread thread2 = this.f;
                            if (thread2 != null) {
                                thread2.interrupt();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                } else {
                    this.g = true;
                    removeMessages(0);
                    if (!z) {
                        sendEmptyMessage(1);
                    }
                }
                if (z) {
                    ((mna) this.k).b = null;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    lw5 lw5Var = (lw5) this.j;
                    lw5Var.getClass();
                    lw5Var.e((u98) this.f3674i, jElapsedRealtime2, jElapsedRealtime2 - this.c, true);
                    this.j = null;
                    return;
                }
                return;
        }
    }

    public void c() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.c;
        kw5 kw5Var = (kw5) this.j;
        kw5Var.getClass();
        kw5Var.l((nw5) this.f3674i, jElapsedRealtime, j, this.e);
        this.d = null;
        mna mnaVar = (mna) this.k;
        pr8 pr8Var = (pr8) mnaVar.c;
        mw5 mw5Var = (mw5) mnaVar.b;
        mw5Var.getClass();
        pr8Var.execute(mw5Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                if (this.f3673h) {
                    return;
                }
                int i2 = message.what;
                if (i2 == 1) {
                    c();
                    return;
                }
                if (i2 == 4) {
                    throw ((Error) message.obj);
                }
                ((mna) this.k).b = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.c;
                kw5 kw5Var = (kw5) this.j;
                kw5Var.getClass();
                if (this.g) {
                    kw5Var.h((nw5) this.f3674i, jElapsedRealtime, j, false);
                    return;
                }
                int i3 = message.what;
                if (i3 == 2) {
                    try {
                        kw5Var.u((nw5) this.f3674i, jElapsedRealtime, j);
                        return;
                    } catch (RuntimeException e) {
                        te6.c0("LoadTask", "Unexpected exception handling load completed", e);
                        ((mna) this.k).d = new Loader$UnexpectedLoaderException(e);
                        return;
                    }
                }
                if (i3 != 3) {
                    return;
                }
                IOException iOException = (IOException) message.obj;
                this.d = iOException;
                int i4 = this.e + 1;
                this.e = i4;
                dw5 dw5VarM = kw5Var.m((nw5) this.f3674i, jElapsedRealtime, j, iOException, i4);
                int i5 = dw5VarM.a;
                if (i5 == 3) {
                    ((mna) this.k).d = this.d;
                    return;
                }
                if (i5 != 2) {
                    if (i5 == 1) {
                        this.e = 1;
                    }
                    long jMin = dw5VarM.b;
                    if (jMin == C.TIME_UNSET) {
                        jMin = Math.min((this.e - 1) * 1000, 5000);
                    }
                    mna mnaVar = (mna) this.k;
                    bxb.m(((mw5) mnaVar.b) == null);
                    mnaVar.b = this;
                    if (jMin > 0) {
                        sendEmptyMessageDelayed(1, jMin);
                        return;
                    } else {
                        c();
                        return;
                    }
                }
                return;
            default:
                if (this.f3673h) {
                    return;
                }
                int i6 = message.what;
                if (i6 == 0) {
                    this.d = null;
                    mna mnaVar2 = (mna) this.k;
                    ExecutorService executorService = (ExecutorService) mnaVar2.c;
                    mw5 mw5Var = (mw5) mnaVar2.b;
                    mw5Var.getClass();
                    executorService.execute(mw5Var);
                    return;
                }
                if (i6 == 3) {
                    throw ((Error) message.obj);
                }
                ((mna) this.k).b = null;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                long j2 = jElapsedRealtime2 - this.c;
                lw5 lw5Var = (lw5) this.j;
                lw5Var.getClass();
                if (this.g) {
                    lw5Var.e((u98) this.f3674i, jElapsedRealtime2, j2, false);
                    return;
                }
                int i7 = message.what;
                if (i7 == 1) {
                    try {
                        lw5Var.c((u98) this.f3674i, jElapsedRealtime2, j2);
                        return;
                    } catch (RuntimeException e2) {
                        hw6.X("LoadTask", "Unexpected exception handling load completed", e2);
                        ((mna) this.k).d = new com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException(e2);
                        return;
                    }
                }
                if (i7 != 2) {
                    return;
                }
                IOException iOException2 = (IOException) message.obj;
                this.d = iOException2;
                int i8 = this.e + 1;
                this.e = i8;
                dw5 dw5VarA = lw5Var.a((u98) this.f3674i, jElapsedRealtime2, j2, iOException2, i8);
                int i9 = dw5VarA.a;
                if (i9 == 3) {
                    ((mna) this.k).d = this.d;
                    return;
                }
                if (i9 != 2) {
                    if (i9 == 1) {
                        this.e = 1;
                    }
                    long jMin2 = dw5VarA.b;
                    if (jMin2 == C.TIME_UNSET) {
                        jMin2 = Math.min((this.e - 1) * 1000, 5000);
                    }
                    mna mnaVar3 = (mna) this.k;
                    jna.h(((mw5) mnaVar3.b) == null);
                    mnaVar3.b = this;
                    if (jMin2 > 0) {
                        sendEmptyMessageDelayed(0, jMin2);
                        return;
                    } else {
                        this.d = null;
                        ((ExecutorService) mnaVar3.c).execute(this);
                        return;
                    }
                }
                return;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                try {
                    synchronized (this) {
                        z = this.g;
                        this.f = Thread.currentThread();
                        break;
                    }
                    if (!z) {
                        Trace.beginSection("load:".concat(((nw5) this.f3674i).getClass().getSimpleName()));
                        try {
                            ((nw5) this.f3674i).load();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    synchronized (this) {
                        this.f = null;
                        Thread.interrupted();
                        break;
                    }
                    if (this.f3673h) {
                        return;
                    }
                    sendEmptyMessage(2);
                    return;
                } catch (IOException e) {
                    if (this.f3673h) {
                        return;
                    }
                    obtainMessage(3, e).sendToTarget();
                    return;
                } catch (Exception e2) {
                    if (this.f3673h) {
                        return;
                    }
                    te6.c0("LoadTask", "Unexpected exception loading stream", e2);
                    obtainMessage(3, new Loader$UnexpectedLoaderException(e2)).sendToTarget();
                    return;
                } catch (OutOfMemoryError e3) {
                    if (this.f3673h) {
                        return;
                    }
                    te6.c0("LoadTask", "OutOfMemory error loading stream", e3);
                    obtainMessage(3, new Loader$UnexpectedLoaderException(e3)).sendToTarget();
                    return;
                } catch (Error e4) {
                    if (!this.f3673h) {
                        te6.c0("LoadTask", "Unexpected error loading stream", e4);
                        obtainMessage(4, e4).sendToTarget();
                    }
                    throw e4;
                }
            default:
                try {
                    synchronized (this) {
                        z2 = this.g;
                        this.f = Thread.currentThread();
                        break;
                    }
                    if (!z2) {
                        iw6.i("load:".concat(((u98) this.f3674i).getClass().getSimpleName()));
                        try {
                            ((u98) this.f3674i).b();
                            iw6.t();
                        } catch (Throwable th2) {
                            iw6.t();
                            throw th2;
                        }
                    }
                    synchronized (this) {
                        this.f = null;
                        Thread.interrupted();
                        break;
                    }
                    if (this.f3673h) {
                        return;
                    }
                    sendEmptyMessage(1);
                    return;
                } catch (IOException e5) {
                    if (this.f3673h) {
                        return;
                    }
                    obtainMessage(2, e5).sendToTarget();
                    return;
                } catch (Exception e6) {
                    if (this.f3673h) {
                        return;
                    }
                    hw6.X("LoadTask", "Unexpected exception loading stream", e6);
                    obtainMessage(2, new com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException(e6)).sendToTarget();
                    return;
                } catch (OutOfMemoryError e7) {
                    if (this.f3673h) {
                        return;
                    }
                    hw6.X("LoadTask", "OutOfMemory error loading stream", e7);
                    obtainMessage(2, new com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException(e7)).sendToTarget();
                    return;
                } catch (Error e8) {
                    if (!this.f3673h) {
                        hw6.X("LoadTask", "Unexpected error loading stream", e8);
                        obtainMessage(3, e8).sendToTarget();
                    }
                    throw e8;
                }
        }
    }
}
