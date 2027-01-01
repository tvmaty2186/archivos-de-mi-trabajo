package defpackage;

import android.os.Looper;
import androidx.lifecycle.Lifecycle$State;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vv5 {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private c49 mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    public vv5() {
        this.mDataLock = new Object();
        this.mObservers = new c49();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new rv5(this, 0);
        this.mData = obj;
        this.mVersion = -1;
    }

    public static void assertMainThread(String str) {
        tx.z().j.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        j2b.h(yz0.h("Cannot invoke ", str, " on a background thread"));
    }

    public final void a(uv5 uv5Var) {
        if (uv5Var.b) {
            if (!uv5Var.d()) {
                uv5Var.a(false);
                return;
            }
            int i2 = uv5Var.c;
            int i3 = this.mVersion;
            if (i2 >= i3) {
                return;
            }
            uv5Var.c = i3;
            uv5Var.a.onChanged(this.mData);
        }
    }

    public void changeActiveCounter(int i2) {
        int i3 = this.mActiveCount;
        this.mActiveCount = i2 + i3;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i4 = this.mActiveCount;
                if (i3 == i4) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z = i3 == 0 && i4 > 0;
                boolean z2 = i3 > 0 && i4 == 0;
                if (z) {
                    onActive();
                } else if (z2) {
                    onInactive();
                }
                i3 = i4;
            } catch (Throwable th) {
                this.mChangingActiveState = false;
                throw th;
            }
        }
    }

    public void dispatchingValue(uv5 uv5Var) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (uv5Var != null) {
                a(uv5Var);
                uv5Var = null;
            } else {
                c49 c49Var = this.mObservers;
                c49Var.getClass();
                a49 a49Var = new a49(c49Var);
                c49Var.c.put(a49Var, Boolean.FALSE);
                while (a49Var.hasNext()) {
                    a((uv5) ((Map.Entry) a49Var.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.size() > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(ds5 ds5Var, jc7 jc7Var) {
        assertMainThread("observe");
        if (ds5Var.getLifecycle().b() == Lifecycle$State.DESTROYED) {
            return;
        }
        tv5 tv5Var = new tv5(this, ds5Var, jc7Var);
        uv5 uv5Var = (uv5) this.mObservers.putIfAbsent(jc7Var, tv5Var);
        if (uv5Var != null && !uv5Var.c(ds5Var)) {
            zg0.p("Cannot add the same observer with different lifecycles");
        } else {
            if (uv5Var != null) {
                return;
            }
            ds5Var.getLifecycle().a(tv5Var);
        }
    }

    public void observeForever(jc7 jc7Var) {
        assertMainThread("observeForever");
        sv5 sv5Var = new sv5(this, jc7Var);
        uv5 uv5Var = (uv5) this.mObservers.putIfAbsent(jc7Var, sv5Var);
        if (uv5Var instanceof tv5) {
            zg0.p("Cannot add the same observer with different lifecycles");
        } else {
            if (uv5Var != null) {
                return;
            }
            sv5Var.a(true);
        }
    }

    public void postValue(Object obj) {
        boolean z;
        synchronized (this.mDataLock) {
            z = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z) {
            tx txVarZ = tx.z();
            Runnable runnable = this.mPostValueRunnable;
            cb2 cb2Var = txVarZ.j;
            if (cb2Var.l == null) {
                synchronized (cb2Var.j) {
                    try {
                        if (cb2Var.l == null) {
                            cb2Var.l = cb2.z(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            cb2Var.l.post(runnable);
        }
    }

    public void removeObserver(jc7 jc7Var) {
        assertMainThread("removeObserver");
        uv5 uv5Var = (uv5) this.mObservers.c(jc7Var);
        if (uv5Var == null) {
            return;
        }
        uv5Var.b();
        uv5Var.a(false);
    }

    public void removeObservers(ds5 ds5Var) {
        assertMainThread("removeObservers");
        Iterator it = this.mObservers.iterator();
        while (true) {
            y39 y39Var = (y39) it;
            if (!y39Var.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) y39Var.next();
            if (((uv5) entry.getValue()).c(ds5Var)) {
                removeObserver((jc7) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }

    public vv5(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new c49();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new rv5(this, 0);
        this.mData = obj;
        this.mVersion = 0;
    }

    public void onActive() {
    }

    public void onInactive() {
    }
}
