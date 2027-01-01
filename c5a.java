package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c5a implements vd3 {
    public static final String k = vy5.e("SystemAlarmDispatcher");
    public final Context a;
    public final e8a b;
    public final ovb c;
    public final w78 d;
    public final a e;
    public final oh1 f;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SystemAlarmService f409i;
    public final py5 j;

    public c5a(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.a = applicationContext;
        py5 py5Var = new py5(new vz8(1));
        a aVarB = a.b(systemAlarmService);
        this.e = aVarB;
        this.f = new oh1(applicationContext, aVarB.b.d, py5Var);
        this.c = new ovb(aVarB.b.g);
        w78 w78Var = aVarB.f;
        this.d = w78Var;
        e8a e8aVar = aVarB.d;
        this.b = e8aVar;
        this.j = new py5(w78Var, e8aVar);
        w78Var.a(this);
        this.g = new ArrayList();
        this.f408h = null;
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        j2b.h("Needs to be invoked on the main thread.");
    }

    public final void a(int i2, Intent intent) {
        vy5 vy5VarC = vy5.c();
        Objects.toString(intent);
        vy5VarC.getClass();
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            vy5.c().getClass();
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.g) {
                try {
                    ArrayList arrayList = this.g;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        i3++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i2);
        synchronized (this.g) {
            try {
                boolean zIsEmpty = this.g.isEmpty();
                this.g.add(intent);
                if (zIsEmpty) {
                    d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.vd3
    public final void c(tub tubVar, boolean z) {
        f49 f49Var = ((vub) this.b).d;
        String str = oh1.f;
        Intent intent = new Intent(this.a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        oh1.d(intent, tubVar);
        f49Var.execute(new wu(this, intent, 0, 4));
    }

    public final void d() {
        b();
        PowerManager.WakeLock wakeLockA = hlb.a(this.a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.e.d.a(new b5a(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
