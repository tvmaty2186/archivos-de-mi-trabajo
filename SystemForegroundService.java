package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.a;
import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.j5a;
import defpackage.s5;
import defpackage.vy5;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SystemForegroundService extends LifecycleService {
    public static final String e = vy5.e("SystemFgService");
    public boolean b;
    public j5a c;
    public NotificationManager d;

    public final void a() {
        this.d = (NotificationManager) getApplicationContext().getSystemService("notification");
        j5a j5aVar = new j5a(getApplicationContext());
        this.c = j5aVar;
        if (j5aVar.j != null) {
            vy5.c().a(j5a.k, "A callback already exists.");
        } else {
            j5aVar.j = this;
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.c.f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        if (this.b) {
            vy5.c().d(e, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.c.f();
            a();
            this.b = false;
        }
        if (intent == null) {
            return 3;
        }
        j5a j5aVar = this.c;
        j5aVar.getClass();
        String str = j5a.k;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            vy5.c().d(str, "Started foreground service " + intent);
            j5aVar.c.a(new s5(28, j5aVar, intent.getStringExtra("KEY_WORKSPEC_ID")));
            j5aVar.d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            j5aVar.d(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            vy5.c().d(str, "Stopping foreground service");
            SystemForegroundService systemForegroundService = j5aVar.j;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.b = true;
            vy5.c().getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
            return 3;
        }
        vy5.c().d(str, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        a aVar = j5aVar.b;
        UUID uuidFromString = UUID.fromString(stringExtra);
        aVar.getClass();
        androidx.work.impl.utils.a.b(aVar, uuidFromString);
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i2) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.c.g(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
    }

    public final void onTimeout(int i2, int i3) {
        this.c.g(i3);
    }
}
