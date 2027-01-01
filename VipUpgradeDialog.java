package com.newleaf.app.android.victor.player.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.v;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.bean.CurrentVipInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.UpgradeVipBean;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.a65;
import defpackage.aib;
import defpackage.bbb;
import defpackage.cta;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.ehb;
import defpackage.fwa;
import defpackage.goa;
import defpackage.iw9;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.lx1;
import defpackage.ql9;
import defpackage.qua;
import defpackage.rv;
import defpackage.ti2;
import defpackage.u8b;
import defpackage.vhb;
import defpackage.whb;
import defpackage.wq8;
import defpackage.xhb;
import defpackage.xw5;
import defpackage.zab;
import defpackage.zhb;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/VipUpgradeDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lti2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VipUpgradeDialog extends BaseBottomDialog<ti2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public xw5 f2197h;
    public final zab j;
    public boolean k;
    public VipSkuDetail l;
    public ReportBean m;
    public Function1 o;
    public cta p;
    public final Lazy r;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2198i = ji1.r();
    public final ObservableArrayList n = new ObservableArrayList();
    public final ArrayList q = new ArrayList();

    public VipUpgradeDialog() {
        final Function0 function0 = null;
        this.j = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog$special$$inlined$activityViewModels$default$2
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
        this.r = kotlin.a.b(new vhb(this, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(RecyclerView recyclerView) {
        Object obj;
        SkuDetail skuDetail;
        String report;
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.n;
        int size = observableArrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            } else {
                obj = observableArrayList.get(i2);
                i2++;
            }
        } while (!(obj instanceof fwa));
        if (obj != null) {
            List list = ((fwa) obj).b;
            if (!list.isEmpty()) {
                c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(observableArrayList.indexOf(obj));
                if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                    QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition;
                    if (holder.getDataBinding() instanceof a65) {
                        B dataBinding = holder.getDataBinding();
                        dataBinding.getClass();
                        NewVipListView newVipListView = ((a65) dataBinding).r;
                        if (newVipListView.getLayoutManager() instanceof LinearLayoutManager) {
                            v layoutManager = newVipListView.getLayoutManager();
                            layoutManager.getClass();
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                            if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                                while (true) {
                                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                                    if (viewFindViewByPosition != null && viewFindViewByPosition.getGlobalVisibleRect(new Rect()) && (skuDetail = (SkuDetail) CollectionsKt.R(iFindFirstVisibleItemPosition, list)) != null) {
                                        Integer numValueOf = Integer.valueOf(skuDetail.getGid());
                                        ArrayList arrayList2 = this.q;
                                        if (!arrayList2.contains(numValueOf) && (report = skuDetail.getReport()) != null && report.length() != 0) {
                                            arrayList2.add(Integer.valueOf(skuDetail.getGid()));
                                            String report2 = skuDetail.getReport();
                                            report2.getClass();
                                            arrayList.add(report2);
                                        }
                                    }
                                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                                        break;
                                    } else {
                                        iFindFirstVisibleItemPosition++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        c.x0(lt8.a, "chap_play_scene", "player", arrayList, PopPosition.UPGRADE_NOAD_VIP_PAY.getValue(), Integer.valueOf(y().l1.getPay_mode()), "upgrade_noad_vip_pay", 128);
    }

    public final void B() {
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !u8b.n(activity)) {
                ti2Var.s.e(goa.e(76.0f));
                return;
            }
            FrameLayout frameLayout = ti2Var.t;
            if (frameLayout != null) {
                jr0.L(new vhb(this, 2), frameLayout);
            }
            ConstraintLayout constraintLayout = ti2Var.q;
            constraintLayout.getClass();
            jr0.L(new ehb(6), constraintLayout);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        dialogInterface.getClass();
        xw5 xw5Var = this.f2197h;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        boolean z = this.k;
        if (!z && (function1 = this.o) != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        UpgradeVipBean upgradeVipBean = y().m1;
        if (upgradeVipBean != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (upgradeVipBean.getCurrentVip() != null) {
                    String currentVipTitle = upgradeVipBean.getCurrentVipTitle();
                    CurrentVipInfo currentVip = upgradeVipBean.getCurrentVip();
                    currentVip.getClass();
                    lx1 lx1Var = new lx1();
                    lx1Var.a = currentVipTitle;
                    lx1Var.b = currentVip;
                    arrayList.add(lx1Var);
                }
                List<VipSkuDetail> upgradeVipList = upgradeVipBean.getUpgradeVipList();
                if (upgradeVipList != null && (!upgradeVipList.isEmpty())) {
                    String upgradeTitle = upgradeVipBean.getUpgradeTitle();
                    List<VipSkuDetail> upgradeVipList2 = upgradeVipBean.getUpgradeVipList();
                    upgradeVipList2.getClass();
                    fwa fwaVar = new fwa();
                    fwaVar.a = upgradeTitle;
                    fwaVar.b = upgradeVipList2;
                    arrayList.add(fwaVar);
                }
                String storeTips = upgradeVipBean.getStoreTips();
                if (storeTips != null && storeTips.length() > 0) {
                    String storeTips2 = upgradeVipBean.getStoreTips();
                    storeTips2.getClass();
                    arrayList.add(storeTips2);
                }
                if (!arrayList.isEmpty()) {
                    this.n.setNewData(arrayList);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ReportBean reportBean = new ReportBean();
        reportBean.setSceneName("chap_play_scene");
        reportBean.setPageName("player");
        reportBean.setOrderSrc("upgrade_noad_vip_pay");
        EpisodeEntity episodeEntity = y().F;
        reportBean.setBookId(episodeEntity != null ? episodeEntity.getBook_id() : null);
        EpisodeEntity episodeEntity2 = y().F;
        reportBean.setChapterId(episodeEntity2 != null ? episodeEntity2.getChapter_id() : null);
        EpisodeEntity episodeEntity3 = y().F;
        reportBean.setChapterOrderId(episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null);
        EpisodeEntity episodeEntity4 = y().F;
        reportBean.setTBookId(episodeEntity4 != null ? episodeEntity4.getT_book_id() : null);
        reportBean.setTraceId(this.f2198i);
        reportBean.setPlayTraceId(y().R0);
        FragmentActivity activity = getActivity();
        reportBean.setScreenType(activity != null ? Integer.valueOf(u8b.e(activity)) : 1);
        reportBean.setReportInfo(y().x1);
        reportBean.setPopPosition(PopPosition.UPGRADE_NOAD_VIP_PAY.getValue());
        reportBean.setUnlockFlow(Integer.valueOf(y().l1.getUnlock_flow()));
        reportBean.setPayMode(Integer.valueOf(y().l1.getPay_mode()));
        reportBean.setQuickBuy(1);
        this.m = reportBean;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        String title;
        int i2 = 0;
        v(false);
        Context context = getContext();
        if (context != null) {
            this.f2197h = new xw5(context);
        }
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = ti2Var.s;
            TextView textView = ti2Var.u;
            UpgradeVipBean upgradeVipBean = y().m1;
            if (upgradeVipBean == null || (title = upgradeVipBean.getTitle()) == null) {
                title = "";
            }
            textView.setText(title);
            z();
            goa.n(new vhb(this, 1), ti2Var.r);
            maxHeightRecyclerView.addOnScrollListener(new xhb(this, ti2Var, 0));
            maxHeightRecyclerView.post(new iw9(26, this, maxHeightRecyclerView));
        }
        B();
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.n(activity)) {
            m(false);
        }
        rv.Y(this, new whb(this, i2));
        EpisodeEntity episodeEntityK = y().K();
        if (episodeEntityK != null) {
            c cVar = lt8.a;
            String book_id = episodeEntityK.getBook_id();
            String chapter_id = episodeEntityK.getChapter_id();
            Integer numValueOf = Integer.valueOf(episodeEntityK.getSerial_number());
            String t_book_id = episodeEntityK.getT_book_id();
            String str = y().R0;
            String str2 = y().x1;
            FragmentActivity activity2 = getActivity();
            c.F(cVar, TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, "chap_play_scene", "player", "upgrade_noad_vip_pay", "", "", "", "", 0, this.f2198i, book_id, chapter_id, numValueOf, t_book_id, 1000, str, null, null, str2, null, Integer.valueOf(activity2 != null ? u8b.e(activity2) : 0), null, null, null, Integer.valueOf(y().l1.getPay_mode()), null, null, 0, null, null, null, -18153472);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_ad_vip_upgrade_layout;
    }

    public final h y() {
        return (h) this.j.getValue();
    }

    public final void z() {
        ti2 ti2Var;
        Context context = getContext();
        if (context == null || (ti2Var = (ti2) this.c) == null) {
            return;
        }
        MaxHeightRecyclerView maxHeightRecyclerView = ti2Var.s;
        maxHeightRecyclerView.setItemAnimator(null);
        lb0.Y(maxHeightRecyclerView, new ql9(0, 0, 0, goa.e(24.0f), goa.e(6.0f), 0, null, 103));
        maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.n);
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        observableListMultiTypeAdapter.register(lx1.class, (ItemViewDelegate) new zhb(viewLifecycleOwner, 0, R.layout.item_ad_vip_subscribe_card));
        ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        observableListMultiTypeAdapter.register(fwa.class, (ItemViewDelegate) new aib(viewLifecycleOwner2, this));
        ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) new qua(viewLifecycleOwner3, 0, R.layout.item_layout_vip_tips_rule));
        maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
    }
}
