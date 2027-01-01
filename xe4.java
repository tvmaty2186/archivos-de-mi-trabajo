package defpackage;

import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdInfo;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.AccountBannedInfo;
import com.newleaf.app.android.victor.bean.CancelRetainPopupConfig;
import com.newleaf.app.android.victor.bean.ComebackPackagePop;
import com.newleaf.app.android.victor.bean.EcpmGrade;
import com.newleaf.app.android.victor.bean.EmailBindDialogConfig;
import com.newleaf.app.android.victor.bean.H5PaymentEntrance;
import com.newleaf.app.android.victor.bean.HallLoginRewardSwitch;
import com.newleaf.app.android.victor.bean.PaymentProcessEmailBindSwitch;
import com.newleaf.app.android.victor.bean.PermissionSwitch;
import com.newleaf.app.android.victor.bean.StartAdSwitch;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.SubscribeInfoText;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.SubscriptionManagementEntryInfo;
import com.newleaf.app.android.victor.bean.ThirdPayDiscount;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.bean.WebEarnRewardInfo;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.bean.AiContentTag;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.player.bean.AdStrategyReportInfo;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.tiktok.appevents.contents.TTContentsEventConstants;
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
public final class xe4 extends TypeAdapter {
    public final /* synthetic */ int a;
    public final TypeAdapter b;
    public final TypeAdapter c;
    public final TypeAdapter d;
    public final TypeAdapter e;
    public final TypeAdapter f;
    public final TypeAdapter g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TypeAdapter f4559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TypeAdapter f4560i;
    public final TypeAdapter j;
    public final TypeAdapter k;
    public final TypeAdapter l;
    public final TypeAdapter m;
    public final TypeAdapter n;
    public final TypeAdapter o;
    public final TypeAdapter p;
    public final TypeAdapter q;
    public final TypeAdapter r;
    public final TypeAdapter s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final BaseBean x;
    public final Object y;

    public xe4(Gson gson, int i2) {
        this.a = i2;
        gson.getClass();
        switch (i2) {
            case 1:
                this.x = new UserInfo(0, null, null, null, null, null, false, 0, 0, 0, null, false, 0, false, false, false, false, false, 0, false, null, null, false, null, null, null, null, false, false, null, null, false, false, null, null, null, null, 0, null, null, 0, null, false, 0, 0, false, false, null, false, false, null, null, false, false, false, null, null, false, null, false, false, 0, 0, 0, null, null, false, false, null, null, 0, null, false, 0, false, null, false, 0, 0, 0L, null, -1, -1, 131071, null);
                TypeAdapter adapter = gson.getAdapter(new sxa());
                adapter.getClass();
                this.b = adapter;
                TypeAdapter adapter2 = gson.getAdapter(new qxa());
                adapter2.getClass();
                this.c = adapter2;
                TypeAdapter adapter3 = gson.getAdapter(new kxa());
                adapter3.getClass();
                this.d = adapter3;
                TypeAdapter adapter4 = gson.getAdapter(new lxa());
                adapter4.getClass();
                this.e = adapter4;
                TypeAdapter adapter5 = gson.getAdapter(new hxa());
                adapter5.getClass();
                this.f = adapter5;
                TypeAdapter adapter6 = gson.getAdapter(new gxa());
                adapter6.getClass();
                this.g = adapter6;
                TypeAdapter adapter7 = gson.getAdapter(new dxa());
                adapter7.getClass();
                this.f4559h = adapter7;
                TypeAdapter adapter8 = gson.getAdapter(new txa());
                adapter8.getClass();
                this.f4560i = adapter8;
                TypeAdapter adapter9 = gson.getAdapter(new wxa());
                adapter9.getClass();
                this.j = adapter9;
                TypeAdapter adapter10 = gson.getAdapter(new uxa());
                adapter10.getClass();
                this.k = adapter10;
                TypeAdapter adapter11 = gson.getAdapter(new mxa());
                adapter11.getClass();
                this.l = adapter11;
                TypeAdapter adapter12 = gson.getAdapter(new cxa());
                adapter12.getClass();
                this.m = adapter12;
                TypeAdapter adapter13 = gson.getAdapter(new exa());
                adapter13.getClass();
                this.n = adapter13;
                TypeAdapter adapter14 = gson.getAdapter(new nxa());
                adapter14.getClass();
                this.o = adapter14;
                TypeAdapter adapter15 = gson.getAdapter(new rxa());
                adapter15.getClass();
                this.p = adapter15;
                TypeAdapter adapter16 = gson.getAdapter(new pxa());
                adapter16.getClass();
                this.q = adapter16;
                TypeAdapter adapter17 = gson.getAdapter(new fxa());
                adapter17.getClass();
                this.r = adapter17;
                TypeAdapter adapter18 = gson.getAdapter(new vxa());
                adapter18.getClass();
                this.s = adapter18;
                TypeAdapter adapter19 = gson.getAdapter(new bxa());
                adapter19.getClass();
                this.y = adapter19;
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                this.t = a.a(lazyThreadSafetyMode, new yd4(gson, 9));
                this.u = a.a(lazyThreadSafetyMode, new yd4(gson, 10));
                this.v = a.a(lazyThreadSafetyMode, new yd4(gson, 11));
                this.w = a.a(lazyThreadSafetyMode, new yd4(gson, 12));
                break;
            default:
                this.x = new HallBookBean(null, null, null, null, 0, 0L, null, 0L, null, null, 0, 0, 0L, 0, null, 0, null, false, false, 0, null, false, 0L, 0, 0, null, false, false, null, null, null, null, 0, 0L, 0, 0, 0L, null, null, null, null, 0, null, null, null, null, 0, 0, null, null, null, null, null, null, null, 0, null, 0, 0L, null, null, null, 0, 0, 0, null, null, 0, null, null, 0, null, null, null, null, null, null, BackupConstant.CLOSE_NOT_SHOW_CODE, -1, 8191, null);
                TypeAdapter adapter20 = gson.getAdapter(new ee4());
                adapter20.getClass();
                this.b = adapter20;
                TypeAdapter adapter21 = gson.getAdapter(new te4());
                adapter21.getClass();
                this.c = adapter21;
                TypeAdapter adapter22 = gson.getAdapter(new ge4());
                adapter22.getClass();
                this.d = adapter22;
                TypeAdapter adapter23 = gson.getAdapter(new ve4());
                adapter23.getClass();
                this.e = adapter23;
                TypeAdapter adapter24 = gson.getAdapter(new qe4());
                adapter24.getClass();
                this.f = adapter24;
                TypeAdapter adapter25 = gson.getAdapter(new ae4());
                adapter25.getClass();
                this.g = adapter25;
                TypeAdapter adapter26 = gson.getAdapter(new ke4());
                adapter26.getClass();
                this.f4559h = adapter26;
                TypeAdapter adapter27 = gson.getAdapter(new re4());
                adapter27.getClass();
                this.f4560i = adapter27;
                TypeAdapter adapter28 = gson.getAdapter(new ie4());
                adapter28.getClass();
                this.j = adapter28;
                TypeAdapter adapter29 = gson.getAdapter(new me4());
                adapter29.getClass();
                this.k = adapter29;
                TypeAdapter adapter30 = gson.getAdapter(new fe4());
                adapter30.getClass();
                this.l = adapter30;
                TypeAdapter adapter31 = gson.getAdapter(new ne4());
                adapter31.getClass();
                this.m = adapter31;
                TypeAdapter adapter32 = gson.getAdapter(new se4());
                adapter32.getClass();
                this.n = adapter32;
                TypeAdapter adapter33 = gson.getAdapter(new we4());
                adapter33.getClass();
                this.o = adapter33;
                TypeAdapter adapter34 = gson.getAdapter(new pe4());
                adapter34.getClass();
                this.p = adapter34;
                TypeAdapter adapter35 = gson.getAdapter(new ce4());
                adapter35.getClass();
                this.q = adapter35;
                TypeAdapter adapter36 = gson.getAdapter(new de4());
                adapter36.getClass();
                this.r = adapter36;
                TypeAdapter adapter37 = gson.getAdapter(new be4());
                adapter37.getClass();
                this.s = adapter37;
                LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.PUBLICATION;
                this.t = a.a(lazyThreadSafetyMode2, new yd4(gson, 0));
                this.u = a.a(lazyThreadSafetyMode2, new yd4(gson, 1));
                this.v = a.a(lazyThreadSafetyMode2, new yd4(gson, 2));
                this.w = a.a(lazyThreadSafetyMode2, new yd4(gson, 3));
                this.y = a.a(lazyThreadSafetyMode2, new yd4(gson, 4));
                break;
        }
    }

    public TypeAdapter a() {
        Object value = this.v.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter b() {
        Object value = this.w.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter c() {
        Object value = ((Lazy) this.y).getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter d() {
        Object value = this.t.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter e() {
        Object value = this.u.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter f() {
        Object value = this.w.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter g() {
        Object value = this.v.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter h() {
        Object value = this.u.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    public TypeAdapter i() {
        Object value = this.t.getValue();
        value.getClass();
        return (TypeAdapter) value;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public UserInfo j(JsonReader jsonReader) throws IOException {
        int i2;
        boolean zNextBoolean;
        boolean zNextBoolean2;
        Integer numValueOf;
        String strNextString;
        boolean zNextBoolean3;
        boolean zNextBoolean4;
        int iNextInt;
        boolean zNextBoolean5;
        ArrayList arrayList;
        int iNextInt2;
        boolean zNextBoolean6;
        boolean zNextBoolean7;
        int iNextInt3;
        boolean zNextBoolean8;
        Integer numValueOf2;
        int iNextInt4;
        Integer numValueOf3;
        boolean zNextBoolean9;
        boolean zNextBoolean10;
        boolean zNextBoolean11;
        int iNextInt5;
        boolean zNextBoolean12;
        Boolean boolValueOf;
        boolean zNextBoolean13;
        int iNextInt6;
        int iNextInt7;
        boolean zNextBoolean14;
        String strNextString2;
        boolean zNextBoolean15;
        int iNextInt8;
        boolean zNextBoolean16;
        boolean zNextBoolean17;
        boolean zNextBoolean18;
        String strNextString3;
        int iNextInt9;
        int iNextInt10;
        boolean zNextBoolean19;
        int iNextInt11;
        boolean zNextBoolean20;
        Boolean boolValueOf2;
        String strNextString4;
        boolean zNextBoolean21;
        int iNextInt12;
        boolean zNextBoolean22;
        Integer numValueOf4;
        boolean zNextBoolean23;
        int iNextInt13;
        int iNextInt14;
        boolean zNextBoolean24;
        long jNextLong;
        int iNextInt15;
        Integer numValueOf5;
        boolean zNextBoolean25;
        int iNextInt16;
        boolean zNextBoolean26;
        Boolean boolValueOf3;
        int iNextInt17;
        boolean zNextBoolean27;
        String strNextString5;
        String strNextString6;
        boolean zNextBoolean28;
        ArrayList<UserTestGroupInfo> arrayList2;
        boolean zNextBoolean29;
        Integer numValueOf6;
        UserInfo userInfo = (UserInfo) this.x;
        jsonReader.getClass();
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        int is_forbid = userInfo.getIs_forbid();
        String session = userInfo.getSession();
        String read_record = userInfo.getRead_record();
        Integer is_auto = userInfo.getIs_auto();
        Integer is_new_user = userInfo.getIs_new_user();
        UserInfoDetail user_info = userInfo.getUser_info();
        boolean paypal_switch = userInfo.getPaypal_switch();
        int is_prefer_pay_method = userInfo.getIs_prefer_pay_method();
        int welcome_bonus = userInfo.getWelcome_bonus();
        int add_welcome_bonus_success = userInfo.getAdd_welcome_bonus_success();
        ArrayList<UserTestGroupInfo> test_group = userInfo.getTest_group();
        boolean is_soft_decode = userInfo.getIs_soft_decode();
        int is_next_day_login = userInfo.getIs_next_day_login();
        boolean video_player_adv_switch = userInfo.getVideo_player_adv_switch();
        boolean hot_splash_ad_switch = userInfo.getHot_splash_ad_switch();
        boolean earn_rewards_tab_switch = userInfo.getEarn_rewards_tab_switch();
        boolean account_bind_from_player_switch = userInfo.getAccount_bind_from_player_switch();
        boolean earn_rewards_player_switch = userInfo.getEarn_rewards_player_switch();
        int is_48h_user = userInfo.getIs_48h_user();
        boolean fast_pay_default_select_switch = userInfo.getFast_pay_default_select_switch();
        PermissionSwitch notificationPermission = userInfo.getNotificationPermission();
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch = userInfo.getPaymentProcessEmailBindSwitch();
        boolean thirdLoginDialogGuideSwitch = userInfo.getThirdLoginDialogGuideSwitch();
        HallLoginRewardSwitch hallLoginRewardSwitch = userInfo.getHallLoginRewardSwitch();
        Boolean userProtocolSwitch = userInfo.getUserProtocolSwitch();
        Boolean myListTabSwitch = userInfo.getMyListTabSwitch();
        H5PaymentEntrance h5_payment_entrance = userInfo.getH5_payment_entrance();
        boolean allow_shot = userInfo.getAllow_shot();
        boolean pip_default_status_switch = userInfo.getPip_default_status_switch();
        AccountBannedInfo disable_pop_ups = userInfo.getDisable_pop_ups();
        SubscribeInfoText vipEntrance = userInfo.getVipEntrance();
        boolean tkBindEmailSwitch = userInfo.getTkBindEmailSwitch();
        boolean tkIfAvailable = userInfo.getTkIfAvailable();
        WebEarnRewardInfo webEarnRewardInfo = userInfo.getWebEarnRewardInfo();
        VipLimitTimePopupConfig vipLimitTimePopup = userInfo.getVipLimitTimePopup();
        CancelRetainPopupConfig retainPopup = userInfo.getRetainPopup();
        Boolean appThirdPaySwitch = userInfo.getAppThirdPaySwitch();
        int adModeType = userInfo.getAdModeType();
        ComebackPackagePop comebackPagePop = userInfo.getComebackPagePop();
        EcpmGrade ecpmGrade = userInfo.getEcpmGrade();
        int readCountScoreSwitch = userInfo.getReadCountScoreSwitch();
        StartAdSwitch start_ad_switch = userInfo.getStart_ad_switch();
        boolean hallBackPressOpt = userInfo.getHallBackPressOpt();
        int hasInsertScreenAdv = userInfo.getHasInsertScreenAdv();
        int creatorUnreadCount = userInfo.getCreatorUnreadCount();
        boolean thirdLoginPopupSwitch = userInfo.getThirdLoginPopupSwitch();
        boolean renewalFailedMessageSwitch = userInfo.getRenewalFailedMessageSwitch();
        String incentive_video_ad_unit = userInfo.getIncentive_video_ad_unit();
        boolean sequential_switches = userInfo.getSequential_switches();
        boolean lowMemoryKillApp = userInfo.getLowMemoryKillApp();
        Integer backgroundKillMinutes = userInfo.getBackgroundKillMinutes();
        Integer adTriggerDuration = userInfo.getAdTriggerDuration();
        boolean threadShrinking = userInfo.getThreadShrinking();
        boolean h5_performance_monitor_switch = userInfo.getH5_performance_monitor_switch();
        boolean checus_audit_switch = userInfo.getChecus_audit_switch();
        Integer hsprlcnt = userInfo.getHsprlcnt();
        Integer mlprlcnt = userInfo.getMlprlcnt();
        boolean is_russia_user = userInfo.getIs_russia_user();
        ThirdPayDiscount third_discount = userInfo.getThird_discount();
        boolean coins_bonus_split_switch = userInfo.getCoins_bonus_split_switch();
        boolean vip_list_new_ui_switch = userInfo.getVip_list_new_ui_switch();
        int coins_exchange = userInfo.getCoins_exchange();
        int bonus_exchange = userInfo.getBonus_exchange();
        int incentive_fill_display_sec = userInfo.getIncentive_fill_display_sec();
        SubscriptionManagementEntryInfo subscriptionManagement = userInfo.getSubscriptionManagement();
        String adjoeSdkHash = userInfo.getAdjoeSdkHash();
        boolean third_pay_compliance_switch = userInfo.getThird_pay_compliance_switch();
        boolean otp_activating_switch = userInfo.getOtp_activating_switch();
        String login_country = userInfo.getLogin_country();
        EmailBindDialogConfig email_bind_task_cfg = userInfo.getEmail_bind_task_cfg();
        int reward_coin = userInfo.getReward_coin();
        SubScribeSuccessPopupInfo vip_activated = userInfo.getVip_activated();
        boolean phone_login_switch = userInfo.getPhone_login_switch();
        int sms_send_count_down = userInfo.getSms_send_count_down();
        boolean adSdkSwitch = userInfo.getAdSdkSwitch();
        String assetInfoPage = userInfo.getAssetInfoPage();
        boolean imSwitch = userInfo.getImSwitch();
        int uac_privilege = userInfo.getUac_privilege();
        int popupBundleSwitch = userInfo.getPopupBundleSwitch();
        long popupBundleInterval = userInfo.getPopupBundleInterval();
        List<SubscriptionCouponInfo> claimable_subscription_coupons = userInfo.getClaimable_subscription_coupons();
        jsonReader.beginObject();
        List list = claimable_subscription_coupons;
        int i3 = is_forbid;
        String str = session;
        String str2 = read_record;
        Integer num = is_auto;
        Integer num2 = is_new_user;
        UserInfoDetail userInfoDetail = user_info;
        boolean z = paypal_switch;
        int i4 = is_prefer_pay_method;
        int i5 = welcome_bonus;
        int i6 = add_welcome_bonus_success;
        ArrayList<UserTestGroupInfo> arrayList3 = test_group;
        boolean z2 = is_soft_decode;
        int i7 = is_next_day_login;
        boolean z3 = video_player_adv_switch;
        boolean z4 = hot_splash_ad_switch;
        boolean z5 = earn_rewards_tab_switch;
        boolean z6 = account_bind_from_player_switch;
        boolean z7 = earn_rewards_player_switch;
        int i8 = is_48h_user;
        boolean z8 = fast_pay_default_select_switch;
        PermissionSwitch permissionSwitch = notificationPermission;
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch2 = paymentProcessEmailBindSwitch;
        boolean z9 = thirdLoginDialogGuideSwitch;
        HallLoginRewardSwitch hallLoginRewardSwitch2 = hallLoginRewardSwitch;
        Boolean bool = userProtocolSwitch;
        Boolean bool2 = myListTabSwitch;
        H5PaymentEntrance h5PaymentEntrance = h5_payment_entrance;
        boolean z10 = allow_shot;
        boolean z11 = pip_default_status_switch;
        AccountBannedInfo accountBannedInfo = disable_pop_ups;
        SubscribeInfoText subscribeInfoText = vipEntrance;
        boolean z12 = tkBindEmailSwitch;
        boolean z13 = tkIfAvailable;
        WebEarnRewardInfo webEarnRewardInfo2 = webEarnRewardInfo;
        VipLimitTimePopupConfig vipLimitTimePopupConfig = vipLimitTimePopup;
        CancelRetainPopupConfig cancelRetainPopupConfig = retainPopup;
        Boolean bool3 = appThirdPaySwitch;
        int i9 = adModeType;
        ComebackPackagePop comebackPackagePop = comebackPagePop;
        EcpmGrade ecpmGrade2 = ecpmGrade;
        int i10 = readCountScoreSwitch;
        StartAdSwitch startAdSwitch = start_ad_switch;
        boolean z14 = hallBackPressOpt;
        int i11 = hasInsertScreenAdv;
        int i12 = creatorUnreadCount;
        boolean z15 = thirdLoginPopupSwitch;
        boolean z16 = renewalFailedMessageSwitch;
        String str3 = incentive_video_ad_unit;
        boolean z17 = sequential_switches;
        boolean z18 = lowMemoryKillApp;
        Integer num3 = backgroundKillMinutes;
        Integer num4 = adTriggerDuration;
        boolean z19 = threadShrinking;
        boolean z20 = h5_performance_monitor_switch;
        boolean z21 = checus_audit_switch;
        Integer num5 = hsprlcnt;
        Integer num6 = mlprlcnt;
        boolean z22 = is_russia_user;
        ThirdPayDiscount thirdPayDiscount = third_discount;
        boolean z23 = coins_bonus_split_switch;
        boolean z24 = vip_list_new_ui_switch;
        int i13 = coins_exchange;
        int i14 = bonus_exchange;
        int i15 = incentive_fill_display_sec;
        SubscriptionManagementEntryInfo subscriptionManagementEntryInfo = subscriptionManagement;
        String str4 = adjoeSdkHash;
        boolean z25 = third_pay_compliance_switch;
        boolean z26 = otp_activating_switch;
        String str5 = login_country;
        EmailBindDialogConfig emailBindDialogConfig = email_bind_task_cfg;
        int i16 = reward_coin;
        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = vip_activated;
        boolean z27 = phone_login_switch;
        int i17 = sms_send_count_down;
        boolean z28 = adSdkSwitch;
        String str6 = assetInfoPage;
        boolean z29 = imSwitch;
        int i18 = uac_privilege;
        int i19 = popupBundleSwitch;
        long j = popupBundleInterval;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -2120440537:
                        if (strNextName.equals("renewal_failed_message_switch")) {
                            JsonToken jsonTokenPeek = jsonReader.peek();
                            i2 = jsonTokenPeek != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool4 = (Boolean) a().read2(jsonReader);
                                    if (bool4 != null) {
                                        zNextBoolean2 = bool4.booleanValue();
                                        Unit unit2 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean2 = jsonReader.nextBoolean();
                                    Unit unit3 = Unit.a;
                                }
                                z16 = zNextBoolean2;
                            }
                            break;
                        }
                        break;
                    case -2103234037:
                        if (strNextName.equals("subscribe_entrance")) {
                            SubscribeInfoText subscribeInfoText2 = (SubscribeInfoText) this.f4560i.read2(jsonReader);
                            Unit unit4 = Unit.a;
                            subscribeInfoText = subscribeInfoText2;
                        }
                        break;
                    case -2031660855:
                        if (strNextName.equals("adTriggerDuration")) {
                            JsonToken jsonTokenPeek2 = jsonReader.peek();
                            i2 = jsonTokenPeek2 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek2.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit5 = Unit.a;
                                num4 = null;
                            } else {
                                if (i2 != 2) {
                                    numValueOf = (Integer) d().read2(jsonReader);
                                    Unit unit6 = Unit.a;
                                } else {
                                    numValueOf = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit7 = Unit.a;
                                }
                                num4 = numValueOf;
                            }
                        }
                        break;
                    case -1971358528:
                        if (strNextName.equals("login_country")) {
                            JsonToken jsonTokenPeek3 = jsonReader.peek();
                            i2 = jsonTokenPeek3 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek3.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit8 = Unit.a;
                                str5 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString = (String) h().read2(jsonReader);
                                    Unit unit9 = Unit.a;
                                } else {
                                    strNextString = jsonReader.nextString();
                                    Unit unit10 = Unit.a;
                                }
                                str5 = strNextString;
                            }
                        }
                        break;
                    case -1921298003:
                        if (strNextName.equals("account_bind_from_player_switch")) {
                            JsonToken jsonTokenPeek4 = jsonReader.peek();
                            i2 = jsonTokenPeek4 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek4.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit11 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool5 = (Boolean) a().read2(jsonReader);
                                    if (bool5 != null) {
                                        zNextBoolean3 = bool5.booleanValue();
                                        Unit unit12 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean3 = jsonReader.nextBoolean();
                                    Unit unit13 = Unit.a;
                                }
                                z6 = zNextBoolean3;
                            }
                            break;
                        }
                        break;
                    case -1909940562:
                        if (strNextName.equals("lowMemoryKillApp")) {
                            JsonToken jsonTokenPeek5 = jsonReader.peek();
                            i2 = jsonTokenPeek5 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek5.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit14 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool6 = (Boolean) a().read2(jsonReader);
                                    if (bool6 != null) {
                                        zNextBoolean4 = bool6.booleanValue();
                                        Unit unit15 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean4 = jsonReader.nextBoolean();
                                    Unit unit16 = Unit.a;
                                }
                                z18 = zNextBoolean4;
                            }
                            break;
                        }
                        break;
                    case -1889013439:
                        if (strNextName.equals("has_insert_screen_adv")) {
                            JsonToken jsonTokenPeek6 = jsonReader.peek();
                            i2 = jsonTokenPeek6 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek6.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit17 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num7 = (Integer) d().read2(jsonReader);
                                    if (num7 != null) {
                                        iNextInt = num7.intValue();
                                        Unit unit18 = Unit.a;
                                    }
                                } else {
                                    iNextInt = jsonReader.nextInt();
                                    Unit unit19 = Unit.a;
                                }
                                i11 = iNextInt;
                            }
                            break;
                        }
                        break;
                    case -1860204577:
                        if (strNextName.equals("fast_pay_default_select_switch")) {
                            JsonToken jsonTokenPeek7 = jsonReader.peek();
                            i2 = jsonTokenPeek7 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek7.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit20 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool7 = (Boolean) a().read2(jsonReader);
                                    if (bool7 != null) {
                                        zNextBoolean5 = bool7.booleanValue();
                                        Unit unit21 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean5 = jsonReader.nextBoolean();
                                    Unit unit22 = Unit.a;
                                }
                                z8 = zNextBoolean5;
                            }
                            break;
                        }
                        break;
                    case -1859857164:
                        if (strNextName.equals("claimable_subscription_coupons")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) ((TypeAdapter) this.y).read2(jsonReader);
                                    if (subscriptionCouponInfo != null) {
                                        arrayList.add(subscriptionCouponInfo);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit23 = Unit.a;
                            list = arrayList;
                        }
                        break;
                    case -1813607825:
                        if (strNextName.equals("is_next_day_login")) {
                            JsonToken jsonTokenPeek8 = jsonReader.peek();
                            i2 = jsonTokenPeek8 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek8.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit24 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num8 = (Integer) d().read2(jsonReader);
                                    if (num8 != null) {
                                        iNextInt2 = num8.intValue();
                                        Unit unit25 = Unit.a;
                                    }
                                } else {
                                    iNextInt2 = jsonReader.nextInt();
                                    Unit unit26 = Unit.a;
                                }
                                i7 = iNextInt2;
                            }
                            break;
                        }
                        break;
                    case -1740806417:
                        if (strNextName.equals("tk_if_available")) {
                            JsonToken jsonTokenPeek9 = jsonReader.peek();
                            i2 = jsonTokenPeek9 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek9.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit27 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool8 = (Boolean) a().read2(jsonReader);
                                    if (bool8 != null) {
                                        zNextBoolean6 = bool8.booleanValue();
                                        Unit unit28 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean6 = jsonReader.nextBoolean();
                                    Unit unit29 = Unit.a;
                                }
                                z13 = zNextBoolean6;
                            }
                            break;
                        }
                        break;
                    case -1617533542:
                        if (strNextName.equals("video_player_adv_switch")) {
                            JsonToken jsonTokenPeek10 = jsonReader.peek();
                            i2 = jsonTokenPeek10 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek10.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit30 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool9 = (Boolean) a().read2(jsonReader);
                                    if (bool9 != null) {
                                        zNextBoolean7 = bool9.booleanValue();
                                        Unit unit31 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean7 = jsonReader.nextBoolean();
                                    Unit unit32 = Unit.a;
                                }
                                z3 = zNextBoolean7;
                            }
                            break;
                        }
                        break;
                    case -1590378502:
                        if (strNextName.equals("read_count_score_switch")) {
                            JsonToken jsonTokenPeek11 = jsonReader.peek();
                            i2 = jsonTokenPeek11 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek11.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit33 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num9 = (Integer) d().read2(jsonReader);
                                    if (num9 != null) {
                                        iNextInt3 = num9.intValue();
                                        Unit unit34 = Unit.a;
                                    }
                                } else {
                                    iNextInt3 = jsonReader.nextInt();
                                    Unit unit35 = Unit.a;
                                }
                                i10 = iNextInt3;
                            }
                            break;
                        }
                        break;
                    case -1341745616:
                        if (strNextName.equals("allow_shot")) {
                            JsonToken jsonTokenPeek12 = jsonReader.peek();
                            i2 = jsonTokenPeek12 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek12.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit36 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool10 = (Boolean) a().read2(jsonReader);
                                    if (bool10 != null) {
                                        zNextBoolean8 = bool10.booleanValue();
                                        Unit unit37 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean8 = jsonReader.nextBoolean();
                                    Unit unit38 = Unit.a;
                                }
                                z10 = zNextBoolean8;
                            }
                            break;
                        }
                        break;
                    case -1309966957:
                        if (strNextName.equals("backgroundKillMinutes")) {
                            JsonToken jsonTokenPeek13 = jsonReader.peek();
                            i2 = jsonTokenPeek13 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek13.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit39 = Unit.a;
                                num3 = null;
                            } else {
                                if (i2 != 2) {
                                    numValueOf2 = (Integer) d().read2(jsonReader);
                                    Unit unit40 = Unit.a;
                                } else {
                                    numValueOf2 = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit41 = Unit.a;
                                }
                                num3 = numValueOf2;
                            }
                        }
                        break;
                    case -1177457496:
                        if (strNextName.equals("add_welcome_bonus_success")) {
                            JsonToken jsonTokenPeek14 = jsonReader.peek();
                            i2 = jsonTokenPeek14 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek14.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit42 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num10 = (Integer) d().read2(jsonReader);
                                    if (num10 != null) {
                                        iNextInt4 = num10.intValue();
                                        Unit unit43 = Unit.a;
                                    }
                                } else {
                                    iNextInt4 = jsonReader.nextInt();
                                    Unit unit44 = Unit.a;
                                }
                                i6 = iNextInt4;
                            }
                            break;
                        }
                        break;
                    case -1132548278:
                        if (strNextName.equals("hsprlcnt")) {
                            JsonToken jsonTokenPeek15 = jsonReader.peek();
                            i2 = jsonTokenPeek15 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek15.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit45 = Unit.a;
                                num5 = null;
                            } else {
                                if (i2 != 2) {
                                    numValueOf3 = (Integer) d().read2(jsonReader);
                                    Unit unit46 = Unit.a;
                                } else {
                                    numValueOf3 = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit47 = Unit.a;
                                }
                                num5 = numValueOf3;
                            }
                        }
                        break;
                    case -1112618122:
                        if (strNextName.equals("coins_bonus_split_switch")) {
                            JsonToken jsonTokenPeek16 = jsonReader.peek();
                            i2 = jsonTokenPeek16 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek16.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit48 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool11 = (Boolean) a().read2(jsonReader);
                                    if (bool11 != null) {
                                        zNextBoolean9 = bool11.booleanValue();
                                        Unit unit49 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean9 = jsonReader.nextBoolean();
                                    Unit unit50 = Unit.a;
                                }
                                z23 = zNextBoolean9;
                            }
                            break;
                        }
                        break;
                    case -1000888230:
                        if (strNextName.equals("h5_performance_monitor_switch")) {
                            JsonToken jsonTokenPeek17 = jsonReader.peek();
                            i2 = jsonTokenPeek17 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek17.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit51 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool12 = (Boolean) a().read2(jsonReader);
                                    if (bool12 != null) {
                                        zNextBoolean10 = bool12.booleanValue();
                                        Unit unit52 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean10 = jsonReader.nextBoolean();
                                    Unit unit53 = Unit.a;
                                }
                                z20 = zNextBoolean10;
                            }
                            break;
                        }
                        break;
                    case -983417861:
                        if (strNextName.equals("phone_login_switch")) {
                            JsonToken jsonTokenPeek18 = jsonReader.peek();
                            i2 = jsonTokenPeek18 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek18.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit54 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool13 = (Boolean) a().read2(jsonReader);
                                    if (bool13 != null) {
                                        zNextBoolean11 = bool13.booleanValue();
                                        Unit unit55 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean11 = jsonReader.nextBoolean();
                                    Unit unit56 = Unit.a;
                                }
                                z27 = zNextBoolean11;
                            }
                            break;
                        }
                        break;
                    case -969282940:
                        if (strNextName.equals("comeback_package_pop")) {
                            ComebackPackagePop comebackPackagePop2 = (ComebackPackagePop) this.m.read2(jsonReader);
                            Unit unit57 = Unit.a;
                            comebackPackagePop = comebackPackagePop2;
                        }
                        break;
                    case -908151863:
                        if (strNextName.equals("uac_privilege")) {
                            JsonToken jsonTokenPeek19 = jsonReader.peek();
                            i2 = jsonTokenPeek19 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek19.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit58 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num11 = (Integer) d().read2(jsonReader);
                                    if (num11 != null) {
                                        iNextInt5 = num11.intValue();
                                        Unit unit59 = Unit.a;
                                    }
                                } else {
                                    iNextInt5 = jsonReader.nextInt();
                                    Unit unit60 = Unit.a;
                                }
                                i18 = iNextInt5;
                            }
                            break;
                        }
                        break;
                    case -907012272:
                        if (strNextName.equals("earn_rewards_player_switch")) {
                            JsonToken jsonTokenPeek20 = jsonReader.peek();
                            i2 = jsonTokenPeek20 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek20.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit61 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool14 = (Boolean) a().read2(jsonReader);
                                    if (bool14 != null) {
                                        zNextBoolean12 = bool14.booleanValue();
                                        Unit unit62 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean12 = jsonReader.nextBoolean();
                                    Unit unit63 = Unit.a;
                                }
                                z7 = zNextBoolean12;
                            }
                            break;
                        }
                        break;
                    case -879929785:
                        if (strNextName.equals("user_protocol_switch")) {
                            JsonToken jsonTokenPeek21 = jsonReader.peek();
                            i2 = jsonTokenPeek21 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek21.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit64 = Unit.a;
                                bool = null;
                            } else {
                                if (i2 != 4) {
                                    boolValueOf = (Boolean) a().read2(jsonReader);
                                    Unit unit65 = Unit.a;
                                } else {
                                    boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit66 = Unit.a;
                                }
                                bool = boolValueOf;
                            }
                        }
                        break;
                    case -852807175:
                        if (strNextName.equals("bind_email_switch")) {
                            JsonToken jsonTokenPeek22 = jsonReader.peek();
                            i2 = jsonTokenPeek22 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek22.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit67 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool15 = (Boolean) a().read2(jsonReader);
                                    if (bool15 != null) {
                                        zNextBoolean13 = bool15.booleanValue();
                                        Unit unit68 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean13 = jsonReader.nextBoolean();
                                    Unit unit69 = Unit.a;
                                }
                                z12 = zNextBoolean13;
                            }
                            break;
                        }
                        break;
                    case -845825398:
                        if (strNextName.equals("payment_process_email_bind_switch")) {
                            PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch3 = (PaymentProcessEmailBindSwitch) this.e.read2(jsonReader);
                            Unit unit70 = Unit.a;
                            paymentProcessEmailBindSwitch2 = paymentProcessEmailBindSwitch3;
                        }
                        break;
                    case -815040525:
                        if (strNextName.equals("disable_pop_ups")) {
                            AccountBannedInfo accountBannedInfo2 = (AccountBannedInfo) this.f4559h.read2(jsonReader);
                            Unit unit71 = Unit.a;
                            accountBannedInfo = accountBannedInfo2;
                        }
                        break;
                    case -805144781:
                        if (strNextName.equals("start_ad_switch")) {
                            StartAdSwitch startAdSwitch2 = (StartAdSwitch) this.o.read2(jsonReader);
                            Unit unit72 = Unit.a;
                            startAdSwitch = startAdSwitch2;
                        }
                        break;
                    case -804750263:
                        if (strNextName.equals("is_forbid")) {
                            JsonToken jsonTokenPeek23 = jsonReader.peek();
                            i2 = jsonTokenPeek23 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek23.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit73 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num12 = (Integer) d().read2(jsonReader);
                                    if (num12 != null) {
                                        iNextInt6 = num12.intValue();
                                        Unit unit74 = Unit.a;
                                    }
                                } else {
                                    iNextInt6 = jsonReader.nextInt();
                                    Unit unit75 = Unit.a;
                                }
                                i3 = iNextInt6;
                            }
                            break;
                        }
                        break;
                    case -694023662:
                        if (strNextName.equals("is_prefer_pay_method")) {
                            JsonToken jsonTokenPeek24 = jsonReader.peek();
                            i2 = jsonTokenPeek24 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek24.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit76 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num13 = (Integer) d().read2(jsonReader);
                                    if (num13 != null) {
                                        iNextInt7 = num13.intValue();
                                        Unit unit77 = Unit.a;
                                    }
                                } else {
                                    iNextInt7 = jsonReader.nextInt();
                                    Unit unit78 = Unit.a;
                                }
                                i4 = iNextInt7;
                            }
                            break;
                        }
                        break;
                    case -641055198:
                        if (strNextName.equals("sequential_switches")) {
                            JsonToken jsonTokenPeek25 = jsonReader.peek();
                            i2 = jsonTokenPeek25 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek25.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit79 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool16 = (Boolean) a().read2(jsonReader);
                                    if (bool16 != null) {
                                        zNextBoolean14 = bool16.booleanValue();
                                        Unit unit80 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean14 = jsonReader.nextBoolean();
                                    Unit unit81 = Unit.a;
                                }
                                z17 = zNextBoolean14;
                            }
                            break;
                        }
                        break;
                    case -630506726:
                        if (strNextName.equals("read_record")) {
                            JsonToken jsonTokenPeek26 = jsonReader.peek();
                            i2 = jsonTokenPeek26 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek26.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit82 = Unit.a;
                                str2 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString2 = (String) h().read2(jsonReader);
                                    Unit unit83 = Unit.a;
                                } else {
                                    strNextString2 = jsonReader.nextString();
                                    Unit unit84 = Unit.a;
                                }
                                str2 = strNextString2;
                            }
                        }
                        break;
                    case -471740191:
                        if (strNextName.equals("vip_list_new_ui_switch")) {
                            JsonToken jsonTokenPeek27 = jsonReader.peek();
                            i2 = jsonTokenPeek27 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek27.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit85 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool17 = (Boolean) a().read2(jsonReader);
                                    if (bool17 != null) {
                                        zNextBoolean15 = bool17.booleanValue();
                                        Unit unit86 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean15 = jsonReader.nextBoolean();
                                    Unit unit87 = Unit.a;
                                }
                                z24 = zNextBoolean15;
                            }
                            break;
                        }
                        break;
                    case -410848450:
                        if (strNextName.equals("popup_bundle_switch")) {
                            JsonToken jsonTokenPeek28 = jsonReader.peek();
                            i2 = jsonTokenPeek28 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek28.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit88 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num14 = (Integer) d().read2(jsonReader);
                                    if (num14 != null) {
                                        iNextInt8 = num14.intValue();
                                        Unit unit89 = Unit.a;
                                    }
                                } else {
                                    iNextInt8 = jsonReader.nextInt();
                                    Unit unit90 = Unit.a;
                                }
                                i19 = iNextInt8;
                            }
                            break;
                        }
                        break;
                    case -378309618:
                        if (strNextName.equals("is_soft_decode")) {
                            JsonToken jsonTokenPeek29 = jsonReader.peek();
                            i2 = jsonTokenPeek29 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek29.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit91 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool18 = (Boolean) a().read2(jsonReader);
                                    if (bool18 != null) {
                                        zNextBoolean16 = bool18.booleanValue();
                                        Unit unit92 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean16 = jsonReader.nextBoolean();
                                    Unit unit93 = Unit.a;
                                }
                                z2 = zNextBoolean16;
                            }
                            break;
                        }
                        break;
                    case -272643025:
                        if (strNextName.equals("vip_activated")) {
                            SubScribeSuccessPopupInfo subScribeSuccessPopupInfo2 = (SubScribeSuccessPopupInfo) this.s.read2(jsonReader);
                            Unit unit94 = Unit.a;
                            subScribeSuccessPopupInfo = subScribeSuccessPopupInfo2;
                        }
                        break;
                    case -248173056:
                        if (strNextName.equals("paypal_switch")) {
                            JsonToken jsonTokenPeek30 = jsonReader.peek();
                            i2 = jsonTokenPeek30 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek30.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit95 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool19 = (Boolean) a().read2(jsonReader);
                                    if (bool19 != null) {
                                        zNextBoolean17 = bool19.booleanValue();
                                        Unit unit96 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean17 = jsonReader.nextBoolean();
                                    Unit unit97 = Unit.a;
                                }
                                z = zNextBoolean17;
                            }
                            break;
                        }
                        break;
                    case -245331633:
                        if (strNextName.equals("otp_activating_switch")) {
                            JsonToken jsonTokenPeek31 = jsonReader.peek();
                            i2 = jsonTokenPeek31 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek31.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit98 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool20 = (Boolean) a().read2(jsonReader);
                                    if (bool20 != null) {
                                        zNextBoolean18 = bool20.booleanValue();
                                        Unit unit99 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean18 = jsonReader.nextBoolean();
                                    Unit unit100 = Unit.a;
                                }
                                z26 = zNextBoolean18;
                            }
                            break;
                        }
                        break;
                    case -177795275:
                        if (strNextName.equals("adjoe_sdk_hash")) {
                            JsonToken jsonTokenPeek32 = jsonReader.peek();
                            i2 = jsonTokenPeek32 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek32.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit101 = Unit.a;
                                str4 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString3 = (String) h().read2(jsonReader);
                                    Unit unit102 = Unit.a;
                                } else {
                                    strNextString3 = jsonReader.nextString();
                                    Unit unit103 = Unit.a;
                                }
                                str4 = strNextString3;
                            }
                        }
                        break;
                    case -76815636:
                        if (strNextName.equals("incentive_fill_display_sec")) {
                            JsonToken jsonTokenPeek33 = jsonReader.peek();
                            i2 = jsonTokenPeek33 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek33.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit104 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num15 = (Integer) d().read2(jsonReader);
                                    if (num15 != null) {
                                        iNextInt9 = num15.intValue();
                                        Unit unit105 = Unit.a;
                                    }
                                } else {
                                    iNextInt9 = jsonReader.nextInt();
                                    Unit unit106 = Unit.a;
                                }
                                i15 = iNextInt9;
                            }
                            break;
                        }
                        break;
                    case -13764174:
                        if (strNextName.equals("creator_unread_count")) {
                            JsonToken jsonTokenPeek34 = jsonReader.peek();
                            i2 = jsonTokenPeek34 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek34.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit107 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num16 = (Integer) d().read2(jsonReader);
                                    if (num16 != null) {
                                        iNextInt10 = num16.intValue();
                                        Unit unit108 = Unit.a;
                                    }
                                } else {
                                    iNextInt10 = jsonReader.nextInt();
                                    Unit unit109 = Unit.a;
                                }
                                i12 = iNextInt10;
                            }
                            break;
                        }
                        break;
                    case -5439347:
                        if (strNextName.equals("hall_return_optimize_switch")) {
                            JsonToken jsonTokenPeek35 = jsonReader.peek();
                            i2 = jsonTokenPeek35 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek35.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit110 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool21 = (Boolean) a().read2(jsonReader);
                                    if (bool21 != null) {
                                        zNextBoolean19 = bool21.booleanValue();
                                        Unit unit111 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean19 = jsonReader.nextBoolean();
                                    Unit unit112 = Unit.a;
                                }
                                z14 = zNextBoolean19;
                            }
                            break;
                        }
                        break;
                    case 33431555:
                        if (strNextName.equals("sms_send_count_down")) {
                            JsonToken jsonTokenPeek36 = jsonReader.peek();
                            i2 = jsonTokenPeek36 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek36.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit113 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num17 = (Integer) d().read2(jsonReader);
                                    if (num17 != null) {
                                        iNextInt11 = num17.intValue();
                                        Unit unit114 = Unit.a;
                                    }
                                } else {
                                    iNextInt11 = jsonReader.nextInt();
                                    Unit unit115 = Unit.a;
                                }
                                i17 = iNextInt11;
                            }
                            break;
                        }
                        break;
                    case 156183794:
                        if (strNextName.equals("retain_popup")) {
                            CancelRetainPopupConfig cancelRetainPopupConfig2 = (CancelRetainPopupConfig) this.l.read2(jsonReader);
                            Unit unit116 = Unit.a;
                            cancelRetainPopupConfig = cancelRetainPopupConfig2;
                        }
                        break;
                    case 236877482:
                        if (strNextName.equals("third_login_guid_pop_switch")) {
                            JsonToken jsonTokenPeek37 = jsonReader.peek();
                            i2 = jsonTokenPeek37 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek37.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit117 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool22 = (Boolean) a().read2(jsonReader);
                                    if (bool22 != null) {
                                        zNextBoolean20 = bool22.booleanValue();
                                        Unit unit118 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean20 = jsonReader.nextBoolean();
                                    Unit unit119 = Unit.a;
                                }
                                z9 = zNextBoolean20;
                            }
                            break;
                        }
                        break;
                    case 317867936:
                        if (strNextName.equals("vip_limit_time_popup")) {
                            VipLimitTimePopupConfig vipLimitTimePopupConfig2 = (VipLimitTimePopupConfig) this.k.read2(jsonReader);
                            Unit unit120 = Unit.a;
                            vipLimitTimePopupConfig = vipLimitTimePopupConfig2;
                        }
                        break;
                    case 339204258:
                        if (strNextName.equals("user_info")) {
                            UserInfoDetail userInfoDetail2 = (UserInfoDetail) this.b.read2(jsonReader);
                            Unit unit121 = Unit.a;
                            userInfoDetail = userInfoDetail2;
                        }
                        break;
                    case 359792353:
                        if (strNextName.equals("app_third_pay_switch")) {
                            JsonToken jsonTokenPeek38 = jsonReader.peek();
                            i2 = jsonTokenPeek38 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek38.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit122 = Unit.a;
                                bool3 = null;
                            } else {
                                if (i2 != 4) {
                                    boolValueOf2 = (Boolean) a().read2(jsonReader);
                                    Unit unit123 = Unit.a;
                                } else {
                                    boolValueOf2 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit124 = Unit.a;
                                }
                                bool3 = boolValueOf2;
                            }
                        }
                        break;
                    case 419458289:
                        if (strNextName.equals("asset_info_page")) {
                            JsonToken jsonTokenPeek39 = jsonReader.peek();
                            i2 = jsonTokenPeek39 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek39.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit125 = Unit.a;
                                str6 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString4 = (String) h().read2(jsonReader);
                                    Unit unit126 = Unit.a;
                                } else {
                                    strNextString4 = jsonReader.nextString();
                                    Unit unit127 = Unit.a;
                                }
                                str6 = strNextString4;
                            }
                        }
                        break;
                    case 501933647:
                        if (strNextName.equals("threadShrinking")) {
                            JsonToken jsonTokenPeek40 = jsonReader.peek();
                            i2 = jsonTokenPeek40 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek40.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit128 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool23 = (Boolean) a().read2(jsonReader);
                                    if (bool23 != null) {
                                        zNextBoolean21 = bool23.booleanValue();
                                        Unit unit129 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean21 = jsonReader.nextBoolean();
                                    Unit unit130 = Unit.a;
                                }
                                z19 = zNextBoolean21;
                            }
                            break;
                        }
                        break;
                    case 515046848:
                        if (strNextName.equals("coins_exchange")) {
                            JsonToken jsonTokenPeek41 = jsonReader.peek();
                            i2 = jsonTokenPeek41 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek41.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit131 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num18 = (Integer) d().read2(jsonReader);
                                    if (num18 != null) {
                                        iNextInt12 = num18.intValue();
                                        Unit unit132 = Unit.a;
                                    }
                                } else {
                                    iNextInt12 = jsonReader.nextInt();
                                    Unit unit133 = Unit.a;
                                }
                                i13 = iNextInt12;
                            }
                            break;
                        }
                        break;
                    case 556468341:
                        if (strNextName.equals("ad_sdk_switch")) {
                            JsonToken jsonTokenPeek42 = jsonReader.peek();
                            i2 = jsonTokenPeek42 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek42.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit134 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool24 = (Boolean) a().read2(jsonReader);
                                    if (bool24 != null) {
                                        zNextBoolean22 = bool24.booleanValue();
                                        Unit unit135 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean22 = jsonReader.nextBoolean();
                                    Unit unit136 = Unit.a;
                                }
                                z28 = zNextBoolean22;
                            }
                            break;
                        }
                        break;
                    case 642339455:
                        if (strNextName.equals("is_new_user")) {
                            JsonToken jsonTokenPeek43 = jsonReader.peek();
                            i2 = jsonTokenPeek43 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek43.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit137 = Unit.a;
                                num2 = null;
                            } else {
                                if (i2 != 2) {
                                    numValueOf4 = (Integer) d().read2(jsonReader);
                                    Unit unit138 = Unit.a;
                                } else {
                                    numValueOf4 = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit139 = Unit.a;
                                }
                                num2 = numValueOf4;
                            }
                        }
                        break;
                    case 730585954:
                        if (strNextName.equals("web_earn_reward_info")) {
                            WebEarnRewardInfo webEarnRewardInfo3 = (WebEarnRewardInfo) this.j.read2(jsonReader);
                            Unit unit140 = Unit.a;
                            webEarnRewardInfo2 = webEarnRewardInfo3;
                        }
                        break;
                    case 791197174:
                        if (strNextName.equals("checus_audit_switch")) {
                            JsonToken jsonTokenPeek44 = jsonReader.peek();
                            i2 = jsonTokenPeek44 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek44.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit141 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool25 = (Boolean) a().read2(jsonReader);
                                    if (bool25 != null) {
                                        zNextBoolean23 = bool25.booleanValue();
                                        Unit unit142 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean23 = jsonReader.nextBoolean();
                                    Unit unit143 = Unit.a;
                                }
                                z21 = zNextBoolean23;
                            }
                            break;
                        }
                        break;
                    case 898055585:
                        if (strNextName.equals("reward_coin")) {
                            JsonToken jsonTokenPeek45 = jsonReader.peek();
                            i2 = jsonTokenPeek45 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek45.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit144 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num19 = (Integer) d().read2(jsonReader);
                                    if (num19 != null) {
                                        iNextInt13 = num19.intValue();
                                        Unit unit145 = Unit.a;
                                    }
                                } else {
                                    iNextInt13 = jsonReader.nextInt();
                                    Unit unit146 = Unit.a;
                                }
                                i16 = iNextInt13;
                            }
                            break;
                        }
                        break;
                    case 902579481:
                        if (strNextName.equals("third_discount")) {
                            ThirdPayDiscount thirdPayDiscount2 = (ThirdPayDiscount) this.p.read2(jsonReader);
                            Unit unit147 = Unit.a;
                            thirdPayDiscount = thirdPayDiscount2;
                        }
                        break;
                    case 926157883:
                        if (strNextName.equals("is_48h_user")) {
                            JsonToken jsonTokenPeek46 = jsonReader.peek();
                            i2 = jsonTokenPeek46 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek46.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit148 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num20 = (Integer) d().read2(jsonReader);
                                    if (num20 != null) {
                                        iNextInt14 = num20.intValue();
                                        Unit unit149 = Unit.a;
                                    }
                                } else {
                                    iNextInt14 = jsonReader.nextInt();
                                    Unit unit150 = Unit.a;
                                }
                                i8 = iNextInt14;
                            }
                            break;
                        }
                        break;
                    case 963859898:
                        if (strNextName.equals("is_russia_user")) {
                            JsonToken jsonTokenPeek47 = jsonReader.peek();
                            i2 = jsonTokenPeek47 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek47.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit151 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool26 = (Boolean) a().read2(jsonReader);
                                    if (bool26 != null) {
                                        zNextBoolean24 = bool26.booleanValue();
                                        Unit unit152 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean24 = jsonReader.nextBoolean();
                                    Unit unit153 = Unit.a;
                                }
                                z22 = zNextBoolean24;
                            }
                            break;
                        }
                        break;
                    case 967329359:
                        if (strNextName.equals("popup_bundle_interval")) {
                            JsonToken jsonTokenPeek48 = jsonReader.peek();
                            i2 = jsonTokenPeek48 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek48.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit154 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Long l = (Long) f().read2(jsonReader);
                                    if (l != null) {
                                        jNextLong = l.longValue();
                                        Unit unit155 = Unit.a;
                                    }
                                } else {
                                    jNextLong = jsonReader.nextLong();
                                    Unit unit156 = Unit.a;
                                }
                                j = jNextLong;
                            }
                            break;
                        }
                        break;
                    case 1006079234:
                        if (strNextName.equals("welcome_bonus")) {
                            JsonToken jsonTokenPeek49 = jsonReader.peek();
                            i2 = jsonTokenPeek49 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek49.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit157 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num21 = (Integer) d().read2(jsonReader);
                                    if (num21 != null) {
                                        iNextInt15 = num21.intValue();
                                        Unit unit158 = Unit.a;
                                    }
                                } else {
                                    iNextInt15 = jsonReader.nextInt();
                                    Unit unit159 = Unit.a;
                                }
                                i5 = iNextInt15;
                            }
                            break;
                        }
                        break;
                    case 1368977630:
                        if (strNextName.equals("mlprlcnt")) {
                            JsonToken jsonTokenPeek50 = jsonReader.peek();
                            i2 = jsonTokenPeek50 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek50.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit160 = Unit.a;
                                num6 = null;
                            } else {
                                if (i2 != 2) {
                                    numValueOf5 = (Integer) d().read2(jsonReader);
                                    Unit unit161 = Unit.a;
                                } else {
                                    numValueOf5 = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit162 = Unit.a;
                                }
                                num6 = numValueOf5;
                            }
                        }
                        break;
                    case 1475906995:
                        if (strNextName.equals("ecpm_grade")) {
                            EcpmGrade ecpmGrade3 = (EcpmGrade) this.n.read2(jsonReader);
                            Unit unit163 = Unit.a;
                            ecpmGrade2 = ecpmGrade3;
                        }
                        break;
                    case 1556425898:
                        if (strNextName.equals("hot_splash_ad_switch")) {
                            JsonToken jsonTokenPeek51 = jsonReader.peek();
                            i2 = jsonTokenPeek51 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek51.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit164 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool27 = (Boolean) a().read2(jsonReader);
                                    if (bool27 != null) {
                                        zNextBoolean25 = bool27.booleanValue();
                                        Unit unit165 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean25 = jsonReader.nextBoolean();
                                    Unit unit166 = Unit.a;
                                }
                                z4 = zNextBoolean25;
                            }
                            break;
                        }
                        break;
                    case 1745162902:
                        if (strNextName.equals("hall_login_reward_pop_switch")) {
                            HallLoginRewardSwitch hallLoginRewardSwitch3 = (HallLoginRewardSwitch) this.f.read2(jsonReader);
                            Unit unit167 = Unit.a;
                            hallLoginRewardSwitch2 = hallLoginRewardSwitch3;
                        }
                        break;
                    case 1756677456:
                        if (strNextName.equals("notification_permission_switch")) {
                            PermissionSwitch permissionSwitch2 = (PermissionSwitch) this.d.read2(jsonReader);
                            Unit unit168 = Unit.a;
                            permissionSwitch = permissionSwitch2;
                        }
                        break;
                    case 1806704338:
                        if (strNextName.equals("lo_worth")) {
                            JsonToken jsonTokenPeek52 = jsonReader.peek();
                            i2 = jsonTokenPeek52 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek52.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit169 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num22 = (Integer) d().read2(jsonReader);
                                    if (num22 != null) {
                                        iNextInt16 = num22.intValue();
                                        Unit unit170 = Unit.a;
                                    }
                                } else {
                                    iNextInt16 = jsonReader.nextInt();
                                    Unit unit171 = Unit.a;
                                }
                                i9 = iNextInt16;
                            }
                            break;
                        }
                        break;
                    case 1850398997:
                        if (strNextName.equals("third_login_popup_switch")) {
                            JsonToken jsonTokenPeek53 = jsonReader.peek();
                            i2 = jsonTokenPeek53 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek53.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit172 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool28 = (Boolean) a().read2(jsonReader);
                                    if (bool28 != null) {
                                        zNextBoolean26 = bool28.booleanValue();
                                        Unit unit173 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean26 = jsonReader.nextBoolean();
                                    Unit unit174 = Unit.a;
                                }
                                z15 = zNextBoolean26;
                            }
                            break;
                        }
                        break;
                    case 1868019977:
                        if (strNextName.equals("email_bind_task_cfg")) {
                            EmailBindDialogConfig emailBindDialogConfig2 = (EmailBindDialogConfig) this.r.read2(jsonReader);
                            Unit unit175 = Unit.a;
                            emailBindDialogConfig = emailBindDialogConfig2;
                        }
                        break;
                    case 1897697445:
                        if (strNextName.equals("subscription_management")) {
                            SubscriptionManagementEntryInfo subscriptionManagementEntryInfo2 = (SubscriptionManagementEntryInfo) this.q.read2(jsonReader);
                            Unit unit176 = Unit.a;
                            subscriptionManagementEntryInfo = subscriptionManagementEntryInfo2;
                        }
                        break;
                    case 1960529459:
                        if (strNextName.equals("mylist_tab_switch")) {
                            JsonToken jsonTokenPeek54 = jsonReader.peek();
                            i2 = jsonTokenPeek54 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek54.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit177 = Unit.a;
                                bool2 = null;
                            } else {
                                if (i2 != 4) {
                                    boolValueOf3 = (Boolean) a().read2(jsonReader);
                                    Unit unit178 = Unit.a;
                                } else {
                                    boolValueOf3 = Boolean.valueOf(jsonReader.nextBoolean());
                                    Unit unit179 = Unit.a;
                                }
                                bool2 = boolValueOf3;
                            }
                        }
                        break;
                    case 1972261443:
                        if (strNextName.equals("bonus_exchange")) {
                            JsonToken jsonTokenPeek55 = jsonReader.peek();
                            i2 = jsonTokenPeek55 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek55.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit180 = Unit.a;
                            } else {
                                if (i2 != 2) {
                                    Integer num23 = (Integer) d().read2(jsonReader);
                                    if (num23 != null) {
                                        iNextInt17 = num23.intValue();
                                        Unit unit181 = Unit.a;
                                    }
                                } else {
                                    iNextInt17 = jsonReader.nextInt();
                                    Unit unit182 = Unit.a;
                                }
                                i14 = iNextInt17;
                            }
                            break;
                        }
                        break;
                    case 1977952763:
                        if (strNextName.equals("pip_default_status_switch")) {
                            JsonToken jsonTokenPeek56 = jsonReader.peek();
                            i2 = jsonTokenPeek56 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek56.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit183 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool29 = (Boolean) a().read2(jsonReader);
                                    if (bool29 != null) {
                                        zNextBoolean27 = bool29.booleanValue();
                                        Unit unit184 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean27 = jsonReader.nextBoolean();
                                    Unit unit185 = Unit.a;
                                }
                                z11 = zNextBoolean27;
                            }
                            break;
                        }
                        break;
                    case 1984987798:
                        if (strNextName.equals("session")) {
                            JsonToken jsonTokenPeek57 = jsonReader.peek();
                            i2 = jsonTokenPeek57 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek57.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit186 = Unit.a;
                                str = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString5 = (String) h().read2(jsonReader);
                                    Unit unit187 = Unit.a;
                                } else {
                                    strNextString5 = jsonReader.nextString();
                                    Unit unit188 = Unit.a;
                                }
                                str = strNextString5;
                            }
                        }
                        break;
                    case 1996868744:
                        if (strNextName.equals("incentive_video_ad_unit")) {
                            JsonToken jsonTokenPeek58 = jsonReader.peek();
                            i2 = jsonTokenPeek58 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek58.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit189 = Unit.a;
                                str3 = null;
                            } else {
                                if (i2 != 3) {
                                    strNextString6 = (String) h().read2(jsonReader);
                                    Unit unit190 = Unit.a;
                                } else {
                                    strNextString6 = jsonReader.nextString();
                                    Unit unit191 = Unit.a;
                                }
                                str3 = strNextString6;
                            }
                        }
                        break;
                    case 2000247297:
                        if (strNextName.equals("h5_payment_entrance")) {
                            H5PaymentEntrance h5PaymentEntrance2 = (H5PaymentEntrance) this.g.read2(jsonReader);
                            Unit unit192 = Unit.a;
                            h5PaymentEntrance = h5PaymentEntrance2;
                        }
                        break;
                    case 2002605743:
                        if (strNextName.equals("im_switch")) {
                            JsonToken jsonTokenPeek59 = jsonReader.peek();
                            i2 = jsonTokenPeek59 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek59.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit193 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool30 = (Boolean) a().read2(jsonReader);
                                    if (bool30 != null) {
                                        zNextBoolean28 = bool30.booleanValue();
                                        Unit unit194 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean28 = jsonReader.nextBoolean();
                                    Unit unit195 = Unit.a;
                                }
                                z29 = zNextBoolean28;
                            }
                            break;
                        }
                        break;
                    case 2059298962:
                        if (strNextName.equals("test_group")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList2 = null;
                            } else {
                                arrayList2 = new ArrayList<>();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    UserTestGroupInfo userTestGroupInfo = (UserTestGroupInfo) this.c.read2(jsonReader);
                                    if (userTestGroupInfo != null) {
                                        arrayList2.add(userTestGroupInfo);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit196 = Unit.a;
                            arrayList3 = arrayList2;
                        }
                        break;
                    case 2061971241:
                        if (strNextName.equals("third_pay_compliance_switch")) {
                            JsonToken jsonTokenPeek60 = jsonReader.peek();
                            i2 = jsonTokenPeek60 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek60.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit197 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool31 = (Boolean) a().read2(jsonReader);
                                    if (bool31 != null) {
                                        zNextBoolean29 = bool31.booleanValue();
                                        Unit unit198 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean29 = jsonReader.nextBoolean();
                                    Unit unit199 = Unit.a;
                                }
                                z25 = zNextBoolean29;
                            }
                            break;
                        }
                        break;
                    case 2081698724:
                        if (strNextName.equals("is_auto")) {
                            JsonToken jsonTokenPeek61 = jsonReader.peek();
                            i2 = jsonTokenPeek61 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek61.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit200 = Unit.a;
                                num = null;
                            } else {
                                if (i2 != 2) {
                                    numValueOf6 = (Integer) d().read2(jsonReader);
                                    Unit unit201 = Unit.a;
                                } else {
                                    numValueOf6 = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit202 = Unit.a;
                                }
                                num = numValueOf6;
                            }
                        }
                        break;
                    case 2088613600:
                        if (strNextName.equals("earn_rewards_tab_switch")) {
                            JsonToken jsonTokenPeek62 = jsonReader.peek();
                            i2 = jsonTokenPeek62 != null ? zwa.$EnumSwitchMapping$0[jsonTokenPeek62.ordinal()] : -1;
                            if (i2 == 1) {
                                jsonReader.nextNull();
                                Unit unit203 = Unit.a;
                            } else {
                                if (i2 != 4) {
                                    Boolean bool32 = (Boolean) a().read2(jsonReader);
                                    if (bool32 != null) {
                                        zNextBoolean = bool32.booleanValue();
                                        Unit unit204 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean = jsonReader.nextBoolean();
                                    Unit unit205 = Unit.a;
                                }
                                z5 = zNextBoolean;
                            }
                            break;
                        }
                        break;
                    default:
                        break;
                }
            }
            jsonReader.skipValue();
            Unit unit206 = Unit.a;
        }
        jsonReader.endObject();
        return new UserInfo(i3, str, str2, num, num2, userInfoDetail, z, i4, i5, i6, arrayList3, z2, i7, z3, z4, z5, z6, z7, i8, z8, permissionSwitch, paymentProcessEmailBindSwitch2, z9, hallLoginRewardSwitch2, bool, bool2, h5PaymentEntrance, z10, z11, accountBannedInfo, subscribeInfoText, z12, z13, webEarnRewardInfo2, vipLimitTimePopupConfig, cancelRetainPopupConfig, bool3, i9, comebackPackagePop, ecpmGrade2, i10, startAdSwitch, z14, i11, i12, z15, z16, str3, z17, z18, num3, num4, z19, z20, z21, num5, num6, z22, thirdPayDiscount, z23, z24, i13, i14, i15, subscriptionManagementEntryInfo, str4, z25, z26, str5, emailBindDialogConfig, i16, subScribeSuccessPopupInfo, z27, i17, z28, str6, z29, i18, i19, j, list);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public HallBookBean k(JsonReader jsonReader) throws IOException {
        String str;
        String str2;
        String strNextString;
        int iNextInt;
        long jNextLong;
        int iNextInt2;
        boolean zNextBoolean;
        int iNextInt3;
        String strNextString2;
        String strNextString3;
        Integer numValueOf;
        int iNextInt4;
        ArrayList arrayList;
        String strNextString4;
        String strNextString5;
        int iNextInt5;
        ArrayList arrayList2;
        String strNextString6;
        int iNextInt6;
        ArrayList arrayList3;
        int iNextInt7;
        String strNextString7;
        int iNextInt8;
        String strNextString8;
        int iNextInt9;
        boolean zNextBoolean2;
        String strNextString9;
        int iNextInt10;
        long jNextLong2;
        String strNextString10;
        int iNextInt11;
        ArrayList arrayList4;
        boolean zNextBoolean3;
        int iNextInt12;
        int iNextInt13;
        int iNextInt14;
        String strNextString11;
        ArrayList arrayList5;
        String strNextString12;
        int iNextInt15;
        int iNextInt16;
        int iNextInt17;
        String strNextString13;
        boolean zNextBoolean4;
        boolean zNextBoolean5;
        int iNextInt18;
        long jNextLong3;
        long jNextLong4;
        float fNextDouble;
        String strNextString14;
        int iNextInt19;
        int iNextInt20;
        long jNextLong5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        String strNextString15;
        String strNextString16;
        int iNextInt21;
        int iNextInt22;
        long jNextLong6;
        ArrayList arrayList8;
        String strNextString17;
        int iNextInt23;
        int iNextInt24;
        int iNextInt25;
        int iNextInt26;
        String strNextString18;
        int iNextInt27;
        Integer numValueOf2;
        String strNextString19;
        ArrayList arrayList9;
        String strNextString20;
        int iNextInt28;
        String strNextString21;
        String strNextString22;
        int iNextInt29;
        String strNextString23;
        int iNextInt30;
        int iNextInt31;
        String strNextString24;
        int iNextInt32;
        String strNextString25;
        int iNextInt33;
        long jNextLong7;
        boolean zNextBoolean6;
        String strNextString26;
        boolean zNextBoolean7;
        String strNextString27;
        int iNextInt34;
        int iNextInt35;
        int iNextInt36;
        long jNextLong8;
        HallBookBean hallBookBean = (HallBookBean) this.x;
        jsonReader.getClass();
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String book_title = hallBookBean.getBook_title();
        String book_pic = hallBookBean.getBook_pic();
        String special_desc = hallBookBean.getSpecial_desc();
        List<String> theme = hallBookBean.getTheme();
        int chapter_count = hallBookBean.getChapter_count();
        long read_count = hallBookBean.getRead_count();
        String video_id = hallBookBean.getVideo_id();
        long duration = hallBookBean.getDuration();
        String share_text = hallBookBean.getShare_text();
        String book_share_url = hallBookBean.getBook_share_url();
        int chapter_index = hallBookBean.getChapter_index();
        int iIs_preview = hallBookBean.is_preview();
        long online_at = hallBookBean.getOnline_at();
        int set_remind = hallBookBean.getSet_remind();
        AdvertPopBean advert_pop = hallBookBean.getAdvert_pop();
        int video_level = hallBookBean.getVideo_level();
        String trailer_bookshelf_color = hallBookBean.getTrailer_bookshelf_color();
        boolean have_trailer = hallBookBean.getHave_trailer();
        boolean dramaBtnShowed = hallBookBean.getDramaBtnShowed();
        int free_status = hallBookBean.getFree_status();
        String free_date = hallBookBean.getFree_date();
        boolean zIsShowDrama = hallBookBean.isShowDrama();
        long playedTime = hallBookBean.getPlayedTime();
        int get_coupon_status = hallBookBean.getGet_coupon_status();
        int today_received_coupons = hallBookBean.getToday_received_coupons();
        StartPlay start_play = hallBookBean.getStart_play();
        boolean watch_recommend = hallBookBean.getWatch_recommend();
        boolean next_chapter_locked = hallBookBean.getNext_chapter_locked();
        String recall_level = hallBookBean.getRecall_level();
        String rank_level = hallBookBean.getRank_level();
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        String mark = hallBookBean.getMark();
        int read_progress = hallBookBean.getRead_progress();
        long read_sec = hallBookBean.getRead_sec();
        int display_type = hallBookBean.getDisplay_type();
        int item_type = hallBookBean.getItem_type();
        long score = hallBookBean.getScore();
        String title = hallBookBean.getTitle();
        String copywriting = hallBookBean.getCopywriting();
        List<TagBean> tag_list = hallBookBean.getTag_list();
        List<HallBookBean> rank_list = hallBookBean.getRank_list();
        int content_type = hallBookBean.getContent_type();
        List<HallActorRankBean> actor_rank_list = hallBookBean.getActor_rank_list();
        String gif_pic = hallBookBean.getGif_pic();
        String static_pic = hallBookBean.getStatic_pic();
        HallBannerInfo hallPic = hallBookBean.getHallPic();
        int ranking_rule = hallBookBean.getRanking_rule();
        int display_continue = hallBookBean.getDisplay_continue();
        Integer ranking_period = hallBookBean.getRanking_period();
        RankTag rank_tag = hallBookBean.getRank_tag();
        List<Cast> cast = hallBookBean.getCast();
        BookMarkInfo continue_watch = hallBookBean.getContinue_watch();
        String thumbnail_url = hallBookBean.getThumbnail_url();
        List<String> vtt_lang = hallBookBean.getVtt_lang();
        String hitFields = hallBookBean.getHitFields();
        int newBookMark = hallBookBean.getNewBookMark();
        String jumpTextKey = hallBookBean.getJumpTextKey();
        int leftDays = hallBookBean.getLeftDays();
        long continueWatchSec = hallBookBean.getContinueWatchSec();
        KoreanRating koreanRating = hallBookBean.getKoreanRating();
        String bookSubTitle = hallBookBean.getBookSubTitle();
        AiContentTag aiTag = hallBookBean.getAiTag();
        int readEpisode = hallBookBean.getReadEpisode();
        int bookGenre = hallBookBean.getBookGenre();
        int bookSource = hallBookBean.getBookSource();
        String seriesTitle = hallBookBean.getSeriesTitle();
        String seriesId = hallBookBean.getSeriesId();
        int count = hallBookBean.getCount();
        List<BookDetailSeriesItem> list = hallBookBean.getList();
        HallBookSeries series = hallBookBean.getSeries();
        int sortType = hallBookBean.getSortType();
        String rankListConditions = hallBookBean.getRankListConditions();
        PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
        SeriesCombineInfo playList = hallBookBean.getPlayList();
        String online_at_timeline_text = hallBookBean.getOnline_at_timeline_text();
        String online_at_text = hallBookBean.getOnline_at_text();
        String seasonName = hallBookBean.getSeasonName();
        String book_id = hallBookBean.getBook_id();
        String t_book_id = hallBookBean.getT_book_id();
        String chapter_id = hallBookBean.getChapter_id();
        String play_info = hallBookBean.getPlay_info();
        int like_count = hallBookBean.getLike_count();
        int collect_count = hallBookBean.getCollect_count();
        int is_collect = hallBookBean.getIs_collect();
        int is_like = hallBookBean.getIs_like();
        int screen_mode = hallBookBean.getScreen_mode();
        int video_type = hallBookBean.getVideo_type();
        int serial_number = hallBookBean.getSerial_number();
        String video_pic = hallBookBean.getVideo_pic();
        AdvUnlockEntity advUnlock = hallBookBean.getAdvUnlock();
        MapleAdInfo advert = hallBookBean.getAdvert();
        int book_type = hallBookBean.getBook_type();
        int unlockOptimize = hallBookBean.getUnlockOptimize();
        int startPlayDuration = hallBookBean.getStartPlayDuration();
        String report = hallBookBean.getReport();
        int earn_reward_guide = hallBookBean.getEarn_reward_guide();
        boolean has_unfinished_tasks = hallBookBean.getHas_unfinished_tasks();
        int earn_reward_count_down = hallBookBean.getEarn_reward_count_down();
        long requestLocalTime = hallBookBean.getRequestLocalTime();
        List<String> advUnlockChapters = hallBookBean.getAdvUnlockChapters();
        boolean autoUnlockSwitch = hallBookBean.getAutoUnlockSwitch();
        int is_lock = hallBookBean.getIs_lock();
        float aspectRatio = hallBookBean.getAspectRatio();
        int ad_vip_locked = hallBookBean.getAd_vip_locked();
        int vipSneakPeek = hallBookBean.getVipSneakPeek();
        List<String> insertScreenAdvChapterId = hallBookBean.getInsertScreenAdvChapterId();
        Integer hdExperienceWarmUpSec = hallBookBean.getHdExperienceWarmUpSec();
        AdStrategyReportInfo ad_strategy_report_info = hallBookBean.getAd_strategy_report_info();
        int rent_count_down = hallBookBean.getRent_count_down();
        jsonReader.beginObject();
        int i2 = rent_count_down;
        int iNextInt37 = like_count;
        String strNextString28 = play_info;
        int i3 = collect_count;
        int i4 = is_collect;
        int i5 = is_like;
        int i6 = screen_mode;
        int i7 = video_type;
        int i8 = serial_number;
        String str3 = video_pic;
        AdvUnlockEntity advUnlockEntity = advUnlock;
        MapleAdInfo mapleAdInfo = advert;
        int i9 = book_type;
        int i10 = unlockOptimize;
        int i11 = startPlayDuration;
        String str4 = report;
        int i12 = earn_reward_guide;
        boolean z = has_unfinished_tasks;
        int i13 = earn_reward_count_down;
        long j = requestLocalTime;
        List<String> list2 = advUnlockChapters;
        boolean z2 = autoUnlockSwitch;
        int i14 = is_lock;
        float f = aspectRatio;
        int i15 = ad_vip_locked;
        int i16 = vipSneakPeek;
        List<String> list3 = insertScreenAdvChapterId;
        Integer num = hdExperienceWarmUpSec;
        AdStrategyReportInfo adStrategyReportInfo = ad_strategy_report_info;
        String str5 = book_title;
        String strNextString29 = book_id;
        String str6 = online_at_timeline_text;
        String str7 = rankListConditions;
        List list4 = list;
        String str8 = seriesTitle;
        int i17 = readEpisode;
        KoreanRating koreanRating2 = koreanRating;
        int i18 = leftDays;
        String str9 = hitFields;
        BookMarkInfo bookMarkInfo = continue_watch;
        Integer num2 = ranking_period;
        HallBannerInfo hallBannerInfo = hallPic;
        List list5 = actor_rank_list;
        List list6 = tag_list;
        String str10 = book_pic;
        String strNextString30 = t_book_id;
        String str11 = online_at_text;
        PreferenceEntryInfo preferenceEntryInfo = userPreference;
        HallBookSeries hallBookSeries = series;
        String str12 = seriesId;
        int i19 = bookGenre;
        String str13 = bookSubTitle;
        String str14 = special_desc;
        List list7 = theme;
        String strNextString31 = chapter_id;
        String str15 = seasonName;
        SeriesCombineInfo seriesCombineInfo = playList;
        int i20 = sortType;
        int i21 = count;
        int i22 = bookSource;
        AiContentTag aiContentTag = aiTag;
        long j2 = continueWatchSec;
        int i23 = newBookMark;
        String str16 = jumpTextKey;
        String str17 = thumbnail_url;
        List list8 = vtt_lang;
        RankTag rankTag = rank_tag;
        List list9 = cast;
        int i24 = ranking_rule;
        int i25 = display_continue;
        String str18 = gif_pic;
        String str19 = static_pic;
        List list10 = rank_list;
        int i26 = content_type;
        String str20 = title;
        String str21 = copywriting;
        int i27 = item_type;
        long j3 = score;
        long j4 = read_sec;
        int i28 = display_type;
        BookMarkInfo bookMarkInfo2 = book_mark;
        String str22 = mark;
        int i29 = read_progress;
        boolean z3 = next_chapter_locked;
        String str23 = recall_level;
        String str24 = rank_level;
        int i30 = today_received_coupons;
        StartPlay startPlay = start_play;
        boolean z4 = watch_recommend;
        long j5 = playedTime;
        int i31 = get_coupon_status;
        int i32 = free_status;
        String str25 = free_date;
        boolean z5 = zIsShowDrama;
        String str26 = trailer_bookshelf_color;
        boolean z6 = have_trailer;
        boolean z7 = dramaBtnShowed;
        int i33 = set_remind;
        AdvertPopBean advertPopBean = advert_pop;
        int i34 = video_level;
        int i35 = iIs_preview;
        long j6 = online_at;
        String str27 = share_text;
        String str28 = book_share_url;
        int i36 = chapter_index;
        String str29 = video_id;
        long j7 = duration;
        int i37 = chapter_count;
        long j8 = read_count;
        while (jsonReader.hasNext()) {
            String str30 = strNextString31;
            String strNextName = jsonReader.nextName();
            if (strNextName != null) {
                int iHashCode = strNextName.hashCode();
                str = str5;
                TypeAdapter typeAdapter = this.d;
                str2 = str10;
                int i38 = 1;
                switch (iHashCode) {
                    case -2141142810:
                        if (strNextName.equals("item_type")) {
                            JsonToken jsonTokenPeek = jsonReader.peek();
                            int i39 = jsonTokenPeek != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek.ordinal()] : -1;
                            if (i39 != 1) {
                                if (i39 != 3) {
                                    Integer num3 = (Integer) e().read2(jsonReader);
                                    if (num3 != null) {
                                        iNextInt = num3.intValue();
                                        Unit unit = Unit.a;
                                    }
                                } else {
                                    iNextInt = jsonReader.nextInt();
                                    Unit unit2 = Unit.a;
                                }
                                i27 = iNextInt;
                            } else {
                                jsonReader.nextNull();
                                Unit unit3 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1992012396:
                        if (strNextName.equals("duration")) {
                            JsonToken jsonTokenPeek2 = jsonReader.peek();
                            int i40 = jsonTokenPeek2 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek2.ordinal()] : -1;
                            if (i40 != 1) {
                                if (i40 != 3) {
                                    Long l = (Long) g().read2(jsonReader);
                                    if (l != null) {
                                        jNextLong = l.longValue();
                                        Unit unit4 = Unit.a;
                                    }
                                } else {
                                    jNextLong = jsonReader.nextLong();
                                    Unit unit5 = Unit.a;
                                }
                                j7 = jNextLong;
                            } else {
                                jsonReader.nextNull();
                                Unit unit6 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1879613846:
                        if (strNextName.equals("startPlayDuration")) {
                            JsonToken jsonTokenPeek3 = jsonReader.peek();
                            int i41 = jsonTokenPeek3 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek3.ordinal()] : -1;
                            if (i41 != 1) {
                                if (i41 != 3) {
                                    Integer num4 = (Integer) e().read2(jsonReader);
                                    if (num4 != null) {
                                        iNextInt2 = num4.intValue();
                                        Unit unit7 = Unit.a;
                                    }
                                } else {
                                    iNextInt2 = jsonReader.nextInt();
                                    Unit unit8 = Unit.a;
                                }
                                i11 = iNextInt2;
                            } else {
                                jsonReader.nextNull();
                                Unit unit9 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1877839143:
                        if (strNextName.equals("play_info")) {
                            JsonToken jsonTokenPeek4 = jsonReader.peek();
                            int i42 = jsonTokenPeek4 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek4.ordinal()] : -1;
                            if (i42 == 1) {
                                jsonReader.nextNull();
                                Unit unit10 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                strNextString28 = null;
                            } else {
                                if (i42 != 2) {
                                    strNextString28 = (String) i().read2(jsonReader);
                                    Unit unit11 = Unit.a;
                                } else {
                                    strNextString28 = jsonReader.nextString();
                                    Unit unit12 = Unit.a;
                                }
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1877754167:
                        if (strNextName.equals("play_list")) {
                            SeriesCombineInfo seriesCombineInfo2 = (SeriesCombineInfo) this.p.read2(jsonReader);
                            Unit unit13 = Unit.a;
                            seriesCombineInfo = seriesCombineInfo2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1862438401:
                        if (strNextName.equals("auto_unlock_switch")) {
                            JsonToken jsonTokenPeek5 = jsonReader.peek();
                            int i43 = jsonTokenPeek5 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek5.ordinal()] : -1;
                            if (i43 != 1) {
                                if (i43 != 4) {
                                    Boolean bool = (Boolean) b().read2(jsonReader);
                                    if (bool != null) {
                                        zNextBoolean = bool.booleanValue();
                                        Unit unit14 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean = jsonReader.nextBoolean();
                                    Unit unit15 = Unit.a;
                                }
                                z2 = zNextBoolean;
                            } else {
                                jsonReader.nextNull();
                                Unit unit16 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1845212395:
                        if (strNextName.equals("is_collect")) {
                            JsonToken jsonTokenPeek6 = jsonReader.peek();
                            int i44 = jsonTokenPeek6 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek6.ordinal()] : -1;
                            if (i44 != 1) {
                                if (i44 != 3) {
                                    Integer num5 = (Integer) e().read2(jsonReader);
                                    if (num5 != null) {
                                        iNextInt3 = num5.intValue();
                                        Unit unit17 = Unit.a;
                                    }
                                } else {
                                    iNextInt3 = jsonReader.nextInt();
                                    Unit unit18 = Unit.a;
                                }
                                i4 = iNextInt3;
                            } else {
                                jsonReader.nextNull();
                                Unit unit19 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1787969139:
                        if (strNextName.equals("share_text")) {
                            JsonToken jsonTokenPeek7 = jsonReader.peek();
                            int i45 = jsonTokenPeek7 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek7.ordinal()] : -1;
                            if (i45 == 1) {
                                jsonReader.nextNull();
                                Unit unit20 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str27 = null;
                            } else {
                                if (i45 != 2) {
                                    strNextString2 = (String) i().read2(jsonReader);
                                    Unit unit21 = Unit.a;
                                } else {
                                    strNextString2 = jsonReader.nextString();
                                    Unit unit22 = Unit.a;
                                }
                                str27 = strNextString2;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1779174451:
                        if (strNextName.equals("online_at_text")) {
                            JsonToken jsonTokenPeek8 = jsonReader.peek();
                            int i46 = jsonTokenPeek8 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek8.ordinal()] : -1;
                            if (i46 == 1) {
                                jsonReader.nextNull();
                                Unit unit23 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str11 = null;
                            } else {
                                if (i46 != 2) {
                                    strNextString3 = (String) i().read2(jsonReader);
                                    Unit unit24 = Unit.a;
                                } else {
                                    strNextString3 = jsonReader.nextString();
                                    Unit unit25 = Unit.a;
                                }
                                str11 = strNextString3;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1748460054:
                        if (strNextName.equals("ranking_period")) {
                            JsonToken jsonTokenPeek9 = jsonReader.peek();
                            int i47 = jsonTokenPeek9 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek9.ordinal()] : -1;
                            if (i47 == 1) {
                                jsonReader.nextNull();
                                Unit unit26 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                num2 = null;
                            } else {
                                if (i47 != 3) {
                                    numValueOf = (Integer) e().read2(jsonReader);
                                    Unit unit27 = Unit.a;
                                } else {
                                    numValueOf = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit28 = Unit.a;
                                }
                                num2 = numValueOf;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1667361619:
                        if (strNextName.equals("book_genre")) {
                            JsonToken jsonTokenPeek10 = jsonReader.peek();
                            int i48 = jsonTokenPeek10 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek10.ordinal()] : -1;
                            if (i48 != 1) {
                                if (i48 != 3) {
                                    Integer num6 = (Integer) e().read2(jsonReader);
                                    if (num6 != null) {
                                        iNextInt4 = num6.intValue();
                                        Unit unit29 = Unit.a;
                                    }
                                } else {
                                    iNextInt4 = jsonReader.nextInt();
                                    Unit unit30 = Unit.a;
                                }
                                i19 = iNextInt4;
                            } else {
                                jsonReader.nextNull();
                                Unit unit31 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1658630393:
                        if (strNextName.equals("actor_rank_list")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    HallActorRankBean hallActorRankBean = (HallActorRankBean) this.g.read2(jsonReader);
                                    if (hallActorRankBean != null) {
                                        arrayList.add(hallActorRankBean);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit32 = Unit.a;
                            list5 = arrayList;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1655231102:
                        if (strNextName.equals("book_title")) {
                            JsonToken jsonTokenPeek11 = jsonReader.peek();
                            int i49 = jsonTokenPeek11 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek11.ordinal()] : -1;
                            if (i49 == 1) {
                                jsonReader.nextNull();
                                Unit unit33 = Unit.a;
                                strNextString31 = str30;
                                str10 = str2;
                                str5 = null;
                            } else {
                                if (i49 != 2) {
                                    strNextString4 = (String) i().read2(jsonReader);
                                    Unit unit34 = Unit.a;
                                } else {
                                    strNextString4 = jsonReader.nextString();
                                    Unit unit35 = Unit.a;
                                }
                                str5 = strNextString4;
                                strNextString31 = str30;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1643584298:
                        if (strNextName.equals("recall_level")) {
                            JsonToken jsonTokenPeek12 = jsonReader.peek();
                            int i50 = jsonTokenPeek12 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek12.ordinal()] : -1;
                            if (i50 == 1) {
                                jsonReader.nextNull();
                                Unit unit36 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str23 = null;
                            } else {
                                if (i50 != 2) {
                                    strNextString5 = (String) i().read2(jsonReader);
                                    Unit unit37 = Unit.a;
                                } else {
                                    strNextString5 = jsonReader.nextString();
                                    Unit unit38 = Unit.a;
                                }
                                str23 = strNextString5;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1617835906:
                        if (strNextName.equals("video_type")) {
                            JsonToken jsonTokenPeek13 = jsonReader.peek();
                            int i51 = jsonTokenPeek13 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek13.ordinal()] : -1;
                            if (i51 != 1) {
                                if (i51 != 3) {
                                    Integer num7 = (Integer) e().read2(jsonReader);
                                    if (num7 != null) {
                                        iNextInt5 = num7.intValue();
                                        Unit unit39 = Unit.a;
                                    }
                                } else {
                                    iNextInt5 = jsonReader.nextInt();
                                    Unit unit40 = Unit.a;
                                }
                                i7 = iNextInt5;
                            } else {
                                jsonReader.nextNull();
                                Unit unit41 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1573262095:
                        if (strNextName.equals("start_play")) {
                            StartPlay startPlay2 = (StartPlay) this.c.read2(jsonReader);
                            Unit unit42 = Unit.a;
                            startPlay = startPlay2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1518535913:
                        if (strNextName.equals("vtt_lang")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList2 = null;
                            } else {
                                arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    JsonToken jsonTokenPeek14 = jsonReader.peek();
                                    int i52 = jsonTokenPeek14 == null ? -1 : zd4.$EnumSwitchMapping$0[jsonTokenPeek14.ordinal()];
                                    if (i52 == 1) {
                                        jsonReader.nextNull();
                                        Unit unit43 = Unit.a;
                                    } else if (i52 != 2) {
                                        String str31 = (String) i().read2(jsonReader);
                                        if (str31 != null) {
                                            arrayList2.add(str31);
                                        }
                                    } else {
                                        arrayList2.add(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit44 = Unit.a;
                            list8 = arrayList2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1421971500:
                        if (strNextName.equals("advert")) {
                            MapleAdInfo mapleAdInfo2 = (MapleAdInfo) this.r.read2(jsonReader);
                            Unit unit45 = Unit.a;
                            mapleAdInfo = mapleAdInfo2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1418025213:
                        if (strNextName.equals("ai_tag")) {
                            AiContentTag aiContentTag2 = (AiContentTag) this.l.read2(jsonReader);
                            Unit unit46 = Unit.a;
                            aiContentTag = aiContentTag2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1265040809:
                        if (strNextName.equals("special_desc")) {
                            JsonToken jsonTokenPeek15 = jsonReader.peek();
                            int i53 = jsonTokenPeek15 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek15.ordinal()] : -1;
                            if (i53 == 1) {
                                jsonReader.nextNull();
                                Unit unit47 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str14 = null;
                            } else {
                                if (i53 != 2) {
                                    strNextString6 = (String) i().read2(jsonReader);
                                    Unit unit48 = Unit.a;
                                } else {
                                    strNextString6 = jsonReader.nextString();
                                    Unit unit49 = Unit.a;
                                }
                                str14 = strNextString6;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1212100734:
                        if (strNextName.equals("set_remind")) {
                            JsonToken jsonTokenPeek16 = jsonReader.peek();
                            int i54 = jsonTokenPeek16 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek16.ordinal()] : -1;
                            if (i54 != 1) {
                                if (i54 != 3) {
                                    Integer num8 = (Integer) e().read2(jsonReader);
                                    if (num8 != null) {
                                        iNextInt6 = num8.intValue();
                                        Unit unit50 = Unit.a;
                                    }
                                } else {
                                    iNextInt6 = jsonReader.nextInt();
                                    Unit unit51 = Unit.a;
                                }
                                i33 = iNextInt6;
                            } else {
                                jsonReader.nextNull();
                                Unit unit52 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1209641771:
                        if (strNextName.equals("adv_unlock_chapters")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList3 = null;
                            } else {
                                arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    JsonToken jsonTokenPeek17 = jsonReader.peek();
                                    int i55 = jsonTokenPeek17 == null ? -1 : zd4.$EnumSwitchMapping$0[jsonTokenPeek17.ordinal()];
                                    if (i55 == 1) {
                                        jsonReader.nextNull();
                                        Unit unit53 = Unit.a;
                                    } else if (i55 != 2) {
                                        String str32 = (String) i().read2(jsonReader);
                                        if (str32 != null) {
                                            arrayList3.add(str32);
                                        }
                                    } else {
                                        arrayList3.add(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit54 = Unit.a;
                            list2 = arrayList3;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1179762421:
                        if (strNextName.equals("is_new")) {
                            JsonToken jsonTokenPeek18 = jsonReader.peek();
                            int i56 = jsonTokenPeek18 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek18.ordinal()] : -1;
                            if (i56 != 1) {
                                if (i56 != 3) {
                                    Integer num9 = (Integer) e().read2(jsonReader);
                                    if (num9 != null) {
                                        iNextInt7 = num9.intValue();
                                        Unit unit55 = Unit.a;
                                    }
                                } else {
                                    iNextInt7 = jsonReader.nextInt();
                                    Unit unit56 = Unit.a;
                                }
                                i23 = iNextInt7;
                            } else {
                                jsonReader.nextNull();
                                Unit unit57 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1152405033:
                        if (strNextName.equals("advUnlock")) {
                            AdvUnlockEntity advUnlockEntity2 = (AdvUnlockEntity) this.q.read2(jsonReader);
                            Unit unit58 = Unit.a;
                            advUnlockEntity = advUnlockEntity2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1135697095:
                        if (strNextName.equals("book_share_url")) {
                            JsonToken jsonTokenPeek19 = jsonReader.peek();
                            int i57 = jsonTokenPeek19 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek19.ordinal()] : -1;
                            if (i57 == 1) {
                                jsonReader.nextNull();
                                Unit unit59 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str28 = null;
                            } else {
                                if (i57 != 2) {
                                    strNextString7 = (String) i().read2(jsonReader);
                                    Unit unit60 = Unit.a;
                                } else {
                                    strNextString7 = jsonReader.nextString();
                                    Unit unit61 = Unit.a;
                                }
                                str28 = strNextString7;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1118564934:
                        if (strNextName.equals("collect_count")) {
                            JsonToken jsonTokenPeek20 = jsonReader.peek();
                            int i58 = jsonTokenPeek20 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek20.ordinal()] : -1;
                            if (i58 != 1) {
                                if (i58 != 3) {
                                    Integer num10 = (Integer) e().read2(jsonReader);
                                    if (num10 != null) {
                                        iNextInt8 = num10.intValue();
                                        Unit unit62 = Unit.a;
                                    }
                                } else {
                                    iNextInt8 = jsonReader.nextInt();
                                    Unit unit63 = Unit.a;
                                }
                                i3 = iNextInt8;
                            } else {
                                jsonReader.nextNull();
                                Unit unit64 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1103859765:
                        if (strNextName.equals("online_at_timeline_text")) {
                            JsonToken jsonTokenPeek21 = jsonReader.peek();
                            int i59 = jsonTokenPeek21 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek21.ordinal()] : -1;
                            if (i59 == 1) {
                                jsonReader.nextNull();
                                Unit unit65 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str6 = null;
                            } else {
                                if (i59 != 2) {
                                    strNextString8 = (String) i().read2(jsonReader);
                                    Unit unit66 = Unit.a;
                                } else {
                                    strNextString8 = jsonReader.nextString();
                                    Unit unit67 = Unit.a;
                                }
                                str6 = strNextString8;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -1083386522:
                        if (strNextName.equals("t_book_id")) {
                            JsonToken jsonTokenPeek22 = jsonReader.peek();
                            int i60 = jsonTokenPeek22 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek22.ordinal()] : -1;
                            if (i60 == 1) {
                                jsonReader.nextNull();
                                Unit unit68 = Unit.a;
                            } else if (i60 != 2) {
                                String str33 = (String) i().read2(jsonReader);
                                if (str33 != null) {
                                    Unit unit69 = Unit.a;
                                    strNextString30 = str33;
                                }
                            } else {
                                strNextString30 = jsonReader.nextString();
                                strNextString30.getClass();
                                Unit unit70 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1072731991:
                        if (strNextName.equals("ad_strategy_report_info")) {
                            AdStrategyReportInfo adStrategyReportInfo2 = (AdStrategyReportInfo) this.s.read2(jsonReader);
                            Unit unit71 = Unit.a;
                            adStrategyReportInfo = adStrategyReportInfo2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -1005737720:
                        if (strNextName.equals("vip_sneak_peek")) {
                            JsonToken jsonTokenPeek23 = jsonReader.peek();
                            int i61 = jsonTokenPeek23 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek23.ordinal()] : -1;
                            if (i61 != 1) {
                                if (i61 != 3) {
                                    Integer num11 = (Integer) e().read2(jsonReader);
                                    if (num11 != null) {
                                        iNextInt9 = num11.intValue();
                                        Unit unit72 = Unit.a;
                                    }
                                } else {
                                    iNextInt9 = jsonReader.nextInt();
                                    Unit unit73 = Unit.a;
                                }
                                i16 = iNextInt9;
                            } else {
                                jsonReader.nextNull();
                                Unit unit74 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -969320116:
                        if (strNextName.equals("watch_recommend")) {
                            JsonToken jsonTokenPeek24 = jsonReader.peek();
                            int i62 = jsonTokenPeek24 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek24.ordinal()] : -1;
                            if (i62 != 1) {
                                if (i62 != 4) {
                                    Boolean bool2 = (Boolean) b().read2(jsonReader);
                                    if (bool2 != null) {
                                        zNextBoolean2 = bool2.booleanValue();
                                        Unit unit75 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean2 = jsonReader.nextBoolean();
                                    Unit unit76 = Unit.a;
                                }
                                z4 = zNextBoolean2;
                            } else {
                                jsonReader.nextNull();
                                Unit unit77 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -934521548:
                        if (strNextName.equals("report")) {
                            JsonToken jsonTokenPeek25 = jsonReader.peek();
                            int i63 = jsonTokenPeek25 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek25.ordinal()] : -1;
                            if (i63 == 1) {
                                jsonReader.nextNull();
                                Unit unit78 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str4 = null;
                            } else {
                                if (i63 != 2) {
                                    strNextString9 = (String) i().read2(jsonReader);
                                    Unit unit79 = Unit.a;
                                } else {
                                    strNextString9 = jsonReader.nextString();
                                    Unit unit80 = Unit.a;
                                }
                                str4 = strNextString9;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -905838985:
                        if (strNextName.equals("series")) {
                            HallBookSeries hallBookSeries2 = (HallBookSeries) this.n.read2(jsonReader);
                            Unit unit81 = Unit.a;
                            hallBookSeries = hallBookSeries2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -875298940:
                        if (strNextName.equals("display_continue")) {
                            JsonToken jsonTokenPeek26 = jsonReader.peek();
                            int i64 = jsonTokenPeek26 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek26.ordinal()] : -1;
                            if (i64 != 1) {
                                if (i64 != 3) {
                                    Integer num12 = (Integer) e().read2(jsonReader);
                                    if (num12 != null) {
                                        iNextInt10 = num12.intValue();
                                        Unit unit82 = Unit.a;
                                    }
                                } else {
                                    iNextInt10 = jsonReader.nextInt();
                                    Unit unit83 = Unit.a;
                                }
                                i25 = iNextInt10;
                            } else {
                                jsonReader.nextNull();
                                Unit unit84 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -867202520:
                        if (strNextName.equals("read_sec")) {
                            JsonToken jsonTokenPeek27 = jsonReader.peek();
                            int i65 = jsonTokenPeek27 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek27.ordinal()] : -1;
                            if (i65 != 1) {
                                if (i65 != 3) {
                                    Long l2 = (Long) g().read2(jsonReader);
                                    if (l2 != null) {
                                        jNextLong2 = l2.longValue();
                                        Unit unit85 = Unit.a;
                                    }
                                } else {
                                    jNextLong2 = jsonReader.nextLong();
                                    Unit unit86 = Unit.a;
                                }
                                j4 = jNextLong2;
                            } else {
                                jsonReader.nextNull();
                                Unit unit87 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -859693465:
                        if (strNextName.equals("season_name")) {
                            JsonToken jsonTokenPeek28 = jsonReader.peek();
                            int i66 = jsonTokenPeek28 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek28.ordinal()] : -1;
                            if (i66 == 1) {
                                jsonReader.nextNull();
                                Unit unit88 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str15 = null;
                            } else {
                                if (i66 != 2) {
                                    strNextString10 = (String) i().read2(jsonReader);
                                    Unit unit89 = Unit.a;
                                } else {
                                    strNextString10 = jsonReader.nextString();
                                    Unit unit90 = Unit.a;
                                }
                                str15 = strNextString10;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -818091973:
                        if (strNextName.equals("earn_reward_count_down")) {
                            JsonToken jsonTokenPeek29 = jsonReader.peek();
                            int i67 = jsonTokenPeek29 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek29.ordinal()] : -1;
                            if (i67 != 1) {
                                if (i67 != 3) {
                                    Integer num13 = (Integer) e().read2(jsonReader);
                                    if (num13 != null) {
                                        iNextInt11 = num13.intValue();
                                        Unit unit91 = Unit.a;
                                    }
                                } else {
                                    iNextInt11 = jsonReader.nextInt();
                                    Unit unit92 = Unit.a;
                                }
                                i13 = iNextInt11;
                            } else {
                                jsonReader.nextNull();
                                Unit unit93 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -792455577:
                        if (strNextName.equals("like_count")) {
                            JsonToken jsonTokenPeek30 = jsonReader.peek();
                            int i68 = jsonTokenPeek30 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek30.ordinal()] : -1;
                            if (i68 == 1) {
                                jsonReader.nextNull();
                                Unit unit94 = Unit.a;
                            } else if (i68 != 3) {
                                Integer num14 = (Integer) e().read2(jsonReader);
                                if (num14 != null) {
                                    iNextInt37 = num14.intValue();
                                    Unit unit95 = Unit.a;
                                }
                            } else {
                                iNextInt37 = jsonReader.nextInt();
                                Unit unit96 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -764061149:
                        if (strNextName.equals("tag_list")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList4 = null;
                            } else {
                                arrayList4 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    TagBean tagBean = (TagBean) this.e.read2(jsonReader);
                                    if (tagBean != null) {
                                        arrayList4.add(tagBean);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit97 = Unit.a;
                            list6 = arrayList4;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -749910176:
                        if (strNextName.equals("isShowDrama")) {
                            JsonToken jsonTokenPeek31 = jsonReader.peek();
                            int i69 = jsonTokenPeek31 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek31.ordinal()] : -1;
                            if (i69 != 1) {
                                if (i69 != 4) {
                                    Boolean bool3 = (Boolean) b().read2(jsonReader);
                                    if (bool3 != null) {
                                        zNextBoolean3 = bool3.booleanValue();
                                        Unit unit98 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean3 = jsonReader.nextBoolean();
                                    Unit unit99 = Unit.a;
                                }
                                z5 = zNextBoolean3;
                            } else {
                                jsonReader.nextNull();
                                Unit unit100 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -748112539:
                        if (strNextName.equals("ranking_rule")) {
                            JsonToken jsonTokenPeek32 = jsonReader.peek();
                            int i70 = jsonTokenPeek32 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek32.ordinal()] : -1;
                            if (i70 != 1) {
                                if (i70 != 3) {
                                    Integer num15 = (Integer) e().read2(jsonReader);
                                    if (num15 != null) {
                                        iNextInt12 = num15.intValue();
                                        Unit unit101 = Unit.a;
                                    }
                                } else {
                                    iNextInt12 = jsonReader.nextInt();
                                    Unit unit102 = Unit.a;
                                }
                                i24 = iNextInt12;
                            } else {
                                jsonReader.nextNull();
                                Unit unit103 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -744263422:
                        if (strNextName.equals("get_coupon_status")) {
                            JsonToken jsonTokenPeek33 = jsonReader.peek();
                            int i71 = jsonTokenPeek33 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek33.ordinal()] : -1;
                            if (i71 != 1) {
                                if (i71 != 3) {
                                    Integer num16 = (Integer) e().read2(jsonReader);
                                    if (num16 != null) {
                                        iNextInt13 = num16.intValue();
                                        Unit unit104 = Unit.a;
                                    }
                                } else {
                                    iNextInt13 = jsonReader.nextInt();
                                    Unit unit105 = Unit.a;
                                }
                                i31 = iNextInt13;
                            } else {
                                jsonReader.nextNull();
                                Unit unit106 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -697907118:
                        if (strNextName.equals("read_episode")) {
                            JsonToken jsonTokenPeek34 = jsonReader.peek();
                            int i72 = jsonTokenPeek34 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek34.ordinal()] : -1;
                            if (i72 != 1) {
                                if (i72 != 3) {
                                    Integer num17 = (Integer) e().read2(jsonReader);
                                    if (num17 != null) {
                                        iNextInt14 = num17.intValue();
                                        Unit unit107 = Unit.a;
                                    }
                                } else {
                                    iNextInt14 = jsonReader.nextInt();
                                    Unit unit108 = Unit.a;
                                }
                                i17 = iNextInt14;
                            } else {
                                jsonReader.nextNull();
                                Unit unit109 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -684463161:
                        if (strNextName.equals("copywriting")) {
                            JsonToken jsonTokenPeek35 = jsonReader.peek();
                            int i73 = jsonTokenPeek35 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek35.ordinal()] : -1;
                            if (i73 == 1) {
                                jsonReader.nextNull();
                                Unit unit110 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str21 = null;
                            } else {
                                if (i73 != 2) {
                                    strNextString11 = (String) i().read2(jsonReader);
                                    Unit unit111 = Unit.a;
                                } else {
                                    strNextString11 = jsonReader.nextString();
                                    Unit unit112 = Unit.a;
                                }
                                str21 = strNextString11;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -641935151:
                        if (strNextName.equals("rank_list")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList5 = null;
                            } else {
                                arrayList5 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    HallBookBean hallBookBean2 = (HallBookBean) this.f.read2(jsonReader);
                                    if (hallBookBean2 != null) {
                                        arrayList5.add(hallBookBean2);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit113 = Unit.a;
                            list10 = arrayList5;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -569586717:
                        if (strNextName.equals("series_id")) {
                            JsonToken jsonTokenPeek36 = jsonReader.peek();
                            int i74 = jsonTokenPeek36 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek36.ordinal()] : -1;
                            if (i74 == 1) {
                                jsonReader.nextNull();
                                Unit unit114 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str12 = null;
                            } else {
                                if (i74 != 2) {
                                    strNextString12 = (String) i().read2(jsonReader);
                                    Unit unit115 = Unit.a;
                                } else {
                                    strNextString12 = jsonReader.nextString();
                                    Unit unit116 = Unit.a;
                                }
                                str12 = strNextString12;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -564272376:
                        if (strNextName.equals("ad_vip_locked")) {
                            JsonToken jsonTokenPeek37 = jsonReader.peek();
                            int i75 = jsonTokenPeek37 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek37.ordinal()] : -1;
                            if (i75 != 1) {
                                if (i75 != 3) {
                                    Integer num18 = (Integer) e().read2(jsonReader);
                                    if (num18 != null) {
                                        iNextInt15 = num18.intValue();
                                        Unit unit117 = Unit.a;
                                    }
                                } else {
                                    iNextInt15 = jsonReader.nextInt();
                                    Unit unit118 = Unit.a;
                                }
                                i15 = iNextInt15;
                            } else {
                                jsonReader.nextNull();
                                Unit unit119 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -548447763:
                        if (strNextName.equals("today_received_coupons")) {
                            JsonToken jsonTokenPeek38 = jsonReader.peek();
                            int i76 = jsonTokenPeek38 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek38.ordinal()] : -1;
                            if (i76 != 1) {
                                if (i76 != 3) {
                                    Integer num19 = (Integer) e().read2(jsonReader);
                                    if (num19 != null) {
                                        iNextInt16 = num19.intValue();
                                        Unit unit120 = Unit.a;
                                    }
                                } else {
                                    iNextInt16 = jsonReader.nextInt();
                                    Unit unit121 = Unit.a;
                                }
                                i30 = iNextInt16;
                            } else {
                                jsonReader.nextNull();
                                Unit unit122 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -528416074:
                        if (strNextName.equals("read_progress")) {
                            JsonToken jsonTokenPeek39 = jsonReader.peek();
                            int i77 = jsonTokenPeek39 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek39.ordinal()] : -1;
                            if (i77 != 1) {
                                if (i77 != 3) {
                                    Integer num20 = (Integer) e().read2(jsonReader);
                                    if (num20 != null) {
                                        iNextInt17 = num20.intValue();
                                        Unit unit123 = Unit.a;
                                    }
                                } else {
                                    iNextInt17 = jsonReader.nextInt();
                                    Unit unit124 = Unit.a;
                                }
                                i29 = iNextInt17;
                            } else {
                                jsonReader.nextNull();
                                Unit unit125 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -433932895:
                        if (strNextName.equals("free_date")) {
                            JsonToken jsonTokenPeek40 = jsonReader.peek();
                            int i78 = jsonTokenPeek40 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek40.ordinal()] : -1;
                            if (i78 == 1) {
                                jsonReader.nextNull();
                                Unit unit126 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str25 = null;
                            } else {
                                if (i78 != 2) {
                                    strNextString13 = (String) i().read2(jsonReader);
                                    Unit unit127 = Unit.a;
                                } else {
                                    strNextString13 = jsonReader.nextString();
                                    Unit unit128 = Unit.a;
                                }
                                str25 = strNextString13;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -357975247:
                        if (strNextName.equals("dramaBtnShowed")) {
                            JsonToken jsonTokenPeek41 = jsonReader.peek();
                            int i79 = jsonTokenPeek41 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek41.ordinal()] : -1;
                            if (i79 != 1) {
                                if (i79 != 4) {
                                    Boolean bool4 = (Boolean) b().read2(jsonReader);
                                    if (bool4 != null) {
                                        zNextBoolean4 = bool4.booleanValue();
                                        Unit unit129 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean4 = jsonReader.nextBoolean();
                                    Unit unit130 = Unit.a;
                                }
                                z7 = zNextBoolean4;
                            } else {
                                jsonReader.nextNull();
                                Unit unit131 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -271536840:
                        if (strNextName.equals("korean_rating")) {
                            KoreanRating koreanRating3 = (KoreanRating) this.k.read2(jsonReader);
                            Unit unit132 = Unit.a;
                            koreanRating2 = koreanRating3;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -257944228:
                        if (strNextName.equals("have_trailer")) {
                            JsonToken jsonTokenPeek42 = jsonReader.peek();
                            int i80 = jsonTokenPeek42 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek42.ordinal()] : -1;
                            if (i80 != 1) {
                                if (i80 != 4) {
                                    Boolean bool5 = (Boolean) b().read2(jsonReader);
                                    if (bool5 != null) {
                                        zNextBoolean5 = bool5.booleanValue();
                                        Unit unit133 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean5 = jsonReader.nextBoolean();
                                    Unit unit134 = Unit.a;
                                }
                                z6 = zNextBoolean5;
                            } else {
                                jsonReader.nextNull();
                                Unit unit135 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -185986495:
                        if (strNextName.equals("unlockOptimize")) {
                            JsonToken jsonTokenPeek43 = jsonReader.peek();
                            int i81 = jsonTokenPeek43 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek43.ordinal()] : -1;
                            if (i81 != 1) {
                                if (i81 != 3) {
                                    Integer num21 = (Integer) e().read2(jsonReader);
                                    if (num21 != null) {
                                        iNextInt18 = num21.intValue();
                                        Unit unit136 = Unit.a;
                                    }
                                } else {
                                    iNextInt18 = jsonReader.nextInt();
                                    Unit unit137 = Unit.a;
                                }
                                i10 = iNextInt18;
                            } else {
                                jsonReader.nextNull();
                                Unit unit138 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -172423898:
                        if (strNextName.equals("read_count")) {
                            JsonToken jsonTokenPeek44 = jsonReader.peek();
                            int i82 = jsonTokenPeek44 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek44.ordinal()] : -1;
                            if (i82 != 1) {
                                if (i82 != 3) {
                                    Long l3 = (Long) g().read2(jsonReader);
                                    if (l3 != null) {
                                        jNextLong3 = l3.longValue();
                                        Unit unit139 = Unit.a;
                                    }
                                } else {
                                    jNextLong3 = jsonReader.nextLong();
                                    Unit unit140 = Unit.a;
                                }
                                j8 = jNextLong3;
                            } else {
                                jsonReader.nextNull();
                                Unit unit141 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -151472737:
                        if (strNextName.equals("online_at")) {
                            JsonToken jsonTokenPeek45 = jsonReader.peek();
                            int i83 = jsonTokenPeek45 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek45.ordinal()] : -1;
                            if (i83 != 1) {
                                if (i83 != 3) {
                                    Long l4 = (Long) g().read2(jsonReader);
                                    if (l4 != null) {
                                        jNextLong4 = l4.longValue();
                                        Unit unit142 = Unit.a;
                                    }
                                } else {
                                    jNextLong4 = jsonReader.nextLong();
                                    Unit unit143 = Unit.a;
                                }
                                j6 = jNextLong4;
                            } else {
                                jsonReader.nextNull();
                                Unit unit144 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -124687921:
                        if (strNextName.equals("user_preference")) {
                            PreferenceEntryInfo preferenceEntryInfo2 = (PreferenceEntryInfo) this.o.read2(jsonReader);
                            Unit unit145 = Unit.a;
                            preferenceEntryInfo = preferenceEntryInfo2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -115006108:
                        if (strNextName.equals("aspect_ratio")) {
                            JsonToken jsonTokenPeek46 = jsonReader.peek();
                            int i84 = jsonTokenPeek46 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek46.ordinal()] : -1;
                            if (i84 != 1) {
                                if (i84 != 3) {
                                    Float f2 = (Float) c().read2(jsonReader);
                                    if (f2 != null) {
                                        fNextDouble = f2.floatValue();
                                        Unit unit146 = Unit.a;
                                    }
                                } else {
                                    fNextDouble = (float) jsonReader.nextDouble();
                                    Unit unit147 = Unit.a;
                                }
                                f = fNextDouble;
                            } else {
                                jsonReader.nextNull();
                                Unit unit148 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -109983687:
                        if (strNextName.equals("static_pic")) {
                            JsonToken jsonTokenPeek47 = jsonReader.peek();
                            int i85 = jsonTokenPeek47 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek47.ordinal()] : -1;
                            if (i85 == 1) {
                                jsonReader.nextNull();
                                Unit unit149 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str19 = null;
                            } else {
                                if (i85 != 2) {
                                    strNextString14 = (String) i().read2(jsonReader);
                                    Unit unit150 = Unit.a;
                                } else {
                                    strNextString14 = jsonReader.nextString();
                                    Unit unit151 = Unit.a;
                                }
                                str19 = strNextString14;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case -43281002:
                        if (strNextName.equals("screen_mode")) {
                            JsonToken jsonTokenPeek48 = jsonReader.peek();
                            int i86 = jsonTokenPeek48 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek48.ordinal()] : -1;
                            if (i86 != 1) {
                                if (i86 != 3) {
                                    Integer num22 = (Integer) e().read2(jsonReader);
                                    if (num22 != null) {
                                        iNextInt19 = num22.intValue();
                                        Unit unit152 = Unit.a;
                                    }
                                } else {
                                    iNextInt19 = jsonReader.nextInt();
                                    Unit unit153 = Unit.a;
                                }
                                i6 = iNextInt19;
                            } else {
                                jsonReader.nextNull();
                                Unit unit154 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case -11918021:
                        if (strNextName.equals("sort_type")) {
                            JsonToken jsonTokenPeek49 = jsonReader.peek();
                            int i87 = jsonTokenPeek49 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek49.ordinal()] : -1;
                            if (i87 != 1) {
                                if (i87 != 3) {
                                    Integer num23 = (Integer) e().read2(jsonReader);
                                    if (num23 != null) {
                                        iNextInt20 = num23.intValue();
                                        Unit unit155 = Unit.a;
                                    }
                                } else {
                                    iNextInt20 = jsonReader.nextInt();
                                    Unit unit156 = Unit.a;
                                }
                                i20 = iNextInt20;
                            } else {
                                jsonReader.nextNull();
                                Unit unit157 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 113745:
                        if (strNextName.equals(CampaignEx.JSON_AD_IMP_KEY)) {
                            JsonToken jsonTokenPeek50 = jsonReader.peek();
                            int i88 = jsonTokenPeek50 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek50.ordinal()] : -1;
                            if (i88 != 1) {
                                if (i88 != 3) {
                                    Long l5 = (Long) g().read2(jsonReader);
                                    if (l5 != null) {
                                        jNextLong5 = l5.longValue();
                                        Unit unit158 = Unit.a;
                                    }
                                } else {
                                    jNextLong5 = jsonReader.nextLong();
                                    Unit unit159 = Unit.a;
                                }
                                j2 = jNextLong5;
                            } else {
                                jsonReader.nextNull();
                                Unit unit160 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 3046207:
                        if (strNextName.equals("cast")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList6 = null;
                            } else {
                                arrayList6 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    Cast cast2 = (Cast) this.j.read2(jsonReader);
                                    if (cast2 != null) {
                                        arrayList6.add(cast2);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit161 = Unit.a;
                            list9 = arrayList6;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 3322014:
                        if (strNextName.equals("list")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList7 = null;
                            } else {
                                arrayList7 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) this.m.read2(jsonReader);
                                    if (bookDetailSeriesItem != null) {
                                        arrayList7.add(bookDetailSeriesItem);
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit162 = Unit.a;
                            list4 = arrayList7;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 3344077:
                        if (strNextName.equals("mark")) {
                            JsonToken jsonTokenPeek51 = jsonReader.peek();
                            int i89 = jsonTokenPeek51 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek51.ordinal()] : -1;
                            if (i89 != 1) {
                                if (i89 != 2) {
                                    strNextString15 = (String) i().read2(jsonReader);
                                    if (strNextString15 != null) {
                                        Unit unit163 = Unit.a;
                                    }
                                } else {
                                    strNextString15 = jsonReader.nextString();
                                    strNextString15.getClass();
                                    Unit unit164 = Unit.a;
                                }
                                str22 = strNextString15;
                            } else {
                                jsonReader.nextNull();
                                Unit unit165 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 16152141:
                        if (strNextName.equals("chapter_id")) {
                            JsonToken jsonTokenPeek52 = jsonReader.peek();
                            int i90 = jsonTokenPeek52 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek52.ordinal()] : -1;
                            if (i90 != 1) {
                                if (i90 != 2) {
                                    strNextString31 = (String) i().read2(jsonReader);
                                    if (strNextString31 != null) {
                                        Unit unit166 = Unit.a;
                                    }
                                } else {
                                    strNextString31 = jsonReader.nextString();
                                    strNextString31.getClass();
                                    Unit unit167 = Unit.a;
                                }
                                str5 = str;
                                str10 = str2;
                            } else {
                                jsonReader.nextNull();
                                Unit unit168 = Unit.a;
                            }
                            break;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 26799759:
                        if (strNextName.equals("gif_pic")) {
                            JsonToken jsonTokenPeek53 = jsonReader.peek();
                            int i91 = jsonTokenPeek53 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek53.ordinal()] : -1;
                            if (i91 == 1) {
                                jsonReader.nextNull();
                                Unit unit169 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str18 = null;
                            } else {
                                if (i91 != 2) {
                                    strNextString16 = (String) i().read2(jsonReader);
                                    Unit unit170 = Unit.a;
                                } else {
                                    strNextString16 = jsonReader.nextString();
                                    Unit unit171 = Unit.a;
                                }
                                str18 = strNextString16;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 48751909:
                        if (strNextName.equals("free_status")) {
                            JsonToken jsonTokenPeek54 = jsonReader.peek();
                            int i92 = jsonTokenPeek54 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek54.ordinal()] : -1;
                            if (i92 != 1) {
                                if (i92 != 3) {
                                    Integer num24 = (Integer) e().read2(jsonReader);
                                    if (num24 != null) {
                                        iNextInt21 = num24.intValue();
                                        Unit unit172 = Unit.a;
                                    }
                                } else {
                                    iNextInt21 = jsonReader.nextInt();
                                    Unit unit173 = Unit.a;
                                }
                                i32 = iNextInt21;
                            } else {
                                jsonReader.nextNull();
                                Unit unit174 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 64676401:
                        if (strNextName.equals("book_id")) {
                            JsonToken jsonTokenPeek55 = jsonReader.peek();
                            int i93 = jsonTokenPeek55 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek55.ordinal()] : -1;
                            if (i93 == 1) {
                                jsonReader.nextNull();
                                Unit unit175 = Unit.a;
                            } else if (i93 != 2) {
                                String str34 = (String) i().read2(jsonReader);
                                if (str34 != null) {
                                    Unit unit176 = Unit.a;
                                    strNextString29 = str34;
                                }
                            } else {
                                strNextString29 = jsonReader.nextString();
                                strNextString29.getClass();
                                Unit unit177 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 71780198:
                        if (strNextName.equals("advert_pop")) {
                            AdvertPopBean advertPopBean2 = (AdvertPopBean) this.b.read2(jsonReader);
                            Unit unit178 = Unit.a;
                            advertPopBean = advertPopBean2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 94851343:
                        if (strNextName.equals("count")) {
                            JsonToken jsonTokenPeek56 = jsonReader.peek();
                            int i94 = jsonTokenPeek56 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek56.ordinal()] : -1;
                            if (i94 != 1) {
                                if (i94 != 3) {
                                    Integer num25 = (Integer) e().read2(jsonReader);
                                    if (num25 != null) {
                                        iNextInt22 = num25.intValue();
                                        Unit unit179 = Unit.a;
                                    }
                                } else {
                                    iNextInt22 = jsonReader.nextInt();
                                    Unit unit180 = Unit.a;
                                }
                                i21 = iNextInt22;
                            } else {
                                jsonReader.nextNull();
                                Unit unit181 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 109264530:
                        if (strNextName.equals("score")) {
                            JsonToken jsonTokenPeek57 = jsonReader.peek();
                            int i95 = jsonTokenPeek57 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek57.ordinal()] : -1;
                            if (i95 != 1) {
                                if (i95 != 3) {
                                    Long l6 = (Long) g().read2(jsonReader);
                                    if (l6 != null) {
                                        jNextLong6 = l6.longValue();
                                        Unit unit182 = Unit.a;
                                    }
                                } else {
                                    jNextLong6 = jsonReader.nextLong();
                                    Unit unit183 = Unit.a;
                                }
                                j3 = jNextLong6;
                            } else {
                                jsonReader.nextNull();
                                Unit unit184 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 110327241:
                        if (strNextName.equals("theme")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList8 = null;
                            } else {
                                arrayList8 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    JsonToken jsonTokenPeek58 = jsonReader.peek();
                                    int i96 = jsonTokenPeek58 == null ? -1 : zd4.$EnumSwitchMapping$0[jsonTokenPeek58.ordinal()];
                                    if (i96 == 1) {
                                        jsonReader.nextNull();
                                        Unit unit185 = Unit.a;
                                    } else if (i96 != 2) {
                                        String str35 = (String) i().read2(jsonReader);
                                        if (str35 != null) {
                                            arrayList8.add(str35);
                                        }
                                    } else {
                                        arrayList8.add(jsonReader.nextString());
                                    }
                                }
                                jsonReader.endArray();
                            }
                            Unit unit186 = Unit.a;
                            list7 = arrayList8;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 110371416:
                        if (strNextName.equals("title")) {
                            JsonToken jsonTokenPeek59 = jsonReader.peek();
                            int i97 = jsonTokenPeek59 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek59.ordinal()] : -1;
                            if (i97 == 1) {
                                jsonReader.nextNull();
                                Unit unit187 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str20 = null;
                            } else {
                                if (i97 != 2) {
                                    strNextString17 = (String) i().read2(jsonReader);
                                    Unit unit188 = Unit.a;
                                } else {
                                    strNextString17 = jsonReader.nextString();
                                    Unit unit189 = Unit.a;
                                }
                                str20 = strNextString17;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 146997917:
                        if (strNextName.equals("chapter_count")) {
                            JsonToken jsonTokenPeek60 = jsonReader.peek();
                            int i98 = jsonTokenPeek60 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek60.ordinal()] : -1;
                            if (i98 != 1) {
                                if (i98 != 3) {
                                    Integer num26 = (Integer) e().read2(jsonReader);
                                    if (num26 != null) {
                                        iNextInt23 = num26.intValue();
                                        Unit unit190 = Unit.a;
                                    }
                                } else {
                                    iNextInt23 = jsonReader.nextInt();
                                    Unit unit191 = Unit.a;
                                }
                                i37 = iNextInt23;
                            } else {
                                jsonReader.nextNull();
                                Unit unit192 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 152492640:
                        if (strNextName.equals("chapter_index")) {
                            JsonToken jsonTokenPeek61 = jsonReader.peek();
                            int i99 = jsonTokenPeek61 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek61.ordinal()] : -1;
                            if (i99 != 1) {
                                if (i99 != 3) {
                                    Integer num27 = (Integer) e().read2(jsonReader);
                                    if (num27 != null) {
                                        iNextInt24 = num27.intValue();
                                        Unit unit193 = Unit.a;
                                    }
                                } else {
                                    iNextInt24 = jsonReader.nextInt();
                                    Unit unit194 = Unit.a;
                                }
                                i36 = iNextInt24;
                            } else {
                                jsonReader.nextNull();
                                Unit unit195 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 204390961:
                        if (strNextName.equals("book_source")) {
                            JsonToken jsonTokenPeek62 = jsonReader.peek();
                            int i100 = jsonTokenPeek62 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek62.ordinal()] : -1;
                            if (i100 != 1) {
                                if (i100 != 3) {
                                    Integer num28 = (Integer) e().read2(jsonReader);
                                    if (num28 != null) {
                                        iNextInt25 = num28.intValue();
                                        Unit unit196 = Unit.a;
                                    }
                                } else {
                                    iNextInt25 = jsonReader.nextInt();
                                    Unit unit197 = Unit.a;
                                }
                                i22 = iNextInt25;
                            } else {
                                jsonReader.nextNull();
                                Unit unit198 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 256394503:
                        if (strNextName.equals("rank_tag")) {
                            RankTag rankTag2 = (RankTag) this.f4560i.read2(jsonReader);
                            Unit unit199 = Unit.a;
                            rankTag = rankTag2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 312410100:
                        if (strNextName.equals("serial_number")) {
                            JsonToken jsonTokenPeek63 = jsonReader.peek();
                            int i101 = jsonTokenPeek63 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek63.ordinal()] : -1;
                            if (i101 != 1) {
                                if (i101 != 3) {
                                    Integer num29 = (Integer) e().read2(jsonReader);
                                    if (num29 != null) {
                                        iNextInt26 = num29.intValue();
                                        Unit unit200 = Unit.a;
                                    }
                                } else {
                                    iNextInt26 = jsonReader.nextInt();
                                    Unit unit201 = Unit.a;
                                }
                                i8 = iNextInt26;
                            } else {
                                jsonReader.nextNull();
                                Unit unit202 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 403700163:
                        if (strNextName.equals("book_sub_title")) {
                            JsonToken jsonTokenPeek64 = jsonReader.peek();
                            int i102 = jsonTokenPeek64 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek64.ordinal()] : -1;
                            if (i102 == 1) {
                                jsonReader.nextNull();
                                Unit unit203 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str13 = null;
                            } else {
                                if (i102 != 2) {
                                    strNextString18 = (String) i().read2(jsonReader);
                                    Unit unit204 = Unit.a;
                                } else {
                                    strNextString18 = jsonReader.nextString();
                                    Unit unit205 = Unit.a;
                                }
                                str13 = strNextString18;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 472238744:
                        if (strNextName.equals("rent_count_down")) {
                            JsonToken jsonTokenPeek65 = jsonReader.peek();
                            int i103 = jsonTokenPeek65 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek65.ordinal()] : -1;
                            if (i103 != 1) {
                                if (i103 != 3) {
                                    Integer num30 = (Integer) e().read2(jsonReader);
                                    if (num30 != null) {
                                        iNextInt27 = num30.intValue();
                                        Unit unit206 = Unit.a;
                                    }
                                } else {
                                    iNextInt27 = jsonReader.nextInt();
                                    Unit unit207 = Unit.a;
                                }
                                i2 = iNextInt27;
                            } else {
                                jsonReader.nextNull();
                                Unit unit208 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 535006965:
                        if (strNextName.equals("hd_experience_warm_up_sec")) {
                            JsonToken jsonTokenPeek66 = jsonReader.peek();
                            int i104 = jsonTokenPeek66 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek66.ordinal()] : -1;
                            if (i104 == 1) {
                                jsonReader.nextNull();
                                Unit unit209 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                num = null;
                            } else {
                                if (i104 != 3) {
                                    numValueOf2 = (Integer) e().read2(jsonReader);
                                    Unit unit210 = Unit.a;
                                } else {
                                    numValueOf2 = Integer.valueOf(jsonReader.nextInt());
                                    Unit unit211 = Unit.a;
                                }
                                num = numValueOf2;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 685143710:
                        if (strNextName.equals("jump_text")) {
                            JsonToken jsonTokenPeek67 = jsonReader.peek();
                            int i105 = jsonTokenPeek67 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek67.ordinal()] : -1;
                            if (i105 == 1) {
                                jsonReader.nextNull();
                                Unit unit212 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str16 = null;
                            } else {
                                if (i105 != 2) {
                                    strNextString19 = (String) i().read2(jsonReader);
                                    Unit unit213 = Unit.a;
                                } else {
                                    strNextString19 = jsonReader.nextString();
                                    Unit unit214 = Unit.a;
                                }
                                str16 = strNextString19;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 691167889:
                        if (strNextName.equals("hallPic")) {
                            HallBannerInfo hallBannerInfo2 = (HallBannerInfo) this.f4559h.read2(jsonReader);
                            Unit unit215 = Unit.a;
                            hallBannerInfo = hallBannerInfo2;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 718438534:
                        if (strNextName.equals("insert_screen_adv_chapter_id")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                                arrayList9 = null;
                            } else {
                                arrayList9 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    JsonToken jsonTokenPeek68 = jsonReader.peek();
                                    int i106 = jsonTokenPeek68 == null ? -1 : zd4.$EnumSwitchMapping$0[jsonTokenPeek68.ordinal()];
                                    if (i106 == i38) {
                                        jsonReader.nextNull();
                                        Unit unit216 = Unit.a;
                                    } else if (i106 != 2) {
                                        String str36 = (String) i().read2(jsonReader);
                                        if (str36 != null) {
                                            arrayList9.add(str36);
                                        }
                                    } else {
                                        arrayList9.add(jsonReader.nextString());
                                    }
                                    i38 = 1;
                                }
                                jsonReader.endArray();
                            }
                            Unit unit217 = Unit.a;
                            list3 = arrayList9;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 766949094:
                        if (strNextName.equals("rank_list_conditions")) {
                            JsonToken jsonTokenPeek69 = jsonReader.peek();
                            int i107 = jsonTokenPeek69 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek69.ordinal()] : -1;
                            if (i107 == 1) {
                                jsonReader.nextNull();
                                Unit unit218 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str7 = null;
                            } else {
                                if (i107 != 2) {
                                    strNextString20 = (String) i().read2(jsonReader);
                                    Unit unit219 = Unit.a;
                                } else {
                                    strNextString20 = jsonReader.nextString();
                                    Unit unit220 = Unit.a;
                                }
                                str7 = strNextString20;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 831846208:
                        if (strNextName.equals(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE)) {
                            JsonToken jsonTokenPeek70 = jsonReader.peek();
                            int i108 = jsonTokenPeek70 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek70.ordinal()] : -1;
                            if (i108 != 1) {
                                if (i108 != 3) {
                                    Integer num31 = (Integer) e().read2(jsonReader);
                                    if (num31 != null) {
                                        iNextInt28 = num31.intValue();
                                        Unit unit221 = Unit.a;
                                    }
                                } else {
                                    iNextInt28 = jsonReader.nextInt();
                                    Unit unit222 = Unit.a;
                                }
                                i26 = iNextInt28;
                            } else {
                                jsonReader.nextNull();
                                Unit unit223 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 868322960:
                        if (strNextName.equals("series_title")) {
                            JsonToken jsonTokenPeek71 = jsonReader.peek();
                            int i109 = jsonTokenPeek71 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek71.ordinal()] : -1;
                            if (i109 == 1) {
                                jsonReader.nextNull();
                                Unit unit224 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str8 = null;
                            } else {
                                if (i109 != 2) {
                                    strNextString21 = (String) i().read2(jsonReader);
                                    Unit unit225 = Unit.a;
                                } else {
                                    strNextString21 = jsonReader.nextString();
                                    Unit unit226 = Unit.a;
                                }
                                str8 = strNextString21;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 1151387487:
                        if (strNextName.equals("video_id")) {
                            JsonToken jsonTokenPeek72 = jsonReader.peek();
                            int i110 = jsonTokenPeek72 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek72.ordinal()] : -1;
                            if (i110 == 1) {
                                jsonReader.nextNull();
                                Unit unit227 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str29 = null;
                            } else {
                                if (i110 != 2) {
                                    strNextString22 = (String) i().read2(jsonReader);
                                    Unit unit228 = Unit.a;
                                } else {
                                    strNextString22 = jsonReader.nextString();
                                    Unit unit229 = Unit.a;
                                }
                                str29 = strNextString22;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 1182125491:
                        if (strNextName.equals("is_preview")) {
                            JsonToken jsonTokenPeek73 = jsonReader.peek();
                            int i111 = jsonTokenPeek73 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek73.ordinal()] : -1;
                            if (i111 != 1) {
                                if (i111 != 3) {
                                    Integer num32 = (Integer) e().read2(jsonReader);
                                    if (num32 != null) {
                                        iNextInt29 = num32.intValue();
                                        Unit unit230 = Unit.a;
                                    }
                                } else {
                                    iNextInt29 = jsonReader.nextInt();
                                    Unit unit231 = Unit.a;
                                }
                                i35 = iNextInt29;
                            } else {
                                jsonReader.nextNull();
                                Unit unit232 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1333280710:
                        if (strNextName.equals("video_pic")) {
                            JsonToken jsonTokenPeek74 = jsonReader.peek();
                            int i112 = jsonTokenPeek74 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek74.ordinal()] : -1;
                            if (i112 != 1) {
                                if (i112 != 2) {
                                    strNextString23 = (String) i().read2(jsonReader);
                                    if (strNextString23 != null) {
                                        Unit unit233 = Unit.a;
                                    }
                                } else {
                                    strNextString23 = jsonReader.nextString();
                                    strNextString23.getClass();
                                    Unit unit234 = Unit.a;
                                }
                                str3 = strNextString23;
                            } else {
                                jsonReader.nextNull();
                                Unit unit235 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1378716352:
                        if (strNextName.equals("video_level")) {
                            JsonToken jsonTokenPeek75 = jsonReader.peek();
                            int i113 = jsonTokenPeek75 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek75.ordinal()] : -1;
                            if (i113 != 1) {
                                if (i113 != 3) {
                                    Integer num33 = (Integer) e().read2(jsonReader);
                                    if (num33 != null) {
                                        iNextInt30 = num33.intValue();
                                        Unit unit236 = Unit.a;
                                    }
                                } else {
                                    iNextInt30 = jsonReader.nextInt();
                                    Unit unit237 = Unit.a;
                                }
                                i34 = iNextInt30;
                            } else {
                                jsonReader.nextNull();
                                Unit unit238 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1518768883:
                        if (strNextName.equals("earn_reward_guide")) {
                            JsonToken jsonTokenPeek76 = jsonReader.peek();
                            int i114 = jsonTokenPeek76 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek76.ordinal()] : -1;
                            if (i114 != 1) {
                                if (i114 != 3) {
                                    Integer num34 = (Integer) e().read2(jsonReader);
                                    if (num34 != null) {
                                        iNextInt31 = num34.intValue();
                                        Unit unit239 = Unit.a;
                                    }
                                } else {
                                    iNextInt31 = jsonReader.nextInt();
                                    Unit unit240 = Unit.a;
                                }
                                i12 = iNextInt31;
                            } else {
                                jsonReader.nextNull();
                                Unit unit241 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1574730161:
                        if (strNextName.equals("rank_level")) {
                            JsonToken jsonTokenPeek77 = jsonReader.peek();
                            int i115 = jsonTokenPeek77 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek77.ordinal()] : -1;
                            if (i115 == 1) {
                                jsonReader.nextNull();
                                Unit unit242 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str24 = null;
                            } else {
                                if (i115 != 2) {
                                    strNextString24 = (String) i().read2(jsonReader);
                                    Unit unit243 = Unit.a;
                                } else {
                                    strNextString24 = jsonReader.nextString();
                                    Unit unit244 = Unit.a;
                                }
                                str24 = strNextString24;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 1615288471:
                        if (strNextName.equals("display_type")) {
                            JsonToken jsonTokenPeek78 = jsonReader.peek();
                            int i116 = jsonTokenPeek78 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek78.ordinal()] : -1;
                            if (i116 != 1) {
                                if (i116 != 3) {
                                    Integer num35 = (Integer) e().read2(jsonReader);
                                    if (num35 != null) {
                                        iNextInt32 = num35.intValue();
                                        Unit unit245 = Unit.a;
                                    }
                                } else {
                                    iNextInt32 = jsonReader.nextInt();
                                    Unit unit246 = Unit.a;
                                }
                                i28 = iNextInt32;
                            } else {
                                jsonReader.nextNull();
                                Unit unit247 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1692096377:
                        if (strNextName.equals("trailer_bookshelf_color")) {
                            JsonToken jsonTokenPeek79 = jsonReader.peek();
                            int i117 = jsonTokenPeek79 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek79.ordinal()] : -1;
                            if (i117 == 1) {
                                jsonReader.nextNull();
                                Unit unit248 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str26 = null;
                            } else {
                                if (i117 != 2) {
                                    strNextString25 = (String) i().read2(jsonReader);
                                    Unit unit249 = Unit.a;
                                } else {
                                    strNextString25 = jsonReader.nextString();
                                    Unit unit250 = Unit.a;
                                }
                                str26 = strNextString25;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 1741485455:
                        if (strNextName.equals("left_days")) {
                            JsonToken jsonTokenPeek80 = jsonReader.peek();
                            int i118 = jsonTokenPeek80 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek80.ordinal()] : -1;
                            if (i118 != 1) {
                                if (i118 != 3) {
                                    Integer num36 = (Integer) e().read2(jsonReader);
                                    if (num36 != null) {
                                        iNextInt33 = num36.intValue();
                                        Unit unit251 = Unit.a;
                                    }
                                } else {
                                    iNextInt33 = jsonReader.nextInt();
                                    Unit unit252 = Unit.a;
                                }
                                i18 = iNextInt33;
                            } else {
                                jsonReader.nextNull();
                                Unit unit253 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1745065737:
                        if (strNextName.equals("requestLocalTime")) {
                            JsonToken jsonTokenPeek81 = jsonReader.peek();
                            int i119 = jsonTokenPeek81 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek81.ordinal()] : -1;
                            if (i119 != 1) {
                                if (i119 != 3) {
                                    Long l7 = (Long) g().read2(jsonReader);
                                    if (l7 != null) {
                                        jNextLong7 = l7.longValue();
                                        Unit unit254 = Unit.a;
                                    }
                                } else {
                                    jNextLong7 = jsonReader.nextLong();
                                    Unit unit255 = Unit.a;
                                }
                                j = jNextLong7;
                            } else {
                                jsonReader.nextNull();
                                Unit unit256 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1775890952:
                        if (strNextName.equals("next_chapter_locked")) {
                            JsonToken jsonTokenPeek82 = jsonReader.peek();
                            int i120 = jsonTokenPeek82 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek82.ordinal()] : -1;
                            if (i120 != 1) {
                                if (i120 != 4) {
                                    Boolean bool6 = (Boolean) b().read2(jsonReader);
                                    if (bool6 != null) {
                                        zNextBoolean6 = bool6.booleanValue();
                                        Unit unit257 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean6 = jsonReader.nextBoolean();
                                    Unit unit258 = Unit.a;
                                }
                                z3 = zNextBoolean6;
                            } else {
                                jsonReader.nextNull();
                                Unit unit259 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1825632156:
                        if (strNextName.equals("thumbnail_url")) {
                            JsonToken jsonTokenPeek83 = jsonReader.peek();
                            int i121 = jsonTokenPeek83 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek83.ordinal()] : -1;
                            if (i121 == 1) {
                                jsonReader.nextNull();
                                Unit unit260 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str17 = null;
                            } else {
                                if (i121 != 2) {
                                    strNextString26 = (String) i().read2(jsonReader);
                                    Unit unit261 = Unit.a;
                                } else {
                                    strNextString26 = jsonReader.nextString();
                                    Unit unit262 = Unit.a;
                                }
                                str17 = strNextString26;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 1900947295:
                        if (strNextName.equals("has_unfinished_tasks")) {
                            JsonToken jsonTokenPeek84 = jsonReader.peek();
                            int i122 = jsonTokenPeek84 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek84.ordinal()] : -1;
                            if (i122 != 1) {
                                if (i122 != 4) {
                                    Boolean bool7 = (Boolean) b().read2(jsonReader);
                                    if (bool7 != null) {
                                        zNextBoolean7 = bool7.booleanValue();
                                        Unit unit263 = Unit.a;
                                    }
                                } else {
                                    zNextBoolean7 = jsonReader.nextBoolean();
                                    Unit unit264 = Unit.a;
                                }
                                z = zNextBoolean7;
                            } else {
                                jsonReader.nextNull();
                                Unit unit265 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1923611447:
                        if (strNextName.equals("continue_watch")) {
                            BookMarkInfo bookMarkInfo3 = (BookMarkInfo) typeAdapter.read2(jsonReader);
                            Unit unit266 = Unit.a;
                            bookMarkInfo = bookMarkInfo3;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 1969573093:
                        if (strNextName.equals("hit_fields")) {
                            JsonToken jsonTokenPeek85 = jsonReader.peek();
                            int i123 = jsonTokenPeek85 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek85.ordinal()] : -1;
                            if (i123 == 1) {
                                jsonReader.nextNull();
                                Unit unit267 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                                str9 = null;
                            } else {
                                if (i123 != 2) {
                                    strNextString27 = (String) i().read2(jsonReader);
                                    Unit unit268 = Unit.a;
                                } else {
                                    strNextString27 = jsonReader.nextString();
                                    Unit unit269 = Unit.a;
                                }
                                str9 = strNextString27;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = str2;
                            }
                        }
                        break;
                    case 2004975412:
                        if (strNextName.equals("book_pic")) {
                            JsonToken jsonTokenPeek86 = jsonReader.peek();
                            int i124 = jsonTokenPeek86 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek86.ordinal()] : -1;
                            if (i124 == 1) {
                                jsonReader.nextNull();
                                Unit unit270 = Unit.a;
                                strNextString31 = str30;
                                str5 = str;
                                str10 = null;
                            } else {
                                if (i124 != 2) {
                                    strNextString = (String) i().read2(jsonReader);
                                    Unit unit271 = Unit.a;
                                } else {
                                    strNextString = jsonReader.nextString();
                                    Unit unit272 = Unit.a;
                                }
                                str10 = strNextString;
                                strNextString31 = str30;
                                str5 = str;
                            }
                        }
                        break;
                    case 2024599139:
                        if (strNextName.equals("book_mark")) {
                            BookMarkInfo bookMarkInfo4 = (BookMarkInfo) typeAdapter.read2(jsonReader);
                            Unit unit273 = Unit.a;
                            bookMarkInfo2 = bookMarkInfo4;
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 2024830672:
                        if (strNextName.equals("book_type")) {
                            JsonToken jsonTokenPeek87 = jsonReader.peek();
                            int i125 = jsonTokenPeek87 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek87.ordinal()] : -1;
                            if (i125 != 1) {
                                if (i125 != 3) {
                                    Integer num37 = (Integer) e().read2(jsonReader);
                                    if (num37 != null) {
                                        iNextInt34 = num37.intValue();
                                        Unit unit274 = Unit.a;
                                    }
                                } else {
                                    iNextInt34 = jsonReader.nextInt();
                                    Unit unit275 = Unit.a;
                                }
                                i9 = iNextInt34;
                            } else {
                                jsonReader.nextNull();
                                Unit unit276 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 2082014604:
                        if (strNextName.equals("is_like")) {
                            JsonToken jsonTokenPeek88 = jsonReader.peek();
                            int i126 = jsonTokenPeek88 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek88.ordinal()] : -1;
                            if (i126 != 1) {
                                if (i126 != 3) {
                                    Integer num38 = (Integer) e().read2(jsonReader);
                                    if (num38 != null) {
                                        iNextInt35 = num38.intValue();
                                        Unit unit277 = Unit.a;
                                    }
                                } else {
                                    iNextInt35 = jsonReader.nextInt();
                                    Unit unit278 = Unit.a;
                                }
                                i5 = iNextInt35;
                            } else {
                                jsonReader.nextNull();
                                Unit unit279 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 2082020128:
                        if (strNextName.equals("is_lock")) {
                            JsonToken jsonTokenPeek89 = jsonReader.peek();
                            int i127 = jsonTokenPeek89 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek89.ordinal()] : -1;
                            if (i127 != 1) {
                                if (i127 != 3) {
                                    Integer num39 = (Integer) e().read2(jsonReader);
                                    if (num39 != null) {
                                        iNextInt36 = num39.intValue();
                                        Unit unit280 = Unit.a;
                                    }
                                } else {
                                    iNextInt36 = jsonReader.nextInt();
                                    Unit unit281 = Unit.a;
                                }
                                i14 = iNextInt36;
                            } else {
                                jsonReader.nextNull();
                                Unit unit282 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    case 2082914368:
                        if (strNextName.equals("playedTime")) {
                            JsonToken jsonTokenPeek90 = jsonReader.peek();
                            int i128 = jsonTokenPeek90 != null ? zd4.$EnumSwitchMapping$0[jsonTokenPeek90.ordinal()] : -1;
                            if (i128 != 1) {
                                if (i128 != 3) {
                                    Long l8 = (Long) g().read2(jsonReader);
                                    if (l8 != null) {
                                        jNextLong8 = l8.longValue();
                                        Unit unit283 = Unit.a;
                                    }
                                } else {
                                    jNextLong8 = jsonReader.nextLong();
                                    Unit unit284 = Unit.a;
                                }
                                j5 = jNextLong8;
                            } else {
                                jsonReader.nextNull();
                                Unit unit285 = Unit.a;
                            }
                        }
                        strNextString31 = str30;
                        str5 = str;
                        str10 = str2;
                        break;
                    default:
                        break;
                }
            } else {
                str = str5;
                str2 = str10;
            }
            jsonReader.skipValue();
            Unit unit286 = Unit.a;
            strNextString31 = str30;
            str5 = str;
            str10 = str2;
        }
        String str37 = strNextString31;
        jsonReader.endObject();
        HallBookBean hallBookBean3 = new HallBookBean(str5, str10, str14, list7, i37, j8, str29, j7, str27, str28, i36, i35, j6, i33, advertPopBean, i34, str26, z6, z7, i32, str25, z5, j5, i31, i30, startPlay, z4, z3, str23, str24, bookMarkInfo2, str22, i29, j4, i28, i27, j3, str20, str21, list6, list10, i26, list5, str18, str19, hallBannerInfo, i24, i25, num2, rankTag, list9, bookMarkInfo, str17, list8, str9, i23, str16, i18, j2, koreanRating2, str13, aiContentTag, i17, i19, i22, str8, str12, i21, list4, hallBookSeries, i20, str7, preferenceEntryInfo, seriesCombineInfo, str6, str11, str15);
        hallBookBean3.setBook_id(strNextString29);
        hallBookBean3.setT_book_id(strNextString30);
        hallBookBean3.setChapter_id(str37);
        hallBookBean3.setPlay_info(strNextString28);
        hallBookBean3.setLike_count(iNextInt37);
        hallBookBean3.setCollect_count(i3);
        hallBookBean3.set_collect(i4);
        hallBookBean3.set_like(i5);
        hallBookBean3.setScreen_mode(i6);
        hallBookBean3.setVideo_type(i7);
        hallBookBean3.setSerial_number(i8);
        hallBookBean3.setVideo_pic(str3);
        hallBookBean3.setAdvUnlock(advUnlockEntity);
        hallBookBean3.setAdvert(mapleAdInfo);
        hallBookBean3.setBook_type(i9);
        hallBookBean3.setUnlockOptimize(i10);
        hallBookBean3.setStartPlayDuration(i11);
        hallBookBean3.setReport(str4);
        hallBookBean3.setEarn_reward_guide(i12);
        hallBookBean3.setHas_unfinished_tasks(z);
        hallBookBean3.setEarn_reward_count_down(i13);
        hallBookBean3.setRequestLocalTime(j);
        hallBookBean3.setAdvUnlockChapters(list2);
        hallBookBean3.setAutoUnlockSwitch(z2);
        hallBookBean3.set_lock(i14);
        hallBookBean3.setAspectRatio(f);
        hallBookBean3.setAd_vip_locked(i15);
        hallBookBean3.setVipSneakPeek(i16);
        hallBookBean3.setInsertScreenAdvChapterId(list3);
        hallBookBean3.setHdExperienceWarmUpSec(num);
        hallBookBean3.setAd_strategy_report_info(adStrategyReportInfo);
        hallBookBean3.setRent_count_down(i2);
        return hallBookBean3;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final /* bridge */ /* synthetic */ Object read2(JsonReader jsonReader) {
        switch (this.a) {
            case 0:
                return k(jsonReader);
            default:
                return j(jsonReader);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        int i2 = this.a;
        TypeAdapter typeAdapter = this.s;
        TypeAdapter typeAdapter2 = this.r;
        TypeAdapter typeAdapter3 = this.q;
        TypeAdapter typeAdapter4 = this.p;
        TypeAdapter typeAdapter5 = this.o;
        TypeAdapter typeAdapter6 = this.n;
        TypeAdapter typeAdapter7 = this.m;
        TypeAdapter typeAdapter8 = this.l;
        TypeAdapter typeAdapter9 = this.k;
        TypeAdapter typeAdapter10 = this.j;
        TypeAdapter typeAdapter11 = this.f4560i;
        TypeAdapter typeAdapter12 = this.f4559h;
        TypeAdapter typeAdapter13 = this.g;
        TypeAdapter typeAdapter14 = this.f;
        TypeAdapter typeAdapter15 = this.e;
        TypeAdapter typeAdapter16 = this.d;
        TypeAdapter typeAdapter17 = this.c;
        TypeAdapter typeAdapter18 = this.b;
        switch (i2) {
            case 0:
                HallBookBean hallBookBean = (HallBookBean) obj;
                jsonWriter.getClass();
                if (hallBookBean == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.beginObject();
                    jsonWriter.name("book_title");
                    jsonWriter.value(hallBookBean.getBook_title());
                    jsonWriter.name("book_pic");
                    jsonWriter.value(hallBookBean.getBook_pic());
                    jsonWriter.name("special_desc");
                    jsonWriter.value(hallBookBean.getSpecial_desc());
                    jsonWriter.name("theme");
                    List<String> theme = hallBookBean.getTheme();
                    if (theme == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        for (Iterator<String> it = theme.iterator(); it.hasNext(); it = it) {
                            jsonWriter.value(it.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("chapter_count");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getChapter_count()));
                    jsonWriter.name("read_count");
                    jsonWriter.value(hallBookBean.getRead_count());
                    jsonWriter.name("video_id");
                    jsonWriter.value(hallBookBean.getVideo_id());
                    jsonWriter.name("duration");
                    jsonWriter.value(hallBookBean.getDuration());
                    jsonWriter.name("share_text");
                    jsonWriter.value(hallBookBean.getShare_text());
                    jsonWriter.name("book_share_url");
                    jsonWriter.value(hallBookBean.getBook_share_url());
                    jsonWriter.name("chapter_index");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getChapter_index()));
                    jsonWriter.name("is_preview");
                    jsonWriter.value(Integer.valueOf(hallBookBean.is_preview()));
                    jsonWriter.name("online_at");
                    jsonWriter.value(hallBookBean.getOnline_at());
                    jsonWriter.name("set_remind");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getSet_remind()));
                    jsonWriter.name("advert_pop");
                    typeAdapter18.write(jsonWriter, hallBookBean.getAdvert_pop());
                    jsonWriter.name("video_level");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getVideo_level()));
                    jsonWriter.name("trailer_bookshelf_color");
                    jsonWriter.value(hallBookBean.getTrailer_bookshelf_color());
                    jsonWriter.name("have_trailer");
                    jsonWriter.value(hallBookBean.getHave_trailer());
                    jsonWriter.name("dramaBtnShowed");
                    jsonWriter.value(hallBookBean.getDramaBtnShowed());
                    jsonWriter.name("free_status");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getFree_status()));
                    jsonWriter.name("free_date");
                    jsonWriter.value(hallBookBean.getFree_date());
                    jsonWriter.name("isShowDrama");
                    jsonWriter.value(hallBookBean.isShowDrama());
                    jsonWriter.name("playedTime");
                    jsonWriter.value(hallBookBean.getPlayedTime());
                    jsonWriter.name("get_coupon_status");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getGet_coupon_status()));
                    jsonWriter.name("today_received_coupons");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getToday_received_coupons()));
                    jsonWriter.name("start_play");
                    typeAdapter17.write(jsonWriter, hallBookBean.getStart_play());
                    jsonWriter.name("watch_recommend");
                    jsonWriter.value(hallBookBean.getWatch_recommend());
                    jsonWriter.name("next_chapter_locked");
                    jsonWriter.value(hallBookBean.getNext_chapter_locked());
                    jsonWriter.name("recall_level");
                    jsonWriter.value(hallBookBean.getRecall_level());
                    jsonWriter.name("rank_level");
                    jsonWriter.value(hallBookBean.getRank_level());
                    jsonWriter.name("book_mark");
                    typeAdapter16.write(jsonWriter, hallBookBean.getBook_mark());
                    jsonWriter.name("mark");
                    jsonWriter.value(hallBookBean.getMark());
                    jsonWriter.name("read_progress");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getRead_progress()));
                    jsonWriter.name("read_sec");
                    jsonWriter.value(hallBookBean.getRead_sec());
                    jsonWriter.name("display_type");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getDisplay_type()));
                    jsonWriter.name("item_type");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getItem_type()));
                    jsonWriter.name("score");
                    jsonWriter.value(hallBookBean.getScore());
                    jsonWriter.name("title");
                    jsonWriter.value(hallBookBean.getTitle());
                    jsonWriter.name("copywriting");
                    jsonWriter.value(hallBookBean.getCopywriting());
                    jsonWriter.name("tag_list");
                    List<TagBean> tag_list = hallBookBean.getTag_list();
                    if (tag_list == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<TagBean> it2 = tag_list.iterator();
                        while (it2.hasNext()) {
                            typeAdapter15.write(jsonWriter, it2.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("rank_list");
                    List<HallBookBean> rank_list = hallBookBean.getRank_list();
                    if (rank_list == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<HallBookBean> it3 = rank_list.iterator();
                        while (it3.hasNext()) {
                            typeAdapter14.write(jsonWriter, it3.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE);
                    jsonWriter.value(Integer.valueOf(hallBookBean.getContent_type()));
                    jsonWriter.name("actor_rank_list");
                    List<HallActorRankBean> actor_rank_list = hallBookBean.getActor_rank_list();
                    if (actor_rank_list == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<HallActorRankBean> it4 = actor_rank_list.iterator();
                        while (it4.hasNext()) {
                            typeAdapter13.write(jsonWriter, it4.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("gif_pic");
                    jsonWriter.value(hallBookBean.getGif_pic());
                    jsonWriter.name("static_pic");
                    jsonWriter.value(hallBookBean.getStatic_pic());
                    jsonWriter.name("hallPic");
                    typeAdapter12.write(jsonWriter, hallBookBean.getHallPic());
                    jsonWriter.name("ranking_rule");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getRanking_rule()));
                    jsonWriter.name("display_continue");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getDisplay_continue()));
                    jsonWriter.name("ranking_period");
                    jsonWriter.value(hallBookBean.getRanking_period());
                    jsonWriter.name("rank_tag");
                    typeAdapter11.write(jsonWriter, hallBookBean.getRank_tag());
                    jsonWriter.name("cast");
                    List<Cast> cast = hallBookBean.getCast();
                    if (cast == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<Cast> it5 = cast.iterator();
                        while (it5.hasNext()) {
                            typeAdapter10.write(jsonWriter, it5.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("continue_watch");
                    typeAdapter16.write(jsonWriter, hallBookBean.getContinue_watch());
                    jsonWriter.name("thumbnail_url");
                    jsonWriter.value(hallBookBean.getThumbnail_url());
                    jsonWriter.name("vtt_lang");
                    List<String> vtt_lang = hallBookBean.getVtt_lang();
                    if (vtt_lang == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<String> it6 = vtt_lang.iterator();
                        while (it6.hasNext()) {
                            jsonWriter.value(it6.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("hit_fields");
                    jsonWriter.value(hallBookBean.getHitFields());
                    jsonWriter.name("is_new");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getNewBookMark()));
                    jsonWriter.name("jump_text");
                    jsonWriter.value(hallBookBean.getJumpTextKey());
                    jsonWriter.name("left_days");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getLeftDays()));
                    jsonWriter.name(CampaignEx.JSON_AD_IMP_KEY);
                    jsonWriter.value(hallBookBean.getContinueWatchSec());
                    jsonWriter.name("korean_rating");
                    typeAdapter9.write(jsonWriter, hallBookBean.getKoreanRating());
                    jsonWriter.name("book_sub_title");
                    jsonWriter.value(hallBookBean.getBookSubTitle());
                    jsonWriter.name("ai_tag");
                    typeAdapter8.write(jsonWriter, hallBookBean.getAiTag());
                    jsonWriter.name("read_episode");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getReadEpisode()));
                    jsonWriter.name("book_genre");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getBookGenre()));
                    jsonWriter.name("book_source");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getBookSource()));
                    jsonWriter.name("series_title");
                    jsonWriter.value(hallBookBean.getSeriesTitle());
                    jsonWriter.name("series_id");
                    jsonWriter.value(hallBookBean.getSeriesId());
                    jsonWriter.name("count");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getCount()));
                    jsonWriter.name("list");
                    List<BookDetailSeriesItem> list = hallBookBean.getList();
                    if (list == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<BookDetailSeriesItem> it7 = list.iterator();
                        while (it7.hasNext()) {
                            typeAdapter7.write(jsonWriter, it7.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("series");
                    typeAdapter6.write(jsonWriter, hallBookBean.getSeries());
                    jsonWriter.name("sort_type");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getSortType()));
                    jsonWriter.name("rank_list_conditions");
                    jsonWriter.value(hallBookBean.getRankListConditions());
                    jsonWriter.name("user_preference");
                    typeAdapter5.write(jsonWriter, hallBookBean.getUserPreference());
                    jsonWriter.name("play_list");
                    typeAdapter4.write(jsonWriter, hallBookBean.getPlayList());
                    jsonWriter.name("online_at_timeline_text");
                    jsonWriter.value(hallBookBean.getOnline_at_timeline_text());
                    jsonWriter.name("online_at_text");
                    jsonWriter.value(hallBookBean.getOnline_at_text());
                    jsonWriter.name("season_name");
                    jsonWriter.value(hallBookBean.getSeasonName());
                    jsonWriter.name("book_id");
                    jsonWriter.value(hallBookBean.getBook_id());
                    jsonWriter.name("t_book_id");
                    jsonWriter.value(hallBookBean.getT_book_id());
                    jsonWriter.name("chapter_id");
                    jsonWriter.value(hallBookBean.getChapter_id());
                    jsonWriter.name("play_info");
                    jsonWriter.value(hallBookBean.getPlay_info());
                    jsonWriter.name("like_count");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getLike_count()));
                    jsonWriter.name("collect_count");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getCollect_count()));
                    jsonWriter.name("is_collect");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getIs_collect()));
                    jsonWriter.name("is_like");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getIs_like()));
                    jsonWriter.name("screen_mode");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getScreen_mode()));
                    jsonWriter.name("video_type");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getVideo_type()));
                    jsonWriter.name("serial_number");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getSerial_number()));
                    jsonWriter.name("video_pic");
                    jsonWriter.value(hallBookBean.getVideo_pic());
                    jsonWriter.name("advUnlock");
                    typeAdapter3.write(jsonWriter, hallBookBean.getAdvUnlock());
                    jsonWriter.name("advert");
                    typeAdapter2.write(jsonWriter, hallBookBean.getAdvert());
                    jsonWriter.name("book_type");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getBook_type()));
                    jsonWriter.name("unlockOptimize");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getUnlockOptimize()));
                    jsonWriter.name("startPlayDuration");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getStartPlayDuration()));
                    jsonWriter.name("report");
                    jsonWriter.value(hallBookBean.getReport());
                    jsonWriter.name("earn_reward_guide");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getEarn_reward_guide()));
                    jsonWriter.name("has_unfinished_tasks");
                    jsonWriter.value(hallBookBean.getHas_unfinished_tasks());
                    jsonWriter.name("earn_reward_count_down");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getEarn_reward_count_down()));
                    jsonWriter.name("requestLocalTime");
                    jsonWriter.value(hallBookBean.getRequestLocalTime());
                    jsonWriter.name("adv_unlock_chapters");
                    List<String> advUnlockChapters = hallBookBean.getAdvUnlockChapters();
                    if (advUnlockChapters == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<String> it8 = advUnlockChapters.iterator();
                        while (it8.hasNext()) {
                            jsonWriter.value(it8.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("auto_unlock_switch");
                    jsonWriter.value(hallBookBean.getAutoUnlockSwitch());
                    jsonWriter.name("is_lock");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getIs_lock()));
                    jsonWriter.name("aspect_ratio");
                    jsonWriter.value(Float.valueOf(hallBookBean.getAspectRatio()));
                    jsonWriter.name("ad_vip_locked");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getAd_vip_locked()));
                    jsonWriter.name("vip_sneak_peek");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getVipSneakPeek()));
                    jsonWriter.name("insert_screen_adv_chapter_id");
                    List<String> insertScreenAdvChapterId = hallBookBean.getInsertScreenAdvChapterId();
                    if (insertScreenAdvChapterId == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<String> it9 = insertScreenAdvChapterId.iterator();
                        while (it9.hasNext()) {
                            jsonWriter.value(it9.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("hd_experience_warm_up_sec");
                    jsonWriter.value(hallBookBean.getHdExperienceWarmUpSec());
                    jsonWriter.name("ad_strategy_report_info");
                    typeAdapter.write(jsonWriter, hallBookBean.getAd_strategy_report_info());
                    jsonWriter.name("rent_count_down");
                    jsonWriter.value(Integer.valueOf(hallBookBean.getRent_count_down()));
                    jsonWriter.endObject();
                }
                break;
            default:
                UserInfo userInfo = (UserInfo) obj;
                jsonWriter.getClass();
                if (userInfo == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.beginObject();
                    jsonWriter.name("is_forbid");
                    jsonWriter.value(Integer.valueOf(userInfo.getIs_forbid()));
                    jsonWriter.name("session");
                    jsonWriter.value(userInfo.getSession());
                    jsonWriter.name("read_record");
                    jsonWriter.value(userInfo.getRead_record());
                    jsonWriter.name("is_auto");
                    jsonWriter.value(userInfo.getIs_auto());
                    jsonWriter.name("is_new_user");
                    jsonWriter.value(userInfo.getIs_new_user());
                    jsonWriter.name("user_info");
                    typeAdapter18.write(jsonWriter, userInfo.getUser_info());
                    jsonWriter.name("paypal_switch");
                    jsonWriter.value(userInfo.getPaypal_switch());
                    jsonWriter.name("is_prefer_pay_method");
                    jsonWriter.value(Integer.valueOf(userInfo.getIs_prefer_pay_method()));
                    jsonWriter.name("welcome_bonus");
                    jsonWriter.value(Integer.valueOf(userInfo.getWelcome_bonus()));
                    jsonWriter.name("add_welcome_bonus_success");
                    jsonWriter.value(Integer.valueOf(userInfo.getAdd_welcome_bonus_success()));
                    jsonWriter.name("test_group");
                    ArrayList<UserTestGroupInfo> test_group = userInfo.getTest_group();
                    if (test_group == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<UserTestGroupInfo> it10 = test_group.iterator();
                        it10.getClass();
                        while (it10.hasNext()) {
                            UserTestGroupInfo next = it10.next();
                            next.getClass();
                            typeAdapter17.write(jsonWriter, next);
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.name("is_soft_decode");
                    jsonWriter.value(userInfo.getIs_soft_decode());
                    jsonWriter.name("is_next_day_login");
                    jsonWriter.value(Integer.valueOf(userInfo.getIs_next_day_login()));
                    jsonWriter.name("video_player_adv_switch");
                    jsonWriter.value(userInfo.getVideo_player_adv_switch());
                    jsonWriter.name("hot_splash_ad_switch");
                    jsonWriter.value(userInfo.getHot_splash_ad_switch());
                    jsonWriter.name("earn_rewards_tab_switch");
                    jsonWriter.value(userInfo.getEarn_rewards_tab_switch());
                    jsonWriter.name("account_bind_from_player_switch");
                    jsonWriter.value(userInfo.getAccount_bind_from_player_switch());
                    jsonWriter.name("earn_rewards_player_switch");
                    jsonWriter.value(userInfo.getEarn_rewards_player_switch());
                    jsonWriter.name("is_48h_user");
                    jsonWriter.value(Integer.valueOf(userInfo.getIs_48h_user()));
                    jsonWriter.name("fast_pay_default_select_switch");
                    jsonWriter.value(userInfo.getFast_pay_default_select_switch());
                    jsonWriter.name("notification_permission_switch");
                    typeAdapter16.write(jsonWriter, userInfo.getNotificationPermission());
                    jsonWriter.name("payment_process_email_bind_switch");
                    typeAdapter15.write(jsonWriter, userInfo.getPaymentProcessEmailBindSwitch());
                    jsonWriter.name("third_login_guid_pop_switch");
                    jsonWriter.value(userInfo.getThirdLoginDialogGuideSwitch());
                    jsonWriter.name("hall_login_reward_pop_switch");
                    typeAdapter14.write(jsonWriter, userInfo.getHallLoginRewardSwitch());
                    jsonWriter.name("user_protocol_switch");
                    jsonWriter.value(userInfo.getUserProtocolSwitch());
                    jsonWriter.name("mylist_tab_switch");
                    jsonWriter.value(userInfo.getMyListTabSwitch());
                    jsonWriter.name("h5_payment_entrance");
                    typeAdapter13.write(jsonWriter, userInfo.getH5_payment_entrance());
                    jsonWriter.name("allow_shot");
                    jsonWriter.value(userInfo.getAllow_shot());
                    jsonWriter.name("pip_default_status_switch");
                    jsonWriter.value(userInfo.getPip_default_status_switch());
                    jsonWriter.name("disable_pop_ups");
                    typeAdapter12.write(jsonWriter, userInfo.getDisable_pop_ups());
                    jsonWriter.name("subscribe_entrance");
                    typeAdapter11.write(jsonWriter, userInfo.getVipEntrance());
                    jsonWriter.name("bind_email_switch");
                    jsonWriter.value(userInfo.getTkBindEmailSwitch());
                    jsonWriter.name("tk_if_available");
                    jsonWriter.value(userInfo.getTkIfAvailable());
                    jsonWriter.name("web_earn_reward_info");
                    typeAdapter10.write(jsonWriter, userInfo.getWebEarnRewardInfo());
                    jsonWriter.name("vip_limit_time_popup");
                    typeAdapter9.write(jsonWriter, userInfo.getVipLimitTimePopup());
                    jsonWriter.name("retain_popup");
                    typeAdapter8.write(jsonWriter, userInfo.getRetainPopup());
                    jsonWriter.name("app_third_pay_switch");
                    jsonWriter.value(userInfo.getAppThirdPaySwitch());
                    jsonWriter.name("lo_worth");
                    jsonWriter.value(Integer.valueOf(userInfo.getAdModeType()));
                    jsonWriter.name("comeback_package_pop");
                    typeAdapter7.write(jsonWriter, userInfo.getComebackPagePop());
                    jsonWriter.name("ecpm_grade");
                    typeAdapter6.write(jsonWriter, userInfo.getEcpmGrade());
                    jsonWriter.name("read_count_score_switch");
                    jsonWriter.value(Integer.valueOf(userInfo.getReadCountScoreSwitch()));
                    jsonWriter.name("start_ad_switch");
                    typeAdapter5.write(jsonWriter, userInfo.getStart_ad_switch());
                    jsonWriter.name("hall_return_optimize_switch");
                    jsonWriter.value(userInfo.getHallBackPressOpt());
                    jsonWriter.name("has_insert_screen_adv");
                    jsonWriter.value(Integer.valueOf(userInfo.getHasInsertScreenAdv()));
                    jsonWriter.name("creator_unread_count");
                    jsonWriter.value(Integer.valueOf(userInfo.getCreatorUnreadCount()));
                    jsonWriter.name("third_login_popup_switch");
                    jsonWriter.value(userInfo.getThirdLoginPopupSwitch());
                    jsonWriter.name("renewal_failed_message_switch");
                    jsonWriter.value(userInfo.getRenewalFailedMessageSwitch());
                    jsonWriter.name("incentive_video_ad_unit");
                    jsonWriter.value(userInfo.getIncentive_video_ad_unit());
                    jsonWriter.name("sequential_switches");
                    jsonWriter.value(userInfo.getSequential_switches());
                    jsonWriter.name("lowMemoryKillApp");
                    jsonWriter.value(userInfo.getLowMemoryKillApp());
                    jsonWriter.name("backgroundKillMinutes");
                    jsonWriter.value(userInfo.getBackgroundKillMinutes());
                    jsonWriter.name("adTriggerDuration");
                    jsonWriter.value(userInfo.getAdTriggerDuration());
                    jsonWriter.name("threadShrinking");
                    jsonWriter.value(userInfo.getThreadShrinking());
                    jsonWriter.name("h5_performance_monitor_switch");
                    jsonWriter.value(userInfo.getH5_performance_monitor_switch());
                    jsonWriter.name("checus_audit_switch");
                    jsonWriter.value(userInfo.getChecus_audit_switch());
                    jsonWriter.name("hsprlcnt");
                    jsonWriter.value(userInfo.getHsprlcnt());
                    jsonWriter.name("mlprlcnt");
                    jsonWriter.value(userInfo.getMlprlcnt());
                    jsonWriter.name("is_russia_user");
                    jsonWriter.value(userInfo.getIs_russia_user());
                    jsonWriter.name("third_discount");
                    typeAdapter4.write(jsonWriter, userInfo.getThird_discount());
                    jsonWriter.name("coins_bonus_split_switch");
                    jsonWriter.value(userInfo.getCoins_bonus_split_switch());
                    jsonWriter.name("vip_list_new_ui_switch");
                    jsonWriter.value(userInfo.getVip_list_new_ui_switch());
                    jsonWriter.name("coins_exchange");
                    jsonWriter.value(Integer.valueOf(userInfo.getCoins_exchange()));
                    jsonWriter.name("bonus_exchange");
                    jsonWriter.value(Integer.valueOf(userInfo.getBonus_exchange()));
                    jsonWriter.name("incentive_fill_display_sec");
                    jsonWriter.value(Integer.valueOf(userInfo.getIncentive_fill_display_sec()));
                    jsonWriter.name("subscription_management");
                    typeAdapter3.write(jsonWriter, userInfo.getSubscriptionManagement());
                    jsonWriter.name("adjoe_sdk_hash");
                    jsonWriter.value(userInfo.getAdjoeSdkHash());
                    jsonWriter.name("third_pay_compliance_switch");
                    jsonWriter.value(userInfo.getThird_pay_compliance_switch());
                    jsonWriter.name("otp_activating_switch");
                    jsonWriter.value(userInfo.getOtp_activating_switch());
                    jsonWriter.name("login_country");
                    jsonWriter.value(userInfo.getLogin_country());
                    jsonWriter.name("email_bind_task_cfg");
                    typeAdapter2.write(jsonWriter, userInfo.getEmail_bind_task_cfg());
                    jsonWriter.name("reward_coin");
                    jsonWriter.value(Integer.valueOf(userInfo.getReward_coin()));
                    jsonWriter.name("vip_activated");
                    typeAdapter.write(jsonWriter, userInfo.getVip_activated());
                    jsonWriter.name("phone_login_switch");
                    jsonWriter.value(userInfo.getPhone_login_switch());
                    jsonWriter.name("sms_send_count_down");
                    jsonWriter.value(Integer.valueOf(userInfo.getSms_send_count_down()));
                    jsonWriter.name("ad_sdk_switch");
                    jsonWriter.value(userInfo.getAdSdkSwitch());
                    jsonWriter.name("asset_info_page");
                    jsonWriter.value(userInfo.getAssetInfoPage());
                    jsonWriter.name("im_switch");
                    jsonWriter.value(userInfo.getImSwitch());
                    jsonWriter.name("uac_privilege");
                    jsonWriter.value(Integer.valueOf(userInfo.getUac_privilege()));
                    jsonWriter.name("popup_bundle_switch");
                    jsonWriter.value(Integer.valueOf(userInfo.getPopupBundleSwitch()));
                    jsonWriter.name("popup_bundle_interval");
                    jsonWriter.value(userInfo.getPopupBundleInterval());
                    jsonWriter.name("claimable_subscription_coupons");
                    List<SubscriptionCouponInfo> claimable_subscription_coupons = userInfo.getClaimable_subscription_coupons();
                    if (claimable_subscription_coupons == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.beginArray();
                        Iterator<SubscriptionCouponInfo> it11 = claimable_subscription_coupons.iterator();
                        while (it11.hasNext()) {
                            ((TypeAdapter) this.y).write(jsonWriter, it11.next());
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.endObject();
                }
                break;
        }
    }
}
