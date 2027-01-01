package com.bytedance.sdk.openadsdk.core.sya;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.dy;
import com.bytedance.sdk.openadsdk.core.model.ok;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.yzp;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.wie;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends sya {
    private static int rmy = Integer.MIN_VALUE;
    protected Context dj;
    protected Map<String, Object> dy;
    protected ycx ea;
    protected final int fby;
    protected ok jc;
    protected WeakReference<View> jw;
    protected final tn lt;
    public dy lud;
    protected PAGNativeAd ok;
    protected com.bytedance.sdk.openadsdk.core.jc.zb pmi;
    protected com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya ry;
    private boolean sya;
    protected com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syc;
    protected int uh;
    protected final String ul;
    protected com.bytedance.sdk.openadsdk.core.dj.ycx wie;
    protected boolean xkz;
    private String ycx;
    private WeakReference<Activity> zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(View view, int i2);
    }

    public zb(@NonNull Context context, @NonNull tn tnVar, @NonNull String str, int i2) {
        this.xkz = false;
        this.uh = 0;
        this.sya = false;
        this.dj = context;
        this.lt = tnVar;
        this.ul = str;
        this.fby = i2;
    }

    public static boolean sya(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || ycx(view.getContext()) == view.getId() || wie.sp == view.getId() || wie.uci == view.getId();
    }

    public View dj() {
        WeakReference<Activity> weakReference = this.zb;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.zb.get().findViewById(R.id.content);
    }

    public void lt(boolean z) {
        this.xkz = z;
    }

    public String lud() {
        return this.ycx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.sya
    public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
        int i2;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        if (this.dj == null) {
            this.dj = pmi.ycx();
        }
        if ((this.sya || !ycx(view, 1, f, f2, f3, f4, sparseArray, z)) && this.dj != null) {
            dy dyVar = this.lud;
            if (dyVar != null) {
                int i3 = dyVar.fby;
                JSONObject jSONObject3 = dyVar.jw;
                JSONObject jSONObject4 = dyVar.ry;
                z2 = dyVar.xkz;
                i2 = i3;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                i2 = -1;
                z2 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j = this.dv;
            long j2 = this.oty;
            WeakReference<View> weakReference = this.jw;
            boolean z3 = z2;
            ok okVarYcx = ycx(f, f2, f3, f4, sparseArray, j, j2, weakReference == null ? null : weakReference.get(), lud(), dc.jw(this.dj), dc.ea(this.dj), dc.jc(this.dj), i2, jSONObject, jSONObject2);
            this.jc = okVarYcx;
            if (ycx(okVarYcx, this.dy)) {
                return;
            }
            if (this.ry != null) {
                if (this.dy == null) {
                    this.dy = new HashMap();
                }
                this.dy.put("duration", Long.valueOf(this.ry.lt()));
            }
            tn tnVar = this.lt;
            if (this.sya || z3) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, this.jc, this.ul, true, this.dy, z ? 1 : 2);
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye = tnVar.qye();
                if (djVarQye == null || tnVar.wnd() || (djVarYcx = djVarQye.ycx()) == null) {
                    return;
                }
                com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.ry;
                djVarYcx.ul(syaVar != null ? syaVar.lt() : 0L);
                return;
            }
            ycx ycxVar = this.ea;
            if (ycxVar != null) {
                ycxVar.ycx(view, -1);
            }
            if (ycx(view, z)) {
                boolean zZb = av.zb(tnVar);
                String strYcx = zZb ? this.ul : oby.ycx(this.fby);
                if (view != null) {
                    try {
                        if (Boolean.TRUE.equals(view.getTag(520093762))) {
                            yzp.ycx(true);
                        }
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7ymZCq99wo5PxQ==", "eOIklgiQYNSUT9lYng==", "VOAOmQq/Yg==", 248);
                    }
                }
                Activity activityYcx = view != null ? com.bytedance.sdk.component.utils.zb.ycx(view) : null;
                boolean zYcx = yzp.ycx(activityYcx == null ? this.dj : activityYcx, tnVar, this.fby, this.ok, this.wie, strYcx, this.syc, zZb, 0);
                yzp.ycx(false);
                if (zYcx || tnVar == null || tnVar.sjd() == null || tnVar.sjd().sya() != 2) {
                    if (tnVar != null && !zYcx && TextUtils.isEmpty(tnVar.kh()) && com.bytedance.sdk.openadsdk.dj.zb.ycx(this.ul)) {
                        com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.dj, this.ul).ycx(tnVar);
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.ycx("click", tnVar, this.jc, this.ul, zYcx, this.dy, z ? 1 : 2);
                }
            }
        }
    }

    public void zb(View view) {
        if (view == null) {
            return;
        }
        this.jw = new WeakReference<>(view);
    }

    public void zb(int i2) {
        this.tru = i2;
    }

    public zb(@NonNull Context context, @NonNull tn tnVar, @NonNull String str, int i2, boolean z) {
        this(context, tnVar, str, i2);
        this.sya = z;
    }

    public void dj(int i2) {
        this.uh = i2;
    }

    public void sya(int i2) {
        this.hf = i2;
    }

    public void ycx(com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar) {
        this.syc = syaVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.jc.zb zbVar) {
        this.pmi = zbVar;
    }

    public void ycx(PAGNativeAd pAGNativeAd) {
        this.ok = pAGNativeAd;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.dj.ycx ycxVar) {
        this.wie = ycxVar;
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar) {
        this.ry = syaVar;
    }

    public void ycx(ycx ycxVar) {
        this.ea = ycxVar;
    }

    public void ycx(Activity activity) {
        if (activity == null) {
            return;
        }
        this.zb = new WeakReference<>(activity);
    }

    public void ycx(Map<String, Object> map) {
        Map<String, Object> map2 = this.dy;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.dy);
        }
        this.dy = map;
    }

    public void ycx(int i2) {
        this.bhi = i2;
    }

    public boolean ycx(ok okVar, Map<String, Object> map) {
        return false;
    }

    public boolean ycx(View view, boolean z) {
        return ycx(view, this.lt, z);
    }

    public static boolean ycx(View view, tn tnVar, boolean z) {
        if (view != null && tnVar != null) {
            try {
                int i2 = com.bytedance.sdk.component.adexpress.dynamic.ycx.htf;
                String strValueOf = String.valueOf(view.getTag(i2));
                if (view.getTag(i2) != null && !TextUtils.isEmpty(strValueOf)) {
                    if ("click".equals(strValueOf)) {
                        return z;
                    }
                    return true;
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7ymZCq99wo5PxQ==", "eOIklgiQYNSUT9lYng==", "WO8jtg+1asw=", 297);
            }
            if (sya(view)) {
                return tnVar.giw() != 1 || z;
            }
            if (tnVar.wr() == 1 && !z) {
                return false;
            }
        }
        return true;
    }

    public ok ycx(float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, long j, long j2, View view, String str, float f5, int i2, float f6, int i3, JSONObject jSONObject, JSONObject jSONObject2) {
        return new ok.ycx().lt(f).lud(f2).dj(f3).sya(f4).zb(j).ycx(j2).ycx(dc.ycx(view)).zb(dc.sya(view)).dj(this.hf).lud(this.tru).lt(this.bhi).ycx(sparseArray).zb(jc.zb().ycx() ? 1 : 2).ycx(str).ycx(f5).sya(i2).zb(f6).ycx(i3).ycx(jSONObject).zb(jSONObject2).ycx();
    }

    public boolean ycx(View view, int i2, float f, float f2, float f3, float f4, SparseArray<sya.ycx> sparseArray, boolean z) {
        if (this.pmi == null) {
            return false;
        }
        this.pmi.ycx(view, i2, new dy.ycx().dj(f).sya(f2).zb(f3).ycx(f4).zb(this.dv).ycx(this.oty).ycx(sparseArray).ycx(z).ycx());
        return true;
    }

    private static int ycx(Context context) {
        if (rmy == Integer.MIN_VALUE) {
            rmy = wwx.lud(context, "btn_native_creative");
        }
        return rmy;
    }

    public void ycx(String str) {
        this.ycx = str;
    }
}
