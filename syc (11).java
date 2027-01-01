package com.bytedance.sdk.openadsdk.core.jc;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.xz;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.do3;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class syc {
    /* JADX INFO: Access modifiers changed from: private */
    public static void dj(JSONArray jSONArray, String str, JSONObject jSONObject) {
        String strYcx;
        File fileYcx;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strOptString = jSONArray.optString(i2);
            if (!TextUtils.isEmpty(strOptString) && ((fileYcx = ycx((strYcx = com.bytedance.sdk.openadsdk.core.ry.lud.ycx(str, com.bytedance.adsdk.ugeno.dj.zb.ycx(strOptString, jSONObject))))) == null || !fileYcx.exists() || fileYcx.length() <= 0)) {
                sya(strYcx);
            }
        }
    }

    private static void sya(String str) {
        File fileYcx = ycx(str);
        if (fileYcx == null) {
            return;
        }
        File file = new File(fileYcx + ".tmp");
        com.bytedance.sdk.component.ul.zb.ycx ycxVarDj = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().dj();
        ycxVarDj.ycx(8);
        ycxVarDj.zb("preloadStaticRes");
        ycxVarDj.sya(str);
        ycxVarDj.ycx(fileYcx.getParent(), fileYcx.getName());
        com.bytedance.sdk.component.ul.zb zbVarLud = ycxVarDj.lud();
        if (zbVarLud != null && zbVarLud.lt() && zbVarLud.lud() != null && zbVarLud.lud().exists()) {
            com.bytedance.sdk.component.utils.htf.ycx("ExpressStaticResPreload", "downloadFile: success url=".concat(String.valueOf(str)));
            return;
        }
        if (fileYcx.exists()) {
            try {
                fileYcx.delete();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwavevSUS8NUjyOlO2v8KJkMvW0=", "X+E6mw+zaMOmQ9tY", 183);
                com.bytedance.sdk.component.utils.htf.sya("ExpressStaticResPreload", th.getMessage());
            }
        }
        if (file.exists()) {
            try {
                file.delete();
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwavevSUS8NUjyOlO2v8KJkMvW0=", "X+E6mw+zaMOmQ9tY", 190);
                com.bytedance.sdk.component.utils.htf.sya("ExpressStaticResPreload", th2.getMessage());
            }
        }
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, JSONArray jSONArray, String str, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strOptString = jSONArray.optString(i2);
            if (!TextUtils.isEmpty(strOptString)) {
                String strYcx = com.bytedance.sdk.openadsdk.core.ry.lud.ycx(str, com.bytedance.adsdk.ugeno.dj.zb.ycx(strOptString, jSONObject));
                String strYcx2 = com.bytedance.sdk.component.utils.lud.ycx(strYcx);
                InputStream inputStreamYcx = com.bytedance.sdk.openadsdk.jc.dj.ycx(strYcx, strYcx2);
                if (inputStreamYcx != null) {
                    try {
                        inputStreamYcx.close();
                    } catch (IOException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwavevSUS8NUjyOlO2v8KJkMvW0=", "S/womQy9be6NS9BY", 92);
                    }
                } else {
                    com.bytedance.sdk.openadsdk.jc.dj.ycx(strYcx).sya(1).ycx(strYcx2).ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, strYcx, new com.bytedance.sdk.component.lud.dy() { // from class: com.bytedance.sdk.openadsdk.core.jc.syc.2
                        @Override // com.bytedance.sdk.component.lud.dy
                        public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
                            eaVar.ycx();
                        }

                        @Override // com.bytedance.sdk.component.lud.dy
                        public void ycx(int i3, String str2, @Nullable Throwable th) {
                        }
                    }), 4);
                }
            }
        }
    }

    public static InputStream zb(String str) {
        File fileYcx = ycx(str);
        if (fileYcx == null || !fileYcx.exists() || fileYcx.length() <= 0) {
            return null;
        }
        try {
            return new FileInputStream(fileYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "fvY9hwavevSUS8NUjyOlO2v8KJkMvW0=", "XOs5tgK/YcKzXsVYjRw=", 218);
            com.bytedance.sdk.component.utils.htf.sya("ExpressStaticResPreload", th.getMessage());
            return null;
        }
    }

    public static void ycx(final com.bytedance.sdk.openadsdk.core.model.tn tnVar, final JSONObject jSONObject) {
        yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("preloadStaticRes") { // from class: com.bytedance.sdk.openadsdk.core.jc.syc.1
            @Override // java.lang.Runnable
            public void run() {
                xz xzVarNc;
                xz.ycx ycxVarLt;
                com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = tnVar;
                if (tnVar2 == null || (xzVarNc = tnVar2.nc()) == null || (ycxVarLt = xzVarNc.lt()) == null) {
                    return;
                }
                String strUh = com.bytedance.sdk.openadsdk.core.settings.ea.zb().uh();
                syc.ycx(tnVar, ycxVarLt.ycx(), strUh, jSONObject);
                syc.sya(ycxVarLt.zb(), strUh, jSONObject);
                syc.dj(ycxVarLt.sya(), strUh, jSONObject);
            }
        });
    }

    public static boolean ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        xz xzVarNc;
        return (tnVar == null || (xzVarNc = tnVar.nc()) == null || xzVarNc.lt() == null) ? false : true;
    }

    public static File ycx(String str) {
        String strYcx = com.bytedance.sdk.component.utils.lud.ycx(str);
        if (strYcx == null) {
            return null;
        }
        return new File(com.bytedance.sdk.component.utils.ul.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx(), do3.i(new File(CacheDirFactory.getRootDir()).getName(), "/express_static_res")), strYcx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sya(JSONArray jSONArray, String str, JSONObject jSONObject) {
        String strYcx;
        File fileYcx;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strOptString = jSONArray.optString(i2);
            if (!TextUtils.isEmpty(strOptString) && ((fileYcx = ycx((strYcx = com.bytedance.sdk.openadsdk.core.ry.lud.ycx(str, com.bytedance.adsdk.ugeno.dj.zb.ycx(strOptString, jSONObject))))) == null || !fileYcx.exists() || fileYcx.length() <= 0)) {
                sya(strYcx);
            }
        }
    }
}
