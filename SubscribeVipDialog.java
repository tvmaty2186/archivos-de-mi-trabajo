package com.newleaf.app.android.victor.dialog.vip;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.ds5;
import defpackage.goa;
import defpackage.h72;
import defpackage.ji1;
import defpackage.lk9;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.rl9;
import defpackage.rv;
import defpackage.s0a;
import defpackage.te6;
import defpackage.u0a;
import defpackage.u8b;
import defpackage.ue9;
import defpackage.y47;
import defpackage.z69;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/vip/SubscribeVipDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Ly47;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubscribeVipDialog extends BaseBottomDialog<y47> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public UnlockModelBean f1972h;
    public Function1 j;
    public Function0 k;
    public boolean m;
    public VipSkuDetail n;
    public ReportBean o;
    public h r;
    public final Lazy s;
    public final Lazy t;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f1973i = new ObservableArrayList();
    public final String l = ji1.r();
    public final boolean p = true;
    public boolean q = true;

    public SubscribeVipDialog() {
        this.e = false;
        this.f = true;
        this.s = kotlin.a.b(new ue9(24));
        this.t = kotlin.a.b(new lk9(this, 2));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        UnlockModelBean unlockModelBean;
        UnlockModelBean unlockModelBean2;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        EpisodeEntity episodeEntity3;
        EpisodeEntity episodeEntity4;
        String string3;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Integer numValueOf = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("unlockModel") : null;
        UnlockModelBean unlockModelBean3 = serializable instanceof UnlockModelBean ? (UnlockModelBean) serializable : null;
        if (unlockModelBean3 == null) {
            unlockModelBean3 = new UnlockModelBean(false, false, 0, 0, false, 0, 0, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, 0, null, 0, 0, null, null, null, null, false, null, null, null, null, -1, 131071, null);
        }
        this.f1972h = unlockModelBean3;
        ReportBean reportBean = new ReportBean();
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string = arguments2.getString("_scene_name")) == null) {
            string = "";
        }
        reportBean.setSceneName(string);
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("_page_name")) == null) {
            string2 = "";
        }
        reportBean.setPageName(string2);
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string3 = arguments4.getString("_order_src")) != null) {
            str = string3;
        }
        reportBean.setOrderSrc(str);
        Bundle arguments5 = getArguments();
        this.q = arguments5 != null ? arguments5.getBoolean("show_cancelRetain", true) : true;
        h hVar = this.r;
        reportBean.setBookId((hVar == null || (episodeEntity4 = hVar.F) == null) ? null : episodeEntity4.getBook_id());
        h hVar2 = this.r;
        reportBean.setChapterId((hVar2 == null || (episodeEntity3 = hVar2.F) == null) ? null : episodeEntity3.getChapter_id());
        h hVar3 = this.r;
        reportBean.setTBookId((hVar3 == null || (episodeEntity2 = hVar3.F) == null) ? null : episodeEntity2.getT_book_id());
        h hVar4 = this.r;
        reportBean.setChapterOrderId((hVar4 == null || (episodeEntity = hVar4.F) == null) ? null : Integer.valueOf(episodeEntity.getSerial_number()));
        reportBean.setTraceId(this.l);
        h hVar5 = this.r;
        reportBean.setPlayTraceId(hVar5 != null ? hVar5.R0 : null);
        h hVar6 = this.r;
        reportBean.setReportInfo(hVar6 != null ? hVar6.x1 : null);
        FragmentActivity activity = getActivity();
        reportBean.setScreenType(activity != null ? Integer.valueOf(u8b.e(activity)) : 1);
        reportBean.setPopPosition(PopPosition.FAST_PAY.getValue());
        h hVar7 = this.r;
        reportBean.setUnlockFlow((hVar7 == null || (unlockModelBean2 = hVar7.l1) == null) ? null : Integer.valueOf(unlockModelBean2.getUnlock_flow()));
        h hVar8 = this.r;
        if (hVar8 != null && (unlockModelBean = hVar8.l1) != null) {
            numValueOf = Integer.valueOf(unlockModelBean.getPay_mode());
        }
        reportBean.setPayMode(numValueOf);
        this.o = reportBean;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        dialogInterface.getClass();
        if (this.p && (function1 = this.j) != null) {
            function1.invoke(Boolean.valueOf(this.m));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        EpisodeEntity episodeEntity3;
        EpisodeEntity episodeEntity4;
        rv.Y(this, new u0a(this, 0));
        v(false);
        z();
        y();
        c cVar = lt8.a;
        ReportBean reportBean = this.o;
        String sceneName = reportBean != null ? reportBean.getSceneName() : null;
        ReportBean reportBean2 = this.o;
        String pageName = reportBean2 != null ? reportBean2.getPageName() : null;
        ReportBean reportBean3 = this.o;
        String orderSrc = reportBean3 != null ? reportBean3.getOrderSrc() : null;
        h hVar = this.r;
        String book_id = (hVar == null || (episodeEntity4 = hVar.F) == null) ? null : episodeEntity4.getBook_id();
        h hVar2 = this.r;
        String chapter_id = (hVar2 == null || (episodeEntity3 = hVar2.F) == null) ? null : episodeEntity3.getChapter_id();
        h hVar3 = this.r;
        Integer numValueOf = (hVar3 == null || (episodeEntity2 = hVar3.F) == null) ? null : Integer.valueOf(episodeEntity2.getSerial_number());
        h hVar4 = this.r;
        String t_book_id = (hVar4 == null || (episodeEntity = hVar4.F) == null) ? null : episodeEntity.getT_book_id();
        h hVar5 = this.r;
        String str = hVar5 != null ? hVar5.R0 : null;
        String str2 = hVar5 != null ? hVar5.x1 : null;
        FragmentActivity activity = getActivity();
        c.F(cVar, TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, sceneName, pageName, orderSrc, "", "", "", "", 0, this.l, book_id, chapter_id, numValueOf, t_book_id, 1000, str, null, null, str2, null, Integer.valueOf(activity != null ? u8b.e(activity) : 0), null, null, null, null, null, null, 0, null, null, null, -1376256);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.new_subscribe_unlock_dialog;
    }

    public final void y() {
        String vipTitle;
        LoadFailView loadFailView;
        MaxHeightRecyclerView maxHeightRecyclerView;
        String orderSrc;
        String pageName;
        String sceneName;
        y47 y47Var = (y47) this.c;
        if (y47Var != null) {
            TextView textView = y47Var.y;
            UnlockModelBean unlockModelBean = this.f1972h;
            if (unlockModelBean == null) {
                Intrinsics.h("unlockModel");
                throw null;
            }
            String title = unlockModelBean.getUnlockPanel().getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            y47 y47Var2 = (y47) this.c;
            if (y47Var2 != null) {
                ImageView imageView = y47Var2.s;
                TextView textView2 = y47Var2.w;
                UnlockModelBean unlockModelBean2 = this.f1972h;
                if (unlockModelBean2 == null) {
                    Intrinsics.h("unlockModel");
                    throw null;
                }
                String subtitle = unlockModelBean2.getUnlockPanel().getSubtitle();
                if (subtitle == null) {
                    subtitle = "";
                }
                if (StringsKt.M(subtitle, "-F_P-", false)) {
                    textView2.getClass();
                    textView2.setVisibility(0);
                    imageView.getClass();
                    imageView.setVisibility(0);
                    textView2.setText(d.u(subtitle, "-F_P-", MBridgeConstans.ENDCARD_URL_TYPE_PL, false));
                } else {
                    textView2.getClass();
                    textView2.setVisibility(8);
                    imageView.getClass();
                    imageView.setVisibility(8);
                }
            }
            y47Var.t.setOnClickListener(new s0a(this, 0));
            y47Var.r.setOnClickRefresh(new Function0() { // from class: com.newleaf.app.android.victor.dialog.vip.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    SubscribeVipDialog subscribeVipDialog = this.a;
                    com.newleaf.app.android.victor.util.c.c(null, null, new SubscribeVipDialog$getNetData$1(subscribeVipDialog, null), new SubscribeVipDialog$getNetData$2(subscribeVipDialog, null));
                    return Unit.a;
                }
            });
        }
        UnlockModelBean unlockModelBean3 = this.f1972h;
        if (unlockModelBean3 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        List<SubscriptionCouponInfo> claimable_subscription_coupons = unlockModelBean3.getClaimable_subscription_coupons();
        if (claimable_subscription_coupons == null) {
            claimable_subscription_coupons = EmptyList.INSTANCE;
        }
        List<SubscriptionCouponInfo> list = claimable_subscription_coupons;
        int i2 = 2;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    vipTitle = null;
                    break;
                } else if (((SubscriptionCouponInfo) it.next()).getType() == 2) {
                    UnlockModelBean unlockModelBean4 = this.f1972h;
                    if (unlockModelBean4 != null) {
                        vipTitle = unlockModelBean4.getVipTitle();
                        break;
                    } else {
                        Intrinsics.h("unlockModel");
                        throw null;
                    }
                }
            }
        } else {
            vipTitle = null;
            break;
        }
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ReportBean reportBean = this.o;
        String str = (reportBean == null || (sceneName = reportBean.getSceneName()) == null) ? "" : sceneName;
        ReportBean reportBean2 = this.o;
        String str2 = (reportBean2 == null || (pageName = reportBean2.getPageName()) == null) ? "" : pageName;
        String value = PopPosition.FAST_PAY.getValue();
        UnlockModelBean unlockModelBean5 = this.f1972h;
        if (unlockModelBean5 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        int pay_mode = unlockModelBean5.getPay_mode();
        ReportBean reportBean3 = this.o;
        QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2N = ll4.N(viewLifecycleOwner, str, str2, value, vipTitle, pay_mode, (reportBean3 == null || (orderSrc = reportBean3.getOrderSrc()) == null) ? "" : orderSrc, null, null, 0, 0, null, null, null, null, new u0a(this, 1), 65408);
        y47 y47Var3 = (y47) this.c;
        ObservableArrayList observableArrayList = this.f1973i;
        if (y47Var3 != null && (maxHeightRecyclerView = y47Var3.u) != null) {
            ViewGroup.LayoutParams layoutParams = maxHeightRecyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = goa.e(16.0f);
                maxHeightRecyclerView.setLayoutParams(marginLayoutParams);
            }
            maxHeightRecyclerView.addItemDecoration((rl9) this.s.getValue());
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(maxHeightRecyclerView.getContext(), 1, false));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
            ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner2));
            observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.o, 0, new u0a(this, i2), 190));
            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) quickMultiTypeViewHolder2N);
            maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
        }
        UnlockModelBean unlockModelBean6 = this.f1972h;
        if (unlockModelBean6 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        List<VipSkuDetail> vip_list = unlockModelBean6.getVip_list();
        if (vip_list == null) {
            vip_list = EmptyList.INSTANCE;
        }
        List<VipSkuDetail> list2 = vip_list;
        if (list2.isEmpty()) {
            y47 y47Var4 = (y47) this.c;
            if (y47Var4 == null || (loadFailView = y47Var4.r) == null) {
                return;
            }
            loadFailView.j(true);
            return;
        }
        ArrayList arrayList = new ArrayList();
        UnlockModelBean unlockModelBean7 = this.f1972h;
        if (unlockModelBean7 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        int defaultTab = unlockModelBean7.getDefaultTab();
        UnlockModelBean unlockModelBean8 = this.f1972h;
        if (unlockModelBean8 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        String vipBenefitTitle = unlockModelBean8.getVipBenefitTitle();
        UnlockModelBean unlockModelBean9 = this.f1972h;
        if (unlockModelBean9 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        String adVipBenefitTitle = unlockModelBean9.getAdVipBenefitTitle();
        UnlockModelBean unlockModelBean10 = this.f1972h;
        if (unlockModelBean10 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        StoreVipOption storeVipOption = new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, list2, unlockModelBean10.getAdVipList());
        UnlockModelBean unlockModelBean11 = this.f1972h;
        if (unlockModelBean11 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        te6.M(arrayList, storeVipOption, unlockModelBean11.getClaimable_subscription_coupons());
        UnlockModelBean unlockModelBean12 = this.f1972h;
        if (unlockModelBean12 == null) {
            Intrinsics.h("unlockModel");
            throw null;
        }
        String store_tips = unlockModelBean12.getStore_tips();
        if (store_tips != null && store_tips.length() != 0) {
            UnlockModelBean unlockModelBean13 = this.f1972h;
            if (unlockModelBean13 == null) {
                Intrinsics.h("unlockModel");
                throw null;
            }
            String store_tips2 = unlockModelBean13.getStore_tips();
            arrayList.add(store_tips2 != null ? store_tips2 : "");
        }
        observableArrayList.setNewData(arrayList);
    }

    public final void z() {
        ConstraintLayout constraintLayout;
        MaxHeightRecyclerView maxHeightRecyclerView;
        y47 y47Var;
        ConstraintLayout constraintLayout2;
        ConstraintLayout constraintLayout3;
        Dialog dialog = getDialog();
        FrameLayout frameLayout = dialog != null ? (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet) : null;
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.n(activity)) {
            m(false);
            y47 y47Var2 = (y47) this.c;
            if (y47Var2 != null && (maxHeightRecyclerView = y47Var2.u) != null) {
                maxHeightRecyclerView.e(goa.e(53.0f));
            }
            if (frameLayout != null) {
                frameLayout.setOnClickListener(new s0a(this, 2));
            }
            y47 y47Var3 = (y47) this.c;
            if (y47Var3 == null || (constraintLayout = y47Var3.q) == null) {
                return;
            }
            constraintLayout.setOnClickListener(new h72(7));
            return;
        }
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new s0a(this, 1));
        }
        y47 y47Var4 = (y47) this.c;
        if (y47Var4 != null && (constraintLayout3 = y47Var4.q) != null) {
            constraintLayout3.setOnClickListener(new h72(7));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || !u8b.q(activity2) || (y47Var = (y47) this.c) == null || (constraintLayout2 = y47Var.q) == null) {
            return;
        }
        constraintLayout2.setPaddingRelative(0, 0, z69.b, 0);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
