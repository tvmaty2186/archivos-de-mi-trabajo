package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.cloudmessaging.zzt;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ms5 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public final Object c;

    public /* synthetic */ ms5(int i2, Object obj, Runnable runnable) {
        this.a = i2;
        this.c = obj;
        this.b = runnable;
    }

    private final void a() {
        zgc zgcVar = (zgc) this.b;
        IBinder iBinder = (IBinder) this.c;
        synchronized (zgcVar) {
            int i2 = 0;
            if (iBinder == null) {
                zgcVar.a(0, "Null service connection");
                return;
            }
            try {
                zgcVar.c = new py5(iBinder);
                zgcVar.a = 2;
                zgcVar.f.b.execute(new tec(zgcVar, i2));
            } catch (RemoteException e) {
                zgcVar.a(0, e.getMessage());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i2 = 0;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th) {
                        te6.j0(EmptyCoroutineContext.INSTANCE, th);
                    }
                    try {
                        Runnable runnableN0 = ((ns5) this.c).n0();
                        if (runnableN0 == null) {
                            return;
                        }
                        this.b = runnableN0;
                        i2++;
                        if (i2 >= 16) {
                            ns5 ns5Var = (ns5) this.c;
                            if (xz8.L(ns5Var.c, ns5Var)) {
                                ns5 ns5Var2 = (ns5) this.c;
                                xz8.K(ns5Var2.c, ns5Var2, this);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        ns5 ns5Var3 = (ns5) this.c;
                        synchronized (ns5Var3.f) {
                            ns5.g.decrementAndGet(ns5Var3);
                            throw th2;
                        }
                    }
                    break;
                }
                break;
            case 1:
                try {
                    ((Runnable) this.b).run();
                    synchronized (((zb9) this.c).e) {
                        ((zb9) this.c).a();
                        break;
                    }
                    return;
                } catch (Throwable th3) {
                    synchronized (((zb9) this.c).e) {
                        ((zb9) this.c).a();
                        throw th3;
                    }
                }
            case 2:
                a();
                return;
            default:
                zgc zgcVar = (zgc) this.b;
                int i3 = ((rhc) this.c).a;
                synchronized (zgcVar) {
                    rhc rhcVar = (rhc) zgcVar.e.get(i3);
                    if (rhcVar != null) {
                        zgcVar.e.remove(i3);
                        rhcVar.c(new zzt(3, "Timed out waiting for response", null));
                        zgcVar.c();
                    }
                    break;
                }
                return;
        }
    }

    public /* synthetic */ ms5(zgc zgcVar, Object obj, int i2) {
        this.a = i2;
        this.b = zgcVar;
        this.c = obj;
    }
}
