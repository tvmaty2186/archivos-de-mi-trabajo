package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.facebook.appevents.iap.a;
import com.facebook.j0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class yv4 implements ServiceConnection {
    public final /* synthetic */ int a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        List<Function1> listQ0;
        Object objH;
        Object objH2 = null;
        objH2 = null;
        tn4 tn4Var = null;
        switch (this.a) {
            case 0:
                componentName.getClass();
                iBinder.getClass();
                AtomicBoolean atomicBoolean = a.a;
                Context contextA = j0.a();
                ew4 ew4Var = ew4.a;
                if (!st1.a.contains(ew4.class)) {
                    try {
                        objH2 = ew4.a.h(contextA, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
                    } catch (Throwable th) {
                        st1.a(ew4.class, th);
                    }
                    break;
                }
                a.g = objH2;
                return;
            default:
                tc8.c = false;
                int i2 = hd8.b;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.newleaf.app.android.victor.IForegroundServiceController");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof tn4)) {
                        sn4 sn4Var = new sn4();
                        sn4Var.a = iBinder;
                        tn4Var = sn4Var;
                    } else {
                        tn4Var = (tn4) iInterfaceQueryLocalInterface;
                    }
                }
                tc8.a = tn4Var;
                if (tn4Var != null) {
                    ArrayList arrayList = tc8.b;
                    synchronized (arrayList) {
                        listQ0 = CollectionsKt.q0(arrayList);
                        arrayList.clear();
                    }
                    for (Function1 function1 : listQ0) {
                        try {
                            px8 px8Var = Result.Companion;
                            function1.invoke(tn4Var);
                            objH = Result.m806constructorimpl(Unit.a);
                        } catch (Throwable th2) {
                            px8 px8Var2 = Result.Companion;
                            objH = y02.h(th2);
                        }
                        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                        if (thM809exceptionOrNullimpl != null) {
                            rv.C("PushApplicationUtils", "pending task error :" + thM809exceptionOrNullimpl);
                        }
                        break;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                componentName.getClass();
                break;
            default:
                tc8.c = false;
                tn4 tn4Var = tc8.a;
                tc8.a = null;
                break;
        }
    }
}
