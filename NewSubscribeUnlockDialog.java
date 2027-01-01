package com.newleaf.app.android.victor.player.newunlock;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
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
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.bbb;
import defpackage.c6b;
import defpackage.cta;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.goa;
import defpackage.hta;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.k17;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.r55;
import defpackage.rl9;
import defpackage.rv;
import defpackage.te6;
import defpackage.u8b;
import defpackage.v47;
import defpackage.w47;
import defpackage.wq8;
import defpackage.xt6;
import defpackage.xw5;
import defpackage.y47;
import defpackage.z69;
import defpackage.zab;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/NewSubscribeUnlockDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Ly47;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewSubscribeUnlockDialog extends BaseBottomDialog<y47> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f2216i;
    public hta j;
    public cta k;
    public xw5 l;
    public final zab n;
    public boolean o;
    public VipSkuDetail p;
    public ReportBean q;
    public final Lazy s;
    public final Lazy t;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2215h = new ObservableArrayList();
    public String m = ji1.r();
    public boolean r = true;

    public NewSubscribeUnlockDialog() {
        final Function0 function0 = null;
        this.n = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog$special$$inlined$activityViewModels$default$2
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
        this.s = kotlin.a.b(new xt6(20));
        this.t = kotlin.a.b(new v47(this, 2));
    }

    public final void A(Function1 function1) {
        this.f2216i = function1;
    }

    public final void B() {
        String vipTitle;
        MaxHeightRecyclerView maxHeightRecyclerView;
        Window window;
        y47 y47Var;
        ConstraintLayout constraintLayout;
        y47 y47Var2 = (y47) this.c;
        int i2 = 1;
        if (y47Var2 != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !u8b.m(activity)) {
                MaxHeightRecyclerView maxHeightRecyclerView2 = y47Var2.u;
                if (maxHeightRecyclerView2 != null) {
                    maxHeightRecyclerView2.e(goa.e(53.0f));
                }
            } else {
                FrameLayout frameLayout = y47Var2.v;
                if (frameLayout != null) {
                    jr0.L(new v47(this, 4), frameLayout);
                }
                ConstraintLayout constraintLayout2 = y47Var2.q;
                constraintLayout2.getClass();
                jr0.L(new xt6(21), constraintLayout2);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && u8b.q(activity2) && (y47Var = (y47) this.c) != null && (constraintLayout = y47Var.q) != null) {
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
        y47 y47Var3 = (y47) this.c;
        int i3 = 2;
        if (y47Var3 != null) {
            TextView textView = y47Var3.y;
            String title = y().l1.getUnlockPanel().getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            int uiStyle = y().l1.getUiStyle();
            AppCompatTextView appCompatTextView = y47Var3.x;
            if (uiStyle == 2) {
                c6b.g(appCompatTextView, y().l1.getVipSubTitle());
            } else {
                appCompatTextView.getClass();
                appCompatTextView.setVisibility(8);
            }
            y47 y47Var4 = (y47) this.c;
            if (y47Var4 != null) {
                ImageView imageView = y47Var4.s;
                TextView textView2 = y47Var4.w;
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
            goa.n(new v47(this, 3), y47Var3.t);
            y47Var3.r.setOnClickRefresh(new r55(20, this, y47Var3));
        }
        List<SubscriptionCouponInfo> claimable_subscription_coupons = y().l1.getClaimable_subscription_coupons();
        if (claimable_subscription_coupons == null) {
            claimable_subscription_coupons = EmptyList.INSTANCE;
        }
        List<SubscriptionCouponInfo> list = claimable_subscription_coupons;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    vipTitle = null;
                    break;
                } else if (((SubscriptionCouponInfo) it.next()).getType() == 2) {
                    vipTitle = y().l1.getVipTitle();
                    break;
                }
            }
        } else {
            vipTitle = null;
            break;
        }
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        String value = PopPosition.FAST_PAY.getValue();
        int pay_mode = y().l1.getPay_mode();
        int uiStyle2 = y().l1.getUiStyle();
        Integer numValueOf = uiStyle2 != 1 ? Integer.valueOf(uiStyle2) : null;
        QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2N = ll4.N(viewLifecycleOwner, "chap_play_scene", "player", value, vipTitle, pay_mode, "sub_fast_pay", null, null, numValueOf != null ? numValueOf.intValue() : 0, y().l1.getVipFoldLimit(), null, null, null, null, new w47(this, i2), 62336);
        y47 y47Var5 = (y47) this.c;
        if (y47Var5 != null && (maxHeightRecyclerView = y47Var5.u) != null) {
            maxHeightRecyclerView.addItemDecoration((rl9) this.s.getValue());
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(maxHeightRecyclerView.getContext(), 1, false));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.f2215h);
            ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner2));
            observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.q, 0, new w47(this, i3), 190));
            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) quickMultiTypeViewHolder2N);
            ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner3));
            maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
        }
        z();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        dialogInterface.getClass();
        if (this.r && (function1 = this.f2216i) != null) {
            function1.invoke(Boolean.valueOf(this.o));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        LiveEventBus.get("update_sku_list", String.class).observe(getViewLifecycleOwner(), new k17(this, 3));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        ReportBean reportBean = new ReportBean();
        reportBean.setSceneName("chap_play_scene");
        reportBean.setPageName("player");
        reportBean.setOrderSrc("sub_fast_pay");
        EpisodeEntity episodeEntity = y().F;
        reportBean.setBookId(episodeEntity != null ? episodeEntity.getBook_id() : null);
        EpisodeEntity episodeEntity2 = y().F;
        reportBean.setChapterId(episodeEntity2 != null ? episodeEntity2.getChapter_id() : null);
        EpisodeEntity episodeEntity3 = y().F;
        reportBean.setChapterOrderId(episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null);
        EpisodeEntity episodeEntity4 = y().F;
        reportBean.setTBookId(episodeEntity4 != null ? episodeEntity4.getT_book_id() : null);
        reportBean.setTraceId(this.m);
        reportBean.setPlayTraceId(y().R0);
        FragmentActivity activity = getActivity();
        reportBean.setScreenType(Integer.valueOf(activity != null ? u8b.e(activity) : 1));
        reportBean.setReportInfo(y().x1);
        reportBean.setPopPosition(PopPosition.FAST_PAY.getValue());
        reportBean.setUnlockFlow(Integer.valueOf(y().l1.getUnlock_flow()));
        reportBean.setPayMode(Integer.valueOf(y().l1.getPay_mode()));
        this.q = reportBean;
        rv.Y(this, new w47(this, 0));
        v(false);
        Context context = getContext();
        if (context != null) {
            this.l = new xw5(context);
        }
        B();
        EpisodeEntity episodeEntity5 = y().F;
        if (episodeEntity5 != null) {
            c cVar = lt8.a;
            String str = this.m;
            String book_id = episodeEntity5.getBook_id();
            String chapter_id = episodeEntity5.getChapter_id();
            Integer numValueOf = Integer.valueOf(episodeEntity5.getSerial_number());
            String t_book_id = episodeEntity5.getT_book_id();
            String str2 = y().R0;
            String str3 = y().x1;
            FragmentActivity activity2 = getActivity();
            c.F(cVar, TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, "chap_play_scene", "player", "sub_fast_pay", "", "", "", "", 0, str, book_id, chapter_id, numValueOf, t_book_id, 1000, str2, null, null, str3, null, Integer.valueOf(activity2 != null ? u8b.e(activity2) : 0), null, null, null, Integer.valueOf(y().l1.getPay_mode()), null, null, 0, null, null, null, -18153472);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.new_subscribe_unlock_dialog;
    }

    public final h y() {
        return (h) this.n.getValue();
    }

    public final void z() {
        LoadFailView loadFailView;
        List<VipSkuDetail> vip_list = y().l1.getVip_list();
        if (vip_list != null && !vip_list.isEmpty()) {
            y().M0.setNewData(y().l1.getVip_list());
        }
        if (y().M0.isEmpty()) {
            y47 y47Var = (y47) this.c;
            if (y47Var == null || (loadFailView = y47Var.r) == null) {
                return;
            }
            loadFailView.j(false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        te6.M(arrayList, new StoreVipOption(y().l1.getDefaultTab(), y().l1.getVipBenefitTitle(), y().l1.getAdVipBenefitTitle(), y().M0, y().l1.getAdVipList()), y().l1.getClaimable_subscription_coupons());
        String store_tips = y().l1.getStore_tips();
        if (store_tips != null && store_tips.length() != 0) {
            String store_tips2 = y().l1.getStore_tips();
            if (store_tips2 == null) {
                store_tips2 = "";
            }
            arrayList.add(store_tips2);
        }
        this.f2215h.setNewData(arrayList);
    }
}
