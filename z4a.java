package defpackage;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.bean.AdRemoteConfig;
import com.newleaf.app.android.victor.bean.AutoCollectionCfg;
import com.newleaf.app.android.victor.bean.CdnInfo;
import com.newleaf.app.android.victor.bean.DeepLinkConfig;
import com.newleaf.app.android.victor.bean.DeleteAccoutInfo;
import com.newleaf.app.android.victor.bean.EmailBindTaskConfig;
import com.newleaf.app.android.victor.bean.LogoShowConfig;
import com.newleaf.app.android.victor.bean.NegativeFeedBackInfo;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.bean.PictureInPictureConfig;
import com.newleaf.app.android.victor.bean.SkinConfig;
import com.newleaf.app.android.victor.bean.SubtitleFontsConfig;
import com.newleaf.app.android.victor.bean.SysConfigInfo;
import com.newleaf.app.android.victor.bean.UgcCreatorPermanentConfig;
import com.newleaf.app.android.victor.bean.WatchFullInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z4a extends TypeAdapter {
    public final SysConfigInfo a;
    public final TypeAdapter b;
    public final TypeAdapter c;
    public final TypeAdapter d;
    public final TypeAdapter e;
    public final TypeAdapter f;
    public final TypeAdapter g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TypeAdapter f4692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TypeAdapter f4693i;
    public final TypeAdapter j;
    public final TypeAdapter k;
    public final TypeAdapter l;
    public final TypeAdapter m;
    public final TypeAdapter n;
    public final TypeAdapter o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    public z4a(Gson gson) {
        gson.getClass();
        this.a = new SysConfigInfo(false, false, null, null, false, false, false, false, null, null, false, null, false, false, false, false, null, null, null, false, false, false, 0, false, null, null, null, false, false, null, false, false, null, false, 0, null, false, null, null, null, false, false, null, false, null, null, 0, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, false, null, false, -1, -1, 1023, null);
        TypeAdapter adapter = gson.getAdapter(new n4a());
        adapter.getClass();
        this.b = adapter;
        TypeAdapter adapter2 = gson.getAdapter(new p4a());
        adapter2.getClass();
        this.c = adapter2;
        TypeAdapter adapter3 = gson.getAdapter(new v4a());
        adapter3.getClass();
        this.d = adapter3;
        TypeAdapter adapter4 = gson.getAdapter(new l4a());
        adapter4.getClass();
        this.e = adapter4;
        TypeAdapter adapter5 = gson.getAdapter(new u4a());
        adapter5.getClass();
        this.f = adapter5;
        TypeAdapter adapter6 = gson.getAdapter(new h4a());
        adapter6.getClass();
        this.g = adapter6;
        TypeAdapter adapter7 = gson.getAdapter(new i4a());
        adapter7.getClass();
        this.f4692h = adapter7;
        TypeAdapter adapter8 = gson.getAdapter(new x4a());
        adapter8.getClass();
        this.f4693i = adapter8;
        TypeAdapter adapter9 = gson.getAdapter(new y4a());
        adapter9.getClass();
        this.j = adapter9;
        TypeAdapter adapter10 = gson.getAdapter(new m4a());
        adapter10.getClass();
        this.k = adapter10;
        TypeAdapter adapter11 = gson.getAdapter(new t4a());
        adapter11.getClass();
        this.l = adapter11;
        TypeAdapter adapter12 = gson.getAdapter(new j4a());
        adapter12.getClass();
        this.m = adapter12;
        TypeAdapter adapter13 = gson.getAdapter(new r4a());
        adapter13.getClass();
        this.n = adapter13;
        TypeAdapter adapter14 = gson.getAdapter(new o4a());
        adapter14.getClass();
        this.o = adapter14;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.p = a.a(lazyThreadSafetyMode, new yd4(gson, 5));
        this.q = a.a(lazyThreadSafetyMode, new yd4(gson, 6));
        this.r = a.a(lazyThreadSafetyMode, new yd4(gson, 7));
        this.s = a.a(lazyThreadSafetyMode, new yd4(gson, 8));
    }

    public final TypeAdapter a() {
        Object value = this.p.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public final TypeAdapter b() {
        Object value = this.r.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public final TypeAdapter c() {
        Object value = this.s.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public final TypeAdapter d() {
        Object value = this.q.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final SysConfigInfo read2(JsonReader jsonReader) throws IOException {
        ArrayList<String> arrayList;
        int i2;
        boolean zNextBoolean;
        boolean zNextBoolean2;
        String strNextString;
        Boolean boolValueOf;
        String strNextString2;
        int iNextInt;
        boolean zNextBoolean3;
        Boolean boolValueOf2;
        boolean zNextBoolean4;
        String strNextString3;
        Boolean boolValueOf3;
        int iNextInt2;
        Long lValueOf;
        boolean zNextBoolean5;
        boolean zNextBoolean6;
        Boolean boolValueOf4;
        boolean zNextBoolean7;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        Boolean boolValueOf7;
        boolean zNextBoolean8;
        int iNextInt3;
        String strNextString4;
        boolean zNextBoolean9;
        boolean zNextBoolean10;
        String strNextString5;
        boolean zNextBoolean11;
        Boolean boolValueOf8;
        boolean zNextBoolean12;
        boolean zNextBoolean13;
        boolean zNextBoolean14;
        Boolean boolValueOf9;
        boolean zNextBoolean15;
        boolean zNextBoolean16;
        Boolean boolValueOf10;
        boolean zNextBoolean17;
        boolean zNextBoolean18;
        int iNextInt4;
        boolean zNextBoolean19;
        Boolean boolValueOf11;
        boolean zNextBoolean20;
        String strNextString6;
        Boolean boolValueOf12;
        ArrayList arrayList2;
        Boolean boolValueOf13;
        String strNextString7;
        boolean zNextBoolean21;
        Boolean boolValueOf14;
        boolean zNextBoolean22;
        boolean zNextBoolean23;
        String strNextString8;
        int iNextInt5;
        ArrayList<String> arrayList3;
        boolean zNextBoolean24;
        boolean zNextBoolean25;
        ArrayList arrayList4;
        boolean zNextBoolean26;
        Boolean boolValueOf15;
        boolean zNextBoolean27;
        boolean zNextBoolean28;
        jsonReader.getClass();
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        SysConfigInfo sysConfigInfo = this.a;
        boolean auto_unlock_switch = sysConfigInfo.getAuto_unlock_switch();
        boolean auto_unlock_entrance_switch = sysConfigInfo.getAuto_unlock_entrance_switch();
        ArrayList<String> all_product = sysConfigInfo.getAll_product();
        ArrayList<String> subscribe_product = sysConfigInfo.getSubscribe_product();
        boolean become_author_switch = sysConfigInfo.getBecome_author_switch();
        boolean ads_free_switch = sysConfigInfo.getAds_free_switch();
        boolean vpn_switch = sysConfigInfo.getVpn_switch();
        boolean player_grade_switch = sysConfigInfo.getPlayer_grade_switch();
        DeleteAccoutInfo delete_account_switch = sysConfigInfo.getDelete_account_switch();
        WatchFullInfo foryou_player_guide_switch = sysConfigInfo.getForyou_player_guide_switch();
        boolean festival_skin_switch = sysConfigInfo.getFestival_skin_switch();
        SkinConfig skin_cfg = sysConfigInfo.getSkin_cfg();
        boolean autoplay_voice_switch = sysConfigInfo.getAutoplay_voice_switch();
        boolean advert_cmp_pop_switch = sysConfigInfo.getAdvert_cmp_pop_switch();
        boolean adv_unlock_btn_retain_switch = sysConfigInfo.getAdv_unlock_btn_retain_switch();
        boolean exchange_switch = sysConfigInfo.getExchange_switch();
        String adult_remain_text = sysConfigInfo.getAdult_remain_text();
        String scary_pop_text = sysConfigInfo.getScary_pop_text();
        List<CdnInfo> cdn_dispatch = sysConfigInfo.getCdn_dispatch();
        boolean dynamic_domain_switch = sysConfigInfo.getDynamic_domain_switch();
        boolean volcengine_apm_switch = sysConfigInfo.getVolcengine_apm_switch();
        boolean touch_impact_switch = sysConfigInfo.getTouch_impact_switch();
        int rewards_guide_limit_count = sysConfigInfo.getRewards_guide_limit_count();
        boolean applovin_switch = sysConfigInfo.getApplovin_switch();
        PictureInPictureConfig pip_config = sysConfigInfo.getPip_config();
        AdRemoteConfig adConf = sysConfigInfo.getAdConf();
        Boolean log_manager_switch = sysConfigInfo.getLog_manager_switch();
        boolean subscribed_toast_switch = sysConfigInfo.getSubscribed_toast_switch();
        boolean vip_iaa_show = sysConfigInfo.getVip_iaa_show();
        String pre_ad_url = sysConfigInfo.getPre_ad_url();
        boolean tiktok_login_switch = sysConfigInfo.getTiktok_login_switch();
        boolean is_emulator_switch = sysConfigInfo.getIs_emulator_switch();
        String country_code = sysConfigInfo.getCountry_code();
        boolean first_guid_switch = sysConfigInfo.getFirst_guid_switch();
        int splash_adv_interval = sysConfigInfo.getSplash_adv_interval();
        AutoCollectionCfg auto_collection_cfg = sysConfigInfo.getAuto_collection_cfg();
        boolean email_login_switch = sysConfigInfo.getEmail_login_switch();
        String third_pay_web_url = sysConfigInfo.getThird_pay_web_url();
        String payment_protection_url = sysConfigInfo.getPayment_protection_url();
        Long show_player_book_detail_time = sysConfigInfo.getShow_player_book_detail_time();
        boolean push_full_intent_switch = sysConfigInfo.getPush_full_intent_switch();
        boolean horizontal_screen_switch = sysConfigInfo.getHorizontal_screen_switch();
        UgcCreatorPermanentConfig ugcCreatorPermanentCfg = sysConfigInfo.getUgcCreatorPermanentCfg();
        boolean adjoe_switch = sysConfigInfo.getAdjoe_switch();
        SubtitleFontsConfig vtt_font = sysConfigInfo.getVtt_font();
        Boolean push_trace_question_switch = sysConfigInfo.getPush_trace_question_switch();
        int workmanager_loop_minute = sysConfigInfo.getWorkmanager_loop_minute();
        DeepLinkConfig deepLinkConfig = sysConfigInfo.getDeepLinkConfig();
        Boolean play_success_opt_switch = sysConfigInfo.getPlay_success_opt_switch();
        OtpPhoneLoginConfig otpPhoneLogin = sysConfigInfo.getOtpPhoneLogin();
        NegativeFeedBackInfo bookFeedbackInfo = sysConfigInfo.getBookFeedbackInfo();
        boolean report_new_switch = sysConfigInfo.getReport_new_switch();
        boolean close_android_front_service = sysConfigInfo.getClose_android_front_service();
        Boolean email_bind_old_switch = sysConfigInfo.getEmail_bind_old_switch();
        String iconUrl = sysConfigInfo.getIconUrl();
        LogoShowConfig logoShow = sysConfigInfo.getLogoShow();
        Boolean dev38_http3_enable = sysConfigInfo.getDev38_http3_enable();
        Boolean ali_ipa_sdk_init = sysConfigInfo.getAli_ipa_sdk_init();
        List<Integer> remindPosition = sysConfigInfo.getRemindPosition();
        EmailBindTaskConfig email_bind_task_cfg = sysConfigInfo.getEmail_bind_task_cfg();
        String multifunction_card_audio_url = sysConfigInfo.getMultifunction_card_audio_url();
        Boolean imgMonitorSwitch = sysConfigInfo.getImgMonitorSwitch();
        Boolean imgCompressionSwitch = sysConfigInfo.getImgCompressionSwitch();
        int personalImgRate = sysConfigInfo.getPersonalImgRate();
        Boolean dev405_network_quality = sysConfigInfo.getDev405_network_quality();
        int ad_play_min_time = sysConfigInfo.getAd_play_min_time();
        Boolean dev42_5_cdn_info_report_switch = sysConfigInfo.getDev42_5_cdn_info_report_switch();
        Boolean dev425_com_switch = sysConfigInfo.getDev425_com_switch();
        Boolean need_upload_log = sysConfigInfo.getNeed_upload_log();
        Boolean report_code_execution_time = sysConfigInfo.getReport_code_execution_time();
        Boolean welfare_monitor_switch = sysConfigInfo.getWelfare_monitor_switch();
        boolean snackbar_toast_switch = sysConfigInfo.getSnackbar_toast_switch();
        Boolean dev_sp_work_switch = sysConfigInfo.getDev_sp_work_switch();
        boolean dev43_delay_player = sysConfigInfo.getDev43_delay_player();
        jsonReader.beginObject();
        boolean z = dev43_delay_player;
        boolean z2 = auto_unlock_switch;
        boolean z3 = auto_unlock_entrance_switch;
        ArrayList<String> arrayList5 = all_product;
        ArrayList<String> arrayList6 = subscribe_product;
        boolean z4 = become_author_switch;
        boolean z5 = ads_free_switch;
        boolean z6 = vpn_switch;
        boolean z7 = player_grade_switch;
        DeleteAccoutInfo deleteAccoutInfo = delete_account_switch;
        WatchFullInfo watchFullInfo = foryou_player_guide_switch;
        boolean z8 = festival_skin_switch;
        SkinConfig skinConfig = skin_cfg;
        boolean z9 = autoplay_voice_switch;
        boolean z10 = advert_cmp_pop_switch;
        boolean z11 = adv_unlock_btn_retain_switch;
        boolean z12 = exchange_switch;
        String str = adult_remain_text;
        String str2 = scary_pop_text;
        List list = cdn_dispatch;
        boolean z13 = dynamic_domain_switch;
        boolean z14 = volcengine_apm_switch;
        boolean z15 = touch_impact_switch;
        int i3 = rewards_guide_limit_count;
        boolean z16 = applovin_switch;
        PictureInPictureConfig pictureInPictureConfig = pip_config;
        AdRemoteConfig adRemoteConfig = adConf;
        Boolean bool = log_manager_switch;
        boolean z17 = subscribed_toast_switch;
        boolean z18 = vip_iaa_show;
        String str3 = pre_ad_url;
        boolean z19 = tiktok_login_switch;
        boolean z20 = is_emulator_switch;
        String str4 = country_code;
        boolean z21 = first_guid_switch;
        int i4 = splash_adv_interval;
        AutoCollectionCfg autoCollectionCfg = auto_collection_cfg;
        boolean z22 = email_login_switch;
        String str5 = third_pay_web_url;
        String str6 = payment_protection_url;
        Long l = show_player_book_detail_time;
        boolean z23 = push_full_intent_switch;
        boolean z24 = horizontal_screen_switch;
        UgcCreatorPermanentConfig ugcCreatorPermanentConfig = ugcCreatorPermanentCfg;
        boolean z25 = adjoe_switch;
        SubtitleFontsConfig subtitleFontsConfig = vtt_font;
        Boolean bool2 = push_trace_question_switch;
        int i5 = workmanager_loop_minute;
        DeepLinkConfig deepLinkConfig2 = deepLinkConfig;
        Boolean bool3 = play_success_opt_switch;
        OtpPhoneLoginConfig otpPhoneLoginConfig = otpPhoneLogin;
        NegativeFeedBackInfo negativeFeedBackInfo = bookFeedbackInfo;
        boolean z26 = report_new_switch;
        boolean z27 = close_android_front_service;
        Boolean bool4 = email_bind_old_switch;
        String str7 = iconUrl;
        LogoShowConfig logoShowConfig = logoShow;
        Boolean bool5 = dev38_http3_enable;
        Boolean bool6 = ali_ipa_sdk_init;
        List list2 = remindPosition;
        EmailBindTaskConfig emailBindTaskConfig = email_bind_task_cfg;
        String str8 = multifunction_card_audio_url;
        Boolean bool7 = imgMonitorSwitch;
        Boolean bool8 = imgCompressionSwitch;
        int i6 = personalImgRate;
        Boolean bool9 = dev405_network_quality;
        int i7 = ad_play_min_time;
        Boolean bool10 = dev42_5_cdn_info_report_switch;
        Boolean bool11 = dev425_com_switch;
        Boolean bool12 = need_upload_log;
        Boolean bool13 = report_code_execution_time;
        Boolean bool14 = welfare_monitor_switch;
        boolean z28 = snackbar_toast_switch;
        Boolean bool15 = dev_sp_work_switch;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -2137015215:
                        if (strNextName.equals("all_product")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList<>();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    JsonToken jsonTokenPeek = jsonReader.peek();
                                    int i8 = jsonTokenPeek == null ? -1 : g4a.$EnumSwitchMapping$0[jsonTokenPeek.ordinal()];
                                    if (i8 == 1) {
                                        jsonReader.nextNull();
                                        Unit unit = Unit.a;
                                    } else if (i8 != 3) {
                                        String str9 = (String) d().read2(jsonReader);
                                        if (str9 != null) {
                                            arrayList.add(str9);
                                        }
                                    } else {
                                        arrayList.add(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit2 = Unit.a;
                            arrayList5 = arrayList;
                        }
                        break;
                    case -2056905079:
                        if (strNextName.equals("is_emulator_switch")) {
                            JsonToken jsonTokenPeek2 = jsonReader.peek();
                            i2 = jsonTokenPeek2 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek2.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit3 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool16 = (Boolean) a().read2(jsonReader);
                                    if (bool16 != null) {
                                        zNextBoolean = bool16.booleanValue();
                                        Unit unit4 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean = jsonReader.nextBoolean();
                                    Unit unit5 = Unit.a;
                                }
                                z20 = zNextBoolean;
                            }
                            break;
                        }
                        break;
                    case -2030587681:
                        if (strNextName.equals("vpn_switch")) {
                            JsonToken jsonTokenPeek3 = jsonReader.peek();
                            i2 = jsonTokenPeek3 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek3.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit6 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool17 = (Boolean) a().read2(jsonReader);
                                    if (bool17 != null) {
                                        zNextBoolean2 = bool17.booleanValue();
                                        Unit unit7 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean2 = jsonReader.nextBoolean();
                                    Unit unit8 = Unit.a;
                                }
                                z6 = zNextBoolean2;
                            }
                            break;
                        }
                        break;
                    case -2027541918:
                        if (strNextName.equals("payment_protection_url")) {
                            JsonToken jsonTokenPeek4 = jsonReader.peek();
                            i2 = jsonTokenPeek4 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek4.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit9 = Unit.a;
                                str6 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString = (String) d().read2(jsonReader);
                                    Unit unit10 = Unit.a;
                                } else {
                                    strNextString = jsonReader.nextString();
                                    Unit unit11 = Unit.a;
                                }
                                str6 = strNextString;
                            }
                        }
                        break;
                    case -2003395124:
                        if (strNextName.equals("welfare_monitor_switch")) {
                            JsonToken jsonTokenPeek5 = jsonReader.peek();
                            i2 = jsonTokenPeek5 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek5.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit12 = Unit.a;
                                bool14 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf = (Boolean) a().read2(jsonReader);
                                    Unit unit13 = Unit.a;
                                } else {
                                    boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit14 = Unit.a;
                                }
                                bool14 = boolValueOf;
                            }
                        }
                        break;
                    case -1980522643:
                        if (strNextName.equals(CampaignEx.JSON_KEY_DEEP_LINK_URL)) {
                            DeepLinkConfig deepLinkConfig3 = (DeepLinkConfig) this.k.read2(jsonReader);
                            Unit unit15 = Unit.a;
                            deepLinkConfig2 = deepLinkConfig3;
                        }
                        break;
                    case -1972536365:
                        if (strNextName.equals("auto_collection_cfg")) {
                            AutoCollectionCfg autoCollectionCfg2 = (AutoCollectionCfg) this.f4692h.read2(jsonReader);
                            Unit unit16 = Unit.a;
                            autoCollectionCfg = autoCollectionCfg2;
                        }
                        break;
                    case -1904797534:
                        if (strNextName.equals("scary_pop_text")) {
                            JsonToken jsonTokenPeek6 = jsonReader.peek();
                            i2 = jsonTokenPeek6 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek6.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit17 = Unit.a;
                            } else {
                                if (i2 != 3) {
                                    strNextString2 = (String) d().read2(jsonReader);
                                    if (strNextString2 != null) {
                                        Unit unit18 = Unit.a;
                                    }
                                } else {
                                    strNextString2 = jsonReader.nextString();
                                    strNextString2.getClass();
                                    Unit unit19 = Unit.a;
                                }
                                str2 = strNextString2;
                            }
                            break;
                        }
                        break;
                    case -1866142167:
                        if (strNextName.equals("ad_play_min_time")) {
                            JsonToken jsonTokenPeek7 = jsonReader.peek();
                            i2 = jsonTokenPeek7 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek7.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit20 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Integer num = (Integer) b().read2(jsonReader);
                                    if (num != null) {
                                        iNextInt = num.intValue();
                                        Unit unit21 = Unit.a;
                                    }
                                } else {
                                    iNextInt = jsonReader.nextInt();
                                    Unit unit22 = Unit.a;
                                }
                                i7 = iNextInt;
                            }
                            break;
                        }
                        break;
                    case -1862438401:
                        if (strNextName.equals("auto_unlock_switch")) {
                            JsonToken jsonTokenPeek8 = jsonReader.peek();
                            i2 = jsonTokenPeek8 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek8.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit23 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool18 = (Boolean) a().read2(jsonReader);
                                    if (bool18 != null) {
                                        zNextBoolean3 = bool18.booleanValue();
                                        Unit unit24 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean3 = jsonReader.nextBoolean();
                                    Unit unit25 = Unit.a;
                                }
                                z2 = zNextBoolean3;
                            }
                            break;
                        }
                        break;
                    case -1812204932:
                        if (strNextName.equals("dev38_http3_enable")) {
                            JsonToken jsonTokenPeek9 = jsonReader.peek();
                            i2 = jsonTokenPeek9 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek9.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit26 = Unit.a;
                                bool5 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf2 = (Boolean) a().read2(jsonReader);
                                    Unit unit27 = Unit.a;
                                } else {
                                    boolValueOf2 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit28 = Unit.a;
                                }
                                bool5 = boolValueOf2;
                            }
                        }
                        break;
                    case -1786876945:
                        if (strNextName.equals("tiktok_login_switch")) {
                            JsonToken jsonTokenPeek10 = jsonReader.peek();
                            i2 = jsonTokenPeek10 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek10.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit29 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool19 = (Boolean) a().read2(jsonReader);
                                    if (bool19 != null) {
                                        zNextBoolean4 = bool19.booleanValue();
                                        Unit unit30 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean4 = jsonReader.nextBoolean();
                                    Unit unit31 = Unit.a;
                                }
                                z19 = zNextBoolean4;
                            }
                            break;
                        }
                        break;
                    case -1772709861:
                        if (strNextName.equals("adult_remain_text")) {
                            JsonToken jsonTokenPeek11 = jsonReader.peek();
                            i2 = jsonTokenPeek11 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek11.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit32 = Unit.a;
                            } else {
                                if (i2 != 3) {
                                    strNextString3 = (String) d().read2(jsonReader);
                                    if (strNextString3 != null) {
                                        Unit unit33 = Unit.a;
                                    }
                                } else {
                                    strNextString3 = jsonReader.nextString();
                                    strNextString3.getClass();
                                    Unit unit34 = Unit.a;
                                }
                                str = strNextString3;
                            }
                            break;
                        }
                        break;
                    case -1733005654:
                        if (strNextName.equals("dev_sp_work_switch")) {
                            JsonToken jsonTokenPeek12 = jsonReader.peek();
                            i2 = jsonTokenPeek12 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek12.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit35 = Unit.a;
                                bool15 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf3 = (Boolean) a().read2(jsonReader);
                                    Unit unit36 = Unit.a;
                                } else {
                                    boolValueOf3 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit37 = Unit.a;
                                }
                                bool15 = boolValueOf3;
                            }
                        }
                        break;
                    case -1696775220:
                        if (strNextName.equals("workmanager_loop_minute")) {
                            JsonToken jsonTokenPeek13 = jsonReader.peek();
                            i2 = jsonTokenPeek13 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek13.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit38 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Integer num2 = (Integer) b().read2(jsonReader);
                                    if (num2 != null) {
                                        iNextInt2 = num2.intValue();
                                        Unit unit39 = Unit.a;
                                    }
                                } else {
                                    iNextInt2 = jsonReader.nextInt();
                                    Unit unit40 = Unit.a;
                                }
                                i5 = iNextInt2;
                            }
                            break;
                        }
                        break;
                    case -1618690047:
                        if (strNextName.equals("show_player_book_detail_time")) {
                            JsonToken jsonTokenPeek14 = jsonReader.peek();
                            i2 = jsonTokenPeek14 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek14.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit41 = Unit.a;
                                l = null;
                            } else {
                                if (i2 != 4) {
                                    lValueOf = (Long) c().read2(jsonReader);
                                    Unit unit42 = Unit.a;
                                } else {
                                    lValueOf = Long.valueOf(jsonReader.nextLong());
                                    Unit unit43 = Unit.a;
                                }
                                l = lValueOf;
                            }
                        }
                        break;
                    case -1613493646:
                        if (strNextName.equals("auto_unlock_entrance_switch")) {
                            JsonToken jsonTokenPeek15 = jsonReader.peek();
                            i2 = jsonTokenPeek15 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek15.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit44 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool20 = (Boolean) a().read2(jsonReader);
                                    if (bool20 != null) {
                                        zNextBoolean5 = bool20.booleanValue();
                                        Unit unit45 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean5 = jsonReader.nextBoolean();
                                    Unit unit46 = Unit.a;
                                }
                                z3 = zNextBoolean5;
                            }
                            break;
                        }
                        break;
                    case -1560436463:
                        if (strNextName.equals("logo_show")) {
                            LogoShowConfig logoShowConfig2 = (LogoShowConfig) this.n.read2(jsonReader);
                            Unit unit47 = Unit.a;
                            logoShowConfig = logoShowConfig2;
                        }
                        break;
                    case -1555022522:
                        if (strNextName.equals("advert_cmp_pop_switch")) {
                            JsonToken jsonTokenPeek16 = jsonReader.peek();
                            i2 = jsonTokenPeek16 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek16.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit48 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool21 = (Boolean) a().read2(jsonReader);
                                    if (bool21 != null) {
                                        zNextBoolean6 = bool21.booleanValue();
                                        Unit unit49 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean6 = jsonReader.nextBoolean();
                                    Unit unit50 = Unit.a;
                                }
                                z10 = zNextBoolean6;
                            }
                            break;
                        }
                        break;
                    case -1531791665:
                        if (strNextName.equals("dev425_com_switch")) {
                            JsonToken jsonTokenPeek17 = jsonReader.peek();
                            i2 = jsonTokenPeek17 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek17.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit51 = Unit.a;
                                bool11 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf4 = (Boolean) a().read2(jsonReader);
                                    Unit unit52 = Unit.a;
                                } else {
                                    boolValueOf4 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit53 = Unit.a;
                                }
                                bool11 = boolValueOf4;
                            }
                        }
                        break;
                    case -1518701192:
                        if (strNextName.equals("vtt_font")) {
                            SubtitleFontsConfig subtitleFontsConfig2 = (SubtitleFontsConfig) this.j.read2(jsonReader);
                            Unit unit54 = Unit.a;
                            subtitleFontsConfig = subtitleFontsConfig2;
                        }
                        break;
                    case -1423481369:
                        if (strNextName.equals("adConf")) {
                            AdRemoteConfig adRemoteConfig2 = (AdRemoteConfig) this.g.read2(jsonReader);
                            Unit unit55 = Unit.a;
                            adRemoteConfig = adRemoteConfig2;
                        }
                        break;
                    case -1374427284:
                        if (strNextName.equals("foryou_player_guide_switch")) {
                            WatchFullInfo watchFullInfo2 = (WatchFullInfo) this.c.read2(jsonReader);
                            Unit unit56 = Unit.a;
                            watchFullInfo = watchFullInfo2;
                        }
                        break;
                    case -1344054288:
                        if (strNextName.equals("become_author_switch")) {
                            JsonToken jsonTokenPeek18 = jsonReader.peek();
                            i2 = jsonTokenPeek18 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek18.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit57 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool22 = (Boolean) a().read2(jsonReader);
                                    if (bool22 != null) {
                                        zNextBoolean7 = bool22.booleanValue();
                                        Unit unit58 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean7 = jsonReader.nextBoolean();
                                    Unit unit59 = Unit.a;
                                }
                                z4 = zNextBoolean7;
                            }
                            break;
                        }
                        break;
                    case -1303636555:
                        if (strNextName.equals("img_monitor_switch")) {
                            JsonToken jsonTokenPeek19 = jsonReader.peek();
                            i2 = jsonTokenPeek19 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek19.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit60 = Unit.a;
                                bool7 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf5 = (Boolean) a().read2(jsonReader);
                                    Unit unit61 = Unit.a;
                                } else {
                                    boolValueOf5 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit62 = Unit.a;
                                }
                                bool7 = boolValueOf5;
                            }
                        }
                        break;
                    case -1224420685:
                        if (strNextName.equals("dev405_network_quality")) {
                            JsonToken jsonTokenPeek20 = jsonReader.peek();
                            i2 = jsonTokenPeek20 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek20.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit63 = Unit.a;
                                bool9 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf6 = (Boolean) a().read2(jsonReader);
                                    Unit unit64 = Unit.a;
                                } else {
                                    boolValueOf6 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit65 = Unit.a;
                                }
                                bool9 = boolValueOf6;
                            }
                        }
                        break;
                    case -1208464742:
                        if (strNextName.equals("delete_account_switch")) {
                            DeleteAccoutInfo deleteAccoutInfo2 = (DeleteAccoutInfo) this.b.read2(jsonReader);
                            Unit unit66 = Unit.a;
                            deleteAccoutInfo = deleteAccoutInfo2;
                        }
                        break;
                    case -1130466719:
                        if (strNextName.equals("log_manager_switch")) {
                            JsonToken jsonTokenPeek21 = jsonReader.peek();
                            i2 = jsonTokenPeek21 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek21.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit67 = Unit.a;
                                bool = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf7 = (Boolean) a().read2(jsonReader);
                                    Unit unit68 = Unit.a;
                                } else {
                                    boolValueOf7 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit69 = Unit.a;
                                }
                                bool = boolValueOf7;
                            }
                        }
                        break;
                    case -1077530228:
                        if (strNextName.equals("horizontal_screen_switch")) {
                            JsonToken jsonTokenPeek22 = jsonReader.peek();
                            i2 = jsonTokenPeek22 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek22.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit70 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool23 = (Boolean) a().read2(jsonReader);
                                    if (bool23 != null) {
                                        zNextBoolean8 = bool23.booleanValue();
                                        Unit unit71 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean8 = jsonReader.nextBoolean();
                                    Unit unit72 = Unit.a;
                                }
                                z24 = zNextBoolean8;
                            }
                            break;
                        }
                        break;
                    case -772283653:
                        if (strNextName.equals("personal_img_rate")) {
                            JsonToken jsonTokenPeek23 = jsonReader.peek();
                            i2 = jsonTokenPeek23 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek23.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit73 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Integer num3 = (Integer) b().read2(jsonReader);
                                    if (num3 != null) {
                                        iNextInt3 = num3.intValue();
                                        Unit unit74 = Unit.a;
                                    }
                                } else {
                                    iNextInt3 = jsonReader.nextInt();
                                    Unit unit75 = Unit.a;
                                }
                                i6 = iNextInt3;
                            }
                            break;
                        }
                        break;
                    case -737588055:
                        if (strNextName.equals(CampaignEx.JSON_KEY_ICON_URL)) {
                            JsonToken jsonTokenPeek24 = jsonReader.peek();
                            i2 = jsonTokenPeek24 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek24.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit76 = Unit.a;
                                str7 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString4 = (String) d().read2(jsonReader);
                                    Unit unit77 = Unit.a;
                                } else {
                                    strNextString4 = jsonReader.nextString();
                                    Unit unit78 = Unit.a;
                                }
                                str7 = strNextString4;
                            }
                        }
                        break;
                    case -733802968:
                        if (strNextName.equals("dev43_delay_player")) {
                            JsonToken jsonTokenPeek25 = jsonReader.peek();
                            i2 = jsonTokenPeek25 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek25.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit79 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool24 = (Boolean) a().read2(jsonReader);
                                    if (bool24 != null) {
                                        zNextBoolean9 = bool24.booleanValue();
                                        Unit unit80 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean9 = jsonReader.nextBoolean();
                                    Unit unit81 = Unit.a;
                                }
                                z = zNextBoolean9;
                            }
                            break;
                        }
                        break;
                    case -725304043:
                        if (strNextName.equals("vip_iaa_show")) {
                            JsonToken jsonTokenPeek26 = jsonReader.peek();
                            i2 = jsonTokenPeek26 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek26.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit82 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool25 = (Boolean) a().read2(jsonReader);
                                    if (bool25 != null) {
                                        zNextBoolean10 = bool25.booleanValue();
                                        Unit unit83 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean10 = jsonReader.nextBoolean();
                                    Unit unit84 = Unit.a;
                                }
                                z18 = zNextBoolean10;
                            }
                            break;
                        }
                        break;
                    case -560479995:
                        if (strNextName.equals("multifunction_card_audio_url")) {
                            JsonToken jsonTokenPeek27 = jsonReader.peek();
                            i2 = jsonTokenPeek27 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek27.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit85 = Unit.a;
                                str8 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString5 = (String) d().read2(jsonReader);
                                    Unit unit86 = Unit.a;
                                } else {
                                    strNextString5 = jsonReader.nextString();
                                    Unit unit87 = Unit.a;
                                }
                                str8 = strNextString5;
                            }
                        }
                        break;
                    case -541622211:
                        if (strNextName.equals("autoplay_voice_switch")) {
                            JsonToken jsonTokenPeek28 = jsonReader.peek();
                            i2 = jsonTokenPeek28 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek28.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit88 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool26 = (Boolean) a().read2(jsonReader);
                                    if (bool26 != null) {
                                        zNextBoolean11 = bool26.booleanValue();
                                        Unit unit89 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean11 = jsonReader.nextBoolean();
                                    Unit unit90 = Unit.a;
                                }
                                z9 = zNextBoolean11;
                            }
                            break;
                        }
                        break;
                    case -473759530:
                        if (strNextName.equals("dev42_5_cdn_info_report_switch")) {
                            JsonToken jsonTokenPeek29 = jsonReader.peek();
                            i2 = jsonTokenPeek29 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek29.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit91 = Unit.a;
                                bool10 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf8 = (Boolean) a().read2(jsonReader);
                                    Unit unit92 = Unit.a;
                                } else {
                                    boolValueOf8 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit93 = Unit.a;
                                }
                                bool10 = boolValueOf8;
                            }
                        }
                        break;
                    case -360969926:
                        if (strNextName.equals("player_grade_switch")) {
                            JsonToken jsonTokenPeek30 = jsonReader.peek();
                            i2 = jsonTokenPeek30 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek30.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit94 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool27 = (Boolean) a().read2(jsonReader);
                                    if (bool27 != null) {
                                        zNextBoolean12 = bool27.booleanValue();
                                        Unit unit95 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean12 = jsonReader.nextBoolean();
                                    Unit unit96 = Unit.a;
                                }
                                z7 = zNextBoolean12;
                            }
                            break;
                        }
                        break;
                    case -335749898:
                        if (strNextName.equals("adjoe_switch")) {
                            JsonToken jsonTokenPeek31 = jsonReader.peek();
                            i2 = jsonTokenPeek31 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek31.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit97 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool28 = (Boolean) a().read2(jsonReader);
                                    if (bool28 != null) {
                                        zNextBoolean13 = bool28.booleanValue();
                                        Unit unit98 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean13 = jsonReader.nextBoolean();
                                    Unit unit99 = Unit.a;
                                }
                                z25 = zNextBoolean13;
                            }
                            break;
                        }
                        break;
                    case -159269668:
                        if (strNextName.equals("adv_unlock_btn_retain_switch")) {
                            JsonToken jsonTokenPeek32 = jsonReader.peek();
                            i2 = jsonTokenPeek32 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek32.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit100 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool29 = (Boolean) a().read2(jsonReader);
                                    if (bool29 != null) {
                                        zNextBoolean14 = bool29.booleanValue();
                                        Unit unit101 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean14 = jsonReader.nextBoolean();
                                    Unit unit102 = Unit.a;
                                }
                                z11 = zNextBoolean14;
                            }
                            break;
                        }
                        break;
                    case -126568919:
                        if (strNextName.equals("img_compression_switch")) {
                            JsonToken jsonTokenPeek33 = jsonReader.peek();
                            i2 = jsonTokenPeek33 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek33.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit103 = Unit.a;
                                bool8 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf9 = (Boolean) a().read2(jsonReader);
                                    Unit unit104 = Unit.a;
                                } else {
                                    boolValueOf9 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit105 = Unit.a;
                                }
                                bool8 = boolValueOf9;
                            }
                        }
                        break;
                    case -63166323:
                        if (strNextName.equals("email_login_switch")) {
                            JsonToken jsonTokenPeek34 = jsonReader.peek();
                            i2 = jsonTokenPeek34 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek34.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit106 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool30 = (Boolean) a().read2(jsonReader);
                                    if (bool30 != null) {
                                        zNextBoolean15 = bool30.booleanValue();
                                        Unit unit107 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean15 = jsonReader.nextBoolean();
                                    Unit unit108 = Unit.a;
                                }
                                z22 = zNextBoolean15;
                            }
                            break;
                        }
                        break;
                    case 95556367:
                        if (strNextName.equals("dynamic_domain_switch")) {
                            JsonToken jsonTokenPeek35 = jsonReader.peek();
                            i2 = jsonTokenPeek35 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek35.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit109 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool31 = (Boolean) a().read2(jsonReader);
                                    if (bool31 != null) {
                                        zNextBoolean16 = bool31.booleanValue();
                                        Unit unit110 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean16 = jsonReader.nextBoolean();
                                    Unit unit111 = Unit.a;
                                }
                                z13 = zNextBoolean16;
                            }
                            break;
                        }
                        break;
                    case 105163599:
                        if (strNextName.equals("need_upload_log")) {
                            JsonToken jsonTokenPeek36 = jsonReader.peek();
                            i2 = jsonTokenPeek36 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek36.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit112 = Unit.a;
                                bool12 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf10 = (Boolean) a().read2(jsonReader);
                                    Unit unit113 = Unit.a;
                                } else {
                                    boolValueOf10 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit114 = Unit.a;
                                }
                                bool12 = boolValueOf10;
                            }
                        }
                        break;
                    case 189089094:
                        if (strNextName.equals("snackbar_toast_switch")) {
                            JsonToken jsonTokenPeek37 = jsonReader.peek();
                            i2 = jsonTokenPeek37 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek37.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit115 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool32 = (Boolean) a().read2(jsonReader);
                                    if (bool32 != null) {
                                        zNextBoolean17 = bool32.booleanValue();
                                        Unit unit116 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean17 = jsonReader.nextBoolean();
                                    Unit unit117 = Unit.a;
                                }
                                z28 = zNextBoolean17;
                            }
                            break;
                        }
                        break;
                    case 377893905:
                        if (strNextName.equals("subscribed_toast_switch")) {
                            JsonToken jsonTokenPeek38 = jsonReader.peek();
                            i2 = jsonTokenPeek38 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek38.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit118 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool33 = (Boolean) a().read2(jsonReader);
                                    if (bool33 != null) {
                                        zNextBoolean18 = bool33.booleanValue();
                                        Unit unit119 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean18 = jsonReader.nextBoolean();
                                    Unit unit120 = Unit.a;
                                }
                                z17 = zNextBoolean18;
                            }
                            break;
                        }
                        break;
                    case 575506029:
                        if (strNextName.equals("rewards_guide_limit_count")) {
                            JsonToken jsonTokenPeek39 = jsonReader.peek();
                            i2 = jsonTokenPeek39 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek39.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit121 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Integer num4 = (Integer) b().read2(jsonReader);
                                    if (num4 != null) {
                                        iNextInt4 = num4.intValue();
                                        Unit unit122 = Unit.a;
                                    }
                                } else {
                                    iNextInt4 = jsonReader.nextInt();
                                    Unit unit123 = Unit.a;
                                }
                                i3 = iNextInt4;
                            }
                            break;
                        }
                        break;
                    case 576686288:
                        if (strNextName.equals("exchange_switch")) {
                            JsonToken jsonTokenPeek40 = jsonReader.peek();
                            i2 = jsonTokenPeek40 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek40.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit124 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool34 = (Boolean) a().read2(jsonReader);
                                    if (bool34 != null) {
                                        zNextBoolean19 = bool34.booleanValue();
                                        Unit unit125 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean19 = jsonReader.nextBoolean();
                                    Unit unit126 = Unit.a;
                                }
                                z12 = zNextBoolean19;
                            }
                            break;
                        }
                        break;
                    case 604970731:
                        if (strNextName.equals("email_bind_old_switch")) {
                            JsonToken jsonTokenPeek41 = jsonReader.peek();
                            i2 = jsonTokenPeek41 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek41.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit127 = Unit.a;
                                bool4 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf11 = (Boolean) a().read2(jsonReader);
                                    Unit unit128 = Unit.a;
                                } else {
                                    boolValueOf11 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit129 = Unit.a;
                                }
                                bool4 = boolValueOf11;
                            }
                        }
                        break;
                    case 622181359:
                        if (strNextName.equals("festival_skin_switch")) {
                            JsonToken jsonTokenPeek42 = jsonReader.peek();
                            i2 = jsonTokenPeek42 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek42.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit130 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool35 = (Boolean) a().read2(jsonReader);
                                    if (bool35 != null) {
                                        zNextBoolean20 = bool35.booleanValue();
                                        Unit unit131 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean20 = jsonReader.nextBoolean();
                                    Unit unit132 = Unit.a;
                                }
                                z8 = zNextBoolean20;
                            }
                            break;
                        }
                        break;
                    case 789959791:
                        if (strNextName.equals("pre_ad_url")) {
                            JsonToken jsonTokenPeek43 = jsonReader.peek();
                            i2 = jsonTokenPeek43 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek43.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit133 = Unit.a;
                                str3 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString6 = (String) d().read2(jsonReader);
                                    Unit unit134 = Unit.a;
                                } else {
                                    strNextString6 = jsonReader.nextString();
                                    Unit unit135 = Unit.a;
                                }
                                str3 = strNextString6;
                            }
                        }
                        break;
                    case 796791527:
                        if (strNextName.equals("play_success_opt_switch")) {
                            JsonToken jsonTokenPeek44 = jsonReader.peek();
                            i2 = jsonTokenPeek44 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek44.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit136 = Unit.a;
                                bool3 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf12 = (Boolean) a().read2(jsonReader);
                                    Unit unit137 = Unit.a;
                                } else {
                                    boolValueOf12 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit138 = Unit.a;
                                }
                                bool3 = boolValueOf12;
                            }
                        }
                        break;
                    case 821418060:
                        if (strNextName.equals("cdn_dispatch")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList2 = null;
                            } else {
                                arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    CdnInfo cdnInfo = (CdnInfo) this.e.read2(jsonReader);
                                    if (cdnInfo != null) {
                                        arrayList2.add(cdnInfo);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit139 = Unit.a;
                            list = arrayList2;
                        }
                        break;
                    case 1036253339:
                        if (strNextName.equals("report_code_execution_time")) {
                            JsonToken jsonTokenPeek45 = jsonReader.peek();
                            i2 = jsonTokenPeek45 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek45.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit140 = Unit.a;
                                bool13 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf13 = (Boolean) a().read2(jsonReader);
                                    Unit unit141 = Unit.a;
                                } else {
                                    boolValueOf13 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit142 = Unit.a;
                                }
                                bool13 = boolValueOf13;
                            }
                        }
                        break;
                    case 1137911445:
                        if (strNextName.equals("third_pay_web_url")) {
                            JsonToken jsonTokenPeek46 = jsonReader.peek();
                            i2 = jsonTokenPeek46 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek46.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit143 = Unit.a;
                                str5 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString7 = (String) d().read2(jsonReader);
                                    Unit unit144 = Unit.a;
                                } else {
                                    strNextString7 = jsonReader.nextString();
                                    Unit unit145 = Unit.a;
                                }
                                str5 = strNextString7;
                            }
                        }
                        break;
                    case 1194648012:
                        if (strNextName.equals("push_full_intent_switch")) {
                            JsonToken jsonTokenPeek47 = jsonReader.peek();
                            i2 = jsonTokenPeek47 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek47.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit146 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool36 = (Boolean) a().read2(jsonReader);
                                    if (bool36 != null) {
                                        zNextBoolean21 = bool36.booleanValue();
                                        Unit unit147 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean21 = jsonReader.nextBoolean();
                                    Unit unit148 = Unit.a;
                                }
                                z23 = zNextBoolean21;
                            }
                            break;
                        }
                        break;
                    case 1208358939:
                        if (strNextName.equals("book_feedback")) {
                            NegativeFeedBackInfo negativeFeedBackInfo2 = (NegativeFeedBackInfo) this.m.read2(jsonReader);
                            Unit unit149 = Unit.a;
                            negativeFeedBackInfo = negativeFeedBackInfo2;
                        }
                        break;
                    case 1215350606:
                        if (strNextName.equals("push_trace_question_switch")) {
                            JsonToken jsonTokenPeek48 = jsonReader.peek();
                            i2 = jsonTokenPeek48 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek48.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit150 = Unit.a;
                                bool2 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf14 = (Boolean) a().read2(jsonReader);
                                    Unit unit151 = Unit.a;
                                } else {
                                    boolValueOf14 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit152 = Unit.a;
                                }
                                bool2 = boolValueOf14;
                            }
                        }
                        break;
                    case 1235491672:
                        if (strNextName.equals("ads_free_switch")) {
                            JsonToken jsonTokenPeek49 = jsonReader.peek();
                            i2 = jsonTokenPeek49 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek49.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit153 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool37 = (Boolean) a().read2(jsonReader);
                                    if (bool37 != null) {
                                        zNextBoolean22 = bool37.booleanValue();
                                        Unit unit154 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean22 = jsonReader.nextBoolean();
                                    Unit unit155 = Unit.a;
                                }
                                z5 = zNextBoolean22;
                            }
                            break;
                        }
                        break;
                    case 1236692638:
                        if (strNextName.equals("report_new_switch")) {
                            JsonToken jsonTokenPeek50 = jsonReader.peek();
                            i2 = jsonTokenPeek50 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek50.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit156 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool38 = (Boolean) a().read2(jsonReader);
                                    if (bool38 != null) {
                                        zNextBoolean23 = bool38.booleanValue();
                                        Unit unit157 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean23 = jsonReader.nextBoolean();
                                    Unit unit158 = Unit.a;
                                }
                                z26 = zNextBoolean23;
                            }
                            break;
                        }
                        break;
                    case 1481071862:
                        if (strNextName.equals("country_code")) {
                            JsonToken jsonTokenPeek51 = jsonReader.peek();
                            i2 = jsonTokenPeek51 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek51.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit159 = Unit.a;
                                str4 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString8 = (String) d().read2(jsonReader);
                                    Unit unit160 = Unit.a;
                                } else {
                                    strNextString8 = jsonReader.nextString();
                                    Unit unit161 = Unit.a;
                                }
                                str4 = strNextString8;
                            }
                        }
                        break;
                    case 1481304644:
                        if (strNextName.equals("otp_phone_login")) {
                            OtpPhoneLoginConfig otpPhoneLoginConfig2 = (OtpPhoneLoginConfig) this.l.read2(jsonReader);
                            Unit unit162 = Unit.a;
                            otpPhoneLoginConfig = otpPhoneLoginConfig2;
                        }
                        break;
                    case 1517966761:
                        if (strNextName.equals("splash_adv_interval")) {
                            JsonToken jsonTokenPeek52 = jsonReader.peek();
                            i2 = jsonTokenPeek52 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek52.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit163 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Integer num5 = (Integer) b().read2(jsonReader);
                                    if (num5 != null) {
                                        iNextInt5 = num5.intValue();
                                        Unit unit164 = Unit.a;
                                    }
                                } else {
                                    iNextInt5 = jsonReader.nextInt();
                                    Unit unit165 = Unit.a;
                                }
                                i4 = iNextInt5;
                            }
                            break;
                        }
                        break;
                    case 1707328722:
                        if (strNextName.equals("ugc_creator_permanent_cfg")) {
                            UgcCreatorPermanentConfig ugcCreatorPermanentConfig2 = (UgcCreatorPermanentConfig) this.f4693i.read2(jsonReader);
                            Unit unit166 = Unit.a;
                            ugcCreatorPermanentConfig = ugcCreatorPermanentConfig2;
                        }
                        break;
                    case 1768449786:
                        if (strNextName.equals("subscribe_product")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList3 = null;
                            } else {
                                arrayList3 = new ArrayList<>();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    JsonToken jsonTokenPeek53 = jsonReader.peek();
                                    int i9 = jsonTokenPeek53 == null ? -1 : g4a.$EnumSwitchMapping$0[jsonTokenPeek53.ordinal()];
                                    if (i9 == 1) {
                                        jsonReader.nextNull();
                                        Unit unit167 = Unit.a;
                                    } else if (i9 != 3) {
                                        String str10 = (String) d().read2(jsonReader);
                                        if (str10 != null) {
                                            arrayList3.add(str10);
                                        }
                                    } else {
                                        arrayList3.add(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit168 = Unit.a;
                            arrayList6 = arrayList3;
                        }
                        break;
                    case 1815856802:
                        if (strNextName.equals("volcengine_apm_switch")) {
                            JsonToken jsonTokenPeek54 = jsonReader.peek();
                            i2 = jsonTokenPeek54 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek54.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit169 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool39 = (Boolean) a().read2(jsonReader);
                                    if (bool39 != null) {
                                        zNextBoolean24 = bool39.booleanValue();
                                        Unit unit170 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean24 = jsonReader.nextBoolean();
                                    Unit unit171 = Unit.a;
                                }
                                z14 = zNextBoolean24;
                            }
                            break;
                        }
                        break;
                    case 1832878536:
                        if (strNextName.equals("close_android_front_service")) {
                            JsonToken jsonTokenPeek55 = jsonReader.peek();
                            i2 = jsonTokenPeek55 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek55.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit172 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool40 = (Boolean) a().read2(jsonReader);
                                    if (bool40 != null) {
                                        zNextBoolean25 = bool40.booleanValue();
                                        Unit unit173 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean25 = jsonReader.nextBoolean();
                                    Unit unit174 = Unit.a;
                                }
                                z27 = zNextBoolean25;
                            }
                            break;
                        }
                        break;
                    case 1858682659:
                        if (strNextName.equals("remind_position")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList4 = null;
                            } else {
                                arrayList4 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    JsonToken jsonTokenPeek56 = jsonReader.peek();
                                    int i10 = jsonTokenPeek56 == null ? -1 : g4a.$EnumSwitchMapping$0[jsonTokenPeek56.ordinal()];
                                    if (i10 == 1) {
                                        jsonReader.nextNull();
                                        Unit unit175 = Unit.a;
                                    } else if (i10 != 4) {
                                        Integer num6 = (Integer) b().read2(jsonReader);
                                        if (num6 != null) {
                                            arrayList4.add(Integer.valueOf(num6.intValue()));
                                        }
                                    } else {
                                        arrayList4.add(Integer.valueOf(jsonReader.nextInt()));
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit176 = Unit.a;
                            list2 = arrayList4;
                        }
                        break;
                    case 1865157275:
                        if (strNextName.equals("first_guid_switch")) {
                            JsonToken jsonTokenPeek57 = jsonReader.peek();
                            i2 = jsonTokenPeek57 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek57.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit177 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool41 = (Boolean) a().read2(jsonReader);
                                    if (bool41 != null) {
                                        zNextBoolean26 = bool41.booleanValue();
                                        Unit unit178 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean26 = jsonReader.nextBoolean();
                                    Unit unit179 = Unit.a;
                                }
                                z21 = zNextBoolean26;
                            }
                            break;
                        }
                        break;
                    case 1868019977:
                        if (strNextName.equals("email_bind_task_cfg")) {
                            EmailBindTaskConfig emailBindTaskConfig2 = (EmailBindTaskConfig) this.o.read2(jsonReader);
                            Unit unit180 = Unit.a;
                            emailBindTaskConfig = emailBindTaskConfig2;
                        }
                        break;
                    case 1936074474:
                        if (strNextName.equals("pip_config")) {
                            PictureInPictureConfig pictureInPictureConfig2 = (PictureInPictureConfig) this.f.read2(jsonReader);
                            Unit unit181 = Unit.a;
                            pictureInPictureConfig = pictureInPictureConfig2;
                        }
                        break;
                    case 2024410491:
                        if (strNextName.equals("ali_ipa_sdk_init")) {
                            JsonToken jsonTokenPeek58 = jsonReader.peek();
                            i2 = jsonTokenPeek58 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek58.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit182 = Unit.a;
                                bool6 = null;
                            } else {
                                if (i2 != 2) {
                                    boolValueOf15 = (Boolean) a().read2(jsonReader);
                                    Unit unit183 = Unit.a;
                                } else {
                                    boolValueOf15 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit184 = Unit.a;
                                }
                                bool6 = boolValueOf15;
                            }
                        }
                        break;
                    case 2065675085:
                        if (strNextName.equals("touch_impact_switch")) {
                            JsonToken jsonTokenPeek59 = jsonReader.peek();
                            i2 = jsonTokenPeek59 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek59.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit185 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool42 = (Boolean) a().read2(jsonReader);
                                    if (bool42 != null) {
                                        zNextBoolean27 = bool42.booleanValue();
                                        Unit unit186 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean27 = jsonReader.nextBoolean();
                                    Unit unit187 = Unit.a;
                                }
                                z15 = zNextBoolean27;
                            }
                            break;
                        }
                        break;
                    case 2108833340:
                        if (strNextName.equals("applovin_switch")) {
                            JsonToken jsonTokenPeek60 = jsonReader.peek();
                            i2 = jsonTokenPeek60 != null ? g4a.$EnumSwitchMapping$0[jsonTokenPeek60.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit188 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Boolean bool43 = (Boolean) a().read2(jsonReader);
                                    if (bool43 != null) {
                                        zNextBoolean28 = bool43.booleanValue();
                                        Unit unit189 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean28 = jsonReader.nextBoolean();
                                    Unit unit190 = Unit.a;
                                }
                                z16 = zNextBoolean28;
                            }
                            break;
                        }
                        break;
                    case 2143915682:
                        if (strNextName.equals("skin_cfg")) {
                            SkinConfig skinConfig2 = (SkinConfig) this.d.read2(jsonReader);
                            Unit unit191 = Unit.a;
                            skinConfig = skinConfig2;
                        }
                        break;
                    default:
                        break;
                }
            }
            jsonReader.skipValue();
            Unit unit192 = Unit.a;
        }
        jsonReader.endObject();
        return new SysConfigInfo(z2, z3, arrayList5, arrayList6, z4, z5, z6, z7, deleteAccoutInfo, watchFullInfo, z8, skinConfig, z9, z10, z11, z12, str, str2, list, z13, z14, z15, i3, z16, pictureInPictureConfig, adRemoteConfig, bool, z17, z18, str3, z19, z20, str4, z21, i4, autoCollectionCfg, z22, str5, str6, l, z23, z24, ugcCreatorPermanentConfig, z25, subtitleFontsConfig, bool2, i5, deepLinkConfig2, bool3, otpPhoneLoginConfig, negativeFeedBackInfo, z26, z27, bool4, str7, logoShowConfig, bool5, bool6, list2, emailBindTaskConfig, str8, bool7, bool8, i6, bool9, i7, bool10, bool11, bool12, bool13, bool14, z28, bool15, z);
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        SysConfigInfo sysConfigInfo = (SysConfigInfo) obj;
        jsonWriter.getClass();
        if (sysConfigInfo == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        jsonWriter.name("auto_unlock_switch");
        jsonWriter.value(sysConfigInfo.getAuto_unlock_switch());
        jsonWriter.name("auto_unlock_entrance_switch");
        jsonWriter.value(sysConfigInfo.getAuto_unlock_entrance_switch());
        jsonWriter.name("all_product");
        ArrayList<String> all_product = sysConfigInfo.getAll_product();
        if (all_product == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.beginArray();
            Iterator<String> it = all_product.iterator();
            it.getClass();
            while (it.hasNext()) {
                String next = it.next();
                next.getClass();
                jsonWriter.value(next);
            }
            jsonWriter.endArray();
        }
        jsonWriter.name("subscribe_product");
        ArrayList<String> subscribe_product = sysConfigInfo.getSubscribe_product();
        if (subscribe_product == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.beginArray();
            Iterator<String> it2 = subscribe_product.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                String next2 = it2.next();
                next2.getClass();
                jsonWriter.value(next2);
            }
            jsonWriter.endArray();
        }
        jsonWriter.name("become_author_switch");
        jsonWriter.value(sysConfigInfo.getBecome_author_switch());
        jsonWriter.name("ads_free_switch");
        jsonWriter.value(sysConfigInfo.getAds_free_switch());
        jsonWriter.name("vpn_switch");
        jsonWriter.value(sysConfigInfo.getVpn_switch());
        jsonWriter.name("player_grade_switch");
        jsonWriter.value(sysConfigInfo.getPlayer_grade_switch());
        jsonWriter.name("delete_account_switch");
        this.b.write(jsonWriter, sysConfigInfo.getDelete_account_switch());
        jsonWriter.name("foryou_player_guide_switch");
        this.c.write(jsonWriter, sysConfigInfo.getForyou_player_guide_switch());
        jsonWriter.name("festival_skin_switch");
        jsonWriter.value(sysConfigInfo.getFestival_skin_switch());
        jsonWriter.name("skin_cfg");
        this.d.write(jsonWriter, sysConfigInfo.getSkin_cfg());
        jsonWriter.name("autoplay_voice_switch");
        jsonWriter.value(sysConfigInfo.getAutoplay_voice_switch());
        jsonWriter.name("advert_cmp_pop_switch");
        jsonWriter.value(sysConfigInfo.getAdvert_cmp_pop_switch());
        jsonWriter.name("adv_unlock_btn_retain_switch");
        jsonWriter.value(sysConfigInfo.getAdv_unlock_btn_retain_switch());
        jsonWriter.name("exchange_switch");
        jsonWriter.value(sysConfigInfo.getExchange_switch());
        jsonWriter.name("adult_remain_text");
        jsonWriter.value(sysConfigInfo.getAdult_remain_text());
        jsonWriter.name("scary_pop_text");
        jsonWriter.value(sysConfigInfo.getScary_pop_text());
        jsonWriter.name("cdn_dispatch");
        List<CdnInfo> cdn_dispatch = sysConfigInfo.getCdn_dispatch();
        if (cdn_dispatch == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.beginArray();
            Iterator<CdnInfo> it3 = cdn_dispatch.iterator();
            while (it3.hasNext()) {
                this.e.write(jsonWriter, it3.next());
            }
            jsonWriter.endArray();
        }
        jsonWriter.name("dynamic_domain_switch");
        jsonWriter.value(sysConfigInfo.getDynamic_domain_switch());
        jsonWriter.name("volcengine_apm_switch");
        jsonWriter.value(sysConfigInfo.getVolcengine_apm_switch());
        jsonWriter.name("touch_impact_switch");
        jsonWriter.value(sysConfigInfo.getTouch_impact_switch());
        jsonWriter.name("rewards_guide_limit_count");
        jsonWriter.value(Integer.valueOf(sysConfigInfo.getRewards_guide_limit_count()));
        jsonWriter.name("applovin_switch");
        jsonWriter.value(sysConfigInfo.getApplovin_switch());
        jsonWriter.name("pip_config");
        this.f.write(jsonWriter, sysConfigInfo.getPip_config());
        jsonWriter.name("adConf");
        this.g.write(jsonWriter, sysConfigInfo.getAdConf());
        jsonWriter.name("log_manager_switch");
        jsonWriter.value(sysConfigInfo.getLog_manager_switch());
        jsonWriter.name("subscribed_toast_switch");
        jsonWriter.value(sysConfigInfo.getSubscribed_toast_switch());
        jsonWriter.name("vip_iaa_show");
        jsonWriter.value(sysConfigInfo.getVip_iaa_show());
        jsonWriter.name("pre_ad_url");
        jsonWriter.value(sysConfigInfo.getPre_ad_url());
        jsonWriter.name("tiktok_login_switch");
        jsonWriter.value(sysConfigInfo.getTiktok_login_switch());
        jsonWriter.name("is_emulator_switch");
        jsonWriter.value(sysConfigInfo.getIs_emulator_switch());
        jsonWriter.name("country_code");
        jsonWriter.value(sysConfigInfo.getCountry_code());
        jsonWriter.name("first_guid_switch");
        jsonWriter.value(sysConfigInfo.getFirst_guid_switch());
        jsonWriter.name("splash_adv_interval");
        jsonWriter.value(Integer.valueOf(sysConfigInfo.getSplash_adv_interval()));
        jsonWriter.name("auto_collection_cfg");
        this.f4692h.write(jsonWriter, sysConfigInfo.getAuto_collection_cfg());
        jsonWriter.name("email_login_switch");
        jsonWriter.value(sysConfigInfo.getEmail_login_switch());
        jsonWriter.name("third_pay_web_url");
        jsonWriter.value(sysConfigInfo.getThird_pay_web_url());
        jsonWriter.name("payment_protection_url");
        jsonWriter.value(sysConfigInfo.getPayment_protection_url());
        jsonWriter.name("show_player_book_detail_time");
        jsonWriter.value(sysConfigInfo.getShow_player_book_detail_time());
        jsonWriter.name("push_full_intent_switch");
        jsonWriter.value(sysConfigInfo.getPush_full_intent_switch());
        jsonWriter.name("horizontal_screen_switch");
        jsonWriter.value(sysConfigInfo.getHorizontal_screen_switch());
        jsonWriter.name("ugc_creator_permanent_cfg");
        this.f4693i.write(jsonWriter, sysConfigInfo.getUgcCreatorPermanentCfg());
        jsonWriter.name("adjoe_switch");
        jsonWriter.value(sysConfigInfo.getAdjoe_switch());
        jsonWriter.name("vtt_font");
        this.j.write(jsonWriter, sysConfigInfo.getVtt_font());
        jsonWriter.name("push_trace_question_switch");
        jsonWriter.value(sysConfigInfo.getPush_trace_question_switch());
        jsonWriter.name("workmanager_loop_minute");
        jsonWriter.value(Integer.valueOf(sysConfigInfo.getWorkmanager_loop_minute()));
        jsonWriter.name(CampaignEx.JSON_KEY_DEEP_LINK_URL);
        this.k.write(jsonWriter, sysConfigInfo.getDeepLinkConfig());
        jsonWriter.name("play_success_opt_switch");
        jsonWriter.value(sysConfigInfo.getPlay_success_opt_switch());
        jsonWriter.name("otp_phone_login");
        this.l.write(jsonWriter, sysConfigInfo.getOtpPhoneLogin());
        jsonWriter.name("book_feedback");
        this.m.write(jsonWriter, sysConfigInfo.getBookFeedbackInfo());
        jsonWriter.name("report_new_switch");
        jsonWriter.value(sysConfigInfo.getReport_new_switch());
        jsonWriter.name("close_android_front_service");
        jsonWriter.value(sysConfigInfo.getClose_android_front_service());
        jsonWriter.name("email_bind_old_switch");
        jsonWriter.value(sysConfigInfo.getEmail_bind_old_switch());
        jsonWriter.name(CampaignEx.JSON_KEY_ICON_URL);
        jsonWriter.value(sysConfigInfo.getIconUrl());
        jsonWriter.name("logo_show");
        this.n.write(jsonWriter, sysConfigInfo.getLogoShow());
        jsonWriter.name("dev38_http3_enable");
        jsonWriter.value(sysConfigInfo.getDev38_http3_enable());
        jsonWriter.name("ali_ipa_sdk_init");
        jsonWriter.value(sysConfigInfo.getAli_ipa_sdk_init());
        jsonWriter.name("remind_position");
        List<Integer> remindPosition = sysConfigInfo.getRemindPosition();
        if (remindPosition == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.beginArray();
            Iterator<Integer> it4 = remindPosition.iterator();
            while (it4.hasNext()) {
                jsonWriter.value(Integer.valueOf(it4.next().intValue()));
            }
            jsonWriter.endArray();
        }
        jsonWriter.name("email_bind_task_cfg");
        this.o.write(jsonWriter, sysConfigInfo.getEmail_bind_task_cfg());
        jsonWriter.name("multifunction_card_audio_url");
        jsonWriter.value(sysConfigInfo.getMultifunction_card_audio_url());
        jsonWriter.name("img_monitor_switch");
        jsonWriter.value(sysConfigInfo.getImgMonitorSwitch());
        jsonWriter.name("img_compression_switch");
        jsonWriter.value(sysConfigInfo.getImgCompressionSwitch());
        jsonWriter.name("personal_img_rate");
        jsonWriter.value(Integer.valueOf(sysConfigInfo.getPersonalImgRate()));
        jsonWriter.name("dev405_network_quality");
        jsonWriter.value(sysConfigInfo.getDev405_network_quality());
        jsonWriter.name("ad_play_min_time");
        jsonWriter.value(Integer.valueOf(sysConfigInfo.getAd_play_min_time()));
        jsonWriter.name("dev42_5_cdn_info_report_switch");
        jsonWriter.value(sysConfigInfo.getDev42_5_cdn_info_report_switch());
        jsonWriter.name("dev425_com_switch");
        jsonWriter.value(sysConfigInfo.getDev425_com_switch());
        jsonWriter.name("need_upload_log");
        jsonWriter.value(sysConfigInfo.getNeed_upload_log());
        jsonWriter.name("report_code_execution_time");
        jsonWriter.value(sysConfigInfo.getReport_code_execution_time());
        jsonWriter.name("welfare_monitor_switch");
        jsonWriter.value(sysConfigInfo.getWelfare_monitor_switch());
        jsonWriter.name("snackbar_toast_switch");
        jsonWriter.value(sysConfigInfo.getSnackbar_toast_switch());
        jsonWriter.name("dev_sp_work_switch");
        jsonWriter.value(sysConfigInfo.getDev_sp_work_switch());
        jsonWriter.name("dev43_delay_player");
        jsonWriter.value(sysConfigInfo.getDev43_delay_player());
        jsonWriter.endObject();
    }
}
