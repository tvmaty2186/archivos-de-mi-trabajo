package com.tapjoy.internal;

import android.content.Context;
import android.text.TextUtils;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJLogLevel;
import com.tapjoy.TJSession;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.Tapjoy;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyIntegrationException;
import com.tapjoy.TapjoyLog;
import defpackage.d5c;
import java.util.Hashtable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class s1 extends q1 {
    public TJCurrency b = null;
    public final ExecutorService c = Executors.newSingleThreadExecutor();

    public synchronized boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        if (hashtable != null) {
            try {
                Object obj = hashtable.get(TapjoyConnectFlag.ENABLE_LOGGING);
                if (obj != null) {
                    TapjoyLog.setDebugEnabled("true".equals(obj.toString()));
                }
                Object obj2 = hashtable.get(TapjoyConnectFlag.TJC_OPTION_LOGGING_LEVEL);
                if (obj2 != null) {
                    try {
                        Tapjoy.setLoggingLevel((TJLogLevel) obj2);
                    } catch (Exception e) {
                        TapjoyLog.d("Failed to parse logging level: " + e.getMessage());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (context == null) {
            TapjoyLog.e("The application context is NULL");
            if (tJConnectListener != null) {
                ((x1) tJConnectListener).a.c(1, "The application context is NULL");
            }
            return false;
        }
        h.a(context);
        if (TextUtils.isEmpty(str)) {
            TapjoyLog.e("The SDK key is NULL. A valid SDK key is required to connect successfully to Tapjoy");
            if (tJConnectListener != null) {
                ((x1) tJConnectListener).a.c(1, "The SDK key is NULL. A valid SDK key is required to connect successfully to Tapjoy");
            }
            return false;
        }
        try {
            TapjoyAppSettings.INSTANCE.initSettings(context);
            this.b = new TJCurrency(context);
            TapjoyConnectCore.getInstance().requestTapjoyConnect(context, str, hashtable, new r1((x1) tJConnectListener));
            TJSession.INSTANCE.setAutomaticSessionTracking(context, hashtable);
            return true;
        } catch (TapjoyIntegrationException e2) {
            TapjoyLog.e(e2.getMessage());
            if (tJConnectListener != null) {
                ((x1) tJConnectListener).a.c(1, e2.getMessage());
            }
            return false;
        } catch (TapjoyException e3) {
            TapjoyLog.e(e3.getMessage());
            if (tJConnectListener != null) {
                ((x1) tJConnectListener).a.c(1, e3.getMessage());
            }
            return false;
        }
    }

    public final void b(String str, TJSetUserIDListener tJSetUserIDListener) {
        if (a("setUserID")) {
            this.c.submit(new d5c(25, str, tJSetUserIDListener));
        } else if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure("Tapjoy SDK is not connected");
            tJSetUserIDListener.onSetUserIDFailure(0, "Tapjoy SDK is not connected");
        }
    }

    public static boolean a(String str) {
        if (TapjoyConnectCore.getInstance().isConnected()) {
            return true;
        }
        TapjoyLog.w("Can not call " + str + " because Tapjoy SDK has not successfully connected.");
        return false;
    }
}
