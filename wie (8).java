package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.sz;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie {
    private final PAGNativeAd dj;
    private com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya ea;
    private long fby;
    private final com.bytedance.sdk.openadsdk.ycx.zb.ycx jc;
    private final String lt;
    private com.bytedance.sdk.openadsdk.core.sya.zb ry;
    private final Context sya;
    private com.bytedance.sdk.openadsdk.ycx.zb.lt ul;
    private com.bytedance.sdk.openadsdk.core.sya.ycx xkz;
    private final com.bytedance.sdk.openadsdk.core.model.tn ycx;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya zb;
    private List<View> lud = new ArrayList();
    private final com.bytedance.sdk.openadsdk.dj.ul jw = new com.bytedance.sdk.openadsdk.dj.ul();
    private final AtomicBoolean ok = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.dj.ul ycx;
        private final ViewGroup zb;

        public ycx(com.bytedance.sdk.openadsdk.dj.ul ulVar, ViewGroup viewGroup) {
            this.ycx = ulVar;
            this.zb = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.ycx.ycx(System.currentTimeMillis(), ifb.ycx(this.zb));
        }
    }

    public wie(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str, com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar) {
        this.dj = pAGNativeAd;
        this.ycx = tnVar;
        this.sya = context;
        this.lt = str;
        this.jc = ycxVar;
        if (tnVar.liq() == 4) {
            this.zb = com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(context, str);
        }
    }

    private void dj(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.lud != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.lud) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(TJAdUnitConstants.String.WIDTH, view.getWidth());
                            jSONObject2.put(TJAdUnitConstants.String.HEIGHT, view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuA5kBG9atOJRdlwjR+hL178", "Ses9mhGoWs+PXQ==", 505);
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(TJAdUnitConstants.String.WIDTH, viewGroup.getWidth());
                    jSONObject3.put(TJAdUnitConstants.String.HEIGHT, viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable th2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuA5kBG9atOJRdlwjR+hL178", "Ses9mhGoWs+PXQ==", 518);
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            PAGMediaView pAGMediaViewFby = this.jc.fby();
            if (pAGMediaViewFby != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put(TJAdUnitConstants.String.WIDTH, dc.sya(this.sya, pAGMediaViewFby.getWidth()) * 1.0f);
                    jSONObject4.put(TJAdUnitConstants.String.HEIGHT, dc.sya(this.sya, pAGMediaViewFby.getHeight()) * 1.0f);
                } catch (Throwable th3) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuA5kBG9atOJRdlwjR+hL178", "Ses9mhGoWs+PXQ==", 528);
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            com.bytedance.sdk.openadsdk.core.jc.thx thxVarZb = this.jc.zb();
            if (thxVarZb != null && (tnVar = this.ycx) != null) {
                jSONObject.put("dynamic_show_type", tnVar.tx());
                thxVarZb.ycx(jSONObject, this.ycx);
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx(this.ycx, this.lt, jSONObject, (JSONObject) null);
            com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(this.ycx);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuA5kBG9atOJRdlwjR+hL178", "Ses9mhGoWs+PXQ==", 539);
            com.bytedance.sdk.component.utils.htf.ycx("InteractionManager", "onShowFun json error", e);
        }
    }

    private fby lud(ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof fby) {
                return (fby) childAt;
            }
        }
        return null;
    }

    private fby sya(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.ycx.zb.lt ltVar) {
        this.ul = ltVar;
        viewGroup.addOnLayoutChangeListener(new ycx(this.jw, viewGroup));
        this.lud = list;
        fby fbyVarLud = lud(viewGroup);
        if (fbyVarLud == null) {
            fbyVarLud = new fby(this.sya, viewGroup, false);
            viewGroup.addView(fbyVarLud);
        }
        fbyVarLud.ycx();
        fbyVarLud.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.lud) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        fbyVarLud.setRefCreativeViews(list3);
        return fbyVarLud;
    }

    private void ycx(@NonNull ViewGroup viewGroup) {
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        Context contextYcx = viewGroup != null ? com.bytedance.sdk.component.utils.zb.ycx(viewGroup) : null;
        if (contextYcx == null) {
            contextYcx = this.sya;
        }
        if (this.ycx.aq() == 2) {
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ycx;
            String str = this.lt;
            this.ry = new com.bytedance.sdk.openadsdk.core.jc.jc(contextYcx, tnVar, str, com.bytedance.sdk.openadsdk.utils.oby.ycx(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = this.ycx;
            String str2 = this.lt;
            this.ry = new com.bytedance.sdk.openadsdk.core.sya.zb(contextYcx, tnVar2, str2, com.bytedance.sdk.openadsdk.utils.oby.ycx(str2));
        }
        this.ry.zb(viewGroup);
        this.ry.ycx(this.ea);
        this.ry.ycx(this.zb);
        this.ry.ycx(this.dj);
        this.ry.ycx(map);
        this.ry.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.wie.1
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                if (wie.this.ul != null) {
                    wie.this.ul.onAdClicked();
                }
            }
        });
        if (this.ycx.aq() == 2) {
            Context context = this.sya;
            com.bytedance.sdk.openadsdk.core.model.tn tnVar3 = this.ycx;
            String str3 = this.lt;
            this.xkz = new com.bytedance.sdk.openadsdk.core.jc.jw(context, tnVar3, str3, com.bytedance.sdk.openadsdk.utils.oby.ycx(str3));
        } else {
            Context context2 = this.sya;
            com.bytedance.sdk.openadsdk.core.model.tn tnVar4 = this.ycx;
            String str4 = this.lt;
            this.xkz = new com.bytedance.sdk.openadsdk.core.sya.ycx(context2, tnVar4, str4, com.bytedance.sdk.openadsdk.utils.oby.ycx(str4));
        }
        this.xkz.zb(viewGroup);
        this.xkz.ycx(this.ea);
        this.xkz.ycx(this.zb);
        this.xkz.ycx(this.dj);
        this.xkz.ycx(map);
        this.xkz.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.wie.2
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                if (wie.this.ul != null) {
                    wie.this.ul.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(wie.this.ycx, 9);
                wie.this.jc.ry();
            }
        });
    }

    private void zb(com.bytedance.sdk.openadsdk.core.sya.zb zbVar, com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar) {
        com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar2 = this.jc;
        if (ycxVar2 != null && ycxVar2.zb() != null) {
            com.bytedance.sdk.openadsdk.core.jc.thx thxVarZb = this.jc.zb();
            if ((zbVar instanceof com.bytedance.sdk.openadsdk.core.jc.jc) && (ycxVar instanceof com.bytedance.sdk.openadsdk.core.jc.jw)) {
                thxVarZb.setClickListener((com.bytedance.sdk.openadsdk.core.jc.jc) zbVar);
                thxVarZb.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.jc.jw) ycxVar);
            }
            thxVarZb.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.lt() { // from class: com.bytedance.sdk.openadsdk.core.wie.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.lt
                public void ycx() {
                    if (wie.this.ul != null) {
                        wie.this.ul.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar3 = this.jc;
        if (ycxVar3 != null && ycxVar3.ycx() != null) {
            this.jc.ycx().setOnClickListener(ycxVar);
            this.jc.ycx().setOnTouchListener(ycxVar);
        }
        com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar4 = this.jc;
        if (ycxVar4 != null) {
            ycxVar4.ycx(ycxVar);
            this.jc.ycx(zbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(ViewGroup viewGroup) {
        this.jw.ycx(System.currentTimeMillis(), ifb.ycx(viewGroup));
    }

    private void zb(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.ycx.zb.lt ltVar) {
        this.ul = ltVar;
        viewGroup.addOnLayoutChangeListener(new ycx(this.jw, viewGroup));
        this.lud = list;
        ycx(list2, (com.bytedance.sdk.openadsdk.core.sya.sya) null);
        if (list != null) {
            for (View view : this.lud) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        ycx(list3, (com.bytedance.sdk.openadsdk.core.sya.sya) null);
    }

    private void zb(final ViewGroup viewGroup) {
        sz.ycx(viewGroup, true, 5, false, new sz.zb() { // from class: com.bytedance.sdk.openadsdk.core.wie.6
            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void ycx(View view, boolean z) {
                wie wieVar = wie.this;
                if (!z) {
                    com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(wieVar.ycx, 8);
                } else {
                    com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(wieVar.ycx, 4);
                    wie.this.ycx(viewGroup, view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void zb() {
                wie.this.zb();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void ycx() {
                wie.this.sya(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void ycx(boolean z) {
                wie.this.ycx(z, viewGroup);
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb() {
        if (this.fby > 0) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(String.valueOf(SystemClock.elapsedRealtime() - this.fby), this.ycx, this.lt, this.jw);
            this.fby = 0L;
        }
    }

    public com.bytedance.sdk.openadsdk.dj.ul ycx() {
        return this.jw;
    }

    public void ycx(View view, int i2) {
        com.bytedance.sdk.openadsdk.ycx.zb.lt ltVar = this.ul;
        if (ltVar != null) {
            ltVar.onAdClicked();
        }
    }

    public void ycx(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.ycx.zb.lt ltVar) {
        zb(viewGroup, list, list2, list3, ltVar);
        ycx(viewGroup);
        ycx(viewGroup, list2, list3);
    }

    private void ycx(List<View> list, com.bytedance.sdk.openadsdk.core.sya.sya syaVar) {
        if (com.bytedance.sdk.component.utils.ry.zb(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(syaVar);
                    view.setOnTouchListener(syaVar);
                }
            }
        }
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar) {
        this.ea = syaVar;
        com.bytedance.sdk.openadsdk.core.sya.zb zbVar = this.ry;
        if (zbVar != null) {
            zbVar.ycx(syaVar);
        }
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = this.xkz;
        if (ycxVar != null) {
            ycxVar.ycx(syaVar);
        }
    }

    private void ycx(@NonNull ViewGroup viewGroup, fby fbyVar, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.sya.zb zbVar = this.ry;
        if (zbVar == null || this.xkz == null) {
            return;
        }
        fbyVar.ycx(list, zbVar);
        fbyVar.ycx(list2, this.xkz);
        ycx(this.ry, this.xkz);
        ycx(fbyVar, viewGroup);
    }

    private void ycx(@NonNull ViewGroup viewGroup, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.sya.zb zbVar = this.ry;
        if (zbVar == null || this.xkz == null) {
            return;
        }
        ycx(list, zbVar);
        ycx(list2, this.xkz);
        ycx(this.ry, this.xkz);
        zb(viewGroup);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ycx(com.bytedance.sdk.openadsdk.core.sya.zb zbVar, com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar) {
        if (this.ycx.aq() == 2) {
            zb(zbVar, ycxVar);
        } else {
            ycx(ycxVar);
        }
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar) {
        boolean zDj = com.bytedance.sdk.openadsdk.core.settings.ea.zb().dj(String.valueOf(this.ycx.ksy()));
        com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar2 = this.jc;
        if (zDj) {
            if (ycxVar2 != null && ycxVar2.ycx() != null) {
                this.jc.ycx().setOnClickListener(ycxVar);
                this.jc.ycx().setOnTouchListener(ycxVar);
            }
            com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar3 = this.jc;
            if (ycxVar3 != null) {
                ycxVar3.ycx(ycxVar);
                return;
            }
            return;
        }
        if (ycxVar2 != null && ycxVar2.ycx() != null) {
            PAGMediaView pAGMediaViewYcx = this.jc.ycx();
            com.bytedance.sdk.openadsdk.core.sya.sya syaVar = new com.bytedance.sdk.openadsdk.core.sya.sya() { // from class: com.bytedance.sdk.openadsdk.core.wie.4
                @Override // com.bytedance.sdk.openadsdk.core.sya.sya
                public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            pAGMediaViewYcx.setOnClickListener(syaVar);
            pAGMediaViewYcx.setOnTouchListener(syaVar);
        }
        com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar4 = this.jc;
        if (ycxVar4 != null) {
            ycxVar4.ycx((com.bytedance.sdk.openadsdk.core.sya.ycx) null);
        }
    }

    private void ycx(fby fbyVar, final ViewGroup viewGroup) {
        fbyVar.setCallback(new fby.ycx() { // from class: com.bytedance.sdk.openadsdk.core.wie.5
            @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
            public void ycx(boolean z) {
                wie.this.ycx(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
            public void zb() {
                wie.this.zb();
            }

            @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
            public void ycx() {
                wie.this.sya(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
            public void ycx(View view) {
                wie.this.ycx(viewGroup, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z, ViewGroup viewGroup) {
        if (z && this.ycx.mqm() && !this.ycx.bhi()) {
            this.ycx.ul(true);
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ycx;
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, this.lt, tnVar.wqq());
        }
        if (!z && this.fby > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.fby);
            this.jw.ycx(System.currentTimeMillis(), ifb.ycx(viewGroup));
            com.bytedance.sdk.openadsdk.dj.sya.ycx(strValueOf, this.ycx, this.lt, this.jw);
            this.fby = 0L;
            return;
        }
        this.jw.ycx(System.currentTimeMillis(), ifb.ycx(viewGroup));
        this.fby = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(ViewGroup viewGroup, View view) {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        if (this.ok.get()) {
            return;
        }
        this.ok.set(true);
        if (this.dj instanceof com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya) {
            com.bytedance.sdk.openadsdk.core.jc.thx thxVarZb = this.jc.zb();
            if (thxVarZb != null) {
                thxVarZb.uh();
            }
            ((com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya) this.dj).ycx(true);
        }
        this.jw.ycx(System.currentTimeMillis(), ifb.ycx(viewGroup));
        this.fby = SystemClock.elapsedRealtime();
        dj(viewGroup);
        com.bytedance.sdk.openadsdk.ycx.zb.lt ltVar = this.ul;
        if (ltVar != null) {
            ltVar.ycx(this.dj);
        }
        if (this.ycx.rt()) {
            com.bytedance.sdk.openadsdk.utils.oby.ycx(this.ycx, view);
        }
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = this.ycx.qye();
        if (djVarQye == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        djVarYcx.ycx(0L);
    }
}
