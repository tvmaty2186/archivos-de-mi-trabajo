package com.bytedance.sdk.openadsdk.core;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.do3;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public String ycx;
        public int zb;

        public ycx(String str, int i2) {
            this.ycx = str;
            this.zb = i2;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.model.ul dj(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("splash_clickarea", 2);
        int iOptInt2 = jSONObject.optInt("splash_layout_id", 1);
        long jOptLong = jSONObject.optLong("load_wait_time", 0L);
        long j = jOptLong >= 0 ? jOptLong : 0L;
        int iOptInt3 = jSONObject.optInt("skip_time", -1);
        com.bytedance.sdk.openadsdk.core.model.ul ulVar = new com.bytedance.sdk.openadsdk.core.model.ul();
        ulVar.zb(iOptInt);
        ulVar.sya(iOptInt2);
        ulVar.ycx(j);
        ulVar.ycx(iOptInt3);
        return ulVar;
    }

    private static Map<String, Object> ea(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    private static com.bytedance.sdk.openadsdk.core.model.fby fby(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.fby fbyVar = new com.bytedance.sdk.openadsdk.core.model.fby();
        if (jSONObject == null) {
            fbyVar.sya(0);
            fbyVar.dj(0);
            fbyVar.zb(new ArrayList());
            fbyVar.lud(0);
            fbyVar.ycx(new ArrayList());
            fbyVar.zb(0);
            fbyVar.ycx(0);
            return fbyVar;
        }
        fbyVar.sya(jSONObject.optInt("interceptor_x", 0));
        fbyVar.dj(jSONObject.optInt("interceptor_y", 0));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i2)));
            }
        }
        fbyVar.zb(arrayList);
        fbyVar.lud(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i3));
            }
        }
        fbyVar.ycx(arrayList2);
        fbyVar.zb(jSONObject.optInt("boc_index", 0));
        fbyVar.ycx(jSONObject.optInt("is_act", 0));
        return fbyVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.ry jc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.ry ryVar = new com.bytedance.sdk.openadsdk.core.model.ry();
        ryVar.ycx(jSONObject.optString("deeplink_url"));
        ryVar.zb(jSONObject.optString("fallback_url"));
        ryVar.ycx(jSONObject.optInt("fallback_type"));
        return ryVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.xkz jw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.xkz xkzVar = new com.bytedance.sdk.openadsdk.core.model.xkz();
        xkzVar.ycx(jSONObject.optInt("if_send_click", 0));
        return xkzVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.thx lt(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.thx thxVar = new com.bytedance.sdk.openadsdk.core.model.thx();
        if (jSONObject == null) {
            thxVar.ycx(10L);
            thxVar.zb(20L);
            thxVar.sya(10L);
            thxVar.dj(20L);
            thxVar.ycx("");
            return thxVar;
        }
        thxVar.ycx(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        thxVar.zb(jSONObject.optLong("straight_lp_showtime", 20L));
        thxVar.sya(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        thxVar.dj(jSONObject.optLong("straight_agg_showtime", 20L));
        thxVar.ycx(jSONObject.optString("loading_text", ""));
        return thxVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.lt lud(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.lt ltVar = new com.bytedance.sdk.openadsdk.core.model.lt();
        ltVar.zb(jSONObject.optString("app_name"));
        ltVar.sya(jSONObject.optString(CampaignEx.JSON_KEY_PACKAGE_NAME));
        ltVar.ycx(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        ltVar.ycx(jSONObject.optDouble("score", -1.0d));
        ltVar.ycx(jSONObject.optInt("comment_num", -1));
        ltVar.zb(jSONObject.optInt(CampaignEx.JSON_KEY_APP_SIZE, 0));
        ltVar.dj(jSONObject.optString("app_category"));
        return ltVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045 A[RETURN] */
    private static int sya(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        int iYcx;
        int iZb;
        String strSya = com.bytedance.sdk.openadsdk.utils.oby.sya(tnVar.tz());
        if (tnVar.mm() == 0) {
            iYcx = ycx(tnVar.sjd());
            if (iYcx != 200) {
                com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, iYcx);
                return iYcx;
            }
        } else {
            iYcx = 200;
        }
        int iLiq = tnVar.liq();
        if (iLiq == 2 || iLiq == 3) {
            iZb = zb(tnVar, strSya);
            if (iZb != 200) {
                return iZb;
            }
        } else {
            if (iLiq == 4) {
                int iYcx2 = ycx(tnVar.znc());
                if (iYcx2 != 200) {
                    com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, iYcx2);
                }
                return iYcx2;
            }
            if (iLiq == 8) {
                iZb = zb(tnVar, strSya);
                if (iZb != 200) {
                    return iZb;
                }
            }
        }
        return iYcx;
    }

    private static com.bytedance.sdk.openadsdk.core.model.uh ul(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.uh uhVar = new com.bytedance.sdk.openadsdk.core.model.uh();
        if (jSONObject == null) {
            uhVar.dj(5);
            uhVar.lud(30);
            uhVar.lt(70);
            uhVar.ul(1);
            uhVar.fby(com.bytedance.sdk.openadsdk.core.model.uh.ycx);
            uhVar.sya(0);
            uhVar.zb(0);
            uhVar.ycx(3);
            return uhVar;
        }
        uhVar.dj(jSONObject.optInt("ceiling_time", 5));
        uhVar.lud(jSONObject.optInt("ceiling_ratio", 30));
        uhVar.lt(jSONObject.optInt("expand_ratio", 70));
        uhVar.ul(jSONObject.optInt("back_type", 1));
        uhVar.fby(jSONObject.optInt("boc_return_type", com.bytedance.sdk.openadsdk.core.model.uh.ycx));
        uhVar.sya(jSONObject.optInt("pre_render_status", 0));
        uhVar.zb(jSONObject.optInt("pre_render_use_gecko", 0));
        uhVar.ycx(jSONObject.optInt("pre_render_add_type", 3));
        return uhVar;
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0703 A[PHI: r0
      0x0703: PHI (r0v90 int) = (r0v89 int), (r0v144 int) binds: [B:177:0x06ef, B:182:0x0700] A[DONT_GENERATE, DONT_INLINE]] */
    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.tn ycx(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.tru truVar, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, int i2) {
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarYcx;
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarYcx2;
        int i3;
        String str;
        com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar2;
        com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx ycxVar3;
        com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarYcx;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = new com.bytedance.sdk.openadsdk.core.model.tn();
        if (ycxVar != null) {
            tnVar.ycx(ycxVar);
            if (ycxVar.jw()) {
                int iOptInt = jSONObject.optInt("interaction_method");
                if (iOptInt == 30 || iOptInt == 39 || iOptInt == 40 || iOptInt == 41 || iOptInt == 43 || iOptInt == 44) {
                    tnVar.ea(true);
                } else {
                    ycxVar.zb(0);
                    tnVar.ea(false);
                }
            }
        }
        tnVar.ycx(i2);
        ycx(jSONObject, tnVar);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("multi_ad_scene");
        if (jSONObjectOptJSONObject4 != null) {
            tnVar.ycx(com.bytedance.sdk.openadsdk.core.model.hf.ycx(jSONObjectOptJSONObject4));
        }
        if (jSONObject.has("raw_response_info")) {
            tnVar.kgy(jSONObject.optString("raw_response_info"));
        }
        tnVar.dy(jSONObject.optInt("proportion_watching", -1));
        tnVar.wie(jSONObject.optBoolean("mate_disable_cache", false));
        tnVar.xz(jSONObject.optInt("interaction_type"));
        tnVar.aeu(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.tn.sya, 0));
        tnVar.rmy(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.tn.zb, 0));
        tnVar.kgy(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.tn.dj, 0));
        tnVar.uh(jSONObject.optString("target_url"));
        tnVar.dv(jSONObject.optString("ad_id"));
        tnVar.oty(jSONObject.optString("app_log_url"));
        tnVar.hf(jSONObject.optString("settings_url"));
        tnVar.wie(jSONObject.optString("source"));
        tnVar.pmi(jSONObject.optString("app_name"));
        tnVar.oby(jSONObject.optInt("dislike_control", 0));
        tnVar.hf(jSONObject.optInt("play_bar_show_time", AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES));
        tnVar.bhi(jSONObject.optString("gecko_id"));
        tnVar.zb(jSONObject.optInt("lp_cache_count", 0));
        if (jSONObject.has("set_click_type")) {
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("set_click_type");
            tnVar.zb(jSONObjectOptJSONObject5.optDouble("cta", 2.0d));
            tnVar.ycx(jSONObjectOptJSONObject5.optDouble("other", 1.0d));
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("extension");
        tnVar.lt(jSONObjectOptJSONObject6);
        if (jSONObjectOptJSONObject6 != null) {
            tnVar.ycx(new com.bytedance.sdk.openadsdk.core.model.wie(jSONObjectOptJSONObject6));
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject(RewardPlus.ICON);
        tnVar.ok(jSONObject.optBoolean("screenshot", false));
        tnVar.dv(jSONObject.optInt("play_bar_style", 0));
        tnVar.av(jSONObject.optString("market_url", ""));
        tnVar.wwx(jSONObject.optInt("video_adaptation", 0));
        tnVar.uh(jSONObject.optInt("feed_video_opentype", 0));
        tnVar.sya(jSONObject.optJSONObject("session_params"));
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("dynamic_configs");
        tnVar.dj(jSONObjectOptJSONObject8);
        if (jSONObjectOptJSONObject8 != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject8.optJSONObject("speed_config")) != null) {
            com.bytedance.sdk.openadsdk.core.model.rmf rmfVar = new com.bytedance.sdk.openadsdk.core.model.rmf();
            rmfVar.ycx((float) jSONObjectOptJSONObject3.optDouble("speed", 1.0d));
            rmfVar.ycx(jSONObjectOptJSONObject3.optInt("type", 0));
            tnVar.ycx(rmfVar);
        }
        tnVar.syc(jSONObject.optString("auction_price", ""));
        tnVar.rl(jSONObject.optInt("mrc_report", 0));
        if (jSONObject.optBoolean("isMrcReportFinish", false)) {
            tnVar.yfd();
        }
        tnVar.iq(jSONObject.optInt("lp_pre_render_status", 0));
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("render");
        if (jSONObjectOptJSONObject9 != null) {
            tnVar.htf(jSONObjectOptJSONObject9.optInt("render_sequence", 0));
            tnVar.thx(jSONObjectOptJSONObject9.optInt("backup_render_control", 1));
            tnVar.zr(jSONObjectOptJSONObject9.optInt("reserve_time", 100));
            tnVar.bba(jSONObjectOptJSONObject9.optInt("render_thread", 0));
        }
        tnVar.sya(jSONObject.optInt("multi_ad_style", 0));
        tnVar.wie(jSONObject.optInt("render_control", truVar != null ? truVar.jw : 1));
        if (jSONObjectOptJSONObject7 != null) {
            com.bytedance.sdk.openadsdk.core.model.pmi pmiVar = new com.bytedance.sdk.openadsdk.core.model.pmi();
            pmiVar.ycx(jSONObjectOptJSONObject7.optString("url"));
            pmiVar.zb(jSONObjectOptJSONObject7.optInt(TJAdUnitConstants.String.HEIGHT));
            pmiVar.ycx(jSONObjectOptJSONObject7.optInt(TJAdUnitConstants.String.WIDTH));
            tnVar.ycx(pmiVar);
        }
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("reward_data");
        if (jSONObjectOptJSONObject10 != null) {
            tnVar.syc(jSONObjectOptJSONObject10.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT, 0));
            tnVar.ry(jSONObjectOptJSONObject10.optString(CampaignEx.JSON_KEY_REWARD_NAME, ""));
        }
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("cover_image");
        if (jSONObjectOptJSONObject11 != null) {
            com.bytedance.sdk.openadsdk.core.model.pmi pmiVar2 = new com.bytedance.sdk.openadsdk.core.model.pmi();
            pmiVar2.ycx(jSONObjectOptJSONObject11.optString("url"));
            pmiVar2.zb(jSONObjectOptJSONObject11.optInt(TJAdUnitConstants.String.HEIGHT));
            pmiVar2.ycx(jSONObjectOptJSONObject11.optInt(TJAdUnitConstants.String.WIDTH));
            tnVar.zb(pmiVar2);
        }
        if (jSONObject.has("banner") && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("banner")) != null) {
            tnVar.ycx(new PAGBannerSize(jSONObjectOptJSONObject2.optInt(TJAdUnitConstants.String.WIDTH, 0), jSONObjectOptJSONObject2.optInt(TJAdUnitConstants.String.HEIGHT, 0)));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                com.bytedance.sdk.openadsdk.core.model.pmi pmiVar3 = new com.bytedance.sdk.openadsdk.core.model.pmi();
                JSONObject jSONObjectOptJSONObject12 = jSONArrayOptJSONArray.optJSONObject(i4);
                pmiVar3.ycx(jSONObjectOptJSONObject12.optString("url"));
                pmiVar3.zb(jSONObjectOptJSONObject12.optInt(TJAdUnitConstants.String.HEIGHT));
                pmiVar3.ycx(jSONObjectOptJSONObject12.optInt(TJAdUnitConstants.String.WIDTH));
                pmiVar3.ycx(jSONObjectOptJSONObject12.optBoolean("image_preview"));
                pmiVar3.zb(jSONObjectOptJSONObject12.optString("image_key"));
                tnVar.sya(pmiVar3);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                tnVar.skm().add(jSONArrayOptJSONArray2.optString(i5));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(CampaignEx.JSON_KEY_CLICK_URL);
        if (jSONArrayOptJSONArray3 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                tnVar.hfd().add(jSONArrayOptJSONArray3.optString(i6));
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("play_start");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray4.length(); i7++) {
                tnVar.nq().add(jSONArrayOptJSONArray4.optString(i7));
            }
        }
        JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("click_area");
        if (jSONObjectOptJSONObject13 != null) {
            com.bytedance.sdk.openadsdk.core.model.ea eaVar = new com.bytedance.sdk.openadsdk.core.model.ea();
            eaVar.ycx = jSONObjectOptJSONObject13.optBoolean("click_upper_content_area", true);
            eaVar.zb = jSONObjectOptJSONObject13.optBoolean("click_upper_non_content_area", true);
            eaVar.sya = jSONObjectOptJSONObject13.optBoolean("click_lower_content_area", true);
            eaVar.dj = jSONObjectOptJSONObject13.optBoolean("click_lower_non_content_area", true);
            eaVar.lud = jSONObjectOptJSONObject13.optBoolean("click_button_area", true);
            eaVar.lt = jSONObjectOptJSONObject13.optBoolean("click_video_area", true);
            tnVar.ycx(eaVar);
        }
        JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("adslot");
        if (jSONObjectOptJSONObject14 != null) {
            tnVar.ycx(ycx(jSONObjectOptJSONObject14));
        } else {
            tnVar.ycx(adSlot);
        }
        if (adSlot != null) {
            Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
            if (requestExtraMap != null && requestExtraMap.containsKey("admob_watermark")) {
                tnVar.jc(String.valueOf(requestExtraMap.get("admob_watermark")));
            }
        } else {
            tnVar.jc(jSONObject.optString("identificationOverlayContent"));
        }
        tnVar.oty(jSONObject.optInt("intercept_flag", 0));
        tnVar.htf(jSONObject.optString("phone_num"));
        tnVar.thx(jSONObject.optString("title"));
        tnVar.wwx(jSONObject.optString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION));
        tnVar.tn(jSONObject.optString("button_text"));
        tnVar.tn(jSONObject.optInt("ad_logo", 1));
        tnVar.tru(jSONObject.optString("ext"));
        tnVar.av(jSONObject.optInt("cover_click_area", 0));
        tnVar.ifb(jSONObject.optInt("image_mode"));
        tnVar.dwi(jSONObject.optInt(TJAdUnitConstants.String.ORIENTATION, 1));
        tnVar.ycx((float) jSONObject.optDouble("aspect_ratio", 100.0d));
        tnVar.av(jSONObject.optInt("cover_click_area", 0));
        JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject(CampaignEx.JSON_KEY_DEEP_LINK_URL);
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("oem");
        tnVar.ul(jSONObject.optInt("is_web_jump_ip", 0));
        tnVar.ycx(com.bytedance.sdk.openadsdk.core.model.bhi.ycx(jSONObjectOptJSONObject17));
        tnVar.ycx(lud(jSONObjectOptJSONObject15));
        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("interaction_method_params");
        tnVar.ycx(fby(jSONObject.optJSONObject("arbitrage_interceptor_params")));
        tnVar.ycx(lt(jSONObjectOptJSONObject18));
        tnVar.ycx(ul(jSONObjectOptJSONObject18));
        tnVar.ycx(jc(jSONObjectOptJSONObject16));
        tnVar.ycx(new com.bytedance.sdk.openadsdk.core.model.av(jSONObject));
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i8 = 0; i8 < jSONArrayOptJSONArray5.length(); i8++) {
                FilterWord filterWordZb = zb(jSONArrayOptJSONArray5.optJSONObject(i8));
                if (filterWordZb != null && filterWordZb.isValid()) {
                    tnVar.ycx(filterWordZb);
                }
            }
        }
        tnVar.yzp(jSONObject.optInt("count_down"));
        tnVar.sya(jSONObject.optLong("expiration_time"));
        tnVar.duz(jSONObject.optInt("video_encode_type", 0));
        tnVar.uz(jSONObject.optInt("video_black_fallback", 1));
        tnVar.uf(0);
        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject19 != null) {
            zbVarYcx = ycx(jSONObjectOptJSONObject19, tnVar, true);
            tnVar.zb(zbVarYcx);
            tnVar.jw(jSONObjectOptJSONObject19.optInt("multi_played_percent", 50));
        } else {
            zbVarYcx = null;
        }
        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("h265_video");
        if (jSONObjectOptJSONObject20 != null) {
            zbVarYcx2 = ycx(jSONObjectOptJSONObject20, tnVar, false);
            tnVar.sya(zbVarYcx2);
        } else {
            zbVarYcx2 = null;
        }
        if (Build.VERSION.SDK_INT < 26 || tnVar.msc() == 0 || com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(tnVar)) {
            tnVar.ycx(zbVarYcx);
            tnVar.duz(0);
        } else {
            if (zbVarYcx2 != null && zbVarYcx != null) {
                if (TextUtils.isEmpty(zbVarYcx2.ok())) {
                    zbVarYcx2.dj(zbVarYcx.ok());
                }
                if (TextUtils.isEmpty(zbVarYcx2.ry())) {
                    zbVarYcx2.lud(zbVarYcx.ry());
                }
                if (zbVarYcx2.dj() == -1) {
                    zbVarYcx2.dj(zbVarYcx.dj());
                }
            }
            if (zbVarYcx2 != null) {
                tnVar.ycx(zbVarYcx2);
            } else {
                tnVar.ycx(zbVarYcx);
            }
        }
        JSONObject jSONObjectOptJSONObject21 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject21 != null) {
            tnVar.ycx(jw(jSONObjectOptJSONObject21));
        }
        tnVar.ycx(ea(jSONObject.optJSONObject("media_ext")));
        JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject22 != null) {
            com.bytedance.sdk.openadsdk.core.model.tn.ycx ycxVar4 = new com.bytedance.sdk.openadsdk.core.model.tn.ycx();
            ycxVar4.sya(jSONObjectOptJSONObject22.optString("id"));
            ycxVar4.dj(jSONObjectOptJSONObject22.optString("md5"));
            ycxVar4.lud(jSONObjectOptJSONObject22.optString("url"));
            ycxVar4.lt(jSONObjectOptJSONObject22.optString("data"));
            ycxVar4.ul(jSONObjectOptJSONObject22.optString("diff_data"));
            String strOptString = jSONObjectOptJSONObject22.optString("dynamic_creative");
            ycxVar4.fby(strOptString);
            ycxVar4.zb(jSONObjectOptJSONObject22.optString("version"));
            ycxVar4.jw(jSONObjectOptJSONObject22.optString("media_view"));
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObject2 = new JSONObject(strOptString);
                JSONArray jSONArrayOptJSONArray6 = jSONObject2.optJSONArray("tag_ids");
                if (jSONArrayOptJSONArray6 != null) {
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray6.length(); i9++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray6.optInt(i9)));
                    }
                }
                String strOptString2 = jSONObject2.optString("music_url");
                ycxVar4.ycx(arrayList);
                ycxVar4.ycx(strOptString2);
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "euoEmwWzT8aDXthPlQ==", "XvY5hwK/feqBXtJPhRCsBV76LA==", EventTypeExtended.EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE);
                com.bytedance.sdk.component.utils.htf.sya("TTAD.AdInfoFactory", e.getMessage());
            }
            ycxVar4.jc(jSONObjectOptJSONObject22.optString("engine_version"));
            ycxVar4.ea(jSONObjectOptJSONObject22.optString("ugen_url"));
            ycxVar4.ok(jSONObjectOptJSONObject22.optString("ugen_md5"));
            ycxVar4.ry(jSONObjectOptJSONObject22.optString("ugen_data"));
            tnVar.ycx(ycxVar4);
        }
        JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("tpl_info_v3");
        if (jSONObjectOptJSONObject23 != null) {
            tnVar.ycx(com.bytedance.sdk.openadsdk.core.model.xz.ycx(jSONObjectOptJSONObject23));
        }
        JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject("dynamic_creative");
        if (jSONObjectOptJSONObject24 != null) {
            tnVar.zb(jSONObjectOptJSONObject24);
        }
        tnVar.dy(jSONObject.optString("creative_extra"));
        tnVar.pmi(jSONObject.optInt("if_block_lp", 0));
        tnVar.tru(jSONObject.optInt("cache_sort", 1));
        tnVar.bhi(jSONObject.optInt("if_sp_cache", 0));
        JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject("splash_control");
        if (jSONObjectOptJSONObject25 != null) {
            tnVar.ycx(dj(jSONObjectOptJSONObject25));
        }
        tnVar.nji(jSONObject.optInt("is_package_open", 1));
        tnVar.xkz(jSONObject.optString("ad_info", null));
        tnVar.rmf(jSONObject.optInt("ua_policy", 2));
        tnVar.dc(jSONObject.optInt("playable_duration_time", 30));
        tnVar.sz(jSONObject.optInt("playable_close_time", -1));
        tnVar.yi(jSONObject.optInt("playable_endcard_close_time", -1));
        tnVar.xym(jSONObject.optInt("endcard_close_time", -1));
        tnVar.ea(jSONObject.optInt("interaction_method"));
        tnVar.ok(jSONObject.optInt("top_area_leave_blank", 0));
        tnVar.dqs(jSONObject.optInt("lp_click_type", -1));
        tnVar.lud(jSONObject.optInt("lp_click_interval", -1));
        tnVar.rmf(jSONObject.optString("dsp_html"));
        tnVar.jc(jSONObject.optInt("image_stay", 0));
        int iOptInt2 = jSONObject.optInt("dsp_material_type", 0);
        if (iOptInt2 < 0 || iOptInt2 > 3) {
            iOptInt2 = 0;
        }
        if (iOptInt2 == 0) {
            if (jSONObject.optBoolean("is_vast", false)) {
                iOptInt2 = 1;
            }
            i3 = jSONObject.optBoolean("is_html", false) ? 2 : iOptInt2;
        }
        tnVar.ui(i3);
        if (i3 == 1 || i3 == 3) {
            int iTz = tnVar.tz();
            if (iTz < 0) {
                iTz = tnVar.qn() != null ? tnVar.qn().getDurationSlotType() : tnVar.an();
            }
            String strSya = com.bytedance.sdk.openadsdk.utils.oby.sya(iTz);
            if (jSONObject.has("vast_json")) {
                ycxVarYcx = com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx(jSONObject.optJSONObject("vast_json"));
                str = "";
            } else {
                String strOptString3 = jSONObject.optString("dsp_vast");
                if (TextUtils.isEmpty(strOptString3)) {
                    ycx(tnVar, strSya);
                    return null;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Pair<com.bytedance.sdk.openadsdk.core.xkz.ycx, com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx> pairYcx = ycx(strOptString3, tnVar.pvm(), iTz);
                if (pairYcx != null) {
                    ycxVar2 = (com.bytedance.sdk.openadsdk.core.xkz.ycx) pairYcx.first;
                    str = "";
                    ycxVar3 = (com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx) pairYcx.second;
                } else {
                    str = "";
                    ycxVar2 = null;
                    ycxVar3 = null;
                }
                com.bytedance.sdk.openadsdk.core.xkz.sya.dj.zb(tnVar, strSya, ycxVar2, jElapsedRealtime, ycxVar3);
                ycxVarYcx = ycxVar2;
            }
            if (ycxVarYcx == null) {
                return null;
            }
            ycx(ycxVarYcx, tnVar);
        } else {
            str = "";
        }
        tnVar.aeu(jSONObject.optString("deep_link_appname", str));
        tnVar.lv(jSONObject.optInt("landing_page_download_clicktype", 1));
        JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("dsp_style");
        if (jSONObjectOptJSONObject26 != null) {
            tnVar.ycx(new com.bytedance.sdk.openadsdk.core.model.syc(jSONObjectOptJSONObject26));
        }
        JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject("dsp_adchoices");
        if (jSONObjectOptJSONObject27 != null) {
            tnVar.ul(jSONObjectOptJSONObject27.optString("adchoices_icon", str));
            tnVar.fby(jSONObjectOptJSONObject27.optString("adchoices_url", str));
        }
        String strOptString4 = jSONObject.optString("gdid_encrypted");
        if (!TextUtils.isEmpty(strOptString4)) {
            tnVar.jw(strOptString4);
        }
        tnVar.ok((String) null);
        JSONObject jSONObjectOptJSONObject28 = jSONObject.optJSONObject("ugen");
        if (jSONObjectOptJSONObject28 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject28.optJSONObject(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD)) != null) {
            tnVar.ycx(sya(jSONObjectOptJSONObject));
            JSONObject jSONObjectOptJSONObject29 = jSONObjectOptJSONObject.optJSONObject("overlay");
            if (jSONObjectOptJSONObject29 != null) {
                tnVar.zb(sya(jSONObjectOptJSONObject29));
            }
        }
        tnVar.fby(jSONObject.optInt("preload_h5_type", 0));
        tnVar.jc(jSONObject.optBoolean("hasReportShow", false));
        tnVar.ea(jSONObject.optString("endcard_creative", str));
        tnVar.ul(jSONObject.optJSONObject("ad_label"));
        JSONObject jSONObjectOptJSONObject30 = jSONObject.optJSONObject("ev");
        if (jSONObjectOptJSONObject30 != null) {
            tnVar.pmi(jSONObjectOptJSONObject30.optBoolean("enable", com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx));
            tnVar.ur(jSONObjectOptJSONObject30.optInt("wait_time", com.bytedance.sdk.openadsdk.oty.ycx.sya.zb));
            tnVar.ifb(jSONObjectOptJSONObject30.optString("label", com.bytedance.sdk.openadsdk.oty.ycx.sya.sya));
            tnVar.ycx(new com.bytedance.sdk.openadsdk.oty.ycx.zb(tnVar));
        }
        JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray("ad_tracks");
        if (jSONArrayOptJSONArray7 != null && jSONArrayOptJSONArray7.length() > 0) {
            com.bytedance.sdk.openadsdk.core.model.lud ludVar = new com.bytedance.sdk.openadsdk.core.model.lud(jSONArrayOptJSONArray7);
            if (ludVar.sya()) {
                tnVar.ycx(ludVar);
            }
        }
        JSONObject jSONObjectOptJSONObject31 = jSONObject.optJSONObject("popup");
        if (jSONObjectOptJSONObject31 != null) {
            tnVar.ycx(new com.bytedance.sdk.openadsdk.core.model.dv(jSONObjectOptJSONObject31));
        }
        JSONArray jSONArrayOptJSONArray8 = jSONObject.optJSONArray("app_log_url_backup");
        if (jSONArrayOptJSONArray8 != null && jSONArrayOptJSONArray8.length() > 0) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray8.length(); i10++) {
                String strOptString5 = jSONArrayOptJSONArray8.optString(i10);
                if (!TextUtils.isEmpty(strOptString5)) {
                    tnVar.yzp(strOptString5);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject32 = jSONObject.optJSONObject("pixel_domain_backup");
        if (jSONObjectOptJSONObject32 != null) {
            HashMap<String, String> map = new HashMap<>();
            Iterator<String> itKeys = jSONObjectOptJSONObject32.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (!TextUtils.isEmpty(next)) {
                        String strOptString6 = jSONObjectOptJSONObject32.optString(next, str);
                        if (!TextUtils.isEmpty(strOptString6)) {
                            map.put(next, strOptString6);
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "euoEmwWzT8aDXthPlQ==", "XvY5hwK/feqBXtJPhRCsBV76LA==", 811);
                }
            }
            tnVar.ycx(map);
        }
        return tnVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    private static int zb(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        int iYcx;
        int iZb;
        String strSya = com.bytedance.sdk.openadsdk.utils.oby.sya(tnVar.tz());
        if (tnVar.mm() == 0) {
            iYcx = ycx(tnVar.sjd());
            com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, iYcx);
        } else {
            iYcx = 200;
        }
        int iLiq = tnVar.liq();
        if (iLiq == 2 || iLiq == 3) {
            iZb = zb(tnVar, strSya);
            if (iZb != 200) {
                iYcx = iZb;
            }
        } else if (iLiq == 4) {
            com.bytedance.sdk.openadsdk.core.model.lt ltVarZnc = tnVar.znc();
            if (ltVarZnc == null) {
                com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, TTAdConstant.DOWNLOAD_APP_INFO_CODE);
                iYcx = 407;
            } else if (TextUtils.isEmpty(ltVarZnc.sya()) && TextUtils.isEmpty(ltVarZnc.ycx())) {
                com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME);
                iYcx = 417;
            } else if (TextUtils.isEmpty(ltVarZnc.sya())) {
                iYcx = TTAdConstant.PACKAGE_NAME_CODE;
                com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, TTAdConstant.PACKAGE_NAME_CODE);
            } else if (TextUtils.isEmpty(ltVarZnc.ycx())) {
                iYcx = TTAdConstant.DOWNLOAD_URL_CODE;
                com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, TTAdConstant.DOWNLOAD_URL_CODE);
            }
        } else if (iLiq == 8) {
            iZb = zb(tnVar, strSya);
            if (iZb != 200) {
                iYcx = iZb;
            }
        }
        if (iYcx == 417 || iYcx == 407 || iYcx == 406) {
            return iYcx;
        }
        if (iYcx != 200) {
            com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, strSya, iYcx);
        }
        return 200;
    }

    private static boolean dj(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        return (tnVar.wnd() || tnVar.mu()) ? false : true;
    }

    private static com.bytedance.sdk.openadsdk.core.ry.fby.ycx sya(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.ry.fby.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.ry.fby.ycx();
        ycxVar.ycx(jSONObject.optString("id"));
        ycxVar.zb(jSONObject.optString("md5"));
        ycxVar.sya(jSONObject.optString("url"));
        return ycxVar;
    }

    public static FilterWord zb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    FilterWord filterWordZb = zb(jSONArrayOptJSONArray.optJSONObject(i2));
                    if (filterWordZb != null && filterWordZb.isValid()) {
                        filterWord.addOption(filterWordZb);
                    }
                }
            }
            return filterWord;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "euoEmwWzT8aDXthPlQ==", "Vu8mkCW1ZdOFWOBSnhU=", 1023);
            return null;
        }
    }

    private static int zb(com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str) {
        if (dj(tnVar)) {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.zb.2
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("web_ad_target_url");
                }
            });
            String strKh = tnVar.kh();
            if (TextUtils.isEmpty(strKh)) {
                com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.zb.3
                    @Override // com.bytedance.sdk.openadsdk.pmi.dj
                    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                        return do3.b("web_ad_target_url");
                    }
                });
                return TTAdConstant.LANDING_PAGE_TYPE_CODE;
            }
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.zb.4
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("web_ad_target_url");
                }
            });
            if (!ycx(strKh)) {
                com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, str, TTAdConstant.TARGET_URL_NOT_CONTAINS_TTCLID_CODE, strKh);
            }
        }
        return 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [android.util.Pair<com.bytedance.sdk.openadsdk.core.model.ycx, java.util.ArrayList<java.lang.Integer>>] */
    /* JADX WARN: Type inference failed for: r17v12 */
    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.ycx, ArrayList<Integer>> ycx(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.tru truVar) {
        ?? r17;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar;
        ?? r10;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar2;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar3 = null;
        tnVar3 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.model.ycx();
            ycxVar.ycx(jSONObject.optString("request_id"));
            ycxVar.ycx(jSONObject.optInt("ret"));
            ycxVar.zb(jSONObject.optInt("multi_ad_style", 0));
            ycxVar.zb(jSONObject.optString("message"));
            String strOptString = jSONObject.optString("gdid_encrypted");
            ycxVar.ycx(com.bytedance.sdk.openadsdk.core.model.wwx.ycx(jSONObject.optJSONObject("loop_config")));
            String strOptString2 = jSONObject.optString("auction_price");
            if (ycxVar.dj() != 0) {
                return null;
            }
            ycxVar.ycx(com.bytedance.sdk.openadsdk.core.model.oty.ycx(jSONObject.optString("multi_ad_config")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                jSONArrayOptJSONArray.length();
                int i2 = 0;
                ?? arrayList2 = ycxVar.jw() ? new ArrayList() : null;
                while (i2 < jSONArrayOptJSONArray.length()) {
                    com.bytedance.sdk.openadsdk.core.model.tn tnVarYcx = ycx(jSONArrayOptJSONArray.optJSONObject(i2), adSlot, truVar, ycxVar, i2);
                    if (!ycxVar.jw()) {
                        r10 = arrayList2;
                        r10 = tnVar3;
                    }
                    r10 = arrayList2;
                    int iYcx = ycx(tnVarYcx);
                    if (iYcx != 200) {
                        if (tnVarYcx != null) {
                            com.bytedance.sdk.openadsdk.dj.sya.zb(tnVarYcx, com.bytedance.sdk.openadsdk.utils.oby.sya(tnVarYcx.tz()), iYcx);
                        } else {
                            com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar3, "", iYcx);
                        }
                        arrayList.add(Integer.valueOf(iYcx));
                        if (r10 == 0 || tnVarYcx == null) {
                            tnVar2 = tnVar3;
                        } else {
                            tnVar = tnVar3;
                            try {
                                r10.add(new ycx(tnVarYcx.zr(), iYcx));
                                tnVar2 = tnVar;
                            } catch (Throwable th) {
                                th = th;
                                r17 = tnVar;
                            }
                        }
                        if (tnVarYcx != null && (tnVarYcx.iq() == 39 || tnVarYcx.iq() == 41)) {
                            ycxVar.zb(0);
                        }
                        jSONArrayOptJSONArray.remove(i2);
                        i2--;
                    } else {
                        tnVar2 = tnVar3;
                        tnVarYcx.syc(strOptString2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            tnVarYcx.jw(strOptString);
                        }
                        ycxVar.ycx(tnVarYcx);
                    }
                    i2++;
                    tnVar3 = tnVar2;
                    arrayList2 = r10;
                }
                tnVar = tnVar3;
                List<com.bytedance.sdk.openadsdk.core.model.tn> listLud = ycxVar.lud();
                com.bytedance.sdk.openadsdk.core.model.tn tnVarUl = ycxVar.ul();
                if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(tnVarUl) && listLud != null && listLud.size() == 1) {
                    ycx(ycxVar, tnVarUl, adSlot, strOptString2, strOptString);
                }
                ycx(listLud, ycxVar);
                if (listLud != null) {
                    if (ycxVar.jw() && listLud.size() == 1) {
                        ycxVar.zb(0);
                        com.bytedance.sdk.openadsdk.core.model.tn tnVar4 = listLud.get(0);
                        if (tnVar4 != null) {
                            tnVar4.ea(false);
                        }
                    }
                    int size = listLud.size();
                    jSONObject.put("creatives", jSONArrayOptJSONArray);
                    for (int i3 = 0; i3 < size; i3++) {
                        com.bytedance.sdk.openadsdk.core.model.tn tnVar5 = listLud.get(i3);
                        if (tnVar5 != null) {
                            if (i3 > 0) {
                                tnVar5.zq();
                            }
                            tnVar5.kgy(jSONObject.toString());
                        }
                    }
                }
                if (arrayList2 != 0 && !arrayList2.isEmpty()) {
                    ycx((ArrayList<ycx>) arrayList2);
                }
            } else {
                tnVar = null;
            }
            return new Pair<>(ycxVar, arrayList);
        } catch (Throwable th2) {
            th = th2;
            r17 = tnVar3;
        }
        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "euoEmwWzT8aDXthPlQ==", "XvY5hwK/feGJT9tZ", 184);
        com.bytedance.sdk.component.utils.htf.sya("TTAD.AdInfoFactory", th.getMessage());
        return r17;
    }

    private static void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, String str, String str2) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVarYcx;
        if (tnVar == null) {
            return;
        }
        try {
            JSONObject jSONObjectTe = tnVar.te();
            if (jSONObjectTe == null) {
                return;
            }
            String strOptString = jSONObjectTe.optString("creatives");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(strOptString);
            if (jSONArray.length() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && (tnVarYcx = ycx(jSONObjectOptJSONObject, adSlot, (com.bytedance.sdk.openadsdk.core.model.tru) null, ycxVar, i2 + 1)) != null && ycx(tnVarYcx) == 200) {
                    tnVarYcx.syc(str);
                    if (!TextUtils.isEmpty(str2)) {
                        tnVarYcx.jw(str2);
                    }
                    ycxVar.ycx(tnVarYcx);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "euoEmwWzT8aDXthPlQ==", "U+8jkQ+5Td6OS9pUjzKyLVr6JIMGr0/Ikn/ZVIoI", PsExtractor.VIDEO_STREAM_MASK);
        }
    }

    private static void ycx(List<com.bytedance.sdk.openadsdk.core.model.tn> list, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = list.get(0);
        if (!ycxVar.jw() || tnVar == null || !tnVar.sim() || com.bytedance.sdk.openadsdk.utils.oby.aeu() == 0) {
            return;
        }
        ycxVar.zb(0);
        tnVar.ea(false);
    }

    private static boolean ycx(int i2) {
        return i2 == 2 || i2 == 3 || i2 == 8;
    }

    private static void ycx(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("iv_skip_time", -1);
            int iOptInt2 = jSONObject.optInt("rv_skip_time", -1);
            if (iOptInt != -1) {
                tnVar.wr(iOptInt);
            }
            if (iOptInt2 != -1) {
                tnVar.giw(iOptInt2);
            }
        }
    }

    private static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, str, "load_vast_fail", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "euoEmwWzT8aDXthPlQ==", "Ses9mhGoR8i2S8RJpR+mJw==", 848);
        }
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.xkz.ycx, com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx> ycx(String str, int i2, int i3) {
        int iDj;
        int iLt;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i3 == 1 || i3 == 5) {
            iDj = 0;
            iLt = 0;
        } else {
            iDj = dc.dj(pmi.ycx());
            iLt = dc.lt(pmi.ycx());
            if (i2 == 2) {
                iLt = iDj;
                iDj = iLt;
            }
        }
        com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.lud(pmi.ycx(), iDj, iLt);
        return new Pair<>(ludVar.ycx(str, (File) null, new ArrayList()), ludVar.lt);
    }

    private static void ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        ycxVar.ycx(tnVar);
        if (!ycx(tnVar.liq())) {
            tnVar.xz(2);
        }
        tnVar.wie(1);
        tnVar.ycx(ycxVar);
        if (!TextUtils.isEmpty(ycxVar.dj())) {
            tnVar.thx(ycxVar.dj());
        }
        if (!TextUtils.isEmpty(ycxVar.lud())) {
            tnVar.wwx(ycxVar.lud());
        }
        tnVar.uh(ycxVar.lt());
        tnVar.ycx((com.bytedance.sdk.openadsdk.core.model.lt) null);
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = tnVar.ci();
        if (zbVarCi == null) {
            zbVarCi = new com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb();
        }
        zbVarCi.sya(ycxVar.ul());
        zbVarCi.ycx(ycxVar.fby());
        zbVarCi.lt((String) null);
        zbVarCi.zb((String) null);
        zbVarCi.dj((String) null);
        tnVar.ycx(zbVarCi);
        if (ycxVar.zb() != null && !TextUtils.isEmpty(ycxVar.zb().dj())) {
            com.bytedance.sdk.openadsdk.core.model.pmi pmiVar = new com.bytedance.sdk.openadsdk.core.model.pmi();
            pmiVar.ycx(ycxVar.zb().dj());
            pmiVar.ycx(ycxVar.zb().ycx());
            pmiVar.zb(ycxVar.zb().zb());
            tnVar.ycx(pmiVar);
            return;
        }
        if (tnVar.yyc() == null) {
            com.bytedance.sdk.openadsdk.core.model.pmi pmiVar2 = new com.bytedance.sdk.openadsdk.core.model.pmi();
            pmiVar2.ycx("https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/static/images/2023620white.jpeg");
            pmiVar2.ycx(98);
            pmiVar2.zb(98);
            tnVar.ycx(pmiVar2);
        }
    }

    public static AdSlot ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int iOptInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String strOptString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setNativeAdType(iOptInt5).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(strOptString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    @Nullable
    private static com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb ycx(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.tn tnVar, boolean z) {
        int iOptInt;
        if (jSONObject == null) {
            return null;
        }
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar = new com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb();
        zbVar.zb(jSONObject.optInt("cover_height"));
        zbVar.sya(jSONObject.optInt("cover_width"));
        zbVar.ycx(jSONObject.optString("resolution"));
        zbVar.ycx(jSONObject.optLong(TJAdUnitConstants.String.SIZE));
        double dOptDouble = jSONObject.optDouble("video_duration", 0.0d);
        zbVar.ycx(dOptDouble);
        int i2 = 1;
        int iOptInt2 = jSONObject.optInt("replay_time", 1);
        if (dOptDouble <= 15.0d && tnVar.aq() != 1 && com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar)) {
            i2 = iOptInt2;
        }
        zbVar.jc(i2);
        zbVar.zb(jSONObject.optString("cover_url"));
        zbVar.sya(jSONObject.optString(CampaignEx.JSON_KEY_VIDEO_URL));
        zbVar.dj(jSONObject.optString(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD));
        zbVar.lud(jSONObject.optString("playable_download_url"));
        zbVar.lt(jSONObject.optString("file_hash"));
        zbVar.fby(jSONObject.optInt("if_playable_loading_show", 0));
        zbVar.jw(jSONObject.optInt("remove_loading_page_type", 0));
        zbVar.ycx(jSONObject.optInt("fallback_endcard_judge", 0));
        zbVar.lud(jSONObject.optInt("video_preload_size", 307200));
        zbVar.lt(jSONObject.optInt("reward_video_cached_type", 0));
        zbVar.ul(jSONObject.optInt("execute_cached_type", 0));
        if (z) {
            iOptInt = jSONObject.optInt("endcard_render", 0);
        } else {
            iOptInt = jSONObject.optInt("endcard_render", -1);
        }
        zbVar.dj(iOptInt);
        return zbVar;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    private static int ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        int iYcx;
        int iYcx2;
        if (tnVar == null) {
            com.bytedance.sdk.openadsdk.dj.sya.sya((com.bytedance.sdk.openadsdk.core.model.tn) null, "", TTAdConstant.MATE_IS_NULL_CODE);
            return TTAdConstant.MATE_IS_NULL_CODE;
        }
        String strSya = com.bytedance.sdk.openadsdk.utils.oby.sya(tnVar.tz());
        if (!TextUtils.isEmpty(tnVar.m336if()) && tnVar.m336if().length() > 1) {
            if (tnVar.mu()) {
                if (tnVar.tz() < 0) {
                    if (tnVar.qn() != null) {
                        tnVar.qn().getDurationSlotType();
                    } else {
                        tnVar.an();
                    }
                }
                if (tnVar.uhs()) {
                    strSya = "fullscreen_interstitial_ad";
                }
                if (TextUtils.isEmpty(tnVar.rc())) {
                    com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, strSya, "load_html_fail", (JSONObject) null);
                    return TTAdConstant.MATE_IS_NULL_CODE;
                }
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, strSya, "load_html_success", (JSONObject) null);
            }
            if (tnVar.mm() == 0) {
                int iPk = tnVar.pk();
                if (iPk == 2 || iPk == 3 || iPk == 4) {
                    iYcx = ycx(tnVar.cu());
                    if (iYcx != 200) {
                        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, iYcx);
                        return iYcx;
                    }
                } else if (iPk == 5 || iPk == 15) {
                    iYcx2 = ycx(tnVar.ci(), tnVar.wnd());
                    if (iYcx2 != 200) {
                        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, iYcx2);
                        return iYcx2;
                    }
                } else if (iPk == 16) {
                    iYcx = ycx(tnVar.cu());
                    if (iYcx != 200) {
                        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, iYcx);
                        return iYcx;
                    }
                } else if (iPk == 50) {
                    iYcx2 = ycx(tnVar.ci(), tnVar.wnd());
                    if (iYcx2 != 200) {
                        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, iYcx2);
                        return iYcx2;
                    }
                }
            }
            if (com.bytedance.sdk.openadsdk.core.settings.ea.zb().wwx()) {
                return sya(tnVar);
            }
            return zb(tnVar);
        }
        com.bytedance.sdk.openadsdk.dj.sya.sya(tnVar, strSya, TTAdConstant.AD_ID_IS_NULL_CODE);
        return TTAdConstant.AD_ID_IS_NULL_CODE;
    }

    private static int ycx(com.bytedance.sdk.openadsdk.core.model.ry ryVar) {
        if (ryVar == null) {
            return 200;
        }
        if (TextUtils.isEmpty(ryVar.ycx())) {
            return TTAdConstant.DEEPLINK_UNAVAILABLE_CODE;
        }
        if (TextUtils.isEmpty(ryVar.zb())) {
            return 404;
        }
        if (ryVar.sya() == 1 || ryVar.sya() == 2) {
            return 200;
        }
        return TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE;
    }

    private static int ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar, boolean z) {
        if (zbVar == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(zbVar.ea())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z || !TextUtils.isEmpty(zbVar.jc())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    private static int ycx(com.bytedance.sdk.openadsdk.core.model.lt ltVar) {
        if (ltVar == null) {
            return TTAdConstant.DOWNLOAD_APP_INFO_CODE;
        }
        if (TextUtils.isEmpty(ltVar.ycx())) {
            return TTAdConstant.DOWNLOAD_URL_CODE;
        }
        if (TextUtils.isEmpty(ltVar.sya())) {
            return TTAdConstant.PACKAGE_NAME_CODE;
        }
        return 200;
    }

    private static int ycx(List<com.bytedance.sdk.openadsdk.core.model.pmi> list) {
        if (list == null) {
            return TTAdConstant.IMAGE_LIST_CODE;
        }
        if (list.size() <= 0) {
            return TTAdConstant.IMAGE_LIST_SIZE_CODE;
        }
        for (com.bytedance.sdk.openadsdk.core.model.pmi pmiVar : list) {
            if (pmiVar == null) {
                return TTAdConstant.IMAGE_CODE;
            }
            if (TextUtils.isEmpty(pmiVar.ycx())) {
                return TTAdConstant.IMAGE_URL_CODE;
            }
        }
        return 200;
    }

    private static void ycx(final ArrayList<ycx> arrayList) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("multiple_ads_parsing_error", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.zb.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            @Nullable
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ycx ycxVar = (ycx) obj;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(BidResponsedEx.KEY_CID, ycxVar.ycx);
                    jSONObject2.put("error_msg", ycxVar.zb);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("multiple_ads_parsing_error").zb(jSONObject.toString());
            }
        });
    }

    public static boolean ycx(String str) {
        if (str == null) {
            return false;
        }
        try {
            return !TextUtils.isEmpty(Uri.parse(str).getQueryParameter("ttclid"));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "euoEmwWzT8aDXthPlQ==", "WOEjgQK1Z9S0XtRRhRWQKUnvIA==", 1473);
            th.getMessage();
            return false;
        }
    }
}
