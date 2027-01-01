package com.bytedance.sdk.component.adexpress.dynamic.ycx;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dj.lt;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.kgy;
import com.bytedance.sdk.component.adexpress.zb.dj;
import com.bytedance.sdk.component.adexpress.zb.ea;
import com.bytedance.sdk.component.adexpress.zb.fby;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.bytedance.sdk.component.adexpress.zb.ul;
import com.bytedance.sdk.component.adexpress.zb.xkz;
import com.bytedance.sdk.component.utils.jw;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx implements dj<DynamicRootView>, ea {
    private ul dj;
    private AtomicBoolean fby = new AtomicBoolean(false);
    private ry lt;
    private fby lud;
    private Context sya;
    private ScheduledFuture<?> ul;
    private DynamicRootView ycx;
    private com.bytedance.sdk.component.adexpress.dynamic.lud.fby zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class RunnableC0063ycx implements Runnable {
        private int zb;

        public RunnableC0063ycx(int i2) {
            this.zb = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.zb == 2) {
                ycx.this.ycx.callBackRenderFail(ycx.this.zb instanceof com.bytedance.sdk.component.adexpress.dynamic.lud.ul ? 127 : Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, null);
            }
        }
    }

    public ycx(Context context, boolean z, com.bytedance.sdk.component.adexpress.dynamic.lud.fby fbyVar, ry ryVar, com.bytedance.sdk.component.adexpress.dynamic.lt.ycx ycxVar) {
        this.sya = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, z, ryVar, ycxVar);
        this.ycx = dynamicRootView;
        this.zb = fbyVar;
        this.lt = ryVar;
        dynamicRootView.setRenderListener(this);
        this.lt = ryVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fby() {
        try {
            ScheduledFuture<?> scheduledFuture = this.ul;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.ul.cancel(false);
            this.ul = null;
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6MkUusjgQ==", "f/cjlA61avWFRNNYng==", "WO8jlgawW8KOTtJPuBitLXT7ObMWqHzVhX7WToc=", 387);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lt() {
        this.lt.lud().zb(sya());
        JSONObject jSONObjectSya = this.lt.sya();
        boolean zYcx = com.bytedance.sdk.component.adexpress.ycx.zb.zb.ycx(jSONObjectSya);
        com.bytedance.sdk.component.adexpress.dynamic.lud.fby fbyVar = this.zb;
        if (zYcx) {
            fbyVar.ycx(new com.bytedance.sdk.component.adexpress.dynamic.lt.zb() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx.2
                @Override // com.bytedance.sdk.component.adexpress.dynamic.lt.zb
                public void ycx(final com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar2) {
                    ycx.this.fby();
                    ycx.this.lt.lud().sya(ycx.this.sya());
                    ycx.this.ycx(fbyVar2);
                    ycx.this.zb(fbyVar2);
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        ycx.this.sya(fbyVar2);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ycx.this.sya(fbyVar2);
                            }
                        });
                    }
                    if (ycx.this.ycx == null || fbyVar2 == null) {
                        return;
                    }
                    ycx.this.ycx.setBgColor(fbyVar2.ycx());
                    ycx.this.ycx.setBgMaterialCenterCalcColor(fbyVar2.zb());
                }
            });
            this.zb.ycx(this.lt);
            return;
        }
        int i2 = fbyVar instanceof com.bytedance.sdk.component.adexpress.dynamic.lud.ul ? Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE : 113;
        DynamicRootView dynamicRootView = this.ycx;
        StringBuilder sb = new StringBuilder("data null is ");
        sb.append(jSONObjectSya == null);
        dynamicRootView.callBackRenderFail(i2, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        if (fbyVar == null) {
            this.ycx.callBackRenderFail(this.zb instanceof com.bytedance.sdk.component.adexpress.dynamic.lud.ul ? Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE : 113, "layoutUnit is null");
            return;
        }
        this.lt.lud().dj(sya());
        try {
            this.ycx.render(fbyVar, sya());
        } catch (Exception e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6MkUusjgQ==", "f/cjlA61avWFRNNYng==", "SesjkQauRcaZRcJJox+QKUn9KIcgvWXLgkvUVg==", 288);
            int i2 = this.zb instanceof com.bytedance.sdk.component.adexpress.dynamic.lud.ul ? 128 : Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE;
            this.ycx.callBackRenderFail(i2, "exception is " + e.getMessage());
        }
    }

    private boolean ul() {
        DynamicRootView dynamicRootView = this.ycx;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        float fUl;
        float fLt;
        List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> listEa;
        if (fbyVar == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> listEa2 = fbyVar.ea();
        if (listEa2 == null || listEa2.size() <= 0) {
            fUl = 0.0f;
        } else {
            fUl = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar2 : listEa2) {
                if (fbyVar2.ul() > fbyVar.ul() - fbyVar2.jw() || (listEa = fbyVar2.ea()) == null || listEa.size() <= 0) {
                    fLt = 0.0f;
                } else {
                    fLt = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar3 : listEa) {
                        if (fbyVar3.jc().zb().equals("logo-union")) {
                            fLt = fbyVar3.jc().lt();
                            fUl = ((fbyVar.ul() + (-fLt)) - fbyVar2.ul()) + fbyVar2.jc().lud().pg();
                        }
                    }
                }
                zb(fbyVar2);
                if (fLt <= -15.0f) {
                    fbyVar2.lt(fbyVar2.jw() - fLt);
                    fbyVar2.dj(fbyVar2.ul() + fLt);
                    for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar4 : fbyVar2.ea()) {
                        fbyVar4.dj(fbyVar4.ul() - fLt);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVarOk = fbyVar.ok();
        if (fbyVarOk == null) {
            return;
        }
        float fLt2 = fbyVar.lt() - fbyVarOk.lt();
        float fUl2 = fbyVar.ul() - fbyVarOk.ul();
        fbyVar.sya(fLt2);
        fbyVar.dj(fUl2);
        if (fUl > 0.0f) {
            fbyVar.dj(fbyVar.ul() - fUl);
            fbyVar.lt(fbyVar.jw() + fUl);
            for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar5 : fbyVar.ea()) {
                fbyVar5.dj(fbyVar5.ul() + fUl);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    public void ycx(ul ulVar) {
        this.dj = ulVar;
        int iLt = this.lt.lt();
        if (iLt < 0) {
            this.ycx.callBackRenderFail(this.zb instanceof com.bytedance.sdk.component.adexpress.dynamic.lud.ul ? 127 : Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, "time is ".concat(String.valueOf(iLt)));
            return;
        }
        this.ul = com.bytedance.sdk.component.adexpress.dj.dj.ycx(new RunnableC0063ycx(2), iLt, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() != Looper.myLooper() || this.lt.jw() > 0) {
            jw.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    ycx.this.lt();
                }
            }, this.lt.jw());
        } else {
            lt();
        }
    }

    public DynamicRootView dj() {
        return this.ycx;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    public int sya() {
        return this.zb instanceof com.bytedance.sdk.component.adexpress.dynamic.lud.ul ? 3 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> listEa;
        if (fbyVar == null || (listEa = fbyVar.ea()) == null || listEa.size() <= 0) {
            return;
        }
        Collections.sort(listEa, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.dj.fby>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ycx.ycx.3
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar2, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar3) {
                lt ltVarLud = fbyVar2.jc().lud();
                lt ltVarLud2 = fbyVar3.jc().lud();
                if (ltVarLud == null || ltVarLud2 == null) {
                    return 0;
                }
                return ltVarLud.ujb() >= ltVarLud2.ujb() ? 1 : -1;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar2 : listEa) {
            if (fbyVar2 != null) {
                ycx(fbyVar2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
    public DynamicRootView lud() {
        return dj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ycx(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i2 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i2 >= viewGroup.getChildCount()) {
                    break;
                }
                ycx(viewGroup.getChildAt(i2));
                i2++;
            }
        }
        if (view instanceof kgy) {
            ((kgy) view).zb();
        }
    }

    public void ycx(fby fbyVar) {
        this.lud = fbyVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(xkz xkzVar) {
        if (this.fby.get()) {
            return;
        }
        this.fby.set(true);
        if (xkzVar.sya() && ul()) {
            this.ycx.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.dj.ycx(lud(), xkzVar);
            return;
        }
        this.dj.ycx(xkzVar.ea(), xkzVar.jc());
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        fby fbyVar = this.lud;
        if (fbyVar != null) {
            fbyVar.ycx(view, i2, syaVar);
        }
    }

    public void zb() {
        ycx(lud());
    }
}
