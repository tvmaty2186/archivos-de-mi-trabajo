package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import defpackage.ah6;
import defpackage.dp4;
import defpackage.e94;
import defpackage.es3;
import defpackage.lc7;
import defpackage.s76;
import defpackage.ws1;
import defpackage.zp6;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public final String a;
    public final b b;
    public final Context c;
    public final ws1 d;
    public final AtomicBoolean e;
    public int f;
    public dp4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0 f264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ah6 f265i;
    public final d j;
    public final zp6 k;

    public e(Context context, String str, b bVar) {
        context.getClass();
        str.getClass();
        this.a = str;
        this.b = bVar;
        this.c = context.getApplicationContext();
        this.d = bVar.a.getCoroutineScope();
        this.e = new AtomicBoolean(true);
        this.f264h = e94.c(0, 0, BufferOverflow.SUSPEND);
        int i2 = 3;
        this.f265i = new ah6(this, i2, bVar.b, false);
        this.j = new d(this);
        this.k = new zp6(this, 0);
    }

    public final es3 a(String[] strArr) {
        return new es3(this.f264h, strArr, 1);
    }

    public final void b(Intent intent) {
        intent.getClass();
        if (this.e.compareAndSet(true, false)) {
            this.c.bindService(intent, this.k, 1);
            ah6 ah6Var = this.f265i;
            ah6Var.getClass();
            b bVar = this.b;
            LinkedHashMap linkedHashMap = bVar.d;
            k kVar = bVar.c;
            Pair pairG = kVar.g((String[]) ah6Var.b);
            String[] strArr = (String[]) pairG.component1();
            int[] iArr = (int[]) pairG.component2();
            lc7 lc7Var = new lc7(ah6Var, iArr, strArr);
            ReentrantLock reentrantLock = bVar.e;
            reentrantLock.lock();
            try {
                lc7 lc7Var2 = linkedHashMap.containsKey(ah6Var) ? (lc7) s76.a(ah6Var, linkedHashMap) : (lc7) linkedHashMap.put(ah6Var, lc7Var);
                reentrantLock.unlock();
                if (lc7Var2 == null) {
                    kVar.f266h.a(iArr);
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final void c() {
        if (this.e.compareAndSet(false, true)) {
            ah6 ah6Var = this.f265i;
            ah6Var.getClass();
            b bVar = this.b;
            ReentrantLock reentrantLock = bVar.e;
            reentrantLock.lock();
            try {
                lc7 lc7Var = (lc7) bVar.d.remove(ah6Var);
                reentrantLock.unlock();
                if (lc7Var != null) {
                    k kVar = bVar.c;
                    int[] iArr = lc7Var.b;
                    kVar.getClass();
                    iArr.getClass();
                    if (kVar.f266h.b(iArr)) {
                        androidx.room.coroutines.g.a(new InvalidationTracker$removeObserver$1(bVar, null));
                    }
                }
                try {
                    dp4 dp4Var = this.g;
                    if (dp4Var != null) {
                        dp4Var.B(this.j, this.f);
                    }
                } catch (RemoteException unused) {
                }
                this.c.unbindService(this.k);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }
}
