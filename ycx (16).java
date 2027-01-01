package com.bytedance.sdk.openadsdk.ea;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.lt;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements sya {
    private final Map<String, com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya> sya = new HashMap();
    private final tn ycx;
    private final zb zb;

    private ycx(zb zbVar, tn tnVar) {
        this.zb = zbVar;
        this.ycx = tnVar;
    }

    private tn ycx(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        tn tnVar = new tn();
        tnVar.lud(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            tnVar.tru(str);
        }
        if (this.ycx != null) {
            String strYcx = tnVar.znc() != null ? tnVar.znc().ycx() : null;
            boolean zIsEmpty = TextUtils.isEmpty(strYcx);
            tn tnVar2 = this.ycx;
            if (zIsEmpty) {
                return tnVar2;
            }
            lt ltVarZnc = tnVar2.znc();
            if (ltVarZnc != null && strYcx.equals(ltVarZnc.ycx())) {
                return this.ycx;
            }
            if (ltVarZnc != null && strYcx.contains("play.google.com/store") && !strYcx.contains("referrer")) {
                tnVar.znc().ycx(ltVarZnc.ycx());
            }
        }
        return tnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.ea.sya
    public void ycx() {
        this.sya.clear();
    }

    public static ycx ycx(zb zbVar, tn tnVar) {
        return new ycx(zbVar, tnVar);
    }

    @Override // com.bytedance.sdk.openadsdk.ea.sya
    public void ycx(Context context, JSONObject jSONObject, String str, int i2, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        ycx(context, ycx(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i2, z);
    }

    private void ycx(Context context, tn tnVar, JSONObject jSONObject, int i2, boolean z) {
        if (context == null || tnVar == null || tnVar.znc() == null || jSONObject == null || this.zb == null || this.sya.get(tnVar.znc().ycx()) != null) {
            return;
        }
        String strZb = oby.zb(i2);
        if (TextUtils.isEmpty(strZb)) {
            return;
        }
        this.sya.put(tnVar.znc().ycx(), ycx(context, strZb));
    }

    @Override // com.bytedance.sdk.openadsdk.ea.sya
    public void ycx(Context context, JSONObject jSONObject, String str) {
        if (context == null || this.ycx == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(context, str).ycx(this.ycx);
    }

    @Override // com.bytedance.sdk.openadsdk.ea.sya
    public void ycx(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        ycx(ycx(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void ycx(tn tnVar, JSONObject jSONObject) {
        if (this.zb == null || tnVar == null || tnVar.znc() == null) {
            return;
        }
        String strYcx = tnVar.znc().ycx();
        if (this.sya.containsKey(strYcx)) {
            this.sya.remove(strYcx);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put(NotificationCompat.CATEGORY_STATUS, "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.zb.ycx("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4YCojpS6iqQ", "cf0MhROdbeOPXdlRgxCkBVrgLJIGrg==", "TuAegAGvatWJSNJ5gwauJFTvKb0Csm3LhVg=", 149);
                htf.sya("JsAppAdDownloadManager", e.getMessage());
            }
        }
    }

    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya ycx(@NonNull Context context, @NonNull String str) {
        return com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(context, str);
    }
}
