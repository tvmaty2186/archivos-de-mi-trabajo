package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.R;
import android.annotation.SuppressLint;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea {
    private final com.bytedance.sdk.openadsdk.core.sya.lud sya;
    private final zb ycx;
    private final com.bytedance.sdk.openadsdk.core.sya.zb zb;

    public ea(zb zbVar) {
        this.ycx = zbVar;
        this.sya = ycx(zbVar, zbVar.zb);
        this.zb = new com.bytedance.sdk.openadsdk.core.sya.zb(zbVar.yzp, zbVar.zb, zbVar.lud, zbVar.dj ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ea.1
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
                try {
                    ea.this.ycx(view, f, f2, f3, f4, sparseArray, this.bhi, this.hf, this.tru);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXuD0Q==", "VOAOmQq/Yg==", 68);
                    com.bytedance.sdk.component.utils.htf.sya("TTAD.RFReportManager", "onClickReport error :" + e.getMessage());
                }
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(ea.this.ycx.zb, 9);
                ea.this.ycx.thx.sz();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject fby() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        zb zbVar = this.ycx;
        if (!zbVar.sg || (fbyVar = zbVar.uu) == null) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.dj.sya.ycx(fbyVar.ea + 1);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXs=", "XOs5pQK7Q9SPRPNcmBA=", 143);
            return null;
        }
    }

    private JSONObject jc() {
        JSONObject jSONObject = null;
        try {
            long jTn = this.ycx.thx.tn();
            int iDv = this.ycx.thx.dv();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("duration", jTn);
                jSONObject2.put("percent", iDv);
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXs=", "XOs5tAeZcdOSS/NcmBA=", 517);
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean jw() {
        tn tnVar = this.ycx.zb;
        return tnVar != null && tnVar.pg() == 1;
    }

    private boolean ul() {
        zb zbVar = this.ycx;
        if (zbVar == null) {
            return true;
        }
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
        boolean z = fbyVar != null && fbyVar.nji().oty();
        zb zbVar2 = this.ycx;
        boolean z2 = zbVar2.xym;
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar2 = zbVar2.uu;
        return z && !z2 && (fbyVar2 != null && !fbyVar2.duz());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.wie.ul) {
            ycx("click_play_star_level", (JSONObject) null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.wie.lt || view.getId() == com.bytedance.sdk.openadsdk.utils.wie.jw) {
            ycx("click_play_star_nums", (JSONObject) null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.wie.lud) {
            ycx("click_play_source", (JSONObject) null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.wie.dj) {
            ycx("click_play_logo", (JSONObject) null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.wie.xkz || view.getId() == com.bytedance.sdk.openadsdk.utils.wie.vbt || view.getId() == com.bytedance.sdk.openadsdk.utils.wie.pmi) {
            ycx("click_start_play_bar", jc());
        } else if (view.getId() == 520093705) {
            ycx("click_start_play", jc());
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.wie.ry) {
            ycx("click_video", jc());
        } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.wie.jc) {
            ycx("fallback_endcard_click", jc());
        }
        zb(view, f, f2, f3, f4, sparseArray, i2, i3, i4);
    }

    private void zb(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, int i2, int i3, int i4) {
        tn tnVar;
        if (!jw() || (tnVar = this.ycx.zb) == null || view == null) {
            return;
        }
        boolean z = com.bytedance.sdk.openadsdk.core.model.htf.ry(tnVar) && (view instanceof TopLayoutDislike2) && this.ycx.xz.ycx.getITopLayout() == view;
        int id = view.getId();
        if (z || id == com.bytedance.sdk.openadsdk.utils.wie.ul || id == com.bytedance.sdk.openadsdk.utils.wie.lt || id == com.bytedance.sdk.openadsdk.utils.wie.lud || id == com.bytedance.sdk.openadsdk.utils.wie.dj || id == com.bytedance.sdk.openadsdk.utils.wie.xkz || id == com.bytedance.sdk.openadsdk.utils.wie.vbt || id == com.bytedance.sdk.openadsdk.utils.wie.pmi || id == 520093705 || id == com.bytedance.sdk.openadsdk.utils.wie.ry || id == 520093707 || id == com.bytedance.sdk.openadsdk.utils.wie.jw) {
            int iEa = dc.ea(com.bytedance.sdk.openadsdk.core.pmi.ycx());
            com.bytedance.sdk.openadsdk.core.model.ok okVarYcx = new com.bytedance.sdk.openadsdk.core.model.ok.ycx().lt(f).lud(f2).dj(f3).sya(f4).zb(System.currentTimeMillis()).ycx(0L).ycx(dc.ycx(this.ycx.kgy.ok())).zb(dc.sya(this.ycx.kgy.ok())).dj(i3).lud(i4).lt(i2).ycx(sparseArray).zb(com.bytedance.sdk.openadsdk.core.jc.zb().ycx() ? 1 : 2).sya(iEa).ycx(dc.jw(com.bytedance.sdk.openadsdk.core.pmi.ycx())).zb(dc.jc(com.bytedance.sdk.openadsdk.core.pmi.ycx())).ycx();
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(this.ycx.thx.ry()));
            zb zbVar = this.ycx;
            String str = zbVar.lud;
            if (z) {
                str = "landingpage_endcard";
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx("click_other", zbVar.zb, okVarYcx, str, true, (Map<String, Object>) map, -1);
        }
    }

    public com.bytedance.sdk.openadsdk.core.sya.zb dj() {
        return this.zb;
    }

    public void lt() {
        JSONObject jSONObject = new JSONObject();
        int i2 = 1;
        if (this.ycx.jw.get()) {
            if (!this.ycx.rmf.sya()) {
                if (this.ycx.aeu.dj()) {
                    i2 = 3;
                } else {
                    i2 = this.ycx.rmf.dj() ? 2 : 0;
                }
            }
            try {
                jSONObject.put("endcard_content", i2);
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXs=", "SOsjkSK4bciOadtSnxSFJl/NLIcHmX/Cjl4=", 385);
            }
        } else {
            try {
                jSONObject.put("endCardNotShow", 1);
            } catch (JSONException e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXs=", "SOsjkSK4bciOadtSnxSFJl/NLIcHmX/Cjl4=", 393);
            }
        }
        zb zbVar = this.ycx;
        com.bytedance.sdk.openadsdk.dj.sya.zb(zbVar.zb, zbVar.lud, "click_close", jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.sya.lud lud() {
        return this.sya;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public com.bytedance.sdk.openadsdk.core.sya.lud sya() {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        this.sya.zb(this.ycx.yzp.findViewById(R.id.content));
        if (this.ycx.wwx.sya() != null) {
            this.sya.ycx(this.ycx.wwx.sya());
        }
        this.ycx.tn.ycx(this.sya);
        this.sya.ycx(new com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ea.3
            @Override // com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx
            public long getVideoProgress() {
                return ea.this.ycx.thx.ry();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar = this.ycx.kgy;
        com.bytedance.sdk.openadsdk.core.sya.lud ludVar = this.sya;
        eaVar.ycx(ludVar, ludVar, this.zb);
        this.ycx.rmy.ycx(this.sya);
        if (com.bytedance.sdk.openadsdk.core.model.htf.ry(this.ycx.zb) && (syaVar = this.ycx.xz.ycx) != null && syaVar.getITopLayout() != null) {
            dc.ycx(this.ycx.xz.ycx.getITopLayout(), (View.OnClickListener) this.zb, "LandPage#TopLayoutEmptyClick");
        }
        return this.sya;
    }

    public void sya(boolean z) {
        zb zbVar = this.ycx;
        if (zbVar != null && z && zbVar.zb.mqm() && !this.ycx.zb.bhi()) {
            this.ycx.zb.ul(true);
            zb zbVar2 = this.ycx;
            tn tnVar = zbVar2.zb;
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, zbVar2.lud, tnVar.wqq());
        }
    }

    public void ycx() {
        tn tnVar;
        if (ul() || (tnVar = this.ycx.zb) == null || tnVar.yi()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectFby = fby();
        boolean z = false;
        int iEa = -1;
        try {
            if (this.ycx.sya()) {
                if (jSONObjectFby == null) {
                    jSONObjectFby = new JSONObject();
                }
                int iYcx = this.ycx.ycx();
                if (1001 == iYcx) {
                    jSONObject.put("dynamic_show_type", iYcx + this.ycx.zb());
                } else {
                    jSONObject.put("dynamic_show_type", iYcx);
                }
            } else if (this.ycx.zb.lt()) {
                zb zbVar = this.ycx;
                if (zbVar.dv != null && zbVar.zb.aq() == 2) {
                    jSONObject.put("dynamic_show_type", this.ycx.dv.ea());
                    this.ycx.dv.ycx(jSONObject);
                    iEa = this.ycx.dv.ea();
                    z = true;
                }
            }
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXs=", "Ses9mhGoWs+PXQ==", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
            Log.e("TTAD.RFReportManager", "Inject render fail info to pagJsonData failed", e);
        }
        ycx(jSONObject, jSONObjectFby, z, iEa, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(JSONObject jSONObject, JSONObject jSONObject2, boolean z, int i2, boolean z2) {
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
        int i3;
        zb zbVar = this.ycx;
        tn tnVar = zbVar.zb;
        if (zbVar.hpv && (i3 = zbVar.iq) == 5) {
            tnVar.xkz(i3);
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, this.ycx.lud, jSONObject, jSONObject2);
        this.ycx.dwi.jc();
        if (!z) {
            i2 = -1;
        }
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx ycxVar = new com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(i2);
        ycx(ycxVar);
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.ycx.yzp.findViewById(R.id.content), tnVar, ycxVar);
        com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(tnVar);
        if (!z2 || (djVarQye = tnVar.qye()) == null) {
            return;
        }
        djVarQye.ycx().ycx(0L);
    }

    public void ycx(final Map<String, Object> map) {
        if (ul()) {
            return;
        }
        tn tnVar = this.ycx.zb;
        if (tnVar == null || !tnVar.yi()) {
            final View viewFindViewById = this.ycx.yzp.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = this.ycx.yzp.getWindow().getDecorView();
            }
            int width = viewFindViewById.getWidth();
            int height = viewFindViewById.getHeight();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ea.2
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    int iEa;
                    Map map2;
                    zb unused = ea.this.ycx;
                    JSONObject jSONObject = null;
                    try {
                        jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(TJAdUnitConstants.String.WIDTH, viewFindViewById.getWidth());
                        jSONObject2.put(TJAdUnitConstants.String.HEIGHT, viewFindViewById.getHeight());
                        jSONObject2.put("alpha", viewFindViewById.getAlpha());
                        jSONObject.put("root_view", jSONObject2.toString());
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXuD0g==", "Sfsj", 257);
                        com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFReportManager", "run: ", th);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (ea.this.ycx.dv == null || (map2 = map) == null || !map2.containsKey("dynamic_show_type")) {
                        z = false;
                        iEa = -1;
                    } else {
                        iEa = ea.this.ycx.dv.ea();
                        z = true;
                    }
                    int i2 = iEa;
                    boolean z2 = z;
                    ea eaVar = ea.this;
                    eaVar.ycx(jSONObject3, eaVar.fby(), z2, i2, false);
                }
            };
            Thread.currentThread().getName();
            if (width > 0 && height > 0) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    runnable.run();
                    return;
                } else {
                    viewFindViewById.post(runnable);
                    return;
                }
            }
            viewFindViewById.post(runnable);
        }
    }

    private void ycx(com.bytedance.sdk.openadsdk.oty.zb.lud.ycx ycxVar) {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        zb zbVar = this.ycx;
        if (!zbVar.sg || (fbyVar = zbVar.uu) == null) {
            return;
        }
        ycxVar.zb = fbyVar.ea;
    }

    public void ycx(boolean z) {
        tn tnVar = this.ycx.zb;
        if (tnVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.dy.ycx.dj djVarLud = com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx(z ? 7 : 8).sya(String.valueOf(tnVar.ksy())).lud(this.ycx.zb.ac());
        djVarLud.zb(this.ycx.rmf.pmi()).lt(this.ycx.rmf.uh());
        djVarLud.ul(this.ycx.zb.pks()).dj(this.ycx.zb.m336if());
        com.bytedance.sdk.openadsdk.dy.dj.ycx().zb(djVarLud);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(String str, JSONObject jSONObject) {
        zb zbVar = this.ycx;
        tn tnVar = zbVar.zb;
        String str2 = zbVar.lud;
        if (!zbVar.dj) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.sya.lud ycx(final zb zbVar, final tn tnVar) {
        return new com.bytedance.sdk.openadsdk.core.sya.lud(zbVar.yzp, tnVar, zbVar.lud, zbVar.dj ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ea.4
            @Override // com.bytedance.sdk.openadsdk.core.sya.lud
            public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, int i2, int i3, int i4, boolean z) {
                if (tnVar.wnd() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        ycx((String) tag);
                    }
                }
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(zbVar.thx.ry()));
                if (zbVar.jw.get()) {
                    map.put("click_scence", 2);
                } else {
                    map.put("click_scence", 1);
                }
                com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
                if (fbyVar != null) {
                    fbyVar.ycx(map, f, f2);
                }
                ycx(map);
                zbVar.dwi.rmy();
                zbVar.wwx.ycx(view, f, f2, f3, f4, sparseArray, i2, i3, i4, new lud.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ea.4.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.lud.ycx
                    public void ycx(View view2, float f5, float f6, float f7, float f8, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray2, int i5, int i6, int i7) {
                        ea.this.ycx(view2, f5, f6, f7, f8, sparseArray2, i5, i6, i7);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.lud.ycx
                    public void ycx(String str, JSONObject jSONObject) {
                        ea.this.ycx(str, jSONObject);
                    }
                });
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(tnVar, 9);
                zbVar.thx.sz();
            }
        };
    }

    public void zb() {
        if (ul()) {
            return;
        }
        tn tnVar = this.ycx.zb;
        if (tnVar == null || !tnVar.yi()) {
            JSONObject jSONObject = new JSONObject();
            boolean z = false;
            int iEa = -1;
            try {
                if (this.ycx.zb.lt()) {
                    zb zbVar = this.ycx;
                    if (zbVar.dv != null && zbVar.zb.aq() == 2) {
                        jSONObject.put("dynamic_show_type", this.ycx.dv.ea());
                        this.ycx.dv.ycx(jSONObject);
                        iEa = this.ycx.dv.ea();
                        z = true;
                    }
                }
                View viewFindViewById = this.ycx.yzp.findViewById(R.id.content);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TJAdUnitConstants.String.WIDTH, viewFindViewById.getWidth());
                jSONObject2.put(TJAdUnitConstants.String.HEIGHT, viewFindViewById.getHeight());
                jSONObject2.put("alpha", viewFindViewById.getAlpha());
                jSONObject.put("root_view", jSONObject2.toString());
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuVYnB6yPHbvI5QEuXs=", "Ses9mhGoWs+PXeBViR+CIVXqG5wHuWbmhA==", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", th);
            }
            ycx(jSONObject, fby(), z, iEa, false);
        }
    }

    public void zb(boolean z) {
        tn tnVar;
        zb zbVar = this.ycx;
        if (zbVar == null) {
            return;
        }
        if (!z && zbVar.ui > 0 && (tnVar = zbVar.zb) != null && tnVar.yi()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.ycx.ui);
            zb zbVar2 = this.ycx;
            com.bytedance.sdk.openadsdk.dj.sya.ycx(strValueOf, zbVar2.zb, zbVar2.lud, zbVar2.thx.lud());
            this.ycx.ui = 0L;
        } else {
            this.ycx.ui = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.ycx.zb, z ? 4 : 8);
        com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(this.ycx.zb, z ? 4 : 8);
    }
}
