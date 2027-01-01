package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.kc1;
import defpackage.st1;
import java.util.Set;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/internal/BoltsMeasurementEventListener;", "Landroid/content/BroadcastReceiver;", "com/facebook/appevents/g", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BoltsMeasurementEventListener extends BroadcastReceiver {
    public static BoltsMeasurementEventListener b;
    public final Context a;

    public BoltsMeasurementEventListener(Context context) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
    }

    public static final BoltsMeasurementEventListener a() {
        if (st1.a.contains(BoltsMeasurementEventListener.class)) {
            return null;
        }
        try {
            return b;
        } catch (Throwable th) {
            st1.a(BoltsMeasurementEventListener.class, th);
            return null;
        }
    }

    public final void finalize() {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (!set.contains(this)) {
                try {
                    kc1 kc1VarC = kc1.c(this.a);
                    kc1VarC.getClass();
                    kc1VarC.i(this);
                } catch (Throwable th) {
                    st1.a(this, th);
                }
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            com.facebook.appevents.n nVar = new com.facebook.appevents.n(context);
            StringBuilder sb = new StringBuilder("bf_");
            sb.append(intent != null ? intent.getStringExtra("event_name") : null);
            String string = sb.toString();
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
            Bundle bundle = new Bundle();
            Set<String> setKeySet = bundleExtra != null ? bundleExtra.keySet() : null;
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    str.getClass();
                    bundle.putString(new Regex("[ -]*$").replace(new Regex("^[ -]*").replace(new Regex("[^0-9a-zA-Z _-]").replace(str, "-"), ""), ""), (String) bundleExtra.get(str));
                }
            }
            nVar.b(bundle, string);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
