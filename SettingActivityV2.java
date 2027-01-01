package com.newleaf.app.android.victor.profile.setting.v2;

import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.DeleteAccoutInfo;
import com.newleaf.app.android.victor.bean.SubscriptionManagementEntryInfo;
import com.newleaf.app.android.victor.bean.UgcCreatorPermanentConfig;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.aa;
import defpackage.ca;
import defpackage.cd1;
import defpackage.da8;
import defpackage.fg9;
import defpackage.goa;
import defpackage.gx;
import defpackage.k17;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m88;
import defpackage.o88;
import defpackage.pa;
import defpackage.s88;
import defpackage.v88;
import defpackage.ww4;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/v2/SettingActivityV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lpa;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SettingActivityV2 extends BaseActivity<pa> {
    public static final /* synthetic */ int J = 0;
    public final Lazy E;
    public final o88 F;
    public boolean G;
    public String H;
    public final ca I;

    public SettingActivityV2() {
        super(true);
        int i2 = 2;
        this.E = kotlin.a.b(new fg9(this, i2));
        this.F = new o88();
        this.G = true;
        this.H = "";
        this.I = registerForActivityResult(new aa(i2), new da8(this, 21));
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
        return R.layout.activity_setting_v2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        pa paVar = (pa) B();
        ww4 ww4Var = paVar.r;
        ww4Var.r.setVisibility(4);
        ww4Var.w.setText(getString(R.string.profile_v2_settings));
        goa.n(new fg9(this, 3), ww4Var.q);
        RecyclerView recyclerView = paVar.q;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.F);
        recyclerView.addItemDecoration(new m88());
        H();
        ki1.C(b.a(this), null, null, new SettingActivityV2$initView$1$2(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_ACCOUNT_SUCCESS, Boolean.TYPE).observe(this, new k17(this, 12));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x0126  */
    public final void H() {
        UserTestGroupInfo userTestGroupInfo;
        boolean z;
        SubscriptionManagementEntryInfo subscriptionManagement;
        UserInfoDetail user_info;
        UserInfoDetail user_info2;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        l lVar = xxa.a;
        UgcCreatorPermanentConfig ugcCreatorPermanentCfg = k.k.r().getUgcCreatorPermanentCfg();
        String url = null;
        String h5Url = ugcCreatorPermanentCfg != null ? ugcCreatorPermanentCfg.getH5Url() : null;
        int i2 = 1;
        int i3 = 0;
        boolean z2 = h5Url == null || StringsKt.V(h5Url);
        ArrayList arrayList = new ArrayList();
        ListBuilder listBuilderA = kotlin.collections.a.a();
        String string = getString(R.string.language);
        string.getClass();
        listBuilderA.add(new s88(string, null, null, null, false, 0, new fg9(this, 5), 254));
        UserInfo userInfoB = lVar.B();
        if (userInfoB == null || (test_group = userInfoB.getTest_group()) == null) {
            userTestGroupInfo = null;
        } else {
            int size = test_group.size();
            int i4 = 0;
            do {
                if (i4 >= size) {
                    userTestGroupInfo2 = null;
                    break;
                } else {
                    userTestGroupInfo2 = test_group.get(i4);
                    i4++;
                }
            } while (!"UserPreference".equals(userTestGroupInfo2.getName()));
            userTestGroupInfo = userTestGroupInfo2;
        }
        if (Intrinsics.b(userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null, "1")) {
            String string2 = getString(R.string.profile_drama_preferences);
            string2.getClass();
            listBuilderA.add(new s88(string2, null, null, null, false, 0, new fg9(this, 7), 254));
        }
        arrayList.add(new v88(listBuilderA.build(), R.drawable.bg_rs_fills_backgrounds_bg_2_r12));
        ListBuilder listBuilderA2 = kotlin.collections.a.a();
        l lVar2 = xxa.a;
        if (lVar2.k0()) {
            UserInfo userInfoB2 = lVar2.B();
            String assetInfoPage = userInfoB2 != null ? userInfoB2.getAssetInfoPage() : null;
            if (assetInfoPage == null || assetInfoPage.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        k kVar = k.k;
        DeleteAccoutInfo delete_account_switch = kVar.r().getDelete_account_switch();
        boolean z3 = delete_account_switch != null && delete_account_switch.getDelete_switch() && lVar2.p() <= 0;
        UserInfo userInfoB3 = lVar2.B();
        if (((userInfoB3 == null || (user_info2 = userInfoB3.getUser_info()) == null) ? false : user_info2.getPhoneBindSwitch()) && kVar.m()) {
            String string3 = getString(R.string.profile_v2_account_management);
            string3.getClass();
            listBuilderA2.add(new s88(string3, null, null, null, false, 0, new fg9(this, 8), 254));
        } else {
            UserInfo userInfoB4 = lVar2.B();
            if ((userInfoB4 != null ? userInfoB4.getTkBindEmailSwitch() : false) || z || z3) {
                String string4 = getString(R.string.profile_v2_account_management);
                string4.getClass();
                listBuilderA2.add(new s88(string4, null, null, null, false, 0, new fg9(this, 8), 254));
            }
        }
        UserInfo userInfoB5 = lVar.B();
        if ((userInfoB5 == null || (user_info = userInfoB5.getUser_info()) == null) ? false : user_info.getSub_entrance_switch()) {
            UserInfo userInfoB6 = lVar.B();
            if (userInfoB6 != null && (subscriptionManagement = userInfoB6.getSubscriptionManagement()) != null) {
                url = subscriptionManagement.getUrl();
            }
            if (url != null && url.length() > 0) {
                String string5 = getString(R.string.subscription_management);
                string5.getClass();
                listBuilderA2.add(new s88(string5, null, null, null, false, 0, new fg9(this, 9), 254));
            }
        }
        if (!z2) {
            String string6 = getString(R.string.profile_ctreator_center);
            string6.getClass();
            listBuilderA2.add(new s88(string6, null, null, null, false, 0, new a(this, i2), 254));
        }
        String string7 = getString(R.string.profile_v2_privacy_ad_settings);
        string7.getClass();
        listBuilderA2.add(new s88(string7, null, null, null, false, 0, new fg9(this, 10), 254));
        String string8 = getString(R.string.clear_cache);
        string8.getClass();
        listBuilderA2.add(new s88(string8, null, this.H, null, false, 0, new fg9(this, 11), 250));
        arrayList.add(new v88(listBuilderA2.build(), R.drawable.bg_rs_fills_backgrounds_bg_2_r12));
        String string9 = getString(R.string.about_us);
        string9.getClass();
        s88 s88Var = new s88(string9, null, "V".concat(gx.f()), null, false, 0, new fg9(this, 12), 250);
        String string10 = getString(R.string.rate_us);
        string10.getClass();
        s88 s88Var2 = new s88(string10, null, null, null, false, 0, new fg9(this, i3), 254);
        String string11 = getString(R.string.profile_v2_legal_policies);
        string11.getClass();
        arrayList.add(new v88(cd1.i(s88Var, s88Var2, new s88(string11, null, null, null, false, 0, new fg9(this, i2), 254)), R.drawable.bg_rs_fills_backgrounds_bg_2_r12));
        if (lVar.w() != 0) {
            String string12 = getString(R.string.sign_out);
            string12.getClass();
            arrayList.add(new v88(kotlin.collections.a.b(new s88(string12, null, null, null, false, 0, new fg9(this, 6), 254)), R.drawable.bg_rs_fills_backgrounds_bg_2_r16));
        }
        this.F.a(arrayList);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        G("setting");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (!this.G) {
            H();
        }
        c cVar = lt8.a;
        cVar.a0("main_scene", "setting", 0, this.G ? this.D : "", "", null, null);
        cVar.s1("setting");
        this.G = false;
        I("show");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
