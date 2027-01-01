package com.bytedance.sdk.openadsdk.thx.ycx.zb;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.ry;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.dy.sya;
import com.bytedance.sdk.openadsdk.dy.ycx.dj;
import com.bytedance.sdk.openadsdk.dy.zb;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static volatile ycx fby;
    private volatile Boolean ycx = null;
    private AtomicLong zb = new AtomicLong(0);
    private int sya = 0;
    private String dj = "";
    private final CountDownLatch lud = new CountDownLatch(1);
    private volatile boolean lt = false;
    private String ul = "";

    private ycx() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sya() {
        if (this.ycx == null) {
            synchronized (this) {
                try {
                    if (this.ycx == null) {
                        this.ycx = Boolean.valueOf(((int) ((Math.random() * 100.0d) + 1.0d)) <= sya.zb("gid_status", 100));
                        if (this.ycx.booleanValue()) {
                            try {
                                this.ul = tru.ycx();
                            } catch (Throwable th) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "VesokTG5eciSXg==", Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE);
                                this.ul = BuildConfig.FLAVOR;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.ycx.booleanValue();
    }

    public void ycx(boolean z) {
        if (this.sya == 1 || !TextUtils.isEmpty(this.dj)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z || this.zb.get() <= jElapsedRealtime) {
            this.zb.set(jElapsedRealtime + 300000);
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya("pag_gaid") { // from class: com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v5, types: [com.bytedance.sdk.openadsdk.core.sya] */
                /* JADX WARN: Type inference failed for: r4v1 */
                /* JADX WARN: Type inference failed for: r4v2, types: [int] */
                /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
                @Override // java.lang.Runnable
                public void run() {
                    ?? IsLimitAdTrackingEnabled;
                    try {
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(pmi.ycx());
                        if (advertisingIdInfo != null) {
                            IsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                            if (IsLimitAdTrackingEnabled != 0) {
                                ycx.this.sya = 1;
                                ycx.this.ycx(2, "lmt", SystemClock.elapsedRealtime() - jElapsedRealtime2);
                            }
                            if (IsLimitAdTrackingEnabled == 0) {
                                String id = advertisingIdInfo.getId();
                                String str = ycx.this.dj;
                                boolean zIsEmpty = TextUtils.isEmpty(id);
                                ycx ycxVar = ycx.this;
                                if (zIsEmpty) {
                                    ycxVar.ycx(4, "empty gaid", SystemClock.elapsedRealtime() - jElapsedRealtime2);
                                } else {
                                    ycxVar.dj = id;
                                    ycx.this.ycx(true, SystemClock.elapsedRealtime() - jElapsedRealtime2);
                                }
                                if (!str.equals(id)) {
                                    ry.ycx();
                                }
                            }
                        } else {
                            IsLimitAdTrackingEnabled = -1;
                        }
                        if (IsLimitAdTrackingEnabled != -1) {
                            com.bytedance.sdk.openadsdk.core.sya.ycx().ycx("limit_ad_track", IsLimitAdTrackingEnabled);
                        }
                    } catch (Throwable th) {
                        try {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrP9FS", "Sfsj", 136);
                            ycx.this.sya = 2;
                            ycx.this.ycx(3, th, SystemClock.elapsedRealtime() - jElapsedRealtime2);
                            htf.sya("AdvertisingIdHelper", th.getMessage());
                        } finally {
                            ycx.this.lt = true;
                            ycx.this.lud.countDown();
                            com.bytedance.sdk.openadsdk.core.ok.sya.ycx(ycx.this.dj);
                        }
                    }
                }
            });
        }
    }

    public String zb() {
        if (pmi.dj().kt() != 1) {
            return this.dj;
        }
        if (yzp.lt()) {
            return this.dj;
        }
        try {
            if (!this.lt) {
                try {
                    this.lud.await(4L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "XOs5siKVbfOJR9JymQU=", 81);
                }
            }
            return this.dj;
        } finally {
            this.lt = true;
            this.lud.countDown();
        }
    }

    public static ycx ycx() {
        if (fby == null) {
            synchronized (ycx.class) {
                try {
                    if (fby == null) {
                        fby = new ycx();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fby;
    }

    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("gaid", zb());
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "WuopsiKVTfOPYORyoj6iIl7tOQ==", 158);
        }
    }

    public void ycx(boolean z, long j) {
        ycx(z, 0, "", null, j);
    }

    public void ycx(int i2, String str, long j) {
        ycx(false, i2, str, null, j);
    }

    public void ycx(int i2, Throwable th, long j) {
        ycx(false, i2, "", th, j);
    }

    public void ycx(final boolean z, final int i2, final String str, final Throwable th, final long j) {
        if ((this.ycx == null || this.ycx.booleanValue()) && pmi.ycx() != null) {
            pmi.lud().ycx(new zb() { // from class: com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.2
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    if (!ycx.this.sya()) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("session_id", ycx.this.ul);
                    jSONObject.put("is_success", z);
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_msg", TextUtils.isEmpty(str) ? ycx.zb(th) : str);
                    jSONObject.put("duration", j);
                    jSONObject.put("has_setting", ea.zb().bh() > 0);
                    return dj.zb().ycx("gid_status").zb(jSONObject.toString());
                }
            }, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zb(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(th.toString());
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                sb.append("\n\tat ");
                sb.append(stackTraceElement.toString());
            }
            return sb.toString();
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "XOs5phe9asy0WNZeiSK0OlLgKg==", 237);
            return "";
        }
    }
}
