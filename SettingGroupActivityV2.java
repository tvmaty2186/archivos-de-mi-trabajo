package com.newleaf.app.android.victor.profile.setting.v2;

import android.content.Intent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.ump.ConsentInformation;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.DeleteAccoutInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountActivityV2;
import com.newleaf.app.android.victor.profile.setting.v2.SettingGroupActivityV2;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import com.newleaf.app.android.victor.webReward.b;
import defpackage.cd1;
import defpackage.goa;
import defpackage.hg9;
import defpackage.jg9;
import defpackage.k17;
import defpackage.lt8;
import defpackage.m88;
import defpackage.o88;
import defpackage.oa;
import defpackage.s88;
import defpackage.v88;
import defpackage.wg;
import defpackage.ww4;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/v2/SettingGroupActivityV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Loa;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SettingGroupActivityV2 extends BaseActivity<oa> {
    public static final /* synthetic */ int H = 0;
    public final o88 E;
    public boolean F;
    public boolean G;

    public SettingGroupActivityV2() {
        super(true);
        this.E = new o88();
        this.G = true;
    }

    public static void I(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l lVar = xxa.a;
        linkedHashMap.put("_app_account_bindtype", lVar.d());
        linkedHashMap.put("_action", str);
        linkedHashMap.put("get_sub_type", lVar.u());
        lt8.a.I("m_custom_event", "setting_page_click", linkedHashMap);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_setting_group_v2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        oa oaVar = (oa) B();
        ww4 ww4Var = oaVar.r;
        ww4Var.r.setVisibility(4);
        goa.n(new hg9(this, 3), ww4Var.q);
        RecyclerView recyclerView = oaVar.q;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.E);
        recyclerView.addItemDecoration(new m88());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_ACCOUNT_SUCCESS, Boolean.TYPE).observe(this, new k17(this, 13));
    }

    public final String H() {
        int intExtra = getIntent().getIntExtra("setting_group_type", 1);
        if (intExtra == 1) {
            return "account_manage";
        }
        if (intExtra != 2) {
            return intExtra != 3 ? "account_manage" : "legal_policies";
        }
        return "privacy_ad";
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        G(H());
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0161  */
    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        List listBuild;
        String string;
        UserInfoDetail user_info;
        UserInfoDetail user_info2;
        super.onResume();
        c cVar = lt8.a;
        cVar.a0("main_scene", H(), 0, this.G ? "setting" : "", "", null, null);
        cVar.s1(H());
        final int i2 = 0;
        this.G = false;
        final int i3 = 1;
        int intExtra = getIntent().getIntExtra("setting_group_type", 1);
        if (intExtra != 1) {
            int i4 = 2;
            if (intExtra == 2) {
                ((oa) B()).r.w.setText(getString(R.string.profile_v2_privacy_ad_settings));
                ListBuilder listBuilderA = kotlin.collections.a.a();
                String string2 = getString(R.string.settings_privacy_page_title);
                string2.getClass();
                listBuilderA.add(new s88(string2, null, null, null, false, 0, new hg9(this, 4), 254));
                if (wg.c.h().a.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED) {
                    String string3 = getString(R.string.ad_privacy);
                    string3.getClass();
                    listBuilderA.add(new s88(string3, null, null, null, false, 0, new hg9(this, 5), 254));
                }
                listBuild = listBuilderA.build();
            } else if (intExtra != 3) {
                listBuild = EmptyList.INSTANCE;
            } else {
                ((oa) B()).r.w.setText(getString(R.string.profile_v2_legal_policies));
                String string4 = getString(R.string.terms_of_service);
                string4.getClass();
                s88 s88Var = new s88(string4, null, null, null, false, 0, new hg9(this, i3), 254);
                String string5 = getString(R.string.privacy_policy);
                string5.getClass();
                listBuild = cd1.i(s88Var, new s88(string5, null, null, null, false, 0, new hg9(this, i4), 254));
            }
        } else {
            ((oa) B()).r.w.setText(getString(R.string.profile_v2_account_management));
            final l lVar = xxa.a;
            ListBuilder listBuilderA2 = kotlin.collections.a.a();
            UserInfo userInfoB = lVar.B();
            if (((userInfoB == null || (user_info2 = userInfoB.getUser_info()) == null) ? false : user_info2.getPhoneBindSwitch()) && k.k.m()) {
                UserInfo userInfoB2 = lVar.B();
                String bindPhone = (userInfoB2 == null || (user_info = userInfoB2.getUser_info()) == null) ? null : user_info.getBindPhone();
                String string6 = getString(R.string.phone_number_text);
                string6.getClass();
                if (bindPhone == null) {
                    string = getString(R.string.not_link_phone_number);
                    string.getClass();
                } else {
                    string = bindPhone.length() > 0 ? bindPhone : null;
                    if (string == null) {
                        string = getString(R.string.not_link_phone_number);
                        string.getClass();
                    }
                }
                listBuilderA2.add(new s88(string6, string, null, null, false, 0, new jg9(this, bindPhone), 252));
            }
            UserInfo userInfoB3 = lVar.B();
            if (userInfoB3 != null ? userInfoB3.getTkBindEmailSwitch() : false) {
                String strQ0 = lVar.q0();
                String string7 = getString((strQ0 == null || strQ0.length() == 0) ? R.string.profile_v2_link_email : R.string.profile_v2_update_email_address);
                string7.getClass();
                listBuilderA2.add(new s88(string7, strQ0, null, null, false, 0, new jg9(strQ0, this), 252));
            }
            if (lVar.k0()) {
                UserInfo userInfoB4 = lVar.B();
                String assetInfoPage = userInfoB4 != null ? userInfoB4.getAssetInfoPage() : null;
                if (assetInfoPage != null && assetInfoPage.length() != 0) {
                    if (!this.F) {
                        I("find_account_show");
                        this.F = true;
                    }
                    String string8 = getString(R.string.device_accounts_query_entrance_text);
                    string8.getClass();
                    listBuilderA2.add(new s88(string8, null, null, null, false, 0, new Function0(this) { // from class: kg9
                        public final /* synthetic */ SettingGroupActivityV2 b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            UserTestGroupInfo userTestGroupInfo;
                            ArrayList<UserTestGroupInfo> test_group;
                            UserTestGroupInfo userTestGroupInfo2;
                            int i5 = i2;
                            l lVar2 = lVar;
                            SettingGroupActivityV2 settingGroupActivityV2 = this.b;
                            switch (i5) {
                                case 0:
                                    SettingGroupActivityV2.I("find_account_click");
                                    UserInfo userInfoB5 = lVar2.B();
                                    String assetInfoPage2 = userInfoB5 != null ? userInfoB5.getAssetInfoPage() : null;
                                    if (assetInfoPage2 == null) {
                                        assetInfoPage2 = "";
                                    }
                                    WebPageParams webPageParams = new WebPageParams(null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, null, false, 1048575, null);
                                    int i6 = SettingGroupActivityV2.H;
                                    Lazy lazy = b.d;
                                    webPageParams.setPageUrl(b.l(v57.p(), assetInfoPage2, null, 24));
                                    webPageParams.setSceneName("main_scene");
                                    webPageParams.setPrePageName(settingGroupActivityV2.H());
                                    Unit unit = Unit.a;
                                    Intent intent = new Intent(settingGroupActivityV2, (Class<?>) RewardWebActivity.class);
                                    intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
                                    settingGroupActivityV2.startActivity(intent);
                                    break;
                                default:
                                    SettingGroupActivityV2.I("delete_account_click");
                                    UserInfo userInfoB6 = lVar2.B();
                                    if (userInfoB6 == null || (test_group = userInfoB6.getTest_group()) == null) {
                                        userTestGroupInfo = null;
                                    } else {
                                        int size = test_group.size();
                                        int i7 = 0;
                                        do {
                                            if (i7 >= size) {
                                                userTestGroupInfo2 = null;
                                                break;
                                            }
                                            userTestGroupInfo2 = test_group.get(i7);
                                            i7++;
                                        } while (!"DeleteAccountConfirm".equals(userTestGroupInfo2.getName()));
                                        userTestGroupInfo = userTestGroupInfo2;
                                    }
                                    if (Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "new")) {
                                        String strH = settingGroupActivityV2.H();
                                        Intent intent2 = new Intent(settingGroupActivityV2, (Class<?>) DeleteAccountActivityV2.class);
                                        intent2.putExtra("_pre_page_name", strH);
                                        settingGroupActivityV2.startActivity(intent2);
                                    } else {
                                        String strH2 = settingGroupActivityV2.H();
                                        Intent intent3 = new Intent(settingGroupActivityV2, (Class<?>) DeleteAccountActivity.class);
                                        intent3.putExtra("_pre_page_name", strH2);
                                        settingGroupActivityV2.startActivity(intent3);
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }, 254));
                }
            }
            DeleteAccoutInfo delete_account_switch = k.k.r().getDelete_account_switch();
            if (delete_account_switch != null && delete_account_switch.getDelete_switch() && lVar.p() <= 0) {
                String string9 = getString(R.string.delete_account);
                string9.getClass();
                listBuilderA2.add(new s88(string9, null, null, null, false, 0, new Function0(this) { // from class: kg9
                    public final /* synthetic */ SettingGroupActivityV2 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        UserTestGroupInfo userTestGroupInfo;
                        ArrayList<UserTestGroupInfo> test_group;
                        UserTestGroupInfo userTestGroupInfo2;
                        int i5 = i3;
                        l lVar2 = lVar;
                        SettingGroupActivityV2 settingGroupActivityV2 = this.b;
                        switch (i5) {
                            case 0:
                                SettingGroupActivityV2.I("find_account_click");
                                UserInfo userInfoB5 = lVar2.B();
                                String assetInfoPage2 = userInfoB5 != null ? userInfoB5.getAssetInfoPage() : null;
                                if (assetInfoPage2 == null) {
                                    assetInfoPage2 = "";
                                }
                                WebPageParams webPageParams = new WebPageParams(null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, null, false, 1048575, null);
                                int i6 = SettingGroupActivityV2.H;
                                Lazy lazy = b.d;
                                webPageParams.setPageUrl(b.l(v57.p(), assetInfoPage2, null, 24));
                                webPageParams.setSceneName("main_scene");
                                webPageParams.setPrePageName(settingGroupActivityV2.H());
                                Unit unit = Unit.a;
                                Intent intent = new Intent(settingGroupActivityV2, (Class<?>) RewardWebActivity.class);
                                intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
                                settingGroupActivityV2.startActivity(intent);
                                break;
                            default:
                                SettingGroupActivityV2.I("delete_account_click");
                                UserInfo userInfoB6 = lVar2.B();
                                if (userInfoB6 == null || (test_group = userInfoB6.getTest_group()) == null) {
                                    userTestGroupInfo = null;
                                } else {
                                    int size = test_group.size();
                                    int i7 = 0;
                                    do {
                                        if (i7 >= size) {
                                            userTestGroupInfo2 = null;
                                            break;
                                        }
                                        userTestGroupInfo2 = test_group.get(i7);
                                        i7++;
                                    } while (!"DeleteAccountConfirm".equals(userTestGroupInfo2.getName()));
                                    userTestGroupInfo = userTestGroupInfo2;
                                }
                                if (Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "new")) {
                                    String strH = settingGroupActivityV2.H();
                                    Intent intent2 = new Intent(settingGroupActivityV2, (Class<?>) DeleteAccountActivityV2.class);
                                    intent2.putExtra("_pre_page_name", strH);
                                    settingGroupActivityV2.startActivity(intent2);
                                } else {
                                    String strH2 = settingGroupActivityV2.H();
                                    Intent intent3 = new Intent(settingGroupActivityV2, (Class<?>) DeleteAccountActivity.class);
                                    intent3.putExtra("_pre_page_name", strH2);
                                    settingGroupActivityV2.startActivity(intent3);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }, 254));
            }
            listBuild = listBuilderA2.build();
        }
        if (listBuild.isEmpty()) {
            listBuild = null;
        }
        List listB = listBuild != null ? kotlin.collections.a.b(new v88(listBuild, R.drawable.bg_rs_fills_backgrounds_bg_2_r16)) : null;
        if (listB == null) {
            listB = EmptyList.INSTANCE;
        }
        this.E.a(listB);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
