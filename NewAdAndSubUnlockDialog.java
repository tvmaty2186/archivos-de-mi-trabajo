package com.newleaf.app.android.victor.player.newunlock;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$CmsAdPageName;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.bbb;
import defpackage.bta;
import defpackage.cta;
import defpackage.cw1;
import defpackage.d12;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.goa;
import defpackage.hta;
import defpackage.i17;
import defpackage.j17;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.k17;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.rl9;
import defpackage.rv;
import defpackage.te6;
import defpackage.u8b;
import defpackage.wq8;
import defpackage.xt6;
import defpackage.xw5;
import defpackage.z37;
import defpackage.z69;
import defpackage.zab;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/NewAdAndSubUnlockDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lz37;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewAdAndSubUnlockDialog extends BaseBottomDialog<z37> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f2210i;
    public hta j;
    public cta k;
    public xw5 l;
    public final zab n;
    public VipSkuDetail o;
    public ReportBean p;
    public boolean r;
    public final Lazy t;
    public final i17 u;
    public final Lazy v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2209h = true;
    public final String m = ji1.r();
    public final ObservableArrayList q = new ObservableArrayList();
    public final Lazy s = kotlin.a.b(new i17(this, 0));

    public NewAdAndSubUnlockDialog() {
        final Function0 function0 = null;
        this.n = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.e = false;
        this.f = true;
        this.t = kotlin.a.b(new i17(this, 4));
        this.u = new i17(this, 5);
        this.v = kotlin.a.b(new i17(this, 6));
    }

    public final void A() {
        List<VipSkuDetail> list;
        z37 z37Var;
        AdvUnlockEntity advUnlock;
        Window window;
        z37 z37Var2;
        ConstraintLayout constraintLayout;
        z37 z37Var3 = (z37) this.c;
        int i2 = 1;
        if (z37Var3 != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !u8b.m(activity)) {
                z37Var3.t.e(goa.e(53.0f));
            } else {
                FrameLayout frameLayout = z37Var3.u;
                if (frameLayout != null) {
                    jr0.L(new i17(this, 7), frameLayout);
                }
                ConstraintLayout constraintLayout2 = z37Var3.q;
                constraintLayout2.getClass();
                jr0.L(new xt6(11), constraintLayout2);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && u8b.q(activity2) && (z37Var2 = (z37) this.c) != null && (constraintLayout = z37Var2.q) != null) {
                    constraintLayout.setPaddingRelative(0, 0, z69.b, 0);
                }
            }
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                FragmentActivity activity3 = getActivity();
                if (activity3 == null || !u8b.n(activity3)) {
                    window.setWindowAnimations(R.style.bottomOnlyOutAnim);
                } else {
                    window.setWindowAnimations(ji1.x() ? R.style.LeftSlideAnimation : R.style.RightSlideAnimation);
                }
            }
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 == null || !u8b.n(activity4)) {
            m(false);
        }
        z37 z37Var4 = (z37) this.c;
        if (z37Var4 != null) {
            TextView textView = z37Var4.w;
            String title = y().l1.getUnlockPanel().getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            z37 z37Var5 = (z37) this.c;
            int i3 = 8;
            if (z37Var5 != null) {
                ImageView imageView = z37Var5.r;
                TextView textView2 = z37Var5.v;
                String subtitle = y().l1.getUnlockPanel().getSubtitle();
                String str = subtitle != null ? subtitle : "";
                if (StringsKt.M(str, "-F_P-", false)) {
                    textView2.getClass();
                    textView2.setVisibility(0);
                    imageView.getClass();
                    imageView.setVisibility(0);
                    EpisodeEntity episodeEntity = y().F;
                    textView2.setText(d.u(str, "-F_P-", String.valueOf(episodeEntity != null ? episodeEntity.getUnlock_cost() : 0), false));
                } else {
                    textView2.getClass();
                    textView2.setVisibility(8);
                    imageView.getClass();
                    imageView.setVisibility(8);
                }
            }
            ObservableArrayList observableArrayList = this.q;
            observableArrayList.clear();
            observableArrayList.add(1);
            observableArrayList.add(new bta(y().l1.getUnlockPanel()));
            int defaultTab = y().l1.getDefaultTab();
            List<VipSkuDetail> vip_list = y().l1.getVip_list();
            List<VipSkuDetail> adVipList = y().l1.getAdVipList();
            List<VipSkuDetail> list2 = vip_list;
            if ((list2 != null && !list2.isEmpty()) || ((list = adVipList) != null && !list.isEmpty())) {
                String vipBenefitTitle = y().l1.getVipBenefitTitle();
                String adVipBenefitTitle = y().l1.getAdVipBenefitTitle();
                if (vip_list == null) {
                    vip_list = EmptyList.INSTANCE;
                }
                te6.M(observableArrayList, new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, vip_list, adVipList), y().l1.getClaimable_subscription_coupons());
            }
            String store_tips = y().l1.getStore_tips();
            if (store_tips != null && store_tips.length() != 0) {
                observableArrayList.add(store_tips);
            }
            ReportBean reportBean = new ReportBean();
            reportBean.setSceneName("chap_play_scene");
            reportBean.setPageName("player");
            reportBean.setOrderSrc("iaa_sub_unlock_panel_pay");
            EpisodeEntity episodeEntity2 = y().F;
            reportBean.setBookId(episodeEntity2 != null ? episodeEntity2.getBook_id() : null);
            EpisodeEntity episodeEntity3 = y().F;
            reportBean.setChapterId(episodeEntity3 != null ? episodeEntity3.getChapter_id() : null);
            EpisodeEntity episodeEntity4 = y().F;
            reportBean.setChapterOrderId(episodeEntity4 != null ? Integer.valueOf(episodeEntity4.getSerial_number()) : null);
            EpisodeEntity episodeEntity5 = y().F;
            reportBean.setTBookId(episodeEntity5 != null ? episodeEntity5.getT_book_id() : null);
            reportBean.setTraceId(this.m);
            reportBean.setPlayTraceId(y().R0);
            FragmentActivity activity5 = getActivity();
            reportBean.setScreenType(activity5 != null ? Integer.valueOf(u8b.e(activity5)) : 1);
            reportBean.setReportInfo(y().x1);
            PopPosition popPosition = PopPosition.UNLOCK_PANEL;
            reportBean.setPopPosition(popPosition.getValue());
            reportBean.setUnlockFlow(Integer.valueOf(y().l1.getUnlock_flow()));
            reportBean.setPayMode(Integer.valueOf(y().l1.getPay_mode()));
            reportBean.setQuickBuy(1);
            this.p = reportBean;
            Context context = getContext();
            if (context != null && (z37Var = (z37) this.c) != null) {
                MaxHeightRecyclerView maxHeightRecyclerView = z37Var.t;
                maxHeightRecyclerView.setItemAnimator(null);
                maxHeightRecyclerView.addItemDecoration(new rl9(0, 0, goa.e(20.0f), true));
                maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(context));
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
                observableListMultiTypeAdapter.register(bta.class, (ItemViewDelegate) this.t.getValue());
                observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.p, 0, new j17(this, i2), 190));
                ds5 viewLifecycleOwner = getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                String value = popPosition.getValue();
                String vipTitle = y().l1.getVipTitle();
                int pay_mode = y().l1.getPay_mode();
                int i4 = 2;
                String vipSubTitle = y().l1.getUiStyle() == 2 ? y().l1.getVipSubTitle() : null;
                int uiStyle = y().l1.getUiStyle();
                Integer numValueOf = uiStyle != 1 ? Integer.valueOf(uiStyle) : null;
                observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) ll4.N(viewLifecycleOwner, "chap_play_scene", "player", value, vipTitle, pay_mode, "iaa_sub_unlock_panel_pay", vipSubTitle, null, numValueOf != null ? numValueOf.intValue() : 0, y().l1.getVipFoldLimit(), null, new i17(this, 3), null, null, new j17(this, i4), 53888));
                ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner2));
                ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner3));
                maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
                EpisodeEntity episodeEntity6 = y().F;
                if (episodeEntity6 != null && (advUnlock = episodeEntity6.getAdvUnlock()) != null) {
                    if (advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                        AdFromChannel adFromChannel = c.a;
                        c.n(CmsAdSdkConst$CmsAdPageName.PLAY_REWARD_UNLOCK_LIMIT);
                    } else {
                        AdFromChannel adFromChannel2 = c.a;
                        c.n(CmsAdSdkConst$CmsAdPageName.PLAY_REWARD_UNLOCK);
                    }
                }
            }
            goa.n(new i17(this, i3), z37Var4.s);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        dialogInterface.getClass();
        xw5 xw5Var = this.l;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        if (this.f2209h && (function1 = this.f2210i) != null) {
            function1.invoke(Boolean.valueOf(this.r));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        LiveEventBus.get("refresh_ad_num").observe(getViewLifecycleOwner(), new k17(this, 0));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        rv.Y(this, new j17(this, 3));
        v(false);
        Context context = getContext();
        if (context != null) {
            this.l = new xw5(context);
        }
        A();
        if (y().F != null) {
            z("show");
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.new_player_ad_sub_unlock_dialog;
    }

    public final h y() {
        return (h) this.n.getValue();
    }

    public final void z(String str) {
        AdvUnlockEntity advUnlock;
        AdvUnlockEntity advUnlock2;
        AdvUnlockEntity advUnlock3;
        AdvUnlockEntity advUnlock4;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        EpisodeEntity episodeEntity = y().F;
        String book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
        EpisodeEntity episodeEntity2 = y().F;
        String chapter_id = episodeEntity2 != null ? episodeEntity2.getChapter_id() : null;
        EpisodeEntity episodeEntity3 = y().F;
        Integer numValueOf = episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null;
        EpisodeEntity episodeEntity4 = y().F;
        String t_book_id = episodeEntity4 != null ? episodeEntity4.getT_book_id() : null;
        EpisodeEntity episodeEntity5 = y().F;
        int adv_chapters = (episodeEntity5 == null || (advUnlock4 = episodeEntity5.getAdvUnlock()) == null) ? -1 : advUnlock4.getAdv_chapters();
        String str2 = y().R0;
        Integer num = (Integer) y().x.getValue();
        int adv_limit_times = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        EpisodeEntity episodeEntity6 = y().F;
        int iD = episodeEntity6 != null ? d12.D(episodeEntity6) : 0;
        EpisodeEntity episodeEntity7 = y().F;
        int require_watch = (episodeEntity7 == null || (advUnlock3 = episodeEntity7.getAdvUnlock()) == null) ? 0 : advUnlock3.getRequire_watch();
        int pay_mode = y().l1.getPay_mode();
        FragmentActivity activity = getActivity();
        int iE = activity != null ? u8b.e(activity) : 1;
        EpisodeEntity episodeEntity8 = y().F;
        int adv_used_times = (episodeEntity8 == null || (advUnlock2 = episodeEntity8.getAdvUnlock()) == null) ? 0 : advUnlock2.getAdv_used_times();
        EpisodeEntity episodeEntity9 = y().F;
        if (episodeEntity9 != null && (advUnlock = episodeEntity9.getAdvUnlock()) != null) {
            adv_limit_times = advUnlock.getAdv_limit_times();
        }
        com.newleaf.app.android.victor.report.kissreport.c.h1(cVar, str, book_id, chapter_id, numValueOf, t_book_id, adv_chapters, str2, iIntValue, iD, Integer.valueOf(require_watch), Integer.valueOf(pay_mode), iE, adv_used_times, adv_limit_times, 896);
    }
}
