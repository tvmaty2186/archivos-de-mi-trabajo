package com.newleaf.app.android.victor.interackPlayer.newunlock;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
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
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.bbb;
import defpackage.bta;
import defpackage.cw1;
import defpackage.d12;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.goa;
import defpackage.ji1;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.rl9;
import defpackage.rv;
import defpackage.t25;
import defpackage.te6;
import defpackage.u8b;
import defpackage.wq8;
import defpackage.xa;
import defpackage.xw5;
import defpackage.y05;
import defpackage.z05;
import defpackage.z37;
import defpackage.zab;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/newunlock/InteractNewAdAndSubUnlockDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lz37;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractNewAdAndSubUnlockDialog extends BaseBottomDialog<z37> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function1 f2085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t25 f2086i;
    public xw5 j;
    public final zab l;
    public VipSkuDetail m;
    public ReportBean n;
    public boolean q;
    public int s;
    public final Lazy t;
    public final y05 u;
    public final Lazy v;
    public final String k = ji1.r();
    public final ObservableArrayList o = new ObservableArrayList();
    public boolean p = true;
    public final Lazy r = a.b(new y05(this, 0));

    public InteractNewAdAndSubUnlockDialog() {
        final Function0 function0 = null;
        this.l = new zab(wq8.a(com.newleaf.app.android.victor.interackPlayer.viewmodel.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog$special$$inlined$activityViewModels$default$2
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
        this.t = a.b(new y05(this, 3));
        this.u = new y05(this, 4);
        this.v = a.b(new y05(this, 5));
    }

    public final void A() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.n(activity)) {
            window.setWindowAnimations(R.style.bottomOnlyOutAnim);
        } else {
            window.setWindowAnimations(ji1.x() ? R.style.LeftSlideAnimation : R.style.RightSlideAnimation);
        }
    }

    public final void B(Function1 function1) {
        this.f2085h = function1;
    }

    public final void C() {
        List<VipSkuDetail> list;
        String book_id;
        String chapter_id;
        String t_book_id;
        z37 z37Var;
        AdvUnlockEntity advUnlock;
        String clip_id;
        FragmentActivity activity = getActivity();
        int i2 = 1;
        int i3 = 0;
        boolean z = activity != null && u8b.n(activity);
        v(false);
        z37 z37Var2 = (z37) this.c;
        if (z37Var2 != null) {
            TextView textView = z37Var2.w;
            MaxHeightRecyclerView maxHeightRecyclerView = z37Var2.t;
            maxHeightRecyclerView.e(goa.e(53.0f));
            if (!z) {
                maxHeightRecyclerView.e(goa.e(53.0f));
                m(false);
            }
            String title = y().R.getUnlockPanel().getTitle();
            String str = "";
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            z37 z37Var3 = (z37) this.c;
            if (z37Var3 != null) {
                ImageView imageView = z37Var3.r;
                TextView textView2 = z37Var3.v;
                String subtitle = y().R.getUnlockPanel().getSubtitle();
                if (subtitle == null) {
                    subtitle = "";
                }
                if (StringsKt.M(subtitle, "-F_P-", false)) {
                    textView2.getClass();
                    textView2.setVisibility(0);
                    imageView.getClass();
                    imageView.setVisibility(0);
                    InteractEntity interactEntity = y().s;
                    textView2.setText(d.u(subtitle, "-F_P-", String.valueOf(interactEntity != null ? interactEntity.getUnlock_cost() : 0), false));
                } else {
                    textView2.getClass();
                    textView2.setVisibility(8);
                    imageView.getClass();
                    imageView.setVisibility(8);
                }
            }
            ObservableArrayList observableArrayList = this.o;
            observableArrayList.clear();
            observableArrayList.add(1);
            observableArrayList.add(new bta(y().R.getUnlockPanel()));
            int defaultTab = y().R.getDefaultTab();
            List<VipSkuDetail> vip_list = y().R.getVip_list();
            List<VipSkuDetail> adVipList = y().R.getAdVipList();
            List<VipSkuDetail> list2 = vip_list;
            if ((list2 != null && !list2.isEmpty()) || ((list = adVipList) != null && !list.isEmpty())) {
                String vipBenefitTitle = y().R.getVipBenefitTitle();
                String adVipBenefitTitle = y().R.getAdVipBenefitTitle();
                if (vip_list == null) {
                    vip_list = EmptyList.INSTANCE;
                }
                te6.M(observableArrayList, new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, vip_list, adVipList), y().R.getClaimable_subscription_coupons());
            }
            String store_tips = y().R.getStore_tips();
            if (store_tips != null && store_tips.length() != 0) {
                observableArrayList.add(store_tips);
            }
            ReportBean reportBean = new ReportBean();
            InteractEntity interactEntity2 = y().s;
            if (interactEntity2 == null || (book_id = interactEntity2.getBook_id()) == null) {
                book_id = "";
            }
            reportBean.setBookId(book_id);
            InteractEntity interactEntity3 = y().s;
            if (interactEntity3 == null || (chapter_id = interactEntity3.getChapter_id()) == null) {
                chapter_id = "";
            }
            reportBean.setChapterId(chapter_id);
            InteractEntity interactEntity4 = y().s;
            reportBean.setChapterOrderId(interactEntity4 != null ? Integer.valueOf(interactEntity4.getSerial_number()) : 0);
            InteractEntity interactEntity5 = y().s;
            if (interactEntity5 == null || (t_book_id = interactEntity5.getT_book_id()) == null) {
                t_book_id = "";
            }
            reportBean.setTBookId(t_book_id);
            InteractClipEntity interactClipEntity = y().t;
            if (interactClipEntity != null && (clip_id = interactClipEntity.getClip_id()) != null) {
                str = clip_id;
            }
            reportBean.setClipId(str);
            reportBean.setPlayTraceId(y().w);
            reportBean.setTraceId(this.k);
            reportBean.setReportInfo(y().W);
            reportBean.setPageName("player");
            reportBean.setSceneName("chap_play_scene");
            reportBean.setOrderSrc("iaa_sub_unlock_panel_pay");
            PopPosition popPosition = PopPosition.UNLOCK_PANEL;
            reportBean.setPopPosition(popPosition.getValue());
            reportBean.setUnlockFlow(Integer.valueOf(y().R.getUnlock_flow()));
            reportBean.setPayMode(Integer.valueOf(y().R.getPay_mode()));
            reportBean.setQuickBuy(1);
            this.n = reportBean;
            Context context = getContext();
            if (context != null && (z37Var = (z37) this.c) != null) {
                MaxHeightRecyclerView maxHeightRecyclerView2 = z37Var.t;
                maxHeightRecyclerView2.setItemAnimator(null);
                maxHeightRecyclerView2.addItemDecoration(new rl9(0, 0, goa.e(24.0f), true));
                maxHeightRecyclerView2.setLayoutManager(new LinearLayoutManager(context));
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
                observableListMultiTypeAdapter.register(bta.class, (ItemViewDelegate) this.t.getValue());
                observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.n, 0, new z05(this, i3), 190));
                ds5 viewLifecycleOwner = getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                String value = popPosition.getValue();
                String vipTitle = y().R.getVipTitle();
                int pay_mode = y().R.getPay_mode();
                int i4 = 2;
                String vipSubTitle = y().R.getUiStyle() == 2 ? y().R.getVipSubTitle() : null;
                int uiStyle = y().R.getUiStyle();
                Integer numValueOf = uiStyle != 1 ? Integer.valueOf(uiStyle) : null;
                observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) ll4.N(viewLifecycleOwner, "chap_play_scene", "player", value, vipTitle, pay_mode, "iaa_sub_unlock_panel_pay", vipSubTitle, null, numValueOf != null ? numValueOf.intValue() : 0, y().R.getVipFoldLimit(), null, new y05(this, i4), null, null, new z05(this, i2), 53888));
                ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner2));
                ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner3));
                maxHeightRecyclerView2.setAdapter(observableListMultiTypeAdapter);
                InteractEntity interactEntity6 = y().s;
                if (interactEntity6 != null && (advUnlock = interactEntity6.getAdvUnlock()) != null) {
                    if (advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                        AdFromChannel adFromChannel = c.a;
                        c.n(CmsAdSdkConst$CmsAdPageName.INTERACT_REWARD_UNLOCK_LIMIT);
                    } else {
                        AdFromChannel adFromChannel2 = c.a;
                        c.n(CmsAdSdkConst$CmsAdPageName.INTERACT_REWARD_UNLOCK);
                    }
                }
            }
            goa.n(new y05(this, i2), z37Var2.s);
        }
        if (y().s != null) {
            z("show");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        dialogInterface.getClass();
        xw5 xw5Var = this.j;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        if (this.p && (function1 = this.f2085h) != null) {
            function1.invoke(Boolean.valueOf(this.q));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        LiveEventBus.get("refresh_ad_num").observe(getViewLifecycleOwner(), new xa(this, 20));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        Resources resources;
        Configuration configuration;
        FragmentActivity activity = getActivity();
        int i2 = 2;
        this.s = (activity == null || (resources = activity.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? 1 : 2;
        Context context = getContext();
        if (context != null) {
            this.j = new xw5(context);
        }
        C();
        A();
        rv.Y(this, new z05(this, i2));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.new_player_ad_sub_unlock_dialog;
    }

    public final com.newleaf.app.android.victor.interackPlayer.viewmodel.a y() {
        return (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.l.getValue();
    }

    public final void z(String str) {
        AdvUnlockEntity advUnlock;
        AdvUnlockEntity advUnlock2;
        AdvUnlockEntity advUnlock3;
        AdvUnlockEntity advUnlock4;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        InteractEntity interactEntity = y().s;
        String book_id = interactEntity != null ? interactEntity.getBook_id() : null;
        InteractEntity interactEntity2 = y().s;
        String chapter_id = interactEntity2 != null ? interactEntity2.getChapter_id() : null;
        InteractEntity interactEntity3 = y().s;
        Integer numValueOf = interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null;
        InteractEntity interactEntity4 = y().s;
        String t_book_id = interactEntity4 != null ? interactEntity4.getT_book_id() : null;
        InteractEntity interactEntity5 = y().s;
        int adv_chapters = (interactEntity5 == null || (advUnlock4 = interactEntity5.getAdvUnlock()) == null) ? -1 : advUnlock4.getAdv_chapters();
        String str2 = y().w;
        Integer num = (Integer) y().m.getValue();
        int adv_limit_times = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        InteractEntity interactEntity6 = y().s;
        int iD = interactEntity6 != null ? d12.D(interactEntity6) : 0;
        InteractEntity interactEntity7 = y().s;
        int require_watch = (interactEntity7 == null || (advUnlock3 = interactEntity7.getAdvUnlock()) == null) ? 0 : advUnlock3.getRequire_watch();
        int pay_mode = y().R.getPay_mode();
        InteractEntity interactEntity8 = y().s;
        int adv_used_times = (interactEntity8 == null || (advUnlock2 = interactEntity8.getAdvUnlock()) == null) ? 0 : advUnlock2.getAdv_used_times();
        InteractEntity interactEntity9 = y().s;
        if (interactEntity9 != null && (advUnlock = interactEntity9.getAdvUnlock()) != null) {
            adv_limit_times = advUnlock.getAdv_limit_times();
        }
        com.newleaf.app.android.victor.report.kissreport.c.h1(cVar, str, book_id, chapter_id, numValueOf, t_book_id, adv_chapters, str2, iIntValue, iD, Integer.valueOf(require_watch), Integer.valueOf(pay_mode), 0, adv_used_times, adv_limit_times, 66432);
    }
}
