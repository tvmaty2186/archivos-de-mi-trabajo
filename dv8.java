package defpackage;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dv8 implements iv8, Future, q7a {
    public Object a;
    public nu8 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public GlideException f;

    @Override // defpackage.iv8
    public final synchronized boolean c(Object obj, Object obj2) {
        this.d = true;
        this.a = obj;
        notifyAll();
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.c = true;
                notifyAll();
                nu8 nu8Var = null;
                if (z) {
                    nu8 nu8Var2 = this.b;
                    this.b = null;
                    nu8Var = nu8Var2;
                }
                if (nu8Var != null) {
                    nu8Var.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q7a
    public final synchronized void d(nu8 nu8Var) {
        this.b = nu8Var;
    }

    @Override // defpackage.q7a
    public final synchronized void e(Object obj) {
    }

    @Override // defpackage.q7a
    public final void f(a aVar) throws Throwable {
        aVar.l(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return j(Long.valueOf(timeUnit.toMillis(j)));
    }

    @Override // defpackage.q7a
    public final synchronized nu8 getRequest() {
        return this.b;
    }

    @Override // defpackage.iv8
    public final synchronized boolean h(GlideException glideException, Object obj) {
        this.e = true;
        this.f = glideException;
        notifyAll();
        return false;
    }

    @Override // defpackage.q7a
    public final synchronized void i(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.c;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.c || this.d || this.e;
    }

    public final synchronized Object j(Long l) {
        if (!isDone() && !hya.T()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
        if (this.c) {
            throw new CancellationException();
        }
        if (this.e) {
            throw new ExecutionException(this.f);
        }
        if (this.d) {
            return this.a;
        }
        if (l == null) {
            wait(0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                wait(jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.e) {
            throw new ExecutionException(this.f);
        }
        if (this.c) {
            throw new CancellationException();
        }
        if (!this.d) {
            throw new TimeoutException();
        }
        return this.a;
    }

    public final String toString() {
        nu8 nu8Var;
        String str;
        String strL = dv9.l(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                nu8Var = null;
                if (this.c) {
                    str = "CANCELLED";
                } else if (this.e) {
                    str = "FAILURE";
                } else if (this.d) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    nu8Var = this.b;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nu8Var == null) {
            return js1.i(strL, str, "]");
        }
        return strL + str + ", request=[" + nu8Var + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            return j(null);
        } catch (TimeoutException e) {
            zg0.o(e);
            return null;
        }
    }

    @Override // defpackage.yr5
    public final void onDestroy() {
    }

    @Override // defpackage.yr5
    public final void onStart() {
    }

    @Override // defpackage.yr5
    public final void onStop() {
    }

    @Override // defpackage.q7a
    public final void a(a aVar) {
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
    }

    @Override // defpackage.q7a
    public final void g(Drawable drawable) {
    }
}
