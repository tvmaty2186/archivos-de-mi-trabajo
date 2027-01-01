package com.newleaf.app.android.victor.profile;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.LogoShowConfig;
import com.newleaf.app.android.victor.bean.SubscribeInfoText;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.bean.VipBenefit;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.g;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.profile.ProfileFragment;
import com.newleaf.app.android.victor.profile.ProfileFragment$observe$lambda$3$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.profile.v2.ProfileVipCardV2View;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.upload.LocalMediaEx;
import com.newleaf.app.android.victor.view.AutoPollRecyclerViewV2;
import com.newleaf.app.android.victor.view.UserAvatarView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a98;
import defpackage.asa;
import defpackage.cd1;
import defpackage.e98;
import defpackage.f98;
import defpackage.fdb;
import defpackage.fr5;
import defpackage.gd7;
import defpackage.goa;
import defpackage.gz5;
import defpackage.i88;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.k14;
import defpackage.k88;
import defpackage.kp5;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.m01;
import defpackage.m88;
import defpackage.nk2;
import defpackage.o88;
import defpackage.omb;
import defpackage.qr5;
import defpackage.r97;
import defpackage.rv;
import defpackage.rz7;
import defpackage.s2b;
import defpackage.s88;
import defpackage.t57;
import defpackage.u88;
import defpackage.v88;
import defpackage.va3;
import defpackage.x94;
import defpackage.xxa;
import defpackage.z02;
import defpackage.z69;
import defpackage.zy5;
import io.bidmachine.protobuf.EventTypeExtended;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ProfileFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lk14;", "La98;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProfileFragment extends BaseVMFragment<k14, a98> {
    public ClipboardManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kp5 f2259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2260i;
    public final Lazy j;

    public ProfileFragment() {
        super(true);
        this.f2260i = kotlin.a.b(new r97(28));
        this.j = kotlin.a.b(new k88(this, 0));
    }

    public static int v(int i2, int i3) {
        int iE = goa.e(4.0f);
        int iE2 = goa.e(140.0f);
        int iE3 = i2 - goa.e(48.0f);
        if (iE3 < 0) {
            iE3 = 0;
        }
        int i4 = (iE3 - ((i3 - 1) * iE)) / i3;
        return i4 < iE2 ? iE2 : i4;
    }

    public static void w(String str) {
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l lVar = xxa.a;
        linkedHashMap.put("_app_account_bindtype", lVar.d());
        linkedHashMap.put("_action", str);
        linkedHashMap.put("sub_type", Integer.valueOf(lVar.x()));
        linkedHashMap.put("get_sub_type", lVar.u());
        int I = lVar.I();
        int iJ = lVar.J();
        int iP = lVar.p();
        int iIs_vip_renew = 0;
        int i2 = 1;
        if (I != 1) {
            i2 = 2;
            if ((I != 2 || iP != 0) && (iJ != 0 || iP != 2)) {
                i2 = 0;
            }
        }
        linkedHashMap.put("sub_status", Integer.valueOf(i2));
        UserInfo userInfoB = lVar.B();
        if (userInfoB != null && (user_info2 = userInfoB.getUser_info()) != null && (account2 = user_info2.getAccount()) != null) {
            iIs_vip_renew = account2.is_vip_renew();
        }
        linkedHashMap.put("is_auto_renewal", Integer.valueOf(iIs_vip_renew));
        UserInfo userInfoB2 = lVar.B();
        linkedHashMap.put("pause_status", (userInfoB2 == null || (user_info = userInfoB2.getUser_info()) == null || (account = user_info.getAccount()) == null) ? null : Integer.valueOf(account.getSub_paused_status()));
        lt8.a.I("m_custom_event", "profile_page_click", linkedHashMap);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_profile;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        HashMap map = nk2.a;
        com.newleaf.app.android.victor.common.b bVarA = nk2.a(TabType.PROFILE);
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        bVarA.j(lifecycle, null, null);
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("clipboard") : null;
        this.g = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ImageView imageView;
        kp5 kp5Var = (kp5) z02.c(getLayoutInflater(), R.layout.layout_profile_content_v2, ((k14) k()).q, true);
        this.f2259h = kp5Var;
        kp5Var.s(getViewLifecycleOwner());
        ImageView imageView2 = kp5Var.s;
        AppCompatTextView appCompatTextView = kp5Var.z;
        appCompatTextView.getClass();
        appCompatTextView.setVisibility(8);
        View view = kp5Var.E;
        int i2 = 3;
        view.setBackground(new asa(new float[]{0.0f, 0.30069f, 0.50029f}, new int[]{Color.parseColor("#FF610000"), Color.parseColor("#4D610000"), Color.parseColor("#00610000")}));
        view.setScaleX(ji1.x() ? -1.0f : 1.0f);
        kp5Var.d.addOnLayoutChangeListener(new m01(kp5Var, 4));
        UserAvatarView userAvatarView = kp5Var.r;
        userAvatarView.getClass();
        UserAvatarView.a(userAvatarView, xxa.a.E(), 0, 0, 22);
        int i3 = 5;
        goa.n(new k88(this, 5), kp5Var.F);
        imageView2.getClass();
        k kVar = k.k;
        imageView2.setVisibility(kVar.r().getExchange_switch() ? 0 : 8);
        goa.n(new k88(this, 6), imageView2);
        goa.n(new k88(this, 7), kp5Var.u);
        kp5Var.v.setScaleX(ji1.x() ? -1.0f : 1.0f);
        kp5Var.H.setOnCardClick(new i88(this, i3));
        goa.n(new k88(this, 8), kp5Var.G);
        goa.n(new k88(this, 9), kp5Var.D);
        RecyclerView recyclerView = kp5Var.x;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(new o88());
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addItemDecoration(new m88(goa.e(12.0f), 0));
        y();
        RecyclerView recyclerView2 = kp5Var.y;
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        recyclerView2.setAdapter(new e98(new k88(this, 10)));
        recyclerView2.setItemAnimator(null);
        recyclerView2.addItemDecoration(new m88(goa.e(4.0f), 1));
        kp5 kp5Var2 = this.f2259h;
        if (kp5Var2 != null && (imageView = kp5Var2.t) != null) {
            Space space = kp5Var2.w;
            LogoShowConfig logoShow = kVar.r().getLogoShow();
            String url = logoShow != null ? logoShow.getUrl() : null;
            if (logoShow == null || !logoShow.getEnable_profile() || url == null || StringsKt.V(url)) {
                if (space != null) {
                    space.setVisibility(8);
                }
                imageView.setVisibility(8);
            } else {
                if (space != null) {
                    space.setVisibility(0);
                }
                imageView.setVisibility(0);
                Set set = x94.a;
                x94.g(url, imageView, null, null, null, new Pair(Integer.valueOf(imageView.getLayoutParams().width), Integer.valueOf(imageView.getLayoutParams().height)), false, false, false, null, 8156);
            }
        }
        z();
        rv.Y(this, new i88(this, i2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        kp5 kp5Var = this.f2259h;
        if (kp5Var != null) {
            for (omb ombVar : kp5Var.c) {
                if (ombVar != null) {
                    ombVar.a();
                }
            }
        }
        this.f2259h = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((a98) l()).g("main_scene", "profile_main");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        SubscribeInfoText vipEntrance;
        VipSkuDetail good;
        super.onResume();
        c cVar = lt8.a;
        UserInfo userInfoB = xxa.a.B();
        cVar.j1("appEntry_show", "profile", (userInfoB == null || (vipEntrance = userInfoB.getVipEntrance()) == null || (good = vipEntrance.getGood()) == null) ? null : String.valueOf(good.getRealRate()));
        a98 a98Var = (a98) l();
        a98Var.h("api/video/user/getUserInfo", new gd7(19), new ProfileViewModel$refreshUserInfo$2(a98Var, null));
        com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "profile_main", cVar.a, null, cVar.z("profile_main"), null, null, 104);
        a98 a98Var2 = (a98) l();
        a98Var2.b.setValue(1);
        a98Var2.h("/api/video/ali/getUploadLogStsToken", new rz7(a98Var2, 5), new ProfileViewModel$getLogStsInfo$3(a98Var2, null));
        cVar.s1("profile_main");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return a98.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        ((a98) l()).m.observe(this, new va3(23, new i88(this, i2)));
        ((a98) l()).g.observe(getViewLifecycleOwner(), new va3(23, new i88(this, 6)));
        final int i3 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(getViewLifecycleOwner(), new jc7(this) { // from class: j88
            public final /* synthetic */ ProfileFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                final ProfileFragment profileFragment = this.b;
                switch (i4) {
                    case 0:
                        final int i5 = 0;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i6 = i5;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i6) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 1:
                        final int i6 = 2;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i7 = i6;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i7) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 2:
                        profileFragment.z();
                        break;
                    case 3:
                        ds5 viewLifecycleOwner = profileFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        ki1.C(b.a(viewLifecycleOwner), null, null, new ProfileFragment$observe$lambda$3$$inlined$withOnResumed$1(viewLifecycleOwner, null, profileFragment), 3);
                        break;
                    default:
                        profileFragment.z();
                        final int i7 = 1;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i8 = i7;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i8) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 100L);
                        break;
                }
            }
        });
        final int i4 = 3;
        LiveEventBus.get(EventBusConfigKt.EVENT_LOGIN_SUCCESS_TOAST).observe(getViewLifecycleOwner(), new jc7(this) { // from class: j88
            public final /* synthetic */ ProfileFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                final ProfileFragment profileFragment = this.b;
                switch (i5) {
                    case 0:
                        final int i6 = 0;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i8 = i6;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i8) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 1:
                        final int i7 = 2;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i8 = i7;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i8) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 2:
                        profileFragment.z();
                        break;
                    case 3:
                        ds5 viewLifecycleOwner = profileFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        ki1.C(b.a(viewLifecycleOwner), null, null, new ProfileFragment$observe$lambda$3$$inlined$withOnResumed$1(viewLifecycleOwner, null, profileFragment), 3);
                        break;
                    default:
                        profileFragment.z();
                        final int i8 = 1;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = i8;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i9) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 100L);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(getViewLifecycleOwner(), new fr5(14));
        final int i5 = 4;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGOUT_SUCCESS).observe(getViewLifecycleOwner(), new jc7(this) { // from class: j88
            public final /* synthetic */ ProfileFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                final ProfileFragment profileFragment = this.b;
                switch (i6) {
                    case 0:
                        final int i7 = 0;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = i7;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i9) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 1:
                        final int i8 = 2;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = i8;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i9) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 2:
                        profileFragment.z();
                        break;
                    case 3:
                        ds5 viewLifecycleOwner = profileFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        ki1.C(b.a(viewLifecycleOwner), null, null, new ProfileFragment$observe$lambda$3$$inlined$withOnResumed$1(viewLifecycleOwner, null, profileFragment), 3);
                        break;
                    default:
                        profileFragment.z();
                        final int i9 = 1;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = i9;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i10) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 100L);
                        break;
                }
            }
        });
        ((a98) l()).f40h.observe(getViewLifecycleOwner(), new va3(23, new i88(this, 7)));
        final int i6 = 1;
        ((a98) l()).f41i.observe(getViewLifecycleOwner(), new va3(23, new i88(this, i6)));
        ((a98) l()).j.observe(getViewLifecycleOwner(), new va3(23, new i88(this, i3)));
        Class cls = Boolean.TYPE;
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_ACCOUNT_SUCCESS, cls).observe(getViewLifecycleOwner(), new jc7(this) { // from class: j88
            public final /* synthetic */ ProfileFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i7 = i2;
                final ProfileFragment profileFragment = this.b;
                switch (i7) {
                    case 0:
                        final int i8 = 0;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = i8;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i10) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 1:
                        final int i9 = 2;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10 = i9;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i10) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 2:
                        profileFragment.z();
                        break;
                    case 3:
                        ds5 viewLifecycleOwner = profileFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        ki1.C(b.a(viewLifecycleOwner), null, null, new ProfileFragment$observe$lambda$3$$inlined$withOnResumed$1(viewLifecycleOwner, null, profileFragment), 3);
                        break;
                    default:
                        profileFragment.z();
                        final int i10 = 1;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i11 = i10;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i11) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 100L);
                        break;
                }
            }
        });
        ((a98) l()).k.observe(this, new va3(23, new i88(this, i5)));
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_ACCOUNT_SUCCESS, cls).observe(getViewLifecycleOwner(), new jc7(this) { // from class: j88
            public final /* synthetic */ ProfileFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i7 = i6;
                final ProfileFragment profileFragment = this.b;
                switch (i7) {
                    case 0:
                        final int i8 = 0;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i11 = i8;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i11) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 1:
                        final int i9 = 2;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i11 = i9;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i11) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 500L);
                        break;
                    case 2:
                        profileFragment.z();
                        break;
                    case 3:
                        ds5 viewLifecycleOwner = profileFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        ki1.C(b.a(viewLifecycleOwner), null, null, new ProfileFragment$observe$lambda$3$$inlined$withOnResumed$1(viewLifecycleOwner, null, profileFragment), 3);
                        break;
                    default:
                        profileFragment.z();
                        final int i10 = 1;
                        ((k14) profileFragment.k()).d.postDelayed(new Runnable() { // from class: l88
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i11 = i10;
                                ProfileFragment profileFragment2 = profileFragment;
                                switch (i11) {
                                    case 0:
                                        FragmentActivity activity = profileFragment2.getActivity();
                                        if (activity != null) {
                                            rea.i(activity, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                    case 1:
                                        FragmentActivity activity2 = profileFragment2.getActivity();
                                        if (activity2 != null) {
                                            rea.i(activity2, profileFragment2.getString(R.string.sign_out_success));
                                        }
                                        break;
                                    default:
                                        FragmentActivity activity3 = profileFragment2.getActivity();
                                        if (activity3 != null) {
                                            rea.i(activity3, profileFragment2.getString(R.string.account_delete_suc));
                                        }
                                        break;
                                }
                            }
                        }, 100L);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_UPLOAD_COMPLETE).observe(getViewLifecycleOwner(), new fr5(13));
    }

    public final com.newleaf.app.android.victor.upload.b x() {
        return (com.newleaf.app.android.victor.upload.b) this.f2260i.getValue();
    }

    public final void y() {
        RecyclerView recyclerView;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo;
        kp5 kp5Var = this.f2259h;
        if (kp5Var == null || (recyclerView = kp5Var.x) == null) {
            return;
        }
        q adapter = recyclerView.getAdapter();
        String group = null;
        o88 o88Var = adapter instanceof o88 ? (o88) adapter : null;
        if (o88Var == null) {
            return;
        }
        l lVar = xxa.a;
        Integer num = (Integer) ((a98) l()).f40h.getValue();
        int iIntValue = num != null ? num.intValue() : 0;
        ListBuilder listBuilderA = kotlin.collections.a.a();
        String string = getString(R.string.my_props);
        string.getClass();
        listBuilderA.add(new s88(string, null, null, Integer.valueOf(R.drawable.icon_profile_v2_items), false, 0, new k88(this, 1), 246));
        String string2 = getString(R.string.actor_follow_manager_page_title);
        string2.getClass();
        listBuilderA.add(new s88(string2, null, null, Integer.valueOf(R.drawable.icon_profile_v2_following), Intrinsics.b(((a98) l()).f41i.getValue(), Boolean.TRUE), 0, new k88(this, 2), 230));
        UserInfo userInfoB = lVar.B();
        if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
            int size = test_group.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    userTestGroupInfo = null;
                    break;
                } else {
                    userTestGroupInfo = test_group.get(i2);
                    i2++;
                }
            } while (!"creator_center".equals(userTestGroupInfo.getName()));
            UserTestGroupInfo userTestGroupInfo2 = userTestGroupInfo;
            if (userTestGroupInfo2 != null) {
                group = userTestGroupInfo2.getGroup();
            }
        }
        if (Intrinsics.b(group, "1")) {
            String string3 = getString(R.string.ugc_creator_studio);
            string3.getClass();
            listBuilderA.add(new s88(string3, null, null, Integer.valueOf(R.drawable.icon_profile_v2_creator_studio), false, 0, new k88(this, 3), 246));
        }
        String string4 = getString(R.string.profile_msg_entrance);
        string4.getClass();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_profile_v2_notifications);
        Integer num2 = (Integer) ((a98) l()).j.getValue();
        listBuilderA.add(new s88(string4, null, null, numValueOf, (num2 != null ? num2.intValue() : 0) > 0, 0, new k88(this, 4), 230));
        List listBuild = listBuilderA.build();
        String string5 = getString(R.string.feedback);
        string5.getClass();
        o88Var.a(cd1.i(new v88(listBuild, R.drawable.bg_rs_fills_backgrounds_bg_2_r16), new v88(kotlin.collections.a.b(new s88(string5, null, null, Integer.valueOf(R.drawable.icon_profile_v2_feedback), false, iIntValue, new Function0() { // from class: com.newleaf.app.android.victor.profile.a
            /* JADX WARN: Code duplicated, block: B:23:0x00bf  */
            /* JADX WARN: Instruction removed from duplicated block: B:23:0x00bf, please report this as an issue */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProfileFragment profileFragment = this.a;
                ProfileFragment.w("help");
                String strJ = iw6.J("profile", "", "", "", "");
                if (strJ != null) {
                    try {
                        profileFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                    } catch (Exception e) {
                        e.printStackTrace();
                        int i3 = WebActivity.R;
                        Context contextRequireContext = profileFragment.requireContext();
                        contextRequireContext.getClass();
                        WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                        webPageConfig.setPageTitle(ji1.o(R.string.feedback));
                        webPageConfig.setPageUrl(strJ);
                        Unit unit = Unit.a;
                        Intent intent = new Intent(contextRequireContext, (Class<?>) WebActivity.class);
                        intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                        contextRequireContext.startActivity(intent);
                    }
                }
                ((a98) profileFragment.l()).h("api/video/user/resetFeedBackReplyCount", new gd7(20), new ProfileViewModel$resetFeedBackReplyCount$2(null));
                if (profileFragment.x().b != null) {
                    int status = profileFragment.x().d.getStatus();
                    LocalMediaEx.Companion.getClass();
                    if (status == LocalMediaEx.UPLOADING) {
                        rv.C("LogManager", "uploadManager.stsInfoBean " + profileFragment.x().d.getStatus());
                    } else {
                        if (!g.a.equals("") && g.a.length() >= 4) {
                            gz5 gz5Var = g.e;
                            if (gz5Var != null) {
                                gz5Var.e();
                            }
                            zy5.a.f("LogManager", "LogManager flushLogData su");
                        }
                        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                        com.newleaf.app.android.victor.util.c.c(null, null, null, new ProfileFragment$logReport$2(profileFragment, null));
                    }
                } else {
                    rv.C("LogManager", "uploadManager.stsInfoBean " + profileFragment.x().d.getStatus());
                }
                return Unit.a;
            }
        }, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)), R.drawable.bg_rs_fills_backgrounds_bg_2_r16)));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018d  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:133:0x0208  */
    /* JADX WARN: Code duplicated, block: B:134:0x0217  */
    /* JADX WARN: Code duplicated, block: B:139:0x0233  */
    /* JADX WARN: Code duplicated, block: B:141:0x0239  */
    /* JADX WARN: Code duplicated, block: B:144:0x024b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0266  */
    /* JADX WARN: Code duplicated, block: B:152:0x0269  */
    /* JADX WARN: Code duplicated, block: B:156:0x027c  */
    /* JADX WARN: Code duplicated, block: B:158:0x028a  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:198:0x030b  */
    /* JADX WARN: Code duplicated, block: B:200:0x030f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0324  */
    /* JADX WARN: Code duplicated, block: B:204:0x0329  */
    /* JADX WARN: Code duplicated, block: B:209:0x033b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0346  */
    /* JADX WARN: Code duplicated, block: B:214:0x034e  */
    /* JADX WARN: Code duplicated, block: B:216:0x0355  */
    /* JADX WARN: Code duplicated, block: B:219:0x0361  */
    /* JADX WARN: Code duplicated, block: B:220:0x0365  */
    /* JADX WARN: Code duplicated, block: B:223:0x0388  */
    /* JADX WARN: Code duplicated, block: B:224:0x038a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x038c  */
    /* JADX WARN: Code duplicated, block: B:226:0x0391  */
    /* JADX WARN: Code duplicated, block: B:230:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:232:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:233:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:238:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:241:0x0415  */
    /* JADX WARN: Code duplicated, block: B:242:0x0419  */
    /* JADX WARN: Code duplicated, block: B:245:0x041d  */
    /* JADX WARN: Code duplicated, block: B:248:0x0437  */
    /* JADX WARN: Code duplicated, block: B:250:0x043d  */
    public final void z() {
        int i2;
        boolean z;
        LinearLayout linearLayout;
        ViewGroup.LayoutParams layoutParams;
        int i3;
        String string;
        List<VipBenefitsList> list;
        u88 u88Var;
        int i4;
        String strB;
        int i5;
        SubscriptionCouponInfo subscriptionCouponInfo;
        UserInfo userInfoB;
        int welcome_bonus;
        boolean zN0;
        int i6;
        ViewGroup.LayoutParams layoutParams2;
        float f;
        int i7;
        boolean zN1;
        ListBuilder listBuilderA;
        int iY;
        String str;
        List<? extends Object> listBuild;
        q adapter;
        e98 e98Var;
        String str2;
        UserInfo userInfoB2;
        SubscriptionCouponInfo subscriptionCouponInfo2;
        UserInfoDetail user_info;
        Account account;
        VipBenefit vipBenefits;
        Integer pay_channel_type;
        Integer pay_channel_type2;
        UserInfoDetail user_info2;
        kp5 kp5Var = this.f2259h;
        if (kp5Var == null) {
            return;
        }
        LinearLayout linearLayout2 = kp5Var.D;
        ProfileVipCardV2View profileVipCardV2View = kp5Var.H;
        ImageView imageView = kp5Var.q;
        AppCompatTextView appCompatTextView = kp5Var.C;
        l lVar = xxa.a;
        UserInfo userInfoB3 = lVar.B();
        boolean z2 = (userInfoB3 != null ? userInfoB3.getUser_info() : null) != null;
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        locale.getClass();
        if (Intrinsics.b(locale.getLanguage(), "ar")) {
            locale = Locale.ENGLISH;
        }
        NumberFormat integerInstance = NumberFormat.getIntegerInstance(locale);
        appCompatTextView.setText(lVar.D());
        lb0.e(appCompatTextView, R.dimen.rs_title2_semibold_text_size);
        kp5Var.B.setText(getString(R.string.user_id) + " " + lVar.A());
        imageView.getClass();
        imageView.setVisibility(lVar.w() != 0 ? 0 : 8);
        int iW = lVar.w();
        int i8 = R.drawable.icon_facebook;
        if (iW != 2) {
            if (iW == 3) {
                i8 = R.drawable.icon_google;
            } else if (iW == 4) {
                i8 = R.drawable.icon_email_sid;
            } else if (iW == 5) {
                i8 = R.drawable.icon_tiktok_sid;
            } else if (iW == 7) {
                i8 = R.drawable.icon_small_gery_phone;
            }
        }
        imageView.setImageResource(i8);
        UserAvatarView userAvatarView = kp5Var.r;
        userAvatarView.getClass();
        UserAvatarView.a(userAvatarView, lVar.E(), 0, 0, 22);
        boolean z3 = ((a98) l()).n != null;
        fdb fdbVar = profileVipCardV2View.s;
        UserInfo userInfoB4 = lVar.B();
        SubscribeInfoText vipEntrance = userInfoB4 != null ? userInfoB4.getVipEntrance() : null;
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) fdbVar.k;
        AutoPollRecyclerViewV2 autoPollRecyclerViewV2 = (AutoPollRecyclerViewV2) fdbVar.f2763i;
        TextView textView = fdbVar.e;
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) fdbVar.j;
        String title = vipEntrance != null ? vipEntrance.getTitle() : null;
        appCompatTextView2.setText(title == null ? "" : title);
        lb0.e((AppCompatTextView) fdbVar.k, R.dimen.rs_body_semibold_text_size);
        String subtitle = vipEntrance != null ? vipEntrance.getSubtitle() : null;
        if (subtitle == null) {
            subtitle = "";
        }
        appCompatTextView3.setText(subtitle);
        lb0.e(appCompatTextView3, R.dimen.rs_footnote_regular_text_size);
        UserInfo userInfoB5 = lVar.B();
        Account account2 = (userInfoB5 == null || (user_info2 = userInfoB5.getUser_info()) == null) ? null : user_info2.getAccount();
        boolean z4 = account2 != null && account2.getSub_paused_status() == 2 && (((pay_channel_type = account2.getPay_channel_type()) != null && pay_channel_type.intValue() == 1001) || ((pay_channel_type2 = account2.getPay_channel_type()) != null && pay_channel_type2.intValue() == 9001 && z3));
        boolean z5 = lVar.I() == 1 && !z4;
        boolean z6 = z5 && lVar.J() > 0 && lVar.p() == 1;
        if (z5) {
            String subtitle2 = vipEntrance != null ? vipEntrance.getSubtitle() : null;
            if (subtitle2 == null || StringsKt.V(subtitle2)) {
                i2 = 8;
            } else {
                i2 = 0;
            }
        } else {
            i2 = 8;
        }
        appCompatTextView3.setVisibility(i2);
        fdbVar.b.setVisibility(z5 ? 0 : 8);
        fdbVar.c.setVisibility(z5 ? 0 : 8);
        textView.setVisibility(!z5 ? 0 : 8);
        ((LinearLayout) fdbVar.f2762h).setVisibility(z6 ? 0 : 8);
        View view = fdbVar.a;
        if (z6) {
            Lazy lazy = s2b.a;
            z = z4;
            int i9 = s2b.k().a("profile_vip_card_double_vip_tips_click", false).booleanValue() ? 8 : 0;
            view.setVisibility(i9);
            linearLayout = fdbVar.d;
            layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams;
            float f2 = profileVipCardV2View.getResources().getDisplayMetrics().density;
            if (z5) {
                i3 = 120;
            } else {
                i3 = 88;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams3).height = (int) (f2 * i3);
            linearLayout.setLayoutParams(layoutParams3);
            profileVipCardV2View.v = 0;
            if (z) {
                profileVipCardV2View.v = 2;
                string = profileVipCardV2View.getContext().getString(R.string.vip_subscription_resume);
            } else if (lVar.J() != 0 && lVar.p() == 2) {
                profileVipCardV2View.v = 1;
                string = profileVipCardV2View.getContext().getString(R.string.restore_membership);
            } else if (lVar.I() == 2 || lVar.p() != 0) {
                string = profileVipCardV2View.getContext().getString(R.string.profile_vip_button);
            } else {
                string = profileVipCardV2View.getContext().getString(R.string.profile_subexpired_button);
            }
            textView.setText(string);
            if (vipEntrance != null || (vipBenefits = vipEntrance.getVipBenefits()) == null) {
                list = null;
            } else {
                list = vipBenefits.getList();
            }
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            u88Var = profileVipCardV2View.t;
            u88Var.getClass();
            list.getClass();
            if (!Intrinsics.b(u88Var.j, list)) {
                u88Var.j = list;
                u88Var.notifyDataSetChanged();
                if (!list.isEmpty()) {
                    autoPollRecyclerViewV2.scrollToPosition(1073741823 - (1073741823 % list.size()));
                }
            }
            if (!z5 || list.isEmpty()) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            autoPollRecyclerViewV2.setVisibility(i4);
            if (!z5 || z) {
                strB = null;
            } else {
                Lazy lazy2 = o.a;
                strB = o.b(vipEntrance != null ? vipEntrance.getMark() : null, vipEntrance != null ? vipEntrance.getGood() : null);
            }
            LinearLayout linearLayout3 = (LinearLayout) fdbVar.g;
            if (strB != null || StringsKt.V(strB)) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            linearLayout3.setVisibility(i5);
            TextView textView2 = fdbVar.f;
            if (strB == null) {
                strB = "";
            }
            textView2.setText(strB);
            profileVipCardV2View.q();
            subscriptionCouponInfo = ((a98) l()).n;
            if (subscriptionCouponInfo != null) {
                userInfoB2 = lVar.B();
                if (userInfoB2 != null || (user_info = userInfoB2.getUser_info()) == null || (account = user_info.getAccount()) == null || account.getSub_paused_status() != 2) {
                    subscriptionCouponInfo2 = null;
                } else {
                    subscriptionCouponInfo2 = subscriptionCouponInfo;
                }
                if (subscriptionCouponInfo2 != null) {
                    t57.i("entrance_show", 10, subscriptionCouponInfo2, null, "main_scene", "profile_main", 64);
                }
            }
            userInfoB = lVar.B();
            if (userInfoB != null) {
                welcome_bonus = userInfoB.getWelcome_bonus();
            } else {
                welcome_bonus = 0;
            }
            zN0 = lVar.n0();
            linearLayout2.getClass();
            if (!lVar.Q() || welcome_bonus <= 0) {
                i6 = 8;
            } else {
                i6 = 0;
            }
            linearLayout2.setVisibility(i6);
            layoutParams2 = profileVipCardV2View.getLayoutParams();
            if (layoutParams2 != null) {
                j2b.o("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (linearLayout2.getVisibility() == 0) {
                f = 12.0f;
            } else {
                f = 24.0f;
            }
            marginLayoutParams.topMargin = goa.e(f);
            profileVipCardV2View.setLayoutParams(marginLayoutParams);
            TextView textView3 = kp5Var.A;
            if (zN0) {
                i7 = R.string.get_bonus_for_first_login;
            } else {
                i7 = R.string.get_coins_for_first_login;
            }
            textView3.setText(getString(i7, Integer.valueOf(welcome_bonus)));
            integerInstance.getClass();
            zN1 = lVar.n0();
            listBuilderA = kotlin.collections.a.a();
            if (z2) {
                if (zN1) {
                    iY = lVar.j();
                } else {
                    iY = lVar.y();
                }
                str = integerInstance.format(Integer.valueOf(iY));
            } else {
                str = "--";
            }
            str.getClass();
            String string2 = getString(R.string.coins);
            string2.getClass();
            listBuilderA.add(new f98(R.drawable.icon_profile_v2_coins, str, string2));
            if (zN1) {
                if (z2) {
                    str2 = integerInstance.format(Integer.valueOf(lVar.g()));
                } else {
                    str2 = "--";
                }
                str2.getClass();
                String string3 = getString(R.string.bonus_v2);
                string3.getClass();
                listBuilderA.add(new f98(R.drawable.icon_profile_v2_bonus, str2, string3));
            }
            String str3 = z2 ? integerInstance.format(Integer.valueOf(lVar.H())) : "--";
            str3.getClass();
            String string4 = getString(R.string.profile_v2_gems);
            string4.getClass();
            listBuilderA.add(new f98(R.drawable.icon_profile_v2_gems, str3, string4));
            listBuild = listBuilderA.build();
            RecyclerView recyclerView = kp5Var.y;
            recyclerView.getClass();
            adapter = recyclerView.getAdapter();
            if (adapter instanceof e98) {
                e98Var = (e98) adapter;
            } else {
                e98Var = null;
            }
            if (e98Var != null) {
                e98Var.j = v(z69.i(), listBuild.size());
                e98Var.k = zN1;
                e98Var.initItems(listBuild);
                e98Var.notifyDataSetChanged();
            }
            y();
        }
        z = z4;
        view.setVisibility(i9);
        linearLayout = fdbVar.d;
        layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams;
        float f3 = profileVipCardV2View.getResources().getDisplayMetrics().density;
        if (z5) {
            i3 = 120;
        } else {
            i3 = 88;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams4).height = (int) (f3 * i3);
        linearLayout.setLayoutParams(layoutParams4);
        profileVipCardV2View.v = 0;
        if (z) {
            profileVipCardV2View.v = 2;
            string = profileVipCardV2View.getContext().getString(R.string.vip_subscription_resume);
        } else if (lVar.J() != 0) {
            if (lVar.I() == 2) {
                string = profileVipCardV2View.getContext().getString(R.string.profile_vip_button);
            } else {
                string = profileVipCardV2View.getContext().getString(R.string.profile_vip_button);
            }
        } else if (lVar.I() == 2) {
            string = profileVipCardV2View.getContext().getString(R.string.profile_vip_button);
        } else {
            string = profileVipCardV2View.getContext().getString(R.string.profile_vip_button);
        }
        textView.setText(string);
        if (vipEntrance != null) {
            list = null;
        } else {
            list = null;
        }
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        u88Var = profileVipCardV2View.t;
        u88Var.getClass();
        list.getClass();
        if (!Intrinsics.b(u88Var.j, list)) {
            u88Var.j = list;
            u88Var.notifyDataSetChanged();
            if (!list.isEmpty()) {
                autoPollRecyclerViewV2.scrollToPosition(1073741823 - (1073741823 % list.size()));
            }
        }
        if (z5) {
            i4 = 8;
        } else {
            i4 = 8;
        }
        autoPollRecyclerViewV2.setVisibility(i4);
        if (z5) {
            strB = null;
        } else {
            strB = null;
        }
        LinearLayout linearLayout4 = (LinearLayout) fdbVar.g;
        if (strB != null) {
            i5 = 8;
        } else {
            i5 = 8;
        }
        linearLayout4.setVisibility(i5);
        TextView textView4 = fdbVar.f;
        if (strB == null) {
            strB = "";
        }
        textView4.setText(strB);
        profileVipCardV2View.q();
        subscriptionCouponInfo = ((a98) l()).n;
        if (subscriptionCouponInfo != null) {
            userInfoB2 = lVar.B();
            if (userInfoB2 != null) {
                subscriptionCouponInfo2 = null;
            } else {
                subscriptionCouponInfo2 = null;
            }
            if (subscriptionCouponInfo2 != null) {
                t57.i("entrance_show", 10, subscriptionCouponInfo2, null, "main_scene", "profile_main", 64);
            }
        }
        userInfoB = lVar.B();
        if (userInfoB != null) {
            welcome_bonus = userInfoB.getWelcome_bonus();
        } else {
            welcome_bonus = 0;
        }
        zN0 = lVar.n0();
        linearLayout2.getClass();
        if (lVar.Q()) {
            i6 = 8;
        } else {
            i6 = 8;
        }
        linearLayout2.setVisibility(i6);
        layoutParams2 = profileVipCardV2View.getLayoutParams();
        if (layoutParams2 != null) {
            j2b.o("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (linearLayout2.getVisibility() == 0) {
            f = 12.0f;
        } else {
            f = 24.0f;
        }
        marginLayoutParams2.topMargin = goa.e(f);
        profileVipCardV2View.setLayoutParams(marginLayoutParams2);
        TextView textView5 = kp5Var.A;
        if (zN0) {
            i7 = R.string.get_bonus_for_first_login;
        } else {
            i7 = R.string.get_coins_for_first_login;
        }
        textView5.setText(getString(i7, Integer.valueOf(welcome_bonus)));
        integerInstance.getClass();
        zN1 = lVar.n0();
        listBuilderA = kotlin.collections.a.a();
        if (z2) {
            str = "--";
        } else {
            if (zN1) {
                iY = lVar.j();
            } else {
                iY = lVar.y();
            }
            str = integerInstance.format(Integer.valueOf(iY));
        }
        str.getClass();
        String string5 = getString(R.string.coins);
        string5.getClass();
        listBuilderA.add(new f98(R.drawable.icon_profile_v2_coins, str, string5));
        if (zN1) {
            if (z2) {
                str2 = "--";
            } else {
                str2 = integerInstance.format(Integer.valueOf(lVar.g()));
            }
            str2.getClass();
            String string6 = getString(R.string.bonus_v2);
            string6.getClass();
            listBuilderA.add(new f98(R.drawable.icon_profile_v2_bonus, str2, string6));
        }
        if (z2) {
        }
        str3.getClass();
        String string7 = getString(R.string.profile_v2_gems);
        string7.getClass();
        listBuilderA.add(new f98(R.drawable.icon_profile_v2_gems, str3, string7));
        listBuild = listBuilderA.build();
        RecyclerView recyclerView2 = kp5Var.y;
        recyclerView2.getClass();
        adapter = recyclerView2.getAdapter();
        if (adapter instanceof e98) {
            e98Var = (e98) adapter;
        } else {
            e98Var = null;
        }
        if (e98Var != null) {
            e98Var.j = v(z69.i(), listBuild.size());
            e98Var.k = zN1;
            e98Var.initItems(listBuild);
            e98Var.notifyDataSetChanged();
        }
        y();
    }
}
