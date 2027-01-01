package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class yzp {
    private static boolean ycx = false;

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent ycx(Context context, String str, com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.dj.ycx ycxVar, String str2, boolean z, boolean z2, htf htfVar) {
        Intent intent;
        if (!z2 && com.bytedance.sdk.openadsdk.core.model.av.zb(tnVar) && (pAGNativeAd != 0 || ycxVar != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            boolean zYcx = ycx(tnVar, z);
            intent.putExtra("ad_pending_download", zYcx);
            String strEa = com.bytedance.sdk.openadsdk.core.model.av.ea(tnVar);
            if (!TextUtils.isEmpty(strEa)) {
                str = strEa.contains("?") ? strEa.concat("&orientation=portrait") : strEa.concat("?orientation=portrait");
            }
            tnVar.zb(zYcx);
        } else if (!z2 && tnVar.liq() == 3 && ((tnVar.iq() == 2 || (tnVar.iq() == 1 && ycx)) && !tnVar.lw())) {
            intent = new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        } else if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
            intent = new Intent(context, (Class<?>) IABLandingPageActivity.class);
            intent.putExtra("scene", 0);
        } else {
            intent = new Intent(context, (Class<?>) TTLandingPageActivity.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (z2 && htfVar != null) {
            tnVar.thx(htfVar.zb());
            tnVar.ycx(htfVar.ycx());
        }
        tnVar.lud(str);
        tnVar.lt(str2);
        tnVar.lud(i2);
        intent.putExtra("meta_index", av.ycx().ycx(tnVar));
        if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
            intent.putExtra("landing_url", tnVar.ea());
        }
        if (tnVar.pk() == 5 || tnVar.pk() == 15 || tnVar.pk() == 50) {
            com.bytedance.sdk.openadsdk.uh.sya.ycx ycxVarSya = null;
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.uh.sya.ycx.InterfaceC0143ycx) {
                    ycxVarSya = ((com.bytedance.sdk.openadsdk.uh.sya.ycx.InterfaceC0143ycx) pAGNativeAd).lt();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.ycx.zb.ycx.zb) {
                    ycxVarSya = ((com.bytedance.sdk.openadsdk.ycx.zb.ycx.zb) pAGNativeAd).zb();
                }
                if (ycxVarSya != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, ycxVarSya.ycx().toString());
                }
            }
            if (ycxVar != null && ycxVar.zb() && (ycxVarSya = ycxVar.sya()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, ycxVarSya.ycx().toString());
            }
            if (ycxVarSya != null) {
                intent.putExtra("video_is_auto_play", ycxVarSya.dj);
                if (com.bytedance.sdk.component.utils.syc.sya()) {
                    ycxVarSya.ycx().toString();
                }
            }
        }
        return intent;
    }

    private static com.bytedance.sdk.openadsdk.dy.ycx.zb ycx(int i2, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        com.bytedance.sdk.openadsdk.dy.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.dy.ycx.zb();
        zbVar.ycx(com.bytedance.sdk.openadsdk.dj.zb.ycx.ycx);
        zbVar.ycx(tnVar);
        zbVar.zb(com.bytedance.sdk.openadsdk.utils.oby.ycx(tnVar));
        zbVar.ycx(i2);
        zbVar.ycx(false);
        zbVar.zb(tnVar.liq());
        return zbVar;
    }

    public static boolean ycx(Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, @Nullable PAGNativeAd pAGNativeAd, @Nullable com.bytedance.sdk.openadsdk.core.dj.ycx ycxVar, String str, @Nullable com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar, boolean z, int i3) {
        String strYcx;
        com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(-1, tnVar));
        if (context != null && tnVar != null && i2 != -1) {
            com.bytedance.sdk.openadsdk.core.model.ry ryVarSjd = tnVar.sjd();
            HashMap map = new HashMap();
            if (tnVar.mm() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(i3 >= 11));
            }
            if (i3 != 0 && tnVar.wnd()) {
                map.put("dsp_click_type", Integer.valueOf(i3));
            }
            if (ryVarSjd != null && !TextUtils.isEmpty(ryVarSjd.ycx())) {
                if (ycx(context, tnVar, i2, str, z, map)) {
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(2, tnVar));
                    com.bytedance.sdk.openadsdk.utils.lud.ycx(tnVar);
                    return true;
                }
                if (ryVarSjd.sya() != 2 || tnVar.pk() == 5 || tnVar.pk() == 15) {
                    if (ryVarSjd.sya() == 1 && !TextUtils.isEmpty(ryVarSjd.zb())) {
                        strYcx = ryVarSjd.zb();
                    } else {
                        strYcx = ycx(ryVarSjd, tnVar);
                    }
                } else if (syaVar != null) {
                    if (!syaVar.dj(tnVar)) {
                        if (syaVar.sya(tnVar)) {
                            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, "open_fallback_url", map);
                            com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(3, tnVar));
                            com.bytedance.sdk.openadsdk.utils.lud.ycx(tnVar);
                            return true;
                        }
                        strYcx = ycx(ryVarSjd, tnVar);
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(3, tnVar));
                    } else {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, "open_fallback_url", map);
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(3, tnVar));
                        com.bytedance.sdk.openadsdk.utils.lud.ycx(tnVar);
                        return true;
                    }
                } else {
                    strYcx = ycx(ryVarSjd, tnVar);
                }
                com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, "open_fallback_url", map);
            } else {
                strYcx = ycx(tnVar);
            }
            String str2 = strYcx;
            if (tnVar.mm() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String strSubstring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(4, tnVar));
                boolean zYcx = com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.ycx(context, str2, strSubstring, str, tnVar);
                if (zYcx) {
                    com.bytedance.sdk.openadsdk.utils.lud.ycx(tnVar);
                }
                return zYcx;
            }
            boolean zYcx2 = ycx(context, tnVar, i2, pAGNativeAd, ycxVar, str, z, str2);
            if (zYcx2) {
                com.bytedance.sdk.openadsdk.utils.lud.ycx(tnVar);
            }
            return zYcx2;
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(1, tnVar));
        return false;
    }

    private static String ycx(com.bytedance.sdk.openadsdk.core.model.ry ryVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (!TextUtils.isEmpty(ryVar.zb())) {
            return ryVar.zb();
        }
        return ycx(tnVar);
    }

    private static String ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar.wnd() && tnVar.rg() != null) {
            return tnVar.rg().jw();
        }
        return tnVar.kh();
    }

    public static boolean ycx(Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, String str, boolean z, Map<String, Object> map) {
        if (tnVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.ry ryVarSjd = tnVar.sjd();
        if (ryVarSjd != null && !TextUtils.isEmpty(ryVarSjd.ycx())) {
            if (map == null) {
                map = new HashMap<>();
            }
            return com.bytedance.sdk.openadsdk.thx.ycx.ycx.ycx.ycx(context, ryVarSjd.ycx(), tnVar, i2, map, z);
        }
        lud.ycx(tnVar, str, ryVarSjd == null ? -1 : -2, ryVarSjd != null ? ryVarSjd.dj() : null);
        return false;
    }

    public static boolean ycx(Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.dj.ycx ycxVar, String str, boolean z, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.av.zb(tnVar)) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(ycx(5, tnVar));
            return false;
        }
        int iLiq = tnVar.liq();
        if (iLiq != 2 && iLiq != 8) {
            com.bytedance.sdk.component.utils.zb.ycx(context, ycx(context, str2, tnVar, i2, pAGNativeAd, ycxVar, str, z), null);
            ycx = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.dv.ycx(context, str2, tnVar, com.bytedance.sdk.openadsdk.dj.zb.ycx.ycx, false);
    }

    public static void ycx(Context context, String str, com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, String str2, boolean z) {
        com.bytedance.sdk.component.utils.zb.ycx(context, ycx(context, str, tnVar, i2, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.dj.ycx) null, str2, z), null);
    }

    public static void ycx(Context context, String str, final com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, final String str2, boolean z, htf htfVar) {
        com.bytedance.sdk.component.utils.zb.ycx(context, ycx(context, str, tnVar, i2, null, null, str2, z, true, htfVar), new com.bytedance.sdk.component.utils.zb.InterfaceC0077zb() { // from class: com.bytedance.sdk.openadsdk.core.yzp.1
            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx() {
                com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str2, 3, (JSONObject) null);
            }

            @Override // com.bytedance.sdk.component.utils.zb.InterfaceC0077zb
            public void ycx(Throwable th) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str2, -2, (JSONObject) null);
            }
        });
    }

    private static Intent ycx(Context context, String str, com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.dj.ycx ycxVar, String str2, boolean z) {
        return ycx(context, str, tnVar, i2, pAGNativeAd, ycxVar, str2, z, false, null);
    }

    public static boolean ycx(Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str, int i2, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", i3);
            com.bytedance.sdk.openadsdk.dj.sya.lt(tnVar, str, jSONObject);
            Intent intentYcx = ycx(context, tnVar, str, i2);
            if (intentYcx == null) {
                return false;
            }
            return com.bytedance.sdk.component.utils.zb.ycx(context, intentYcx, null, false);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "bOsvvQawecKS", "VP4omyW5bMOvWPNPjQaQJFr3LJcCsGw=", 276);
            return false;
        }
    }

    public static Intent ycx(Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str, int i2) {
        if (context == null || tnVar == null || !com.bytedance.sdk.openadsdk.core.model.av.zb(tnVar)) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
        intent.putExtra("ad_pending_download", false);
        String strEa = com.bytedance.sdk.openadsdk.core.model.av.ea(tnVar);
        if (!TextUtils.isEmpty(strEa)) {
            if (strEa.contains("?")) {
                strEa = strEa.concat("&orientation=portrait");
            } else {
                strEa = strEa.concat("?orientation=portrait");
            }
        }
        tnVar.lud(strEa);
        tnVar.lt(str);
        tnVar.lud(i2);
        intent.putExtra("meta_index", av.ycx().ycx(tnVar));
        return intent;
    }

    public static void ycx(boolean z) {
        ycx = z;
    }

    private static boolean ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, boolean z) {
        if (z && tnVar != null && tnVar.liq() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.av.zb(tnVar);
        }
        return false;
    }
}
