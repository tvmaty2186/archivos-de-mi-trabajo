package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t26 {
    public static final ExecutorService e = Executors.newCachedThreadPool(new u26());
    public final LinkedHashSet a = new LinkedHashSet(1);
    public final LinkedHashSet b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile r26 d = null;

    public t26(Callable callable, boolean z) {
        if (z) {
            try {
                d((r26) callable.call());
                return;
            } catch (Throwable th) {
                d(new r26(th));
                return;
            }
        }
        ExecutorService executorService = e;
        s26 s26Var = new s26(callable);
        s26Var.b = this;
        executorService.execute(s26Var);
    }

    public final synchronized void a(n26 n26Var) {
        Throwable th;
        try {
            r26 r26Var = this.d;
            if (r26Var != null && (th = r26Var.b) != null) {
                n26Var.onResult(th);
            }
            this.b.add(n26Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(n26 n26Var) {
        v16 v16Var;
        try {
            r26 r26Var = this.d;
            if (r26Var != null && (v16Var = r26Var.a) != null) {
                n26Var.onResult(v16Var);
            }
            this.a.add(n26Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        r26 r26Var = this.d;
        if (r26Var == null) {
            return;
        }
        v16 v16Var = r26Var.a;
        int i2 = 0;
        if (v16Var != null) {
            synchronized (this) {
                ArrayList arrayList = new ArrayList(this.a);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((n26) obj).onResult(v16Var);
                }
            }
            return;
        }
        Throwable th = r26Var.b;
        synchronized (this) {
            ArrayList arrayList2 = new ArrayList(this.b);
            if (arrayList2.isEmpty()) {
                dz5.c("Lottie encountered an error but no failure listener was added:");
                return;
            }
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((n26) obj2).onResult(th);
            }
        }
    }

    public final void d(r26 r26Var) {
        if (this.d != null) {
            j2b.h("A task may only be set once.");
            return;
        }
        this.d = r26Var;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.c.post(new lw3(this, 19));
        }
    }

    public t26(v16 v16Var) {
        d(new r26(v16Var));
    }
}
