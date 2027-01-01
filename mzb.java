package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.af;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class mzb {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final s6c b;
    public final String c;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f3688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i8c f3689i;
    public zp6 m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final c7c k = new IBinder.DeathRecipient() { // from class: c7c
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            mzb mzbVar = this.a;
            int i2 = 0;
            mzbVar.b.b("reportBinderDeath", new Object[0]);
            yz0.o(mzbVar.j.get());
            mzbVar.b.b("%s : Binder has died.", mzbVar.c);
            ArrayList arrayList = mzbVar.d;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((y6c) obj).a(new RemoteException(String.valueOf(mzbVar.c).concat(" : Binder has died.")));
            }
            mzbVar.d.clear();
            synchronized (mzbVar.f) {
                mzbVar.d();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [c7c] */
    public mzb(Context context, s6c s6cVar, String str, Intent intent, i8c i8cVar) {
        this.a = context;
        this.b = s6cVar;
        this.c = str;
        this.f3688h = intent;
        this.f3689i = i8cVar;
    }

    public static /* bridge */ /* synthetic */ void b(mzb mzbVar, y6c y6cVar) {
        IInterface iInterface = mzbVar.n;
        s6c s6cVar = mzbVar.b;
        ArrayList arrayList = mzbVar.d;
        int i2 = 0;
        if (iInterface != null || mzbVar.g) {
            if (!mzbVar.g) {
                y6cVar.run();
                return;
            } else {
                s6cVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(y6cVar);
                return;
            }
        }
        s6cVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(y6cVar);
        zp6 zp6Var = new zp6(mzbVar, 1);
        mzbVar.m = zp6Var;
        mzbVar.g = true;
        if (mzbVar.a.bindService(mzbVar.f3688h, zp6Var, 1)) {
            return;
        }
        s6cVar.b("Failed to bind to the service.", new Object[0]);
        mzbVar.g = false;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((y6c) obj).a(new af());
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new jzb(this, 1));
    }

    public final void d() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
