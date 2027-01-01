package com.facebook.appevents.internal;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.j0;
import defpackage.fi4;
import defpackage.st1;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final fi4 b = new fi4(12);
    public static volatile a c;
    public final Lazy a = kotlin.a.b(new Function0<SharedPreferences>() { // from class: com.facebook.appevents.internal.AppLinkManager$preferences$2
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return j0.a().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
        }
    });

    public final SharedPreferences a() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            Object value = this.a.getValue();
            value.getClass();
            return (SharedPreferences) value;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final void b(Activity activity) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            activity.getClass();
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            intent.getClass();
            c(data, intent);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final void c(Uri uri, Intent intent) {
        String string;
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            intent.getClass();
            String string2 = null;
            if (set.contains(this)) {
                string = null;
            } else {
                try {
                    String queryParameter = uri.getQueryParameter("al_applink_data");
                    if (queryParameter == null) {
                        string = null;
                    } else {
                        try {
                            string = new JSONObject(queryParameter).getString("campaign_ids");
                        } catch (Exception unused) {
                            string = null;
                        }
                    }
                } catch (Throwable th) {
                    st1.a(this, th);
                }
            }
            if (string == null) {
                if (!st1.a.contains(this)) {
                    try {
                        Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
                        if (bundleExtra != null) {
                            string2 = bundleExtra.getString("campaign_ids");
                        }
                    } catch (Throwable th2) {
                        st1.a(this, th2);
                    }
                }
                string = string2;
            }
            if (string != null) {
                a().edit().putString("campaign_ids", string).apply();
            }
        } catch (Throwable th3) {
            st1.a(this, th3);
        }
    }
}
