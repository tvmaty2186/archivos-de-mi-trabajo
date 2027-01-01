package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.single.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTAppOpenAdTransActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.bytedance.sdk.openadsdk.utils.xz;
import defpackage.j2b;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends PAGAppOpenAd {
    private com.bytedance.sdk.openadsdk.ycx.dj.zb dj;
    private boolean fby;
    private boolean jw;
    private final AdSlot sya;
    private final boolean ul;
    private final Context ycx;
    private final tn zb;
    private final AtomicBoolean lud = new AtomicBoolean(false);
    private final String lt = tru.ycx();

    public dj(Context context, @NonNull tn tnVar, boolean z, AdSlot adSlot) {
        this.ycx = context;
        this.zb = tnVar;
        this.ul = z;
        this.sya = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        tn tnVar = this.zb;
        if (tnVar == null || tnVar.ab() == null) {
            return null;
        }
        try {
            return this.zb.ab().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "a88KtBOsRteFRPZZpRywJA==", "XOs5sBuoe8apRNFS", 206);
            htf.sya("TTAppOpenAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        tn tnVar = this.zb;
        if (tnVar != null) {
            return tnVar.ab();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public boolean isReady() {
        return this.zb != null && System.currentTimeMillis() / 1000 <= this.zb.gi();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.jw) {
            return;
        }
        xz.ycx(this.zb, d, str, str2);
        this.jw = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.dj = new lud(pAGAppOpenAdInteractionCallback, this.zb);
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.dj = new lud(pAGAppOpenAdInteractionListener, this.zb);
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        int rotation;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (this.lud.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            tn tnVar = this.zb;
            jc.ycx(tnVar, "show_ad_fail", tnVar.lud(), "not_called_on_main_thread");
            j2b.h("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
            return;
        }
        IPBroadcastReceiver.zb(this.ycx, this.zb);
        Context contextYcx = activity != null ? activity : this.ycx;
        if (contextYcx == null) {
            contextYcx = pmi.ycx();
        }
        try {
            rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "a88KtBOsRteFRPZZpRywJA==", "SOYigg==", 109);
            rotation = 0;
        }
        Intent intent = this.zb.xz() ? new Intent(contextYcx, (Class<?>) TTAppOpenAdTransActivity.class) : new Intent(contextYcx, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("ad_source", this.ul ? 1 : 2);
        boolean zJc = com.bytedance.sdk.openadsdk.dv.lud.jc();
        intent.putExtra("enable_new_arch", zJc);
        av.ycx().lud();
        intent.putExtra("meta_index", av.ycx().ycx(this.zb));
        if (zJc) {
            intent.putExtra("single_process_listener_key", this.lt);
            av.ycx().ycx(this.lt, this.dj);
        } else {
            av.ycx().ycx(this.dj);
        }
        this.dj = null;
        tn tnVar2 = this.zb;
        jc.ycx(tnVar2, "show_start", tnVar2.lud(), (String) null);
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        AdSlot adSlot = this.sya;
        if (adSlot != null) {
            long cacheTime = adSlot.getCacheTime();
            if (cacheTime == 0 && this.zb.qn() != null) {
                cacheTime = this.zb.qn().getCacheTime();
            }
            intent.putExtra("cache_time", cacheTime);
        }
        com.bytedance.sdk.component.utils.zb.ycx(contextYcx, intent, new com.bytedance.sdk.component.utils.zb.InterfaceC0077zb() { // from class: com.bytedance.sdk.openadsdk.component.dj.1
            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx(Throwable th) {
                jc.ycx(dj.this.zb, "show_ad_fail", dj.this.zb.lud(), "activity_start_fail");
            }

            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx() {
            }
        });
        syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.dj.2
            @Override // java.lang.Runnable
            public void run() {
                if (dj.this.sya != null) {
                    try {
                        if (dj.this.zb == null || tn.ul(dj.this.zb) || dj.this.zb.oiz()) {
                            return;
                        }
                        lt.ycx(dj.this.ycx).ycx(Integer.parseInt(dj.this.sya.getCodeId()), dj.this.zb.ac());
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "a88KtBOsRteFRPZZpRywJB+8", "Sfsj", 168);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.fby) {
            return;
        }
        xz.ycx(this.zb, d);
        this.fby = true;
    }
}
