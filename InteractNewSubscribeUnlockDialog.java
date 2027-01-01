package com.newleaf.app.android.victor.interackPlayer.newunlock;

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
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.bbb;
import defpackage.c6b;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.goa;
import defpackage.gr1;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.q15;
import defpackage.rl9;
import defpackage.rv;
import defpackage.t15;
import defpackage.t25;
import defpackage.te6;
import defpackage.u8b;
import defpackage.uo4;
import defpackage.wq8;
import defpackage.xa;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/newunlock/InteractNewSubscribeUnlockDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Ly47;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractNewSubscribeUnlockDialog extends BaseBottomDialog<y47> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f2092i;
    public t25 j;
    public xw5 k;
    public final zab m;
    public boolean n;
    public VipSkuDetail p;
    public ReportBean q;
    public final Lazy r;
    public final Lazy s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2091h = new ObservableArrayList();
    public final String l = ji1.r();
    public boolean o = true;

    public InteractNewSubscribeUnlockDialog() {
        final Function0 function0 = null;
        this.m = new zab(wq8.a(a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog$special$$inlined$activityViewModels$default$2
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
        this.r = kotlin.a.b(new uo4(10));
        this.s = kotlin.a.b(new t15(this, 0));
    }

    public final void A() {
        String vipTitle;
        MaxHeightRecyclerView maxHeightRecyclerView;
        List<SubscriptionCouponInfo> claimable_subscription_coupons = y().R.getClaimable_subscription_coupons();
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
                    vipTitle = y().R.getVipTitle();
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
        int pay_mode = y().R.getPay_mode();
        int uiStyle = y().R.getUiStyle();
        int i3 = 1;
        Integer numValueOf = uiStyle != 1 ? Integer.valueOf(uiStyle) : null;
        QuickMultiTypeViewHolder2 quickMultiTypeViewHolder2N = ll4.N(viewLifecycleOwner, "chap_play_scene", "player", value, vipTitle, pay_mode, "sub_fast_pay", null, null, numValueOf != null ? numValueOf.intValue() : 0, y().R.getVipFoldLimit(), null, null, null, null, new q15(this, i3), 62336);
        y47 y47Var = (y47) this.c;
        if (y47Var == null || (maxHeightRecyclerView = y47Var.u) == null) {
            return;
        }
        maxHeightRecyclerView.addItemDecoration((rl9) this.r.getValue());
        maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(maxHeightRecyclerView.getContext(), 1, false));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.f2091h);
        ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner2));
        observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.q, 0, new q15(this, i2), 190));
        observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) quickMultiTypeViewHolder2N);
        ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner3));
        maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
    }

    public final void B(Function1 function1) {
        this.f2092i = function1;
    }

    public final void C() {
        y47 y47Var = (y47) this.c;
        if (y47Var != null) {
            TextView textView = y47Var.y;
            String title = y().R.getUnlockPanel().getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            c6b.g(y47Var.x, y().R.getVipSubTitle());
            y47 y47Var2 = (y47) this.c;
            if (y47Var2 != null) {
                ImageView imageView = y47Var2.s;
                TextView textView2 = y47Var2.w;
                String subtitle = y().R.getUnlockPanel().getSubtitle();
                String str = subtitle != null ? subtitle : "";
                if (StringsKt.M(str, "-F_P-", false)) {
                    textView2.getClass();
                    textView2.setVisibility(0);
                    imageView.getClass();
                    imageView.setVisibility(0);
                    InteractEntity interactEntity = y().s;
                    textView2.setText(d.u(str, "-F_P-", String.valueOf(interactEntity != null ? interactEntity.getUnlock_cost() : 0), false));
                } else {
                    textView2.getClass();
                    textView2.setVisibility(8);
                    imageView.getClass();
                    imageView.setVisibility(8);
                }
            }
            goa.n(new t15(this, 1), y47Var.t);
            y47Var.r.setOnClickRefresh(new gr1(28, this, y47Var));
        }
    }

    public final void D() {
        Window window;
        y47 y47Var;
        ConstraintLayout constraintLayout;
        y47 y47Var2 = (y47) this.c;
        if (y47Var2 != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !u8b.n(activity)) {
                y47Var2.u.e(goa.e(53.0f));
            } else {
                FrameLayout frameLayout = y47Var2.v;
                if (frameLayout != null) {
                    jr0.L(new t15(this, 2), frameLayout);
                }
                ConstraintLayout constraintLayout2 = y47Var2.q;
                constraintLayout2.getClass();
                jr0.L(new uo4(11), constraintLayout2);
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && u8b.q(activity2) && (y47Var = (y47) this.c) != null && (constraintLayout = y47Var.q) != null) {
                    constraintLayout.setPaddingRelative(0, 0, z69.b, 0);
                }
            }
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 == null || !u8b.n(activity3)) {
                window.setWindowAnimations(R.style.bottomOnlyOutAnim);
            } else {
                window.setWindowAnimations(ji1.x() ? R.style.LeftSlideAnimation : R.style.RightSlideAnimation);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        dialogInterface.getClass();
        if (this.o && (function1 = this.f2092i) != null) {
            function1.invoke(Boolean.valueOf(this.n));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        LiveEventBus.get("update_sku_list", String.class).observe(getViewLifecycleOwner(), new xa(this, 22));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        rv.Y(this, new q15(this, 0));
        v(false);
        Context context = getContext();
        if (context != null) {
            this.k = new xw5(context);
        }
        D();
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.n(activity)) {
            m(false);
        }
        ReportBean reportBean = new ReportBean();
        reportBean.setSceneName("chap_play_scene");
        reportBean.setPageName("player");
        reportBean.setOrderSrc("sub_fast_pay");
        InteractEntity interactEntity = y().s;
        reportBean.setBookId(interactEntity != null ? interactEntity.getBook_id() : null);
        InteractEntity interactEntity2 = y().s;
        reportBean.setChapterId(interactEntity2 != null ? interactEntity2.getChapter_id() : null);
        InteractEntity interactEntity3 = y().s;
        reportBean.setChapterOrderId(interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null);
        InteractEntity interactEntity4 = y().s;
        reportBean.setTBookId(interactEntity4 != null ? interactEntity4.getT_book_id() : null);
        InteractClipEntity interactClipEntity = y().t;
        reportBean.setClipId(interactClipEntity != null ? interactClipEntity.getClip_id() : null);
        reportBean.setPlayTraceId(y().w);
        reportBean.setReportInfo(y().W);
        reportBean.setTraceId(this.l);
        reportBean.setQuickBuy(1);
        FragmentActivity activity2 = getActivity();
        reportBean.setScreenType(Integer.valueOf(activity2 != null ? u8b.e(activity2) : 1));
        reportBean.setPopPosition(PopPosition.FAST_PAY.getValue());
        reportBean.setUnlockFlow(Integer.valueOf(y().R.getUnlock_flow()));
        reportBean.setPayMode(Integer.valueOf(y().R.getPay_mode()));
        this.q = reportBean;
        C();
        A();
        z();
        InteractEntity interactEntity5 = y().s;
        if (interactEntity5 != null) {
            c cVar = lt8.a;
            String book_id = interactEntity5.getBook_id();
            String chapter_id = interactEntity5.getChapter_id();
            int serial_number = interactEntity5.getSerial_number();
            String t_book_id = interactEntity5.getT_book_id();
            String str = y().w;
            String str2 = y().W;
            InteractClipEntity interactClipEntity2 = y().t;
            c.F(cVar, TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, "chap_play_scene", "player", "sub_fast_pay", "", "", "", "", 0, this.l, book_id, chapter_id, Integer.valueOf(serial_number), t_book_id, 1000, str, interactClipEntity2 != null ? interactClipEntity2.getClip_id() : null, null, str2, null, null, null, null, null, Integer.valueOf(y().R.getPay_mode()), null, null, 0, null, null, null, -17170432);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.new_subscribe_unlock_dialog;
    }

    public final a y() {
        return (a) this.m.getValue();
    }

    public final void z() {
        LoadFailView loadFailView;
        List<VipSkuDetail> vip_list = y().R.getVip_list();
        if (vip_list != null && !vip_list.isEmpty()) {
            y().L.setNewData(y().R.getVip_list());
        }
        if (y().L.isEmpty()) {
            y47 y47Var = (y47) this.c;
            if (y47Var == null || (loadFailView = y47Var.r) == null) {
                return;
            }
            loadFailView.j(true);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        te6.M(arrayList, new StoreVipOption(y().R.getDefaultTab(), y().R.getVipBenefitTitle(), y().R.getAdVipBenefitTitle(), y().L, y().R.getAdVipList()), y().R.getClaimable_subscription_coupons());
        String store_tips = y().R.getStore_tips();
        if (store_tips != null && store_tips.length() != 0) {
            String store_tips2 = y().R.getStore_tips();
            if (store_tips2 == null) {
                store_tips2 = "";
            }
            arrayList.add(store_tips2);
        }
        this.f2091h.setNewData(arrayList);
    }
}
