package com.bytedance.sdk.openadsdk.dj.lud.ycx;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.rmf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.lud.zb.fby;
import com.bytedance.sdk.openadsdk.dj.lud.zb.lt;
import com.bytedance.sdk.openadsdk.dj.lud.zb.lud;
import com.bytedance.sdk.openadsdk.dj.lud.zb.ry;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.bytedance.sdk.openadsdk.dj.lud.zb.xkz;
import com.bytedance.sdk.openadsdk.dj.lud.zb.zb;
import com.bytedance.sdk.openadsdk.dj.ul;
import com.bytedance.sdk.openadsdk.dy.dj;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static final Map<com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx, syc> ycx = Collections.synchronizedMap(new WeakHashMap());

    public static void dj(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2) {
        syc sycVar;
        if (ycxVar == null || ycxVar2 == null || (sycVar = ycx.get(ycxVar)) == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        long jZb = ycxVar2.zb();
        long jDj = ycxVar2.dj();
        zb zbVar = new zb();
        zbVar.ycx(ycxVar2.sya());
        zbVar.zb(jDj);
        zbVar.ycx(ycxVar2.lud());
        zbVar.zb(ycxVar2.lt());
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(zbVar);
        ycxVarYcx.ycx(ycxVar2.ea());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jZb);
            jSONObject.put("percent", ycxVar2.ul());
            ycx(ycxVarYcx, "endcard_skip", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoTMmESdZPiCKrIUs=", 378);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
        ycx.remove(ycxVar);
    }

    public static void lud(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2) {
        syc sycVar;
        if (ycxVar == null || ycxVar2 == null || ycxVar2.jc() <= 0 || (sycVar = ycx.get(ycxVar)) == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        long jDj = ycxVar2.dj();
        ry ryVar = new ry();
        ryVar.ycx(ycxVar2.sya());
        ryVar.zb(jDj);
        ryVar.ycx(ycxVar2.jc());
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(ryVar);
        ycxVarYcx.ycx(ycxVar2.ea());
        ycx(ycxVarYcx, "play_buffer");
    }

    public static void sya(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2) {
        syc sycVar;
        if (ycxVar == null || ycxVar2 == null || (sycVar = ycx.get(ycxVar)) == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        long jZb = ycxVar2.zb();
        long jDj = ycxVar2.dj();
        xkz xkzVar = new xkz(ycxVar2.ry());
        xkzVar.ycx(ycxVar2.sya());
        xkzVar.zb(jDj);
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(xkzVar);
        ycxVarYcx.ycx(ycxVar2.ea());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jZb);
            jSONObject.put("percent", ycxVar2.ul());
            ycx(ycxVarYcx, "play_error", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoWcuBU/JPnh6y", 336);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:4:0x0008, B:8:0x0017, B:10:0x001d, B:11:0x004e, B:13:0x005b, B:15:0x006b, B:16:0x0071, B:18:0x0077, B:19:0x007c), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x005b A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:4:0x0008, B:8:0x0017, B:10:0x001d, B:11:0x004e, B:13:0x005b, B:15:0x006b, B:16:0x0071, B:18:0x0077, B:19:0x007c), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x006b A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:4:0x0008, B:8:0x0017, B:10:0x001d, B:11:0x004e, B:13:0x005b, B:15:0x006b, B:16:0x0071, B:18:0x0077, B:19:0x007c), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0077 A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:4:0x0008, B:8:0x0017, B:10:0x001d, B:11:0x004e, B:13:0x005b, B:15:0x006b, B:16:0x0071, B:18:0x0077, B:19:0x007c), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017 A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:4:0x0008, B:8:0x0017, B:10:0x001d, B:11:0x004e, B:13:0x005b, B:15:0x006b, B:16:0x0071, B:18:0x0077, B:19:0x007c), top: B:24:0x0008 }] */
    public static com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycx(tn tnVar, String str, int i2, sya syaVar, syc.ycx ycxVar) {
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        if (i2 > 0) {
            try {
                jSONObject.put("play_type", String.valueOf(i2));
                if (tnVar != null) {
                    zbVarCi = tnVar.ci();
                    if (zbVarCi != null) {
                        jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, zbVarCi.jw());
                        jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(zbVarCi.lud()));
                        jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, zbVarCi.ea());
                        jSONObject.put("player_type", syaVar.pmi());
                        jSONObject.put("video_encode_type", syaVar.xkz() ? 1 : 0);
                    }
                    jSONObject.put("play_time", syaVar.lud);
                    jSONObject2 = syaVar.ycx() ? new JSONObject(syaVar.sya().toString()) : null;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject2.put("session_id", str);
                    }
                    jSONObject2.put("use_cross_cache", syaVar.bhi());
                    jSONObject.put("dp_creative_type", tnVar.mm());
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "WPwolBe5X86ET9h+gxytJ1XLNYERvU3GlEs=", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
                htf.ycx("TTAD.VideoEventManager", "", e);
            }
        } else if (tnVar != null) {
            zbVarCi = tnVar.ci();
            if (zbVarCi != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, zbVarCi.jw());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(zbVarCi.lud()));
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, zbVarCi.ea());
                jSONObject.put("player_type", syaVar.pmi());
                jSONObject.put("video_encode_type", syaVar.xkz() ? 1 : 0);
            }
            jSONObject.put("play_time", syaVar.lud);
            if (syaVar.ycx()) {
            }
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject2.put("session_id", str);
            }
            jSONObject2.put("use_cross_cache", syaVar.bhi());
            jSONObject.put("dp_creative_type", tnVar.mm());
        }
        return new com.bytedance.sdk.openadsdk.dj.lud.zb.ycx(tnVar, oby.ycx(tnVar), jSONObject, jSONObject2);
    }

    public static void zb(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2, ul ulVar) {
        if (ycxVar == null || ycxVar2 == null) {
            return;
        }
        lud(ycxVar, ycxVar2);
        syc sycVar = ycx.get(ycxVar);
        if (sycVar == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        long jZb = ycxVar2.zb();
        long jDj = ycxVar2.dj();
        lt ltVar = new lt(syaVarDj);
        ltVar.zb(ycxVar2.sya());
        ltVar.ycx(jDj);
        ltVar.ycx(ycxVar2.jw());
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(ltVar);
        JSONObject jSONObjectDj = ycxVarYcx.dj();
        ycx(ycxVar2, tnVarLud, jSONObjectDj);
        ycxVarYcx.ycx(ycxVar2.ea());
        try {
            jSONObjectDj.put("surface_texture_updated", ycxVar2.syc() ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jZb);
            jSONObject.put("percent", ycxVar2.ul());
            ycx(ycxVarYcx, "feed_over", jSONObject, ulVar);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoT8KFTvhLiQM=", 468);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
        ycx.remove(ycxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long sya(sya syaVar) {
        if (syaVar == null) {
            return 0L;
        }
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarDv = syaVar.xkz() ? syaVar.dv() : syaVar.tn();
        if (zbVarDv != null) {
            return Double.valueOf(zbVarDv.lt() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String dj(sya syaVar) {
        return new File(syaVar.lud(), syaVar.wie()).getAbsolutePath();
    }

    public static void zb(com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVar) {
        dj.ycx("load_video_cancel", ycxVar);
    }

    public static void zb(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2) {
        syc sycVar;
        if (ycxVar == null || ycxVar2 == null || (sycVar = ycx.get(ycxVar)) == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        long jZb = ycxVar2.zb();
        long jDj = ycxVar2.dj();
        if (jDj <= 0 || jZb <= 0) {
            return;
        }
        lud ludVar = new lud();
        ludVar.ycx(ycxVar2.sya());
        ludVar.zb(jDj);
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(ludVar);
        ycxVarYcx.ycx(ycxVar2.ea());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jZb);
            jSONObject.put("percent", ycxVar2.ul());
            ycx(ycxVarYcx, "feed_continue", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoT8KFTvRSggWpJk7r", 297);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
    }

    public static com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycx(tn tnVar, String str, int i2, sya syaVar) {
        return ycx(tnVar, str, i2, syaVar, null);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVar) {
        dj.ycx("load_video_error", ycxVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    public static void ycx(tn tnVar, com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, sya syaVar) {
        int i2;
        int i3;
        if (tnVar == null || ycxVar == null || syaVar == null) {
            return;
        }
        String strYcx = tru.ycx();
        try {
            if (!syaVar.oty()) {
                if (CacheDirFactory.getICacheDir().ycx(syaVar)) {
                    i3 = 1;
                } else {
                    i2 = 2;
                }
                ycx.put(ycxVar, new syc(SystemClock.elapsedRealtime(), strYcx, i3, syaVar, tnVar));
                com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVar, strYcx, i3, syaVar, null);
                ycxVarYcx.sya().put("is_mute", syaVar.ea() ? 1 : 0);
                ycxVarYcx.ycx(syaVar.pmi() == -1);
                ycx(ycxVarYcx, "play_start");
            }
            i2 = 3;
            ycxVarYcx.sya().put("is_mute", syaVar.ea() ? 1 : 0);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoWcuBU+RJjQO0", AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
        i3 = i2;
        ycx.put(ycxVar, new syc(SystemClock.elapsedRealtime(), strYcx, i3, syaVar, tnVar));
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx2 = ycx(tnVar, strYcx, i3, syaVar, null);
        ycxVarYcx2.ycx(syaVar.pmi() == -1);
        ycx(ycxVarYcx2, "play_start");
    }

    public static void ycx(Context context, com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2, ul ulVar) {
        syc sycVar;
        if (context == null || ycxVar == null || ycxVar2 == null || (sycVar = ycx.get(ycxVar)) == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        if (!ycxVar2.ea()) {
            ycx(tnVarLud, syaVarDj, ycxVar2);
        }
        fby fbyVar = new fby(syaVarDj);
        fbyVar.ycx(ycxVar2.ok() ? 1 : 0);
        fbyVar.zb(CacheDirFactory.getICacheDir().zb(syaVarDj));
        fbyVar.ycx(SystemClock.elapsedRealtime() - sycVar.ycx());
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(fbyVar);
        JSONObject jSONObjectDj = ycxVarYcx.dj();
        try {
            jSONObjectDj.put("is_received_video_not_playing_info", ycxVar2.xkz() ? 1 : 0);
            jSONObjectDj.put("new_media_source", com.bykv.vk.openvk.ycx.ycx.zb.ycx.lt());
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoT8KFTudRjQg=", 193);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
        ycxVarYcx.ycx(ycxVar2.ea());
        ycx(ycxVarYcx, "feed_play", ulVar);
    }

    public static void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2) {
        syc sycVar;
        if (ycxVar == null || ycxVar2 == null || (sycVar = ycx.get(ycxVar)) == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        long jZb = ycxVar2.zb();
        long jDj = ycxVar2.dj();
        if (jDj <= 0 || jZb <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.lud.zb.ul ulVar = new com.bytedance.sdk.openadsdk.dj.lud.zb.ul();
        ulVar.ycx(ycxVar2.sya());
        ulVar.zb(jDj);
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(ulVar);
        ycx(ycxVar2, tnVarLud, ycxVarYcx.dj());
        ycxVarYcx.ycx(ycxVar2.ea());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jZb);
            jSONObject.put("percent", ycxVar2.ul());
            ycx(ycxVarYcx, "feed_pause", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoT8KFTudcmQKl", 241);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
    }

    private static void ycx(syc.ycx ycxVar, tn tnVar, JSONObject jSONObject) {
        if (tnVar != null) {
            try {
                rmf rmfVarZg = tnVar.zg();
                if (rmfVarZg != null) {
                    jSONObject.put("speed_type", rmfVarZg.zb());
                    jSONObject.put("speed", rmfVarZg.ycx());
                    jSONObject.put("speed_duration", ycxVar.ycx());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "WuopphO5bMOpRNFS", 256);
                htf.ycx("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, syc.ycx ycxVar2, ul ulVar) {
        if (ycxVar == null || ycxVar2 == null) {
            return;
        }
        lud(ycxVar, ycxVar2);
        syc sycVar = ycx.get(ycxVar);
        if (sycVar == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        long jZb = ycxVar2.zb();
        long jDj = ycxVar2.dj();
        com.bytedance.sdk.openadsdk.dj.lud.zb.dj djVar = new com.bytedance.sdk.openadsdk.dj.lud.zb.dj();
        djVar.zb(ycxVar2.sya());
        djVar.ycx(jDj);
        djVar.ycx(ycxVar2.fby());
        djVar.zb(ycxVar2.jw());
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, ycxVar2);
        ycxVarYcx.ycx(djVar);
        ycx(ycxVar2, tnVarLud, ycxVarYcx.dj());
        ycxVarYcx.ycx(ycxVar2.ea());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jZb);
            jSONObject.put("percent", ycxVar2.ul());
            ycx(ycxVarYcx, "feed_break", jSONObject, ulVar);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoT8KFTvVPiRCr", 424);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
    }

    public static void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx ycxVar, boolean z, String str) {
        syc sycVar;
        if (ycxVar == null || (sycVar = ycx.get(ycxVar)) == null) {
            return;
        }
        sya syaVarDj = sycVar.dj();
        tn tnVarLud = sycVar.lud();
        if (syaVarDj == null || tnVarLud == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVarYcx = ycx(tnVarLud, sycVar.zb(), sycVar.sya(), syaVarDj, null);
        try {
            ycxVarYcx.sya().put("is_mute", z ? 1 : 0);
            ycxVarYcx.dj().put("from", str);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoWNKJT8N+hBCuL14=", 495);
            htf.ycx("TTAD.VideoEventManager", "", e);
        }
        ycx(ycxVarYcx, "mute_state_change");
    }

    private static void ycx(com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVar, String str) {
        ycx(ycxVar, str, (JSONObject) null, (ul) null);
    }

    private static void ycx(com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVar, String str, JSONObject jSONObject) {
        ycx(ycxVar, str, jSONObject, (ul) null);
    }

    private static void ycx(com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVar, String str, ul ulVar) {
        ycx(ycxVar, str, (JSONObject) null, ulVar);
    }

    private static void ycx(final com.bytedance.sdk.openadsdk.dj.lud.zb.ycx ycxVar, String str, final JSONObject jSONObject, final ul ulVar) {
        if (ycxVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (ycxVar.lt() && !TextUtils.isEmpty(ycxVar.zb())) {
            String strZb = ycxVar.zb();
            strZb.getClass();
            if (strZb.equals("stream") || strZb.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), ycxVar.ycx(), ycxVar.zb(), str2, new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject sya() {
                ul ulVar2;
                try {
                    JSONObject jSONObjectSya = ycxVar.sya();
                    if (ycxVar.lud() != null) {
                        ycxVar.lud().ycx(jSONObjectSya);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (ulVar2 = ulVar) != null) {
                        ulVar2.ycx(jSONObjectSya);
                    }
                    return jSONObjectSya;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUmqfA==", "XOs5tAeZcdOSS/NcmBA=", 579);
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                ycxVar.ul();
                return ycxVar.dj();
            }

            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject zb() {
                return jSONObject;
            }
        });
    }

    private static void ycx(final tn tnVar, final sya syaVar, final syc.ycx ycxVar) {
        dj.ycx();
        dj.ycx("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.2
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", ycx.sya(syaVar));
                jSONObject.put("player_duration", ycxVar.dj());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", syaVar.dy());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, ycx.dj(syaVar));
                jSONObject.put("player_type", syaVar.pmi());
                com.bytedance.sdk.openadsdk.dy.ycx.dj djVarYcx = com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("pangle_video_play_state");
                tn tnVar2 = tnVar;
                return djVarYcx.ycx(tnVar2 != null ? tnVar2.an() : 0).zb(jSONObject.toString());
            }
        });
    }

    public static boolean ycx(tn tnVar) {
        try {
            JSONObject jSONObject = (JSONObject) com.bytedance.sdk.openadsdk.dv.lud.ycx("video_black_fallback", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
            if (tnVar != null && jSONObject != null && jSONObject.optInt("enable") == 1 && tnVar.hh() != 0) {
                return System.currentTimeMillis() - com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_video_black_file", "video_black_time", 0L) < jSONObject.optLong("work_time", 604800000L);
            }
            return false;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Uv0bnAe5ZuWMS9RW", 661);
            htf.ycx("TTAD.VideoEventManager", "isVideoBlack e = ", e);
            return false;
        }
    }

    public static void ycx(tn tnVar, final int i2, long j) {
        try {
            JSONObject jSONObject = (JSONObject) com.bytedance.sdk.openadsdk.dv.lud.ycx("video_black_fallback", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
            if (tnVar != null && jSONObject != null) {
                final boolean z = true;
                if (jSONObject.optInt("enable") == 1 && tnVar.hh() != 0) {
                    int iOptInt = jSONObject.optInt("texture_update_count", 5);
                    int iOptInt2 = jSONObject.optInt("play_duration", 3000);
                    final long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    if (jCurrentTimeMillis <= iOptInt2 || i2 >= iOptInt) {
                        z = false;
                    }
                    if (z) {
                        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_video_black_file", "video_black_time", Long.valueOf(System.currentTimeMillis()));
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, tnVar.lud(), "video_black", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.3
                        @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                        public JSONObject ycx() {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.putOpt("is_black", Integer.valueOf(z ? 1 : 0));
                                jSONObject2.putOpt("play_duration", Long.valueOf(jCurrentTimeMillis));
                                jSONObject2.putOpt("texture_update_count", Integer.valueOf(i2));
                                return jSONObject2;
                            } catch (JSONException e) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUmqfg==", "XOs5pQK7Q9SPRPNcmBA=", 696);
                                htf.ycx("TTAD.VideoEventManager", "reportVideoBlackEvent e = ", e);
                                return jSONObject2;
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZPoDucB7lmiY1L2VyLFLI=", "becpkAyZf8KOXvpcghCnLUk=", "Ses9mhGoX86ET9h/gBCjI374KJsX", 702);
            htf.ycx("TTAD.VideoEventManager", "reportVideoBlackEvent e = ", e);
        }
    }
}
