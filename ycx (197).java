package com.bytedance.sdk.component.ycx;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ycx {
    protected String lud;
    protected ul sya;
    lt ul;
    protected Context ycx;
    protected ea zb;
    protected Handler dj = new Handler(Looper.getMainLooper());
    protected volatile boolean lt = false;
    private final Map<String, lt> fby = new HashMap();

    public void invokeMethod(final String str) {
        if (this.lt) {
            return;
        }
        this.dj.post(new Runnable() { // from class: com.bytedance.sdk.component.ycx.ycx.1
            @Override // java.lang.Runnable
            public void run() {
                xkz xkzVarYcx;
                if (ycx.this.lt) {
                    return;
                }
                try {
                    xkzVarYcx = ycx.this.ycx(new JSONObject(str));
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixTkeQ==", "Sfsj", 52);
                    xkzVarYcx = null;
                }
                if (!xkz.ycx(xkzVarYcx)) {
                    ycx.this.ycx(xkzVarYcx);
                    return;
                }
                Objects.toString(xkzVarYcx);
                if (xkzVarYcx != null) {
                    ycx.this.zb(uh.ycx(new dy(xkzVarYcx.ycx, "Failed to parse invocation.")), xkzVarYcx);
                }
            }
        });
    }

    public final void sya(jw jwVar) {
        this.ycx = ycx(jwVar);
        this.sya = jwVar.dj;
        this.zb = jwVar.fby;
        this.ul = new lt(jwVar, this);
        this.lud = jwVar.jc;
        zb(jwVar);
    }

    public abstract Context ycx(jw jwVar);

    public abstract String ycx();

    public final void ycx(xkz xkzVar) {
        String strYcx;
        if (this.lt || (strYcx = ycx()) == null) {
            return;
        }
        lt ltVarZb = zb(xkzVar.ul);
        if (ltVarZb == null) {
            xkzVar.toString();
            if (this.zb != null) {
                ycx();
            }
            zb(uh.ycx(new dy(-4, dv9.l(new StringBuilder("Namespace "), xkzVar.ul, " unknown."))), xkzVar);
            return;
        }
        lud ludVar = new lud();
        ludVar.zb = strYcx;
        ludVar.ycx = this.ycx;
        ludVar.sya = ltVarZb;
        try {
            lt.ycx ycxVarYcx = ltVarZb.ycx(xkzVar, ludVar);
            if (ycxVarYcx != null) {
                if (ycxVarYcx.ycx) {
                    zb(ycxVarYcx.zb, xkzVar);
                }
                if (this.zb != null) {
                    ycx();
                    return;
                }
                return;
            }
            xkzVar.toString();
            if (this.zb != null) {
                ycx();
            }
            zb(uh.ycx(new dy(-2, "Function " + xkzVar.dj + " is not registered.")), xkzVar);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "U+8jkQ+5SsaMRg==", 145);
            xkzVar.toString();
            zb(uh.ycx(e), xkzVar);
        }
    }

    public abstract void ycx(String str);

    public abstract void zb(jw jwVar);

    public final void zb(String str, xkz xkzVar) {
        JSONObject jSONObject;
        if (this.lt || TextUtils.isEmpty(xkzVar.lt)) {
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            fby.ycx(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "XecjnBC0SsaMRg==", 193);
            jSONObject = new JSONObject();
        }
        ycx(ry.ycx().ycx("__msg_type", "callback").ycx("__callback_id", xkzVar.lt).ycx("__params", jSONObject).zb(), xkzVar);
    }

    public void zb() {
        this.ul.ycx();
        Iterator<lt> it = this.fby.values().iterator();
        while (it.hasNext()) {
            it.next().ycx();
        }
        this.dj.removeCallbacksAndMessages(null);
        this.lt = true;
    }

    private lt zb(String str) {
        if (!TextUtils.equals(str, this.lud) && !TextUtils.isEmpty(str)) {
            return this.fby.get(str);
        }
        return this.ul;
    }

    public void ycx(String str, xkz xkzVar) {
        ycx(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public xkz ycx(JSONObject jSONObject) {
        String strOptString;
        if (this.lt) {
            return null;
        }
        String strOptString2 = jSONObject.optString("__callback_id");
        String strOptString3 = jSONObject.optString("func");
        if (ycx() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String strValueOf = "";
            try {
                Object objOpt = jSONObject.opt(TJAdUnitConstants.String.BEACON_PARAMS);
                if (objOpt == null) {
                    strOptString = strValueOf;
                } else if (objOpt instanceof JSONObject) {
                    strOptString = String.valueOf((JSONObject) objOpt);
                } else {
                    if (objOpt instanceof String) {
                        strValueOf = (String) objOpt;
                    } else {
                        strValueOf = String.valueOf(objOpt);
                    }
                    strOptString = strValueOf;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "WPwolBe5SsaMRg==", 265);
                strOptString = jSONObject.optString(TJAdUnitConstants.String.BEACON_PARAMS);
            }
            String string2 = jSONObject.getString("JSSDK");
            String strOptString4 = jSONObject.optString("namespace");
            return xkz.ycx().ycx(string2).zb(string).sya(strOptString3).dj(strOptString).lud(strOptString2).lt(strOptString4).ul(jSONObject.optString("__iframe_url")).ycx();
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "euw+gRG9atOiWN5ZixQ=", "WPwolBe5SsaMRg==", 280);
            return xkz.ycx(strOptString2, -1);
        }
    }
}
