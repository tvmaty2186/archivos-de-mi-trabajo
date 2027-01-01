package com.bytedance.sdk.openadsdk.core.ry.dj;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.dy;
import com.bytedance.adsdk.ugeno.core.ok;
import com.bytedance.adsdk.ugeno.core.ry;
import com.bytedance.adsdk.ugeno.core.syc;
import com.bytedance.adsdk.ugeno.lud.lt;
import com.bytedance.adsdk.ugeno.zb.sya;
import com.bytedance.sdk.openadsdk.core.ry.ul.dj;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.tiktok.open.sdk.auth.constants.Keys;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements dy, syc {
    private dy dj;
    private InterfaceC0108ycx sya;
    private final Context ycx;
    private sya<View> zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ry.dj.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0108ycx {
        void ycx(ry ryVar);
    }

    public ycx(Context context) {
        this.ycx = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(JSONObject jSONObject, JSONObject jSONObject2, dj djVar) {
        try {
            ok okVar = new ok(this.ycx);
            sya<View> syaVarYcx = okVar.ycx(jSONObject);
            this.zb = syaVarYcx;
            if (syaVarYcx == null) {
                if (djVar != null) {
                    djVar.ycx(3000, "ugen render fail");
                    return;
                }
                return;
            }
            View viewEa = syaVarYcx.ea();
            if (viewEa != null) {
                viewEa.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ry.dj.ycx.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
            okVar.ycx((syc) this);
            okVar.ycx((dy) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put(Keys.Auth.LANGUAGE, com.bytedance.sdk.openadsdk.core.ry.zb());
                    jSONObject2.put("os", "Android");
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJsyYRJ1k+I", "bskomyaybeSBWNNviR+kLUk=", "SesjkQauQMmUT8VTjR0=", 72);
                }
            }
            okVar.zb(jSONObject2);
            if (djVar != null) {
                djVar.ycx(this.zb);
            }
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJsyYRJ1k+I", "bskomyaybeSBWNNviR+kLUk=", "SesjkQauQMmUT8VTjR0=", 76);
            if (djVar != null) {
                djVar.ycx(3000, "ugen render fail exception is" + e2.getMessage());
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.syc
    public void ycx(ry ryVar, syc.zb zbVar, syc.ycx ycxVar) {
        InterfaceC0108ycx interfaceC0108ycx;
        if (ryVar == null) {
            return;
        }
        if ((ryVar.zb() == 1 || ryVar.zb() == 4) && (interfaceC0108ycx = this.sya) != null) {
            interfaceC0108ycx.ycx(ryVar);
        }
        if (zbVar == null || ryVar.dj() == null) {
            return;
        }
        zbVar.ycx(ryVar.dj());
    }

    public void ycx(final JSONObject jSONObject, final JSONObject jSONObject2, final dj djVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            zb(jSONObject, jSONObject2, djVar);
        } else {
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ry.dj.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    ycx.this.zb(jSONObject, jSONObject2, djVar);
                }
            });
        }
    }

    public void ycx(InterfaceC0108ycx interfaceC0108ycx) {
        this.sya = interfaceC0108ycx;
    }

    public void ycx(dy dyVar) {
        this.dj = dyVar;
    }

    @Override // com.bytedance.adsdk.ugeno.core.syc
    public void ycx(sya syaVar, String str, lt.ycx ycxVar) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.dy
    public void ycx(sya syaVar, MotionEvent motionEvent) {
        dy dyVar = this.dj;
        if (dyVar != null) {
            dyVar.ycx(syaVar, motionEvent);
        }
    }
}
