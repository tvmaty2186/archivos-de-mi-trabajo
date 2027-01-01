package com.bytedance.adsdk.zb;

import android.os.Handler;
import android.os.Looper;
import defpackage.j2b;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ry<T> {
    public static Executor ycx = Executors.newCachedThreadPool();
    private final Handler dj;
    private volatile ok<T> lud;
    private final Set<ea<Throwable>> sya;
    private final Set<ea<T>> zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx<T> extends FutureTask<ok<T>> {
        private ry<T> ycx;

        public ycx(ry<T> ryVar, Callable<ok<T>> callable) {
            super(callable);
            this.ycx = ryVar;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.ycx.ycx((ok) get());
                } catch (InterruptedException | ExecutionException e) {
                    this.ycx.ycx(new ok(e));
                }
            } finally {
                this.ycx = null;
            }
        }
    }

    public ry(Callable<ok<T>> callable, boolean z) {
        this.zb = new LinkedHashSet(1);
        this.sya = new LinkedHashSet(1);
        this.dj = new Handler(Looper.getMainLooper());
        this.lud = null;
        if (!z) {
            ycx.execute(new ycx(this, callable));
            return;
        }
        try {
            ycx((ok) callable.call());
        } catch (Throwable th) {
            ycx((ok) new ok<>(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ycx(Throwable th) {
        ArrayList arrayList = new ArrayList(this.sya);
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ea) obj).ycx(th);
        }
    }

    public synchronized ry<T> dj(ea<Throwable> eaVar) {
        this.sya.remove(eaVar);
        return this;
    }

    public synchronized ry<T> sya(ea<Throwable> eaVar) {
        try {
            ok<T> okVar = this.lud;
            if (okVar != null && okVar.zb() != null) {
                eaVar.ycx(okVar.zb());
            }
            this.sya.add(eaVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ry<T> zb(ea<T> eaVar) {
        this.zb.remove(eaVar);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(ok<T> okVar) {
        if (this.lud == null) {
            this.lud = okVar;
            ycx();
        } else {
            j2b.h("A task may only be set once.");
        }
    }

    public synchronized ry<T> ycx(ea<T> eaVar) {
        try {
            ok<T> okVar = this.lud;
            if (okVar != null && okVar.ycx() != null) {
                eaVar.ycx(okVar.ycx());
            }
            this.zb.add(eaVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void ycx() {
        this.dj.post(new Runnable() { // from class: com.bytedance.adsdk.zb.ry.1
            @Override // java.lang.Runnable
            public void run() {
                ok okVar = ry.this.lud;
                if (okVar == null) {
                    return;
                }
                Object objYcx = okVar.ycx();
                ry ryVar = ry.this;
                if (objYcx != null) {
                    ryVar.ycx(okVar.ycx());
                } else {
                    ryVar.ycx(okVar.zb());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ycx(T t) {
        ArrayList arrayList = new ArrayList(this.zb);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ea) obj).ycx(t);
        }
    }

    public ry(Callable<ok<T>> callable) {
        this(callable, false);
    }
}
