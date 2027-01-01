package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import com.google.android.gms.internal.playcore_hsdp.zzf;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class eac implements ohc {
    public final Context a;
    public final wbc b;
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public x9c d;

    public eac(Context context, Intent intent) {
        this.a = context;
        if (zzf.zza(context)) {
            this.b = new wbc(context.getApplicationContext(), "HsdpService", intent, new ol4(23));
        } else {
            j2b.h("HSDP service is not available.");
            throw null;
        }
    }

    public static void b(eac eacVar, String str, int i2, Runnable runnable) {
        ((Handler) eacVar.b.a.zza()).post(new ara(eacVar, str, i2, runnable, 3));
    }

    public final void a(String str, String str2, IBinder iBinder, int i2, int i3, boolean z, dl4 dl4Var) {
        tac tacVar = (tac) this.c.putIfAbsent(str, new tac(str, dl4Var));
        if (tacVar != null) {
            tacVar.b = dl4Var;
        }
        Bundle bundle = new Bundle();
        bundle.putBinder("windowToken", iBinder);
        bundle.putInt("clientWindowWidthPx", i2);
        bundle.putInt("clientWindowHeightPx", i3);
        bundle.putString("sdkVersion", "2.0.0");
        bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        bundle.putBoolean("autoTrigger", z);
        this.b.a(new t01(18, this, str, str2, bundle, false));
    }
}
