package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.xz;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.do3;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry {
    protected boolean dj;
    private final ycx fby;
    protected boolean lt;
    protected final AtomicBoolean lud = new AtomicBoolean(false);
    protected final String sya;
    protected boolean ul;
    protected final Context ycx;
    protected final com.bytedance.sdk.openadsdk.core.model.ycx zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        Intent ycx(Context context, tn tnVar, @Nullable Activity activity);

        void ycx(Intent intent, @Nullable Activity activity, tn tnVar, boolean z);

        void ycx(tn tnVar);

        void ycx(boolean z);
    }

    public ry(Context context, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, String str, ycx ycxVar2) {
        this.ycx = context == null ? com.bytedance.sdk.openadsdk.core.pmi.ycx() : context;
        this.zb = ycxVar;
        this.sya = str;
        this.dj = false;
        this.fby = ycxVar2;
    }

    private void dj() {
        List<tn> listLud = this.zb.lud();
        if (listLud != null) {
            Iterator<tn> it = listLud.iterator();
            while (it.hasNext()) {
                IPBroadcastReceiver.zb(this.ycx, it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ycx(Throwable th, Context context, Intent intent, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("async=");
            sb.append(z);
            sb.append(", newArch=");
            sb.append(z2);
            sb.append(", thread=");
            sb.append(Thread.currentThread().getName());
            sb.append(", context=");
            sb.append(context == null ? "null" : context.getClass().getName());
            sb.append(", intent=");
            sb.append(intent);
            if (th != null) {
                sb.append(", errorClass=");
                sb.append(th.getClass().getName());
                sb.append(", errorMsg=");
                sb.append(th.getMessage());
            } else {
                sb.append(", error=null");
            }
            return sb.toString();
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "aes6lBG4T9KMRvZZqBSsLVzvOZA=", "WfskmQePfcaSXvZemBi2IU/3CIcRs3vqk00=", 272);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(@Nullable Activity activity) {
        tn tnVarUl;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = this.zb;
        if (ycxVar == null || !ycxVar.lt() || (tnVarUl = this.zb.ul()) == null) {
            return;
        }
        dj();
        if (!this.lud.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.dj.jc.ycx(tnVarUl, "show_ad_fail", this.sya, "repeat_play");
            return;
        }
        if (tnVarUl.ci() == null && tnVarUl.cu().isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.jc.ycx(tnVarUl, "show_start", this.sya, (String) null);
        Context contextYcx = activity == null ? this.ycx : activity;
        if (contextYcx == null) {
            contextYcx = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        }
        if (contextYcx == null) {
            com.bytedance.sdk.openadsdk.dj.jc.ycx(tnVarUl, "show_ad_fail", this.sya, "context_is_null");
            return;
        }
        Intent intentYcx = this.fby.ycx(contextYcx, tnVarUl, activity);
        if (intentYcx == null) {
            com.bytedance.sdk.openadsdk.dj.jc.ycx(tnVarUl, "show_ad_fail", this.sya, "intent_is_null");
            return;
        }
        intentYcx.putExtra("start_show_time", SystemClock.elapsedRealtime());
        boolean zJc = com.bytedance.sdk.openadsdk.dv.lud.jc();
        intentYcx.putExtra("enable_new_arch", zJc);
        this.fby.ycx(intentYcx, activity, tnVarUl, zJc);
        this.fby.ycx(zJc);
        ycx(contextYcx, intentYcx, tnVarUl, zJc);
        this.fby.ycx(tnVarUl);
    }

    public boolean sya() {
        return this.dj;
    }

    public void ycx() {
        if (this.lud.get()) {
            return;
        }
        this.dj = true;
    }

    public Object ycx(String str) {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = this.zb;
        if (ycxVar == null || ycxVar.ul() == null || this.zb.ul().ab() == null) {
            return null;
        }
        try {
            return this.zb.ul().ab().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "aes6lBG4T9KMRvZZqBSsLVzvOZA=", "XOs5sBuoe8apRNFS", 93);
            com.bytedance.sdk.component.utils.htf.sya(this.sya, th.getMessage());
            return null;
        }
    }

    public void ycx(Double d) {
        if (this.lt) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = this.zb;
        if (ycxVar != null && ycxVar.ul() != null) {
            xz.ycx(this.zb.ul(), d);
        }
        this.lt = true;
    }

    public void ycx(Double d, String str, String str2) {
        if (this.ul) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = this.zb;
        if (ycxVar != null && ycxVar.ul() != null) {
            xz.ycx(this.zb.ul(), d, str, str2);
        }
        this.ul = true;
    }

    public void ycx(@Nullable final Activity activity) {
        if (!com.bykv.vk.openvk.ycx.ycx.zb.zb.ycx.ycx()) {
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ry.1
                @Override // java.lang.Runnable
                public void run() {
                    ry.this.zb(activity);
                }
            });
        } else {
            zb(activity);
        }
    }

    private void ycx(final Context context, final Intent intent, final tn tnVar, final boolean z) {
        final boolean z2 = com.bytedance.sdk.openadsdk.dv.lud.ycx("start_activity_async", 0) == 1;
        if (z2) {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.component.reward.ry.2
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("start_activity");
                    ycxVarB.dj(ry.this.sya);
                    return ycxVarB;
                }
            });
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.utils.zb.ycx(context, intent, new com.bytedance.sdk.component.utils.zb.InterfaceC0077zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ry.3
            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx(Throwable th) {
                Throwable th2;
                JSONObject jSONObject;
                String strYcx = ry.this.ycx(th, context, intent, z2, z);
                JSONObject jSONObject2 = null;
                try {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_msg_detail", strYcx);
                    } catch (Throwable th3) {
                        th2 = th3;
                        jSONObject2 = jSONObject;
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "aes6lBG4T9KMRvZZqBSsLVzvOZBH7w==", "SPoshxedatOJXN5JlTehIVc=", 234);
                        jSONObject = jSONObject2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
                com.bytedance.sdk.openadsdk.dj.jc.ycx(tnVar, "show_ad_fail", ry.this.sya, "activity_start_fail", jSONObject);
                if (z2) {
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.component.reward.ry.3.1
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("start_activity");
                            ycxVarB.dj(ry.this.sya);
                            return ycxVarB;
                        }
                    });
                }
            }

            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx() {
                if (z2) {
                    ry.this.ycx(jElapsedRealtime);
                }
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(long j) {
        com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.component.reward.ry.4
            @Override // com.bytedance.sdk.openadsdk.pmi.dj
            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("start_activity");
                ycxVarB.dj(ry.this.sya);
                return ycxVarB;
            }
        });
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        com.bytedance.sdk.openadsdk.dy.dj.ycx("start_activity_action", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ry.5
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", jElapsedRealtime);
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("start_activity_action").zb(jSONObject.toString());
            }
        });
    }

    public Map<String, Object> zb() {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = this.zb;
        if (ycxVar == null || ycxVar.ul() == null) {
            return null;
        }
        return this.zb.ul().ab();
    }
}
