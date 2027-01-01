package com.bytedance.sdk.openadsdk.core.ry.lt.ycx;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.jc.tru;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.xz;
import com.bytedance.sdk.openadsdk.core.ry.lt.ul;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends ul {
    private static Boolean av;
    private final zb bhi;
    private float hf;
    private float oty;
    private boolean tru;

    public lt(Context context, tn tnVar, boolean z, com.bytedance.sdk.openadsdk.core.ry.lt.ycx ycxVar, ViewGroup viewGroup, float f, float f2, boolean z2, String str) {
        super(context, tnVar, z, ycxVar, viewGroup);
        this.bhi = zb.ycx.ycx(tnVar, ycxVar);
        this.wwx = str;
        this.oty = f;
        this.hf = f2;
        this.tru = z2;
    }

    private boolean ry() {
        return this.lud != null && xkz() && av.sya(this.lud);
    }

    private boolean xkz() {
        tn tnVar = this.lud;
        if (tnVar == null) {
            return false;
        }
        int iTz = tnVar.tz();
        boolean z = iTz == 7 || iTz == 8;
        int iIq = this.lud.iq();
        return z && (iIq == 43 || iIq == 44);
    }

    private JSONObject ycx(float f, float f2, boolean z, tn tnVar, String str) {
        JSONObject jSONObjectYcx = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(f, f2, z, tnVar, str);
        this.dv = jSONObjectYcx;
        if (jSONObjectYcx == null) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObjectYcx.optJSONObject("xSize");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put("imageModeRatio", ok());
            }
            JSONObject jSONObjectOptJSONObject2 = this.dv.optJSONObject("xAdInfo");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.put("isVideoImageMode", tn.lud(this.lud));
                jSONObjectOptJSONObject2.put("feed_draw_purePlayable", ry());
                jSONObjectOptJSONObject2.put("isFeedDraw", xkz());
            }
            zb zbVar = this.bhi;
            if (zbVar != null) {
                zbVar.ycx(this.dv);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6fX6IpWOU4hQ==", "bskomyG9asyVWuVYghWlOg==", "UuAkgSe9fcY=", 73);
        }
        return this.dv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.ul, com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public com.bytedance.adsdk.ugeno.zb.sya fby() {
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null) {
            return null;
        }
        return syaVar.ul("VideoV3");
    }

    public float ok() {
        tn tnVar = this.lud;
        if (tnVar == null) {
            return 1.0f;
        }
        int iPk = tnVar.pk();
        if (iPk == 3) {
            return 1.91f;
        }
        if (iPk == 5) {
            return 1.78f;
        }
        if (iPk == 15 || iPk == 173) {
            return 0.5625f;
        }
        if (iPk != 33 && iPk != 50) {
            if (iPk == 1010) {
                return 1.2f;
            }
            if (iPk == 1011) {
                return 6.4f;
            }
            if (iPk == 1012) {
                return 3.2f;
            }
        }
        return 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.dj, com.bytedance.sdk.component.adexpress.zb.dj
    public int sya() {
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.ul, com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public JSONObject zb() {
        return ycx(this.oty, this.hf, this.tru, this.lud, this.wwx);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.ul, com.bytedance.sdk.openadsdk.core.ry.lt.dj
    public JSONObject ycx() {
        zb zbVar = this.bhi;
        if (zbVar != null) {
            try {
                return new JSONObject(zbVar.ycx());
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6fX6IpWOU4hQ==", "bskomyG9asyVWuVYghWlOg==", "XOs5oCS5Z/OFR8dRjQWlAVXoIg==", 87);
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.lt.ul
    public JSONObject ycx(xz xzVar) {
        zb zbVar = this.bhi;
        if (zbVar != null) {
            return zbVar.zb();
        }
        return null;
    }

    public static boolean ycx(String str) {
        if (av == null) {
            av = Boolean.valueOf(com.bytedance.sdk.openadsdk.dv.lud.ycx("express_backup_type", 0) == 1);
        }
        return av.booleanValue() && (TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video") || tru.zb(str) || (TextUtils.equals(str, "open_ad") && com.bytedance.sdk.openadsdk.component.ul.ycx.ea()));
    }
}
