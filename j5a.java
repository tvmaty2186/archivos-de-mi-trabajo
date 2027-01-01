package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.a;
import androidx.work.impl.constraints.b;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j5a implements de7, vd3 {
    public static final String k = vy5.e("SystemFgDispatcher");
    public final Context a;
    public final a b;
    public final e8a c;
    public final Object d = new Object();
    public tub e;
    public final LinkedHashMap f;
    public final HashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f3368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f3369i;
    public SystemForegroundService j;

    public j5a(Context context) {
        this.a = context;
        a aVarB = a.b(context);
        this.b = aVarB;
        this.c = aVarB.d;
        this.e = null;
        this.f = new LinkedHashMap();
        this.f3368h = new HashMap();
        this.g = new HashMap();
        this.f3369i = new b(aVarB.j);
        aVarB.f.a(this);
    }

    public static Intent a(Context context, tub tubVar, zw3 zw3Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", tubVar.a);
        intent.putExtra("KEY_GENERATION", tubVar.b);
        intent.putExtra("KEY_NOTIFICATION_ID", zw3Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", zw3Var.b);
        intent.putExtra("KEY_NOTIFICATION", zw3Var.c);
        return intent;
    }

    public static Intent b(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // defpackage.vd3
    public final void c(tub tubVar, boolean z) {
        Map.Entry entry;
        synchronized (this.d) {
            try {
                xh5 xh5Var = ((evb) this.g.remove(tubVar)) != null ? (xh5) this.f3368h.remove(tubVar) : null;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zw3 zw3Var = (zw3) this.f.remove(tubVar);
        if (tubVar.equals(this.e)) {
            if (this.f.size() > 0) {
                Iterator it = this.f.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.e = (tub) entry.getKey();
                if (this.j != null) {
                    zw3 zw3Var2 = (zw3) entry.getValue();
                    SystemForegroundService systemForegroundService = this.j;
                    int i2 = zw3Var2.a;
                    int i3 = zw3Var2.b;
                    Notification notification = zw3Var2.c;
                    systemForegroundService.getClass();
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 31) {
                        nk.r(systemForegroundService, i2, notification, i3);
                    } else if (i4 >= 29) {
                        nk.q(systemForegroundService, i2, notification, i3);
                    } else {
                        systemForegroundService.startForeground(i2, notification);
                    }
                    this.j.d.cancel(zw3Var2.a);
                }
            } else {
                this.e = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.j;
        if (zw3Var == null || systemForegroundService2 == null) {
            return;
        }
        vy5 vy5VarC = vy5.c();
        tubVar.toString();
        vy5VarC.getClass();
        systemForegroundService2.d.cancel(zw3Var.a);
    }

    public final void d(Intent intent) {
        if (this.j == null) {
            j2b.h("handleNotify was called on the destroyed dispatcher");
            return;
        }
        int i2 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        tub tubVar = new tub(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        vy5.c().getClass();
        if (notification == null) {
            zg0.p("Notification passed in the intent was null.");
            return;
        }
        zw3 zw3Var = new zw3(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f;
        linkedHashMap.put(tubVar, zw3Var);
        zw3 zw3Var2 = (zw3) linkedHashMap.get(this.e);
        if (zw3Var2 == null) {
            this.e = tubVar;
        } else {
            this.j.d.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i2 |= ((zw3) ((Map.Entry) it.next()).getValue()).b;
                }
                zw3Var = new zw3(zw3Var2.a, zw3Var2.c, i2);
            } else {
                zw3Var = zw3Var2;
            }
        }
        SystemForegroundService systemForegroundService = this.j;
        int i3 = zw3Var.a;
        int i4 = zw3Var.b;
        Notification notification2 = zw3Var.c;
        systemForegroundService.getClass();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            nk.r(systemForegroundService, i3, notification2, i4);
        } else if (i5 >= 29) {
            nk.q(systemForegroundService, i3, notification2, i4);
        } else {
            systemForegroundService.startForeground(i3, notification2);
        }
    }

    @Override // defpackage.de7
    public final void e(evb evbVar, uo1 uo1Var) {
        if (uo1Var instanceof to1) {
            String str = evbVar.a;
            vy5.c().getClass();
            tub tubVarK = jr0.k(evbVar);
            int i2 = ((to1) uo1Var).a;
            a aVar = this.b;
            aVar.d.a(new yq0(aVar.f, new mu9(tubVarK), true, i2));
        }
    }

    public final void f() {
        this.j = null;
        synchronized (this.d) {
            try {
                Iterator it = this.f3368h.values().iterator();
                while (it.hasNext()) {
                    ((xh5) it.next()).h(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.f.f(this);
    }

    public final void g(int i2) {
        vy5.c().d(k, "Foreground service timed out, FGS type: " + i2);
        for (Map.Entry entry : this.f.entrySet()) {
            if (((zw3) entry.getValue()).b == i2) {
                tub tubVar = (tub) entry.getKey();
                a aVar = this.b;
                aVar.d.a(new yq0(aVar.f, new mu9(tubVar), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.j;
        if (systemForegroundService != null) {
            systemForegroundService.b = true;
            vy5.c().getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
        }
    }
}
