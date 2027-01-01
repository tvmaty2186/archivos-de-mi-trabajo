package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p001authapiphone.zzab;
import com.newleaf.app.android.victor.login.phone.common.SmsCodeHelper$startSmsListener$1;
import defpackage.rv;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mo9 {
    public final Activity a;
    public SmsCodeHelper$startSmsListener$1 b;

    public mo9(Activity activity) {
        this.a = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.BroadcastReceiver, com.newleaf.app.android.victor.login.phone.common.SmsCodeHelper$startSmsListener$1] */
    public final void a() {
        rv.S("SmsCodeHelper", "startSmsListener");
        rv.S("SmsCodeHelper", "stopSmsListener");
        SmsCodeHelper$startSmsListener$1 smsCodeHelper$startSmsListener$1 = this.b;
        Activity activity = this.a;
        if (smsCodeHelper$startSmsListener$1 != null) {
            try {
                activity.unregisterReceiver(smsCodeHelper$startSmsListener$1);
            } catch (IllegalArgumentException unused) {
                rv.C("SmsCodeHelper", "stopSmsListener unregister error");
            }
        }
        this.b = null;
        new zzab(activity).startSmsUserConsent(null);
        ?? r3 = new BroadcastReceiver() { // from class: com.newleaf.app.android.victor.login.phone.common.SmsCodeHelper$startSmsListener$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Intent intent2;
                rv.S("SmsCodeHelper", "onReceive action=" + (intent != null ? intent.getAction() : null) + " intent=" + intent);
                if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent != null ? intent.getAction() : null)) {
                    Bundle extras = intent.getExtras();
                    Object obj = extras != null ? extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
                    Status status = obj instanceof Status ? (Status) obj : null;
                    Integer numValueOf = status != null ? Integer.valueOf(status.getStatusCode()) : null;
                    if (numValueOf == null || numValueOf.intValue() != 0 || (intent2 = (Intent) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_CONSENT_INTENT")) == null) {
                        return;
                    }
                    this.a.a.startActivityForResult(intent2, 1001);
                }
            }
        };
        this.b = r3;
        IntentFilter intentFilter = new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        if (Build.VERSION.SDK_INT >= 33) {
            activity.registerReceiver(r3, intentFilter, "com.google.android.gms.auth.api.phone.permission.SEND", null, 2);
        } else {
            activity.registerReceiver(r3, intentFilter, "com.google.android.gms.auth.api.phone.permission.SEND", null);
        }
    }
}
