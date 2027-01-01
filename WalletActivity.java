package com.newleaf.app.android.victor.profile.wallet;

import android.content.Intent;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListActivity;
import com.newleaf.app.android.victor.profile.points.VipPointsHistoryActivity;
import com.newleaf.app.android.victor.profile.record.RecordListActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.profile.wallet.BonusValidityRecordActivity;
import com.newleaf.app.android.victor.profile.wallet.WalletActivity;
import com.newleaf.app.android.victor.profile.wallet.bill.BillRecordActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.goa;
import defpackage.jr0;
import defpackage.lt8;
import defpackage.u8b;
import defpackage.va;
import defpackage.w34;
import defpackage.ww4;
import defpackage.xxa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/wallet/WalletActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lva;", "<init>", "()V", "gf8", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WalletActivity extends BaseActivity<va> {
    public static final /* synthetic */ int F = 0;
    public boolean E;

    public WalletActivity() {
        super(true);
        this.E = true;
    }

    public static void H(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_app_account_bindtype", xxa.a.d());
        linkedHashMap.put("_action", str);
        lt8.a.I("m_custom_event", "wallet_page_click", linkedHashMap);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_wallet;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        va vaVar = (va) B();
        TextView textView = vaVar.J;
        TextView textView2 = vaVar.C;
        TextView textView3 = vaVar.G;
        TextView textView4 = vaVar.M;
        ConstraintLayout constraintLayout = vaVar.s;
        constraintLayout.getClass();
        u8b.r(goa.e(4.0f), constraintLayout);
        AppCompatTextView appCompatTextView = vaVar.I;
        appCompatTextView.getClass();
        u8b.r(goa.e(4.0f), appCompatTextView);
        ConstraintLayout constraintLayout2 = vaVar.r;
        constraintLayout2.getClass();
        u8b.r(goa.e(4.0f), constraintLayout2);
        AppCompatTextView appCompatTextView2 = vaVar.L;
        appCompatTextView2.getClass();
        u8b.r(goa.e(4.0f), appCompatTextView2);
        LinearLayout linearLayout = vaVar.x;
        linearLayout.getClass();
        u8b.r(goa.e(4.0f), linearLayout);
        LinearLayout linearLayout2 = vaVar.y;
        linearLayout2.getClass();
        u8b.r(goa.e(4.0f), linearLayout2);
        ww4 ww4Var = vaVar.z;
        ww4Var.w.setText(getString(R.string.my_wallet));
        final int i2 = 4;
        ww4Var.r.setVisibility(4);
        TextView textView5 = vaVar.A;
        final int i3 = 0;
        textView5.setVisibility(k.k.r().getAuto_unlock_entrance_switch() ? 0 : 8);
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i4 = i3;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i6 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i7 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i7 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i7);
                                    i7++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i8 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i9 = WalletActivity.F;
                        int i10 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, ww4Var.q);
        final int i4 = 1;
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i5 = i4;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i7 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i8 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i8 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i8);
                                    i8++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i9 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i10 = WalletActivity.F;
                        int i11 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, appCompatTextView2);
        textView4.getClass();
        final int i5 = 2;
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i6 = i5;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i8 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i9 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i9 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i9);
                                    i9++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i10 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i11 = WalletActivity.F;
                        int i12 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, textView4);
        textView3.getClass();
        final int i6 = 3;
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i7 = i6;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i9 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i10 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i10 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i10);
                                    i10++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i11 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i12 = WalletActivity.F;
                        int i13 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, textView3);
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i7 = i2;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i9 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i10 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i10 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i10);
                                    i10++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i11 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i12 = WalletActivity.F;
                        int i13 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, textView5);
        textView2.getClass();
        final int i7 = 5;
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i8 = i7;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i8) {
                    case 0:
                        int i9 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i10 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i11 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i11 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i11);
                                    i11++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i12 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i13 = WalletActivity.F;
                        int i14 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        final int i8 = 6;
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i9 = i8;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i9) {
                    case 0:
                        int i10 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i11 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i12 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i12 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i12);
                                    i12++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i13 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i14 = WalletActivity.F;
                        int i15 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, appCompatTextView);
        textView.getClass();
        textView.setVisibility(0);
        final int i9 = 7;
        goa.n(new Function0(this) { // from class: klb
            public final /* synthetic */ WalletActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList<UserTestGroupInfo> test_group;
                UserTestGroupInfo userTestGroupInfo;
                int i10 = i9;
                String group = null;
                WalletActivity walletActivity = this.b;
                switch (i10) {
                    case 0:
                        int i11 = WalletActivity.F;
                        walletActivity.finish();
                        break;
                    case 1:
                        WalletActivity.H("topup_click");
                        int i12 = StoreActivity.E;
                        ql4.F(this.b, "wallet", null, 0, null, null, 60);
                        break;
                    case 2:
                        WalletActivity.H("transaction_history_click");
                        Intent intent = new Intent(walletActivity, (Class<?>) RecordListActivity.class);
                        intent.putExtra("display_type", 1);
                        intent.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent);
                        break;
                    case 3:
                        WalletActivity.H("coins_history_click");
                        l lVar = xxa.a;
                        lVar.getClass();
                        boolean zB = false;
                        int i13 = 0;
                        if (!StringsKt.V("cmsrn_switch_coins_history")) {
                            UserInfo userInfoB = lVar.B();
                            if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                                int size = test_group.size();
                                do {
                                    if (i13 >= size) {
                                        userTestGroupInfo = null;
                                        break;
                                    }
                                    userTestGroupInfo = test_group.get(i13);
                                    i13++;
                                } while (!"cmsrn_switch_coins_history".equals(userTestGroupInfo.getName()));
                                UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
                                if (userTestGroupInfo2 != null) {
                                    group = userTestGroupInfo2.getGroup();
                                }
                            }
                            zB = Intrinsics.b(group, "rn");
                        }
                        if (zB) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("reelshort://reelshort.com/cmsrn?rn_biz=reelshort-profile&rn_entry=main&rn_comp=MyCoins&rn_page_name=coins_history&rn_scene_name=main_scene"));
                            intent2.setClass(walletActivity, CMSReactActivity.class);
                            walletActivity.startActivity(intent2);
                        } else {
                            Intent intent3 = new Intent(walletActivity, (Class<?>) BillRecordActivity.class);
                            intent3.putExtra("_pre_page_name", "wallet");
                            walletActivity.startActivity(intent3);
                        }
                        break;
                    case 4:
                        WalletActivity.H("auto_unlock_setting_click");
                        Intent intent4 = new Intent(walletActivity, (Class<?>) AutoUnlockListActivity.class);
                        intent4.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent4);
                        break;
                    case 5:
                        int i14 = WalletActivity.F;
                        walletActivity.startActivity(new Intent(walletActivity, (Class<?>) BonusValidityRecordActivity.class));
                        WalletActivity.H("bonus_expire_remind_click");
                        break;
                    case 6:
                        int i15 = WalletActivity.F;
                        int i16 = EarnRewardsActivity.H;
                        mf9.m(walletActivity, "wallet", null, 20);
                        break;
                    default:
                        WalletActivity.H("vip_gems_history_click");
                        Intent intent5 = new Intent(walletActivity, (Class<?>) VipPointsHistoryActivity.class);
                        intent5.putExtra("_pre_page_name", "wallet");
                        walletActivity.startActivity(intent5);
                        break;
                }
                return Unit.a;
            }
        }, textView);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        G("wallet");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Account account;
        Account account2;
        super.onResume();
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        if (userInfoB != null) {
            UserInfoDetail user_info = userInfoB.getUser_info();
            final int will_expire_bonus = (user_info == null || (account2 = user_info.getAccount()) == null) ? 0 : account2.getWill_expire_bonus();
            UserInfoDetail user_info2 = userInfoB.getUser_info();
            final int will_expire_days = (user_info2 == null || (account = user_info2.getAccount()) == null) ? 0 : account.getWill_expire_days();
            if (lVar.n0()) {
                ImageView imageView = ((va) B()).u;
                imageView.getClass();
                imageView.setVisibility(0);
                ConstraintLayout constraintLayout = ((va) B()).q;
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                ImageView imageView2 = ((va) B()).t;
                imageView2.getClass();
                imageView2.setVisibility(0);
                ImageView imageView3 = ((va) B()).v;
                imageView3.getClass();
                imageView3.setVisibility(8);
                ((va) B()).F.setText(String.valueOf(lVar.j()));
                ((va) B()).B.setText(String.valueOf(lVar.g()));
                TextView textView = ((va) B()).F;
                textView.getClass();
                jr0.E(textView, 0, 0, 0, 0);
                if (will_expire_days > 3 || will_expire_bonus <= 0) {
                    ((va) B()).C.setText(getString(R.string.view_reward_coins_details));
                } else {
                    TextView textView2 = ((va) B()).C;
                    Locale locale = Locale.ENGLISH;
                    String string = getString(R.string.will_expire_bonus_split_desc);
                    string.getClass();
                    textView2.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(will_expire_bonus), Integer.valueOf(will_expire_days)}, 2)));
                }
                ((va) B()).G.setText(getString(R.string.coins_bonus_history));
            } else {
                ImageView imageView4 = ((va) B()).u;
                imageView4.getClass();
                imageView4.setVisibility(8);
                ConstraintLayout constraintLayout2 = ((va) B()).q;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(8);
                ImageView imageView5 = ((va) B()).t;
                imageView5.getClass();
                imageView5.setVisibility(8);
                ImageView imageView6 = ((va) B()).v;
                imageView6.getClass();
                imageView6.setVisibility(0);
                ((va) B()).F.setText(String.valueOf(lVar.y()));
                TextView textView3 = ((va) B()).F;
                textView3.getClass();
                jr0.E(textView3, goa.e(4.0f), goa.e(8.0f), 0, 0);
                TextView textView4 = ((va) B()).C;
                textView4.getClass();
                w34.k(textView4, new Function1() { // from class: jlb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2;
                        v23 v23Var = (v23) obj;
                        int i3 = WalletActivity.F;
                        v23Var.getClass();
                        Object[] objArr = {Integer.valueOf(xxa.a.g())};
                        WalletActivity walletActivity = this.a;
                        String string2 = walletActivity.getString(R.string.contains_d_reward_coins, objArr);
                        string2.getClass();
                        v23Var.a(string2, null);
                        int i4 = will_expire_days;
                        if (i4 <= 3 && (i2 = will_expire_bonus) > 0) {
                            Locale locale2 = Locale.ENGLISH;
                            String string3 = walletActivity.getString(R.string.will_expire_bonus_desc);
                            string3.getClass();
                            v23Var.a(",".concat(String.format(locale2, string3, Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i4)}, 2))), null);
                            WalletActivity.H("bonus_expire_remind_show");
                        }
                        return Unit.a;
                    }
                });
                ((va) B()).G.setText(getString(R.string.coins_history));
            }
        }
        ConstraintLayout constraintLayout3 = ((va) B()).s;
        constraintLayout3.getClass();
        constraintLayout3.setVisibility(0);
        ((va) B()).K.setText(String.valueOf(lVar.H()));
        c cVar = lt8.a;
        cVar.a0("main_scene", "wallet", 0, this.E ? this.D : "", "", null, null);
        cVar.s1("wallet");
        this.E = false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
