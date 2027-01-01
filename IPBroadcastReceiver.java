package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.bhi;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class IPBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPBroadcastReceiver ycx;
    private int dj = 0;
    private ycx sya;
    private final LruCache<String, tn> zb;

    private IPBroadcastReceiver() {
        int i2 = 10;
        int iYcx = lud.ycx("ip_data_config", "ip_ad_cache_count", 10);
        if (iYcx > 0 && iYcx <= 200) {
            i2 = iYcx;
        }
        this.zb = new LruCache<>(i2);
    }

    public static IPBroadcastReceiver ycx(Context context, tn tnVar) {
        bhi bhiVarOi;
        if (lud.ycx("ip_data_config", "ip_link_listener", 0) == 0 || tnVar == null || (bhiVarOi = tnVar.oi()) == null) {
            return null;
        }
        if (ycx == null) {
            synchronized (IPBroadcastReceiver.class) {
                try {
                    if (ycx == null) {
                        ycx = new IPBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter();
                        if (bhiVarOi.ul()) {
                            intentFilter.addAction("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        } else if (bhiVarOi.fby()) {
                            intentFilter.addAction("com.oplus.market.intent.action.ADD_APP_STATUS_CHANGED");
                        }
                        if (Build.VERSION.SDK_INT < 34 || oby.lt(context) < 34) {
                            context.registerReceiver(ycx, intentFilter);
                        } else {
                            context.registerReceiver(ycx, intentFilter, 2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public static void zb(final Context context, final tn tnVar) {
        bhi bhiVarOi;
        if (ycx != null || tnVar == null || (bhiVarOi = tnVar.oi()) == null) {
            return;
        }
        if (bhiVarOi.ul() || bhiVarOi.fby()) {
            syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPBroadcastReceiver.ycx(pmi.ycx(context), tnVar);
                    } catch (Throwable th) {
                        sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MUrQ==", "ct4Phwy9bcSBWcNviRKlIU3rP9FQ", "Sfsj", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE);
                        htf.ycx("IPMiBroadcastReceiver", "registerBroadcastReceiverAsy error ", th);
                    }
                }
            });
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        intent.getAction();
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            ycx(intent);
        } else if ("com.oplus.market.intent.action.ADD_APP_STATUS_CHANGED".equals(intent.getAction())) {
            zb(intent);
        }
    }

    private void zb(final Intent intent) {
        if (intent == null) {
            return;
        }
        yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("ip-oppo") { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int intExtra = intent.getIntExtra("event_type", 0);
                    final String stringExtra = intent.getStringExtra("event_track");
                    if (intExtra != 7 && intExtra != 9 && stringExtra != null) {
                        final String stringExtra2 = intent.getStringExtra("event_id");
                        final String stringExtra3 = intent.getStringExtra("app_package_name");
                        final String stringExtra4 = intent.getStringExtra("market_version");
                        final String stringExtra5 = intent.getStringExtra("caller");
                        final int iYcx = zb.ycx(intExtra);
                        final int iZb = zb.zb(intExtra);
                        ycx ycxVar = IPBroadcastReceiver.this.sya;
                        if (iYcx > 0 && ycxVar != null) {
                            ycxVar.ycx(stringExtra3, iYcx);
                        }
                        final tn tnVarYcx = IPBroadcastReceiver.this.ycx(stringExtra3);
                        if (tnVarYcx != null) {
                            com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVarYcx, oby.ycx(tnVarYcx), "ip_listener_log", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.2.1
                                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                                public JSONObject ycx() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("ip_error_code", iYcx);
                                        jSONObject.put("ip_market_version", stringExtra4);
                                        jSONObject.put("ip_app_pkg", stringExtra3);
                                        jSONObject.put("ip_caller_pkg", stringExtra5);
                                        jSONObject.put("ip_event_id", stringExtra2);
                                        jSONObject.put("ip_event_track", stringExtra);
                                        jSONObject.put("ip_status", iZb);
                                        jSONObject.put("ip_exec_type", IPBroadcastReceiver.this.dj);
                                        tn tnVar = tnVarYcx;
                                        if (tnVar != null) {
                                            jSONObject.put("ip_is_w2a", tnVar.uh());
                                            if (tnVarYcx.oi() != null) {
                                                jSONObject.put("ip_oem_type", tnVarYcx.oi().lt());
                                            }
                                        }
                                        return jSONObject;
                                    } catch (Throwable th) {
                                        sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MUrQ==", "ct4Phwy9bcSBWcNviRKlIU3rP9FR+Dg=", "XOs5pQK7Q9SPRPNcmBA=", 244);
                                        htf.ycx("IPMiBroadcastReceiver", "handleOppoInstallResult error = ", th);
                                        return null;
                                    }
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MUrQ==", "ct4Phwy9bcSBWcNviRKlIU3rP9FR", "Sfsj", 251);
                    htf.ycx("IPMiBroadcastReceiver", "handleOppoInstallResult error = ", th);
                    IPBroadcastReceiver.this.dj = 2;
                }
            }
        });
    }

    public void ycx(String str, tn tnVar) {
        if (TextUtils.isEmpty(str) || tnVar == null || this.zb.get(str) != null) {
            return;
        }
        this.zb.put(str, tnVar);
    }

    public tn ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.zb.get(str);
    }

    public void ycx(ycx ycxVar) {
        this.sya = ycxVar;
    }

    public void ycx() {
        this.sya = null;
    }

    private void ycx(final Intent intent) {
        if (intent == null) {
            return;
        }
        yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                final int i2;
                final int intExtra;
                final int i3;
                try {
                    int intExtra2 = 0;
                    final int intExtra3 = intent.getIntExtra(ErrorResponseData.JSON_ERROR_CODE, 0);
                    if (intExtra3 < 0) {
                        int intExtra4 = intent.getIntExtra("reason", 0);
                        if (intExtra3 == -4 && intExtra4 == -1) {
                            return;
                        } else {
                            i2 = intExtra4;
                        }
                    } else {
                        i2 = 0;
                    }
                    if (intExtra3 == 5) {
                        intExtra = intent.getIntExtra(NotificationCompat.CATEGORY_STATUS, 0);
                        if (intExtra == -2) {
                            try {
                                intExtra2 = intent.getIntExtra("progress", 0);
                            } catch (Throwable th) {
                                sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MUrQ==", "ct4Phwy9bcSBWcNviRKlIU3rP9FS", "Sfsj", 130);
                                IPBroadcastReceiver.this.dj = 1;
                            }
                            if (intExtra2 < 100) {
                                return;
                            }
                        }
                        i3 = intExtra2;
                    } else {
                        intExtra = 0;
                        i3 = 0;
                    }
                    String stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                    ycx ycxVar = IPBroadcastReceiver.this.sya;
                    if (intExtra3 > 0 && ycxVar != null) {
                        ycxVar.ycx(stringExtra, intExtra3);
                    }
                    final tn tnVarYcx = IPBroadcastReceiver.this.ycx(stringExtra);
                    if (tnVarYcx != null) {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVarYcx, oby.ycx(tnVarYcx), "ip_listener_log", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.1.1
                            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                            public JSONObject ycx() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("ip_error_code", intExtra3);
                                    tn tnVar = tnVarYcx;
                                    if (tnVar != null) {
                                        jSONObject.put("ip_is_w2a", tnVar.uh());
                                    }
                                    int i4 = intExtra3;
                                    if (i4 > 0) {
                                        if (i4 == 5) {
                                            jSONObject.put("ip_status", intExtra);
                                            jSONObject.put("ip_exec_type", IPBroadcastReceiver.this.dj);
                                        }
                                        if (intExtra == -2) {
                                            jSONObject.put("ip_progress", i3);
                                        }
                                    }
                                    if (intExtra3 < 0) {
                                        jSONObject.put("ip_reason", i2);
                                    }
                                    return jSONObject;
                                } catch (Throwable th2) {
                                    sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MUrQ==", "ct4Phwy9bcSBWcNviRKlIU3rP9FS+Dg=", "XOs5pQK7Q9SPRPNcmBA=", 172);
                                    htf.ycx("IPMiBroadcastReceiver", "handleXiaomiInstallResult error ", th2);
                                    return null;
                                }
                            }
                        });
                    }
                } catch (Throwable th2) {
                    sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MUrQ==", "ct4Phwy9bcSBWcNviRKlIU3rP9FS", "Sfsj", 179);
                    htf.ycx("IPMiBroadcastReceiver", "handleXiaomiInstallResult error ", th2);
                }
            }
        });
    }
}
