package com.newleaf.app.android.victor.interackPlayer.newunlock;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.crazymaple.common.base.AppConfig;
import com.facebook.AuthenticationTokenClaims;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$CmsAdPageName;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.ac0;
import defpackage.bbb;
import defpackage.bv7;
import defpackage.cd1;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.fo8;
import defpackage.goa;
import defpackage.i15;
import defpackage.j15;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.k15;
import defpackage.l15;
import defpackage.ld2;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.o15;
import defpackage.p15;
import defpackage.pa5;
import defpackage.ra5;
import defpackage.rl9;
import defpackage.rv;
import defpackage.te6;
import defpackage.u8b;
import defpackage.uo4;
import defpackage.v10;
import defpackage.v65;
import defpackage.wq8;
import defpackage.xl0;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y95;
import defpackage.ya;
import defpackage.zab;
import defpackage.zb0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/newunlock/InteractNewRechargeDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lbv7;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractNewRechargeDialog extends BaseBottomDialog<bv7> {
    public boolean A;
    public long C;
    public final Lazy E;
    public final i15 F;
    public final Lazy G;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public xw5 f2089h;
    public final zab k;
    public Function2 l;
    public boolean n;
    public ObservableListMultiTypeAdapter o;
    public SkuDetail p;
    public ReportBean q;
    public boolean z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2090i = "";
    public final ObservableArrayList j = new ObservableArrayList();
    public int m = 11;
    public int r = -1;
    public boolean s = true;
    public String t = "";
    public int u = 1;
    public final ArrayList v = new ArrayList();
    public final HashSet w = new HashSet();
    public final Lazy x = a.b(new i15(this, 13));
    public String y = "non";
    public boolean B = true;
    public final long D = 500;

    public InteractNewRechargeDialog() {
        final Function0 function0 = null;
        this.k = new zab(wq8.a(com.newleaf.app.android.victor.interackPlayer.viewmodel.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog$special$$inlined$activityViewModels$default$2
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
        this.E = a.b(new uo4(9));
        this.F = new i15(this, 14);
        this.G = a.b(new i15(this, 15));
    }

    public final ReportBean A() {
        ReportBean reportBean = new ReportBean();
        InteractEntity interactEntity = B().s;
        reportBean.setBookId(interactEntity != null ? interactEntity.getBook_id() : null);
        InteractEntity interactEntity2 = B().s;
        reportBean.setChapterId(interactEntity2 != null ? interactEntity2.getChapter_id() : null);
        InteractEntity interactEntity3 = B().s;
        reportBean.setChapterOrderId(interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null);
        InteractEntity interactEntity4 = B().s;
        reportBean.setTBookId(interactEntity4 != null ? interactEntity4.getT_book_id() : null);
        InteractClipEntity interactClipEntity = B().t;
        reportBean.setClipId(interactClipEntity != null ? interactClipEntity.getClip_id() : null);
        reportBean.setClickClipId(this.t);
        reportBean.setPlayTraceId(B().w);
        reportBean.setTraceId(this.f2090i);
        reportBean.setReportInfo(B().W);
        reportBean.setPageName("player");
        reportBean.setSceneName("chap_play_scene");
        reportBean.setOrderSrc(C());
        reportBean.setPopPosition(PopPosition.FAST_PAY.getValue());
        reportBean.setUnlockFlow(Integer.valueOf(B().R.getUnlock_flow()));
        reportBean.setPayMode(Integer.valueOf(B().R.getPay_mode()));
        FragmentActivity activity = getActivity();
        reportBean.setScreenType(activity != null ? Integer.valueOf(u8b.e(activity)) : 1);
        reportBean.setQuickBuy(1);
        reportBean.setUiStyle(B().R.getUiStyle());
        return reportBean;
    }

    public final com.newleaf.app.android.victor.interackPlayer.viewmodel.a B() {
        return (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.k.getValue();
    }

    public final String C() {
        return B().R.getUiStyle() == 0 ? "chap_fast_pay" : "chap_fast_pay_v2";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList D(RecyclerView recyclerView) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.j;
        int size = observableArrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = observableArrayList.get(i2);
            i2++;
        } while (!(obj instanceof zb0));
        if (obj != null) {
            List list = ((zb0) obj).a;
            if (!list.isEmpty()) {
                c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(observableArrayList.indexOf(obj));
                if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                    QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition;
                    if (holder.getDataBinding() instanceof y95) {
                        B dataBinding = holder.getDataBinding();
                        dataBinding.getClass();
                        RecyclerView recyclerView2 = ((y95) dataBinding).s;
                        if (recyclerView2.getLayoutManager() instanceof GridLayoutManager) {
                            v layoutManager = recyclerView2.getLayoutManager();
                            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                            if (gridLayoutManager != null) {
                                y(gridLayoutManager, list, arrayList);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList E(RecyclerView recyclerView) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.j;
        int size = observableArrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = observableArrayList.get(i2);
            i2++;
        } while (!(obj instanceof StoreVipOption));
        if (obj != null) {
            StoreVipOption storeVipOption = (StoreVipOption) obj;
            if (!storeVipOption.getVipList().isEmpty()) {
                c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(observableArrayList.indexOf(obj));
                if (B().R.getUiStyle() == 2) {
                    if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition;
                        if (holder.getDataBinding() instanceof ra5) {
                            B dataBinding = holder.getDataBinding();
                            dataBinding.getClass();
                            VipListViewV3 vipListViewV3 = ((ra5) dataBinding).u;
                            if (vipListViewV3.getLayoutManager() instanceof LinearLayoutManager) {
                                v layoutManager = vipListViewV3.getLayoutManager();
                                layoutManager.getClass();
                                y((LinearLayoutManager) layoutManager, storeVipOption.getVipList(), arrayList);
                                return arrayList;
                            }
                        }
                    }
                } else if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                    QuickMultiTypeViewHolder2.Holder holder2 = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition;
                    if (holder2.getDataBinding() instanceof pa5) {
                        B dataBinding2 = holder2.getDataBinding();
                        dataBinding2.getClass();
                        NewVipListView newVipListView = ((pa5) dataBinding2).t;
                        if (newVipListView.getLayoutManager() instanceof LinearLayoutManager) {
                            v layoutManager2 = newVipListView.getLayoutManager();
                            layoutManager2.getClass();
                            y((LinearLayoutManager) layoutManager2, storeVipOption.getVipList(), arrayList);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void F(SkuDetail skuDetail, int i2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.C < this.D) {
            return;
        }
        this.C = jElapsedRealtime;
        this.n = false;
        this.p = skuDetail;
        this.m = i2;
        com.newleaf.app.android.victor.paylib.a aVar = com.newleaf.app.android.victor.paylib.a.l;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        aVar.h(fragmentActivityRequireActivity, skuDetail, this.q, (p15) this.G.getValue());
    }

    public final void H() {
        Object obj;
        bv7 bv7Var = (bv7) this.c;
        ObservableArrayList observableArrayList = this.j;
        int i2 = 0;
        int i3 = 1;
        if (bv7Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
            if (maxHeightRecyclerView.getItemDecorationCount() == 0) {
                Lazy lazy = this.E;
                u8b.b((rl9) lazy.getValue());
                maxHeightRecyclerView.addItemDecoration((rl9) lazy.getValue());
            }
            int i4 = 3;
            boolean z = this.u == 3;
            int i5 = 2;
            boolean z2 = B().R.getUiStyle() == 2;
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            String fastPayTitle = B().R.getFastPayTitle();
            if (fastPayTitle == null) {
                fastPayTitle = "";
            }
            String balanceTitle = B().R.getUnlockPanel().getBalanceTitle();
            if (balanceTitle == null) {
                balanceTitle = "";
            }
            String balanceSubTitle = B().R.getUnlockPanel().getBalanceSubTitle();
            if (balanceSubTitle == null) {
                balanceSubTitle = "";
            }
            observableListMultiTypeAdapter.register(ac0.class, (ItemViewDelegate) ll4.C(viewLifecycleOwner, fastPayTitle, balanceTitle, balanceSubTitle));
            ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            String iapTitle = B().R.getIapTitle();
            String str = iapTitle == null ? "" : iapTitle;
            String iapSubTitle = B().R.getIapSubTitle();
            String str2 = iapSubTitle == null ? "" : iapSubTitle;
            String iapViewAll = (z && z2) ? "" : B().R.getIapViewAll();
            int uiStyle = B().R.getUiStyle();
            Integer numValueOf = Integer.valueOf(uiStyle);
            if (uiStyle == 1) {
                numValueOf = null;
            }
            observableListMultiTypeAdapter.register(zb0.class, (ItemViewDelegate) ll4.x(viewLifecycleOwner2, str, str2, iapViewAll, numValueOf != null ? numValueOf.intValue() : 0, z || B().R.getUiStyle() == 0, null, new i15(this, i5), new k15(this, i3), new i15(this, 4)));
            observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.q, 0, new k15(this, i5), 190));
            ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            String value = PopPosition.FAST_PAY.getValue();
            String vipTitle = B().R.getVipTitle();
            int pay_mode = B().R.getPay_mode();
            String strC = C();
            String vipSubTitle = B().R.getVipSubTitle();
            int uiStyle2 = B().R.getUiStyle();
            Integer numValueOf2 = Integer.valueOf(uiStyle2);
            if (uiStyle2 == 1) {
                numValueOf2 = null;
            }
            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) ll4.N(viewLifecycleOwner3, "chap_play_scene", "player", value, vipTitle, pay_mode, strC, vipSubTitle, null, numValueOf2 != null ? numValueOf2.intValue() : 0, B().R.getVipFoldLimit(), new l15(this, bv7Var, i3), new i15(this, 5), new i15(this, 6), new l15(this, bv7Var, i5), new k15(this, i4), 512));
            ds5 viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner4));
            ds5 viewLifecycleOwner5 = getViewLifecycleOwner();
            viewLifecycleOwner5.getClass();
            observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner5));
            ds5 viewLifecycleOwner6 = getViewLifecycleOwner();
            viewLifecycleOwner6.getClass();
            observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.E(viewLifecycleOwner6, new i15(this, 7), this.F, new i15(this, i4)));
            this.o = observableListMultiTypeAdapter;
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            maxHeightRecyclerView.setAdapter(this.o);
            maxHeightRecyclerView.addOnScrollListener(new o15(this, bv7Var, 0));
            String fastPayTitle2 = B().R.getFastPayTitle();
            if (fastPayTitle2 == null) {
                fastPayTitle2 = "";
            }
            bv7Var.L.setText(fastPayTitle2);
            bv7 bv7Var2 = (bv7) this.c;
            if (bv7Var2 != null) {
                ImageView imageView = bv7Var2.w;
                ImageView imageView2 = bv7Var2.v;
                TextView textView = bv7Var2.K;
                TextView textView2 = bv7Var2.I;
                if (!xxa.a.n0() || B().R.getUiStyle() == 2) {
                    String fastPaySubTitle = B().R.getFastPaySubTitle();
                    String str3 = fastPaySubTitle != null ? fastPaySubTitle : "";
                    if (StringsKt.M(str3, "-F_P-", false)) {
                        int unlock_cost = this.r;
                        if (unlock_cost <= 0) {
                            InteractEntity interactEntity = B().s;
                            unlock_cost = interactEntity != null ? interactEntity.getUnlock_cost() : 0;
                        }
                        if (B().R.getUiStyle() == 2) {
                            textView2.getClass();
                            textView2.setVisibility(0);
                            imageView2.getClass();
                            imageView2.setVisibility(0);
                            textView2.setText(d.u(str3, "-F_P-", String.valueOf(unlock_cost), false));
                        } else {
                            textView.getClass();
                            textView.setVisibility(0);
                            imageView.getClass();
                            imageView.setVisibility(0);
                            textView.setText(d.u(str3, "-F_P-", String.valueOf(unlock_cost), false));
                        }
                    } else {
                        textView.getClass();
                        textView.setVisibility(8);
                        imageView.getClass();
                        imageView.setVisibility(8);
                        textView2.getClass();
                        textView2.setVisibility(8);
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                    }
                } else {
                    Group group = bv7Var2.u;
                    group.getClass();
                    group.setVisibility(8);
                    Group group2 = bv7Var2.t;
                    group2.getClass();
                    group2.setVisibility(8);
                }
            }
        }
        S();
        int size = observableArrayList.size();
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            Object obj2 = observableArrayList.get(i2);
            i2++;
            if ((obj2 instanceof ButtonBean) && ((ButtonBean) obj2).getType() == 1) {
                obj = obj2;
                break;
            }
        }
        if (obj != null) {
            AdFromChannel adFromChannel = c.a;
            c.n(CmsAdSdkConst$CmsAdPageName.INTERACT_REWARD_UNLOCK);
        }
    }

    public final void I(boolean z) {
        if (this.m != 13 || this.u == 3) {
            LiveEventBus.get("recharge_success").post("");
            return;
        }
        InteractEntity interactEntity = B().s;
        if (interactEntity != null) {
            InteractPlayletEntity interactPlayletEntity = B().r;
            if (interactPlayletEntity != null) {
                interactPlayletEntity.setVip_status(1);
            }
            String book_id = interactEntity.getBook_id();
            String chapter_id = interactEntity.getChapter_id();
            LiveEventBus.get("recharge_success").post(new fo8(book_id == null ? "" : book_id, chapter_id == null ? "" : chapter_id, "player_dialog", interactEntity.getSerial_number(), z, "interact"));
        }
    }

    public final void J() {
        int i2 = this.u;
        if (this.m == 13 && i2 != 3) {
            I(true);
            return;
        }
        InteractEntity interactEntity = B().s;
        if (interactEntity != null) {
            if (i2 == 1) {
                B().u = interactEntity.getChapter_id();
                if (xxa.a.y() >= interactEntity.getUnlock_cost()) {
                    com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarB = B();
                    String chapter_id = interactEntity.getChapter_id();
                    Integer num = (Integer) B().m.getValue();
                    com.newleaf.app.android.victor.interackPlayer.viewmodel.a.G(aVarB, null, chapter_id, 1, num != null ? num.intValue() : 0, 113);
                }
            } else if (i2 == 3) {
                dismissAllowingStateLoss();
            }
        }
        I(true);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void K(String str) {
        AdvUnlockEntity advUnlock;
        AdvUnlockEntity advUnlock2;
        boolean z;
        String str2;
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", "player");
        InteractPlayletEntity interactPlayletEntity = B().r;
        linkedHashMapN.put("_story_id", interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null);
        InteractEntity interactEntity = B().s;
        linkedHashMapN.put("_chap_id", interactEntity != null ? interactEntity.getChapter_id() : null);
        InteractEntity interactEntity2 = B().s;
        linkedHashMapN.put("_chap_order_id", interactEntity2 != null ? Integer.valueOf(interactEntity2.getSerial_number()) : null);
        InteractPlayletEntity interactPlayletEntity2 = B().r;
        linkedHashMapN.put("t_book_id", interactPlayletEntity2 != null ? interactPlayletEntity2.getT_book_id() : null);
        linkedHashMapN.put("play_trace_id", B().w);
        InteractClipEntity interactClipEntity = B().t;
        linkedHashMapN.put("clip_id", interactClipEntity != null ? interactClipEntity.getClip_id() : null);
        linkedHashMapN.put("click_clip_id", this.t);
        if (B().R.getUiStyle() == 2) {
            if ((r1 = str.hashCode()) != -2072531036) {
                z = this.z;
                if (!z && this.A) {
                    str2 = "sub_iap";
                } else if (z) {
                    str2 = AuthenticationTokenClaims.JSON_KEY_SUB;
                } else if (this.A) {
                    str2 = "iap";
                } else {
                    str2 = "non";
                }
                linkedHashMapN.put("highlight_type", str2);
            } else {
                z = this.z;
                if (!z) {
                    if (z) {
                        str2 = AuthenticationTokenClaims.JSON_KEY_SUB;
                    } else if (this.A) {
                        str2 = "iap";
                    } else {
                        str2 = "non";
                    }
                } else if (z) {
                    str2 = AuthenticationTokenClaims.JSON_KEY_SUB;
                } else if (this.A) {
                    str2 = "iap";
                } else {
                    str2 = "non";
                }
                linkedHashMapN.put("highlight_type", str2);
            }
            switch (str.hashCode()) {
                case -1874086864:
                    if (str.equals("reward_claim_show")) {
                        linkedHashMapN.put("guide_position", B().R.getModule_sort());
                    }
                    break;
                case -1375522528:
                    if (str.equals("ad_claim")) {
                        linkedHashMapN.put("guide_position", B().R.getModule_sort());
                    }
                    break;
                case 3529469:
                    if (str.equals("show")) {
                        linkedHashMapN.put("guide_position", B().R.getModule_sort());
                    }
                    break;
                case 1969166012:
                    if (str.equals("ad_claim_show")) {
                        linkedHashMapN.put("guide_position", B().R.getModule_sort());
                    }
                    break;
                case 2069822252:
                    if (str.equals("reward_claim")) {
                        linkedHashMapN.put("guide_position", B().R.getModule_sort());
                    }
                    break;
            }
            if (str.equals("show")) {
                linkedHashMapN.put("guide_type", this.y);
            }
            if ((Intrinsics.b(this.y, "ad") && str.equals("show")) || str.equals("ad_claim") || str.equals("ad_claim_show")) {
                InteractEntity interactEntity3 = B().s;
                int adv_limit_times = 0;
                linkedHashMapN.put("ad_used", Integer.valueOf((interactEntity3 == null || (advUnlock2 = interactEntity3.getAdvUnlock()) == null) ? 0 : advUnlock2.getAdv_used_times()));
                InteractEntity interactEntity4 = B().s;
                if (interactEntity4 != null && (advUnlock = interactEntity4.getAdvUnlock()) != null) {
                    adv_limit_times = advUnlock.getAdv_limit_times();
                }
                linkedHashMapN.put("ad_total", Integer.valueOf(adv_limit_times));
            }
        }
        linkedHashMapN.put("ui_style", Integer.valueOf(B().R.getUiStyle()));
        lt8.a.I("m_custom_event", "chap_fast_pay_v2_click", linkedHashMapN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(RecyclerView recyclerView) {
        ArrayList arrayList = new ArrayList();
        if (B().R.getIapVipSort() == 2) {
            arrayList.addAll(E(recyclerView));
            arrayList.addAll(D(recyclerView));
        } else {
            arrayList.addAll(D(recyclerView));
            arrayList.addAll(E(recyclerView));
        }
        if (!arrayList.isEmpty()) {
            lt8.a.w0("chap_play_scene", "player", arrayList, PopPosition.FAST_PAY.getValue(), Integer.valueOf(B().R.getPay_mode()), C(), B().R.getUiStyle());
        }
        v layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            Object objR = CollectionsKt.R(iFindFirstVisibleItemPosition, this.j);
            ButtonBean buttonBean = objR instanceof ButtonBean ? (ButtonBean) objR : null;
            if (buttonBean != null) {
                c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                    QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition;
                    if (holder.getDataBinding() instanceof v65) {
                        B dataBinding = holder.getDataBinding();
                        dataBinding.getClass();
                        if (((v65) dataBinding).q.getGlobalVisibleRect(new Rect())) {
                            int type = buttonBean.getType();
                            HashSet hashSet = this.w;
                            if (type != 1) {
                                if (type == 4 && hashSet.add("reward_claim_show")) {
                                    K("reward_claim_show");
                                }
                            } else if (hashSet.add("ad_claim_show")) {
                                K("ad_claim_show");
                            }
                        }
                    }
                }
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final void M(Function2 function2) {
        this.l = function2;
    }

    public final void O(boolean z) {
        bv7 bv7Var = (bv7) this.c;
        if (bv7Var != null) {
            ImageView imageView = bv7Var.x;
            Group group = bv7Var.r;
            Group group2 = bv7Var.t;
            Group group3 = bv7Var.u;
            MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
            TextView textView = bv7Var.C;
            int i2 = 0;
            if (B().R.getUiStyle() == 2) {
                group3.getClass();
                group3.setVisibility(8);
                group2.getClass();
                group2.setVisibility(0);
                l lVar = xxa.a;
                boolean zN0 = lVar.n0();
                TextView textView2 = bv7Var.D;
                if (zN0) {
                    textView2.setText(String.valueOf(lVar.j()));
                    group.getClass();
                    group.setVisibility(0);
                    imageView.getClass();
                    imageView.setVisibility(0);
                    textView.getClass();
                    textView.setVisibility(0);
                    bv7Var.G.setText(ji1.p(R.string.d_coin, Integer.valueOf(lVar.k())));
                    bv7Var.F.setText(ji1.p(R.string.d_bonus_v2, Integer.valueOf(lVar.h())));
                    textView.setText(String.valueOf(lVar.g()));
                } else {
                    textView2.setText(String.valueOf(lVar.y()));
                    group.getClass();
                    group.setVisibility(8);
                    imageView.getClass();
                    imageView.setVisibility(8);
                    textView.getClass();
                    textView.setVisibility(8);
                    TextView textView3 = bv7Var.J;
                    ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
                    layoutParams.getClass();
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = goa.e(19.0f);
                    textView3.setLayoutParams(marginLayoutParams);
                }
            } else if (xxa.a.n0()) {
                group3.getClass();
                group3.setVisibility(8);
                group2.getClass();
                group2.setVisibility(8);
            }
            int i3 = 1;
            if (!z || !this.f) {
                maxHeightRecyclerView.e(goa.e(53.0f));
                maxHeightRecyclerView.post(new j15(this, 1));
                m(false);
            }
            ImageView imageView2 = bv7Var.y;
            imageView2.getClass();
            jr0.L(new i15(this, i3), imageView2);
            bv7Var.s.setOnClickRefresh(new l15(this, bv7Var, i2));
            maxHeightRecyclerView.post(new ld2(27, this, maxHeightRecyclerView));
            K("show");
        }
    }

    public final void P(boolean z) {
        Window window;
        bv7 bv7Var = (bv7) this.c;
        if (bv7Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
            ImageView imageView = bv7Var.y;
            imageView.getClass();
            jr0.L(new i15(this, 16), imageView);
            int i2 = 0;
            if (z && this.f) {
                FrameLayout frameLayout = bv7Var.B;
                if (frameLayout != null) {
                    jr0.L(new i15(this, i2), frameLayout);
                }
                ConstraintLayout constraintLayout = bv7Var.q;
                constraintLayout.getClass();
                jr0.L(new uo4(8), constraintLayout);
                v(false);
            } else {
                v(true);
                maxHeightRecyclerView.e(goa.e(53.0f));
                maxHeightRecyclerView.post(new j15(this, 0));
                m(false);
            }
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
    }

    public final void Q() {
        Context context = getContext();
        if (context != null) {
            xl0.b(new xl0((AppCompatActivity) context), context, "play_scene_", B().R.getUnlock_flow(), false, null, new ya(this, 14), 248);
        } else {
            J();
        }
    }

    public final void R() {
        MaxHeightRecyclerView maxHeightRecyclerView;
        q adapter;
        ObservableArrayList observableArrayList = this.j;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            T t = observableArrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            if (t instanceof zb0) {
                bv7 bv7Var = (bv7) this.c;
                if (bv7Var == null || (maxHeightRecyclerView = bv7Var.A) == null || (adapter = maxHeightRecyclerView.getAdapter()) == null) {
                    return;
                }
                adapter.notifyItemChanged(i2, 0);
                return;
            }
            i2 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x017f  */
    public final void S() {
        ArrayList arrayList;
        ArrayList arrayList2;
        LoadFailView loadFailView;
        StoreVipOption storeVipOption;
        VipSkuDetail vipSkuDetail;
        VipSkuDetail vipSkuDetail2;
        Object obj;
        Object obj2;
        Object next;
        boolean z = this.s;
        int i2 = this.u;
        UnlockModelBean unlockModelBean = B().R;
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        if (!xxa.a.n0() || B().R.getUiStyle() == 2) {
            arrayList3.add(1);
        } else {
            int unlock_cost = this.r;
            if (unlock_cost <= 0) {
                InteractEntity interactEntity = B().s;
                unlock_cost = interactEntity != null ? interactEntity.getUnlock_cost() : 0;
            }
            arrayList3.add(new ac0(unlock_cost, 2));
        }
        List<SkuDetail> optionIapList = i2 == 3 ? unlockModelBean.getOptionIapList() : unlockModelBean.getFast_pay_list();
        int defaultTab = B().R.getDefaultTab();
        List<VipSkuDetail> vip_list = B().R.getVip_list();
        if (vip_list != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : vip_list) {
                if (((VipSkuDetail) obj3).getRecharge_show_subscribe()) {
                    arrayList4.add(obj3);
                }
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        List<VipSkuDetail> adVipList = B().R.getAdVipList();
        if (adVipList != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : adVipList) {
                if (((VipSkuDetail) obj4).getRecharge_show_subscribe()) {
                    arrayList5.add(obj4);
                }
            }
            arrayList2 = arrayList5;
        } else {
            arrayList2 = null;
        }
        if ((optionIapList == null || !(!optionIapList.isEmpty())) && (arrayList == null || !(!arrayList.isEmpty()))) {
            bv7 bv7Var = (bv7) this.c;
            if (bv7Var == null || (loadFailView = bv7Var.s) == null) {
                return;
            }
            loadFailView.j(true);
            return;
        }
        if (((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) || !z) {
            storeVipOption = null;
        } else {
            String vipBenefitTitle = B().R.getVipBenefitTitle();
            String adVipBenefitTitle = B().R.getAdVipBenefitTitle();
            arrayList.getClass();
            storeVipOption = new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, arrayList, arrayList2);
        }
        if (optionIapList != null) {
            Iterator<T> it = optionIapList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((SkuDetail) next).getHighlight());
            if (((SkuDetail) next) != null) {
                this.A = true;
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            do {
                if (i4 >= size) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = arrayList.get(i4);
                    i4++;
                }
            } while (!((VipSkuDetail) obj2).getHighlight());
            vipSkuDetail = (VipSkuDetail) obj2;
        } else {
            vipSkuDetail = null;
        }
        if (vipSkuDetail == null) {
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                do {
                    if (i3 >= size2) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList2.get(i3);
                        i3++;
                    }
                } while (!((VipSkuDetail) obj).getHighlight());
                vipSkuDetail2 = (VipSkuDetail) obj;
            } else {
                vipSkuDetail2 = null;
            }
            if (vipSkuDetail2 != null) {
                if (z) {
                    this.z = true;
                }
            }
        } else if (z) {
            this.z = true;
        }
        List<Integer> module_sort = unlockModelBean.getModule_sort();
        if (module_sort != null && !module_sort.isEmpty()) {
            Iterator<T> it2 = unlockModelBean.getModule_sort().iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (iIntValue == 1) {
                    List<SkuDetail> list = optionIapList;
                    if (list != null && !list.isEmpty()) {
                        arrayList3.add(new zb0(optionIapList));
                    }
                } else if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue == 4 && unlockModelBean.getEarn_reward_module() != null) {
                            this.y = "reward";
                            arrayList3.add(ButtonBean.copy$default(unlockModelBean.getEarn_reward_module(), 4, null, null, false, 0, 0, 0, null, 254, null));
                        }
                    } else if (i2 != 3) {
                        InteractEntity interactEntity2 = B().s;
                        AdvUnlockEntity advUnlock = interactEntity2 != null ? interactEntity2.getAdvUnlock() : null;
                        if (advUnlock != null && advUnlock.getAdv_used_times() < advUnlock.getAdv_limit_times() && advUnlock.getAdv_chapters() > 0 && unlockModelBean.getAdv_unlock_module() != null) {
                            this.y = "ad";
                            arrayList3.add(ButtonBean.copy$default(unlockModelBean.getAdv_unlock_module(), 1, null, null, false, 0, 0, 0, null, 254, null));
                        } else if (unlockModelBean.getEarn_reward_module() != null) {
                            this.y = "reward";
                            arrayList3.add(ButtonBean.copy$default(unlockModelBean.getEarn_reward_module(), 4, null, null, false, 0, 0, 0, null, 254, null));
                        }
                    }
                } else if (storeVipOption != null) {
                    te6.M(arrayList3, storeVipOption, unlockModelBean.getClaimable_subscription_coupons());
                }
            }
        } else if (unlockModelBean.getIapVipSort() == 2) {
            if (storeVipOption != null) {
                te6.M(arrayList3, storeVipOption, unlockModelBean.getClaimable_subscription_coupons());
            }
            List<SkuDetail> list2 = optionIapList;
            if (list2 != null && !list2.isEmpty()) {
                arrayList3.add(new zb0(optionIapList));
            }
        } else {
            List<SkuDetail> list3 = optionIapList;
            if (list3 != null && !list3.isEmpty()) {
                arrayList3.add(new zb0(optionIapList));
            }
            if (storeVipOption != null) {
                te6.M(arrayList3, storeVipOption, unlockModelBean.getClaimable_subscription_coupons());
            }
        }
        ObservableArrayList observableArrayList = this.j;
        observableArrayList.setNewData(arrayList3);
        String store_tips = unlockModelBean.getStore_tips();
        if (store_tips == null || store_tips.length() == 0) {
            return;
        }
        observableArrayList.add(unlockModelBean.getStore_tips());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function2 function2;
        dialogInterface.getClass();
        if (!this.n && this.B) {
            K("close_click");
        }
        this.v.clear();
        this.w.clear();
        if (this.B && (function2 = this.l) != null) {
            function2.invoke(Boolean.valueOf(this.n), Boolean.FALSE);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        final int i2 = 0;
        LiveEventBus.get("recharge_success").observe(this, new jc7(this) { // from class: h15
            public final /* synthetic */ InteractNewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i3 = i2;
                InteractNewRechargeDialog interactNewRechargeDialog = this.b;
                switch (i3) {
                    case 0:
                        interactNewRechargeDialog.R();
                        break;
                    case 1:
                        interactNewRechargeDialog.R();
                        break;
                    case 2:
                        interactNewRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 3:
                        if (interactNewRechargeDialog.B().R.getPay_mode() == 4 || interactNewRechargeDialog.B().R.getPay_mode() == 5) {
                            interactNewRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) interactNewRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            interactNewRechargeDialog.q = interactNewRechargeDialog.A();
                            interactNewRechargeDialog.H();
                            interactNewRechargeDialog.S();
                            bv7 bv7Var3 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                interactNewRechargeDialog.L(maxHeightRecyclerView);
                            }
                            interactNewRechargeDialog.K("show");
                        }
                        break;
                    default:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = interactNewRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_PAYPAL_PAY_SUCCESS_NOT_CALLBACK, Pair.class).observe(this, new jc7(this) { // from class: h15
            public final /* synthetic */ InteractNewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i4 = i3;
                InteractNewRechargeDialog interactNewRechargeDialog = this.b;
                switch (i4) {
                    case 0:
                        interactNewRechargeDialog.R();
                        break;
                    case 1:
                        interactNewRechargeDialog.R();
                        break;
                    case 2:
                        interactNewRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 3:
                        if (interactNewRechargeDialog.B().R.getPay_mode() == 4 || interactNewRechargeDialog.B().R.getPay_mode() == 5) {
                            interactNewRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) interactNewRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            interactNewRechargeDialog.q = interactNewRechargeDialog.A();
                            interactNewRechargeDialog.H();
                            interactNewRechargeDialog.S();
                            bv7 bv7Var3 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                interactNewRechargeDialog.L(maxHeightRecyclerView);
                            }
                            interactNewRechargeDialog.K("show");
                        }
                        break;
                    default:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = interactNewRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_NEW_BATCH_UNLOCK_SUCCESS, Boolean.TYPE).observe(this, new jc7(this) { // from class: h15
            public final /* synthetic */ InteractNewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i5 = i4;
                InteractNewRechargeDialog interactNewRechargeDialog = this.b;
                switch (i5) {
                    case 0:
                        interactNewRechargeDialog.R();
                        break;
                    case 1:
                        interactNewRechargeDialog.R();
                        break;
                    case 2:
                        interactNewRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 3:
                        if (interactNewRechargeDialog.B().R.getPay_mode() == 4 || interactNewRechargeDialog.B().R.getPay_mode() == 5) {
                            interactNewRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) interactNewRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            interactNewRechargeDialog.q = interactNewRechargeDialog.A();
                            interactNewRechargeDialog.H();
                            interactNewRechargeDialog.S();
                            bv7 bv7Var3 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                interactNewRechargeDialog.L(maxHeightRecyclerView);
                            }
                            interactNewRechargeDialog.K("show");
                        }
                        break;
                    default:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = interactNewRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                }
            }
        });
        final int i5 = 3;
        LiveEventBus.get("update_sku_list", String.class).observe(this, new jc7(this) { // from class: h15
            public final /* synthetic */ InteractNewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i6 = i5;
                InteractNewRechargeDialog interactNewRechargeDialog = this.b;
                switch (i6) {
                    case 0:
                        interactNewRechargeDialog.R();
                        break;
                    case 1:
                        interactNewRechargeDialog.R();
                        break;
                    case 2:
                        interactNewRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 3:
                        if (interactNewRechargeDialog.B().R.getPay_mode() == 4 || interactNewRechargeDialog.B().R.getPay_mode() == 5) {
                            interactNewRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) interactNewRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            interactNewRechargeDialog.q = interactNewRechargeDialog.A();
                            interactNewRechargeDialog.H();
                            interactNewRechargeDialog.S();
                            bv7 bv7Var3 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                interactNewRechargeDialog.L(maxHeightRecyclerView);
                            }
                            interactNewRechargeDialog.K("show");
                        }
                        break;
                    default:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = interactNewRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                }
            }
        });
        Observable<Object> observable = LiveEventBus.get("refresh_ad_num");
        Context context = getContext();
        context.getClass();
        final int i6 = 4;
        observable.observe((AppCompatActivity) context, new jc7(this) { // from class: h15
            public final /* synthetic */ InteractNewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i7 = i6;
                InteractNewRechargeDialog interactNewRechargeDialog = this.b;
                switch (i7) {
                    case 0:
                        interactNewRechargeDialog.R();
                        break;
                    case 1:
                        interactNewRechargeDialog.R();
                        break;
                    case 2:
                        interactNewRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 3:
                        if (interactNewRechargeDialog.B().R.getPay_mode() == 4 || interactNewRechargeDialog.B().R.getPay_mode() == 5) {
                            interactNewRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) interactNewRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            interactNewRechargeDialog.q = interactNewRechargeDialog.A();
                            interactNewRechargeDialog.H();
                            interactNewRechargeDialog.S();
                            bv7 bv7Var3 = (bv7) interactNewRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                interactNewRechargeDialog.L(maxHeightRecyclerView);
                            }
                            interactNewRechargeDialog.K("show");
                        }
                        break;
                    default:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = interactNewRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        Window window;
        WindowManager.LayoutParams attributes;
        boolean z = false;
        z = false;
        rv.Y(this, new k15(this, false ? 1 : 0));
        v(false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.65f;
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        this.f2089h = new xw5(contextRequireContext);
        this.q = A();
        H();
        InteractEntity interactEntity = B().s;
        if (interactEntity != null) {
            this.f2090i = ji1.r();
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String strC = C();
            String str = this.f2090i;
            String book_id = interactEntity.getBook_id();
            String chapter_id = interactEntity.getChapter_id();
            Integer numValueOf = Integer.valueOf(interactEntity.getSerial_number());
            String t_book_id = interactEntity.getT_book_id();
            String str2 = B().w;
            InteractClipEntity interactClipEntity = B().t;
            com.newleaf.app.android.victor.report.kissreport.c.F(cVar, TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, "chap_play_scene", "player", strC, "", "", "", "", 0, str, book_id, chapter_id, numValueOf, t_book_id, 1000, str2, interactClipEntity != null ? interactClipEntity.getClip_id() : null, this.t, B().W, null, null, null, null, null, Integer.valueOf(B().R.getPay_mode()), null, null, 0, null, null, null, -17301504);
        }
        FragmentActivity activity = getActivity();
        O(activity != null && u8b.n(activity));
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && u8b.n(activity2)) {
            z = true;
        }
        P(z);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.player_charge_new_layout;
    }

    public final void y(LinearLayoutManager linearLayoutManager, List list, ArrayList arrayList) {
        SkuDetail skuDetail;
        String report;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null && viewFindViewByPosition.getTag(R.id.key_is_more) == null && viewFindViewByPosition.getGlobalVisibleRect(new Rect()) && (skuDetail = (SkuDetail) CollectionsKt.R(iFindFirstVisibleItemPosition, list)) != null) {
                Integer numValueOf = Integer.valueOf(skuDetail.getGid());
                ArrayList arrayList2 = this.v;
                if (!arrayList2.contains(numValueOf) && (report = skuDetail.getReport()) != null && report.length() != 0) {
                    arrayList2.add(Integer.valueOf(skuDetail.getGid()));
                    String report2 = skuDetail.getReport();
                    report2.getClass();
                    arrayList.add(report2);
                }
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final void z(SkuDetail skuDetail) {
        List<Object> items;
        if (this.u == 1) {
            AppConfig.INSTANCE.setLastProductId(skuDetail.getProduct_id());
        }
        AppConfig.INSTANCE.setLastProductId(skuDetail.getProduct_id());
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.o;
        if (observableListMultiTypeAdapter == null || (items = observableListMultiTypeAdapter.getItems()) == null) {
            return;
        }
        for (Object obj : items) {
            if (obj instanceof SkuDetail) {
                SkuDetail skuDetail2 = (SkuDetail) obj;
                skuDetail2.set_select(obj.equals(skuDetail) ? 1 : 0);
                skuDetail2.getItemSelectLiveData().setValue(Boolean.valueOf(obj.equals(skuDetail)));
            }
        }
    }
}
