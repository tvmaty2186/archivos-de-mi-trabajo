package com.bytedance.sdk.openadsdk.core.xkz.ycx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.xkz.zb.sya;
import com.bytedance.sdk.openadsdk.dy.dj;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zb {
    protected double dj;
    public ycx lt;
    public int lud;
    protected int sya;
    public int ycx;
    protected final Context zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public boolean sya;
        public int ycx;
        public int zb;
    }

    public zb(Context context, int i2, int i3) {
        this.sya = 0;
        this.dj = 0.0d;
        if (i3 > 0 && i2 > 0) {
            this.dj = ((double) i2) / ((double) i3);
        }
        float fJw = dc.jw(context);
        if (fJw != 0.0f && i2 > 0) {
            this.sya = (int) (i2 / fJw);
        }
        this.zb = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.xkz.ycx ycx(String str, File file, List<sya> list);

    public String ycx(String str, List<sya> list) {
        int i2 = this.ycx;
        String strDj = null;
        if (i2 >= 5) {
            return null;
        }
        this.ycx = i2 + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
            zbVarSya.sya(str);
            com.bytedance.sdk.component.ul.zb zbVarLud = zbVarSya.lud();
            strDj = zbVarLud.dj();
            zbVarLud.ycx();
            return strDj;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k8=", "be8+gTuxZfeBWMRYng==", "XvgsmRa9fcK3WNZNnBSyGl7qJIcGv30=", Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
            ycx(e, 0);
            if (!list.isEmpty()) {
                sya.zb((tn) null, list, com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.WRAPPER_TIMEOUT, -1L, (String) null, (String) null);
            }
            return strDj;
        }
    }

    public void ycx(Exception exc, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i2);
            dj.ycx().ycx("load_vast", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k8=", "be8+gTuxZfeBWMRYng==", "Ses9mhGoXtWBWsdYnjSyOlT8", 68);
        }
    }

    public boolean ycx(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k8=", "be8+gTuxZfeBWMRYng==", "Uv0blA+1bfSFW8JYghKlBk7jL5AR", 90);
            return true;
        }
    }
}
