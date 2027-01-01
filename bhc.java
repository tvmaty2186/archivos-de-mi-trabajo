package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.internal.playcore_hsdp.zzf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bhc implements scc {
    public final wbc a;
    public final Activity b;

    public bhc(Activity activity, Intent intent) {
        this.b = activity;
        if (zzf.zza(activity)) {
            this.a = new wbc(activity.getApplicationContext(), "HpoaService", intent, new nl4(23));
        } else {
            this.a = null;
        }
    }
}
