package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.LifecycleService;
import defpackage.c5a;
import defpackage.hlb;
import defpackage.ilb;
import defpackage.vy5;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SystemAlarmService extends LifecycleService {
    public static final String d = vy5.e("SystemAlarmService");
    public c5a b;
    public boolean c;

    public final void a() {
        this.c = true;
        vy5.c().getClass();
        int i2 = hlb.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (ilb.a) {
            linkedHashMap.putAll(ilb.b);
            Unit unit = Unit.a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            if (wakeLock != null && wakeLock.isHeld()) {
                vy5.c().getClass();
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        c5a c5aVar = new c5a(this);
        this.b = c5aVar;
        if (c5aVar.f409i != null) {
            vy5.c().a(c5a.k, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            c5aVar.f409i = this;
        }
        this.c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.c = true;
        c5a c5aVar = this.b;
        c5aVar.getClass();
        vy5.c().getClass();
        c5aVar.d.f(c5aVar);
        c5aVar.f409i = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        if (this.c) {
            vy5.c().d(d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            c5a c5aVar = this.b;
            c5aVar.getClass();
            vy5.c().getClass();
            c5aVar.d.f(c5aVar);
            c5aVar.f409i = null;
            c5a c5aVar2 = new c5a(this);
            this.b = c5aVar2;
            if (c5aVar2.f409i != null) {
                vy5.c().a(c5a.k, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                c5aVar2.f409i = this;
            }
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.b.a(i3, intent);
        return 3;
    }
}
