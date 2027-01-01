package com.newleaf.app.android.victor.player.newunlock;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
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
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.ac0;
import defpackage.bbb;
import defpackage.bv7;
import defpackage.cd1;
import defpackage.cta;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.fo8;
import defpackage.goa;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.nk2;
import defpackage.oi5;
import defpackage.pa5;
import defpackage.q47;
import defpackage.qa5;
import defpackage.qr5;
import defpackage.ra5;
import defpackage.rl9;
import defpackage.rv;
import defpackage.sa5;
import defpackage.t47;
import defpackage.te6;
import defpackage.tp0;
import defpackage.u47;
import defpackage.u8b;
import defpackage.v10;
import defpackage.v65;
import defpackage.wq8;
import defpackage.xc;
import defpackage.xl0;
import defpackage.xt6;
import defpackage.xxa;
import defpackage.y95;
import defpackage.z69;
import defpackage.z95;
import defpackage.zab;
import defpackage.zb0;
import defpackage.zo6;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/NewRechargeDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lbv7;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewRechargeDialog extends BaseBottomDialog<bv7> {
    public final Lazy A;
    public final q47 B;
    public final Lazy C;
    public final zab j;
    public Function2 k;
    public cta l;
    public boolean n;
    public ObservableListMultiTypeAdapter o;
    public SkuDetail p;
    public ReportBean q;
    public boolean v;
    public boolean w;
    public long y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2213h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2214i = new ObservableArrayList();
    public int m = 11;
    public final HashSet r = new HashSet();
    public final HashSet s = new HashSet();
    public final Lazy t = kotlin.a.b(new q47(this, 0));
    public String u = "non";
    public boolean x = true;
    public final long z = 500;

    public NewRechargeDialog() {
        final Function0 function0 = null;
        this.j = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog$special$$inlined$activityViewModels$default$2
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
        this.A = kotlin.a.b(new xt6(18));
        this.B = new q47(this, 10);
        this.C = kotlin.a.b(new q47(this, 13));
    }

    public static final void y(NewRechargeDialog newRechargeDialog, boolean z) {
        FragmentActivity activity;
        SkuDetail skuDetail = newRechargeDialog.p;
        if (skuDetail != null && skuDetail.needShowToast() && (activity = newRechargeDialog.getActivity()) != null) {
            com.newleaf.app.android.victor.common.a.h(skuDetail.getCoins(), activity, skuDetail.getBonus());
        }
        newRechargeDialog.L(z);
    }

    public final h A() {
        return (h) this.j.getValue();
    }

    public final String B() {
        return A().l1.getUiStyle() == 0 ? "chap_fast_pay" : "chap_fast_pay_v2";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ArrayList C(RecyclerView recyclerView) {
        Object obj;
        RecyclerView recyclerView2;
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.f2214i;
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
        zb0 zb0Var = obj instanceof zb0 ? (zb0) obj : null;
        if (zb0Var != null) {
            List list = zb0Var.a;
            if (!list.isEmpty()) {
                c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(observableArrayList.indexOf(zb0Var));
                if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                    B dataBinding = ((QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition).getDataBinding();
                    if (dataBinding instanceof y95) {
                        recyclerView2 = ((y95) dataBinding).s;
                    } else {
                        recyclerView2 = dataBinding instanceof z95 ? ((z95) dataBinding).r : null;
                    }
                    v layoutManager = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        z(linearLayoutManager, list, arrayList);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ArrayList D(RecyclerView recyclerView) {
        Object obj;
        RecyclerView recyclerView2;
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = this.f2214i;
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
        StoreVipOption storeVipOption = obj instanceof StoreVipOption ? (StoreVipOption) obj : null;
        if (storeVipOption != null && !storeVipOption.getVipList().isEmpty()) {
            c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(observableArrayList.indexOf(storeVipOption));
            if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                B dataBinding = ((QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition).getDataBinding();
                if (dataBinding instanceof sa5) {
                    recyclerView2 = ((sa5) dataBinding).s;
                } else if (dataBinding instanceof ra5) {
                    recyclerView2 = ((ra5) dataBinding).u;
                } else if (dataBinding instanceof qa5) {
                    recyclerView2 = ((qa5) dataBinding).u;
                } else {
                    recyclerView2 = dataBinding instanceof pa5 ? ((pa5) dataBinding).t : null;
                }
                v layoutManager = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    z(linearLayoutManager, storeVipOption.getVipList(), arrayList);
                }
            }
        }
        return arrayList;
    }

    public final void E(SkuDetail skuDetail, int i2) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.y < this.z) {
            return;
        }
        this.y = jElapsedRealtime;
        this.n = false;
        this.p = skuDetail;
        this.m = i2;
        com.newleaf.app.android.victor.paylib.a aVar = com.newleaf.app.android.victor.paylib.a.l;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        aVar.h(fragmentActivityRequireActivity, this.p, this.q, (u47) this.C.getValue());
    }

    /* JADX WARN: Type inference failed for: r8v15, types: [s47] */
    public final void F() {
        int i2;
        Object obj;
        final bv7 bv7Var = (bv7) this.c;
        ObservableArrayList observableArrayList = this.f2214i;
        final int i3 = 0;
        if (bv7Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
            int i4 = 3;
            if (maxHeightRecyclerView.getItemDecorationCount() == 0 && A().l1.getUiStyle() != 3) {
                Lazy lazy = this.A;
                u8b.b((rl9) lazy.getValue());
                maxHeightRecyclerView.addItemDecoration((rl9) lazy.getValue());
            }
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            String fastPayTitle = A().l1.getFastPayTitle();
            if (fastPayTitle == null) {
                fastPayTitle = "";
            }
            String balanceTitle = A().l1.getUnlockPanel().getBalanceTitle();
            if (balanceTitle == null) {
                balanceTitle = "";
            }
            String balanceSubTitle = A().l1.getUnlockPanel().getBalanceSubTitle();
            if (balanceSubTitle == null) {
                balanceSubTitle = "";
            }
            observableListMultiTypeAdapter.register(ac0.class, (ItemViewDelegate) ll4.C(viewLifecycleOwner, fastPayTitle, balanceTitle, balanceSubTitle));
            ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            String iapTitle = A().l1.getIapTitle();
            String str = iapTitle == null ? "" : iapTitle;
            String iapSubTitle = A().l1.getIapSubTitle();
            observableListMultiTypeAdapter.register(zb0.class, (ItemViewDelegate) ll4.x(viewLifecycleOwner2, str, iapSubTitle == null ? "" : iapSubTitle, A().l1.getIapViewAll(), A().l1.getUiStyle(), A().l1.getUiStyle() == 0, new Function0(this) { // from class: s47
                public final /* synthetic */ NewRechargeDialog b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    bv7 bv7Var2 = bv7Var;
                    NewRechargeDialog newRechargeDialog = this.b;
                    switch (i5) {
                        case 0:
                            MaxHeightRecyclerView maxHeightRecyclerView2 = bv7Var2.A;
                            maxHeightRecyclerView2.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView2);
                            break;
                        case 1:
                            MaxHeightRecyclerView maxHeightRecyclerView3 = bv7Var2.A;
                            maxHeightRecyclerView3.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView3);
                            break;
                        default:
                            newRechargeDialog.J("vip_more_click");
                            MaxHeightRecyclerView maxHeightRecyclerView4 = bv7Var2.A;
                            maxHeightRecyclerView4.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView4);
                            break;
                    }
                    return Unit.a;
                }
            }, new q47(this, i4), new t47(this, i3), new q47(this, 4)));
            observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.q, 0, new t47(this, 1), 190));
            ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            final int i5 = 1;
            final int i6 = 2;
            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) ll4.N(viewLifecycleOwner3, "chap_play_scene", "player", PopPosition.FAST_PAY.getValue(), A().l1.getVipTitle(), A().l1.getPay_mode(), B(), A().l1.getVipSubTitle(), null, A().l1.getUiStyle(), A().l1.getVipFoldLimit(), new Function0(this) { // from class: s47
                public final /* synthetic */ NewRechargeDialog b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i5;
                    bv7 bv7Var2 = bv7Var;
                    NewRechargeDialog newRechargeDialog = this.b;
                    switch (i7) {
                        case 0:
                            MaxHeightRecyclerView maxHeightRecyclerView2 = bv7Var2.A;
                            maxHeightRecyclerView2.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView2);
                            break;
                        case 1:
                            MaxHeightRecyclerView maxHeightRecyclerView3 = bv7Var2.A;
                            maxHeightRecyclerView3.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView3);
                            break;
                        default:
                            newRechargeDialog.J("vip_more_click");
                            MaxHeightRecyclerView maxHeightRecyclerView4 = bv7Var2.A;
                            maxHeightRecyclerView4.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView4);
                            break;
                    }
                    return Unit.a;
                }
            }, new q47(this, 5), new q47(this, 6), new Function0(this) { // from class: s47
                public final /* synthetic */ NewRechargeDialog b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i6;
                    bv7 bv7Var2 = bv7Var;
                    NewRechargeDialog newRechargeDialog = this.b;
                    switch (i7) {
                        case 0:
                            MaxHeightRecyclerView maxHeightRecyclerView2 = bv7Var2.A;
                            maxHeightRecyclerView2.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView2);
                            break;
                        case 1:
                            MaxHeightRecyclerView maxHeightRecyclerView3 = bv7Var2.A;
                            maxHeightRecyclerView3.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView3);
                            break;
                        default:
                            newRechargeDialog.J("vip_more_click");
                            MaxHeightRecyclerView maxHeightRecyclerView4 = bv7Var2.A;
                            maxHeightRecyclerView4.getClass();
                            newRechargeDialog.K(maxHeightRecyclerView4);
                            break;
                    }
                    return Unit.a;
                }
            }, new t47(this, i6), 512));
            ds5 viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner4));
            ds5 viewLifecycleOwner5 = getViewLifecycleOwner();
            viewLifecycleOwner5.getClass();
            observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner5));
            ds5 viewLifecycleOwner6 = getViewLifecycleOwner();
            viewLifecycleOwner6.getClass();
            observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.E(viewLifecycleOwner6, new q47(this, 1), this.B, new q47(this, i6)));
            this.o = observableListMultiTypeAdapter;
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            maxHeightRecyclerView.setAdapter(this.o);
            maxHeightRecyclerView.addOnScrollListener(new tp0(i6, this, bv7Var));
            String fastPayTitle2 = A().l1.getFastPayTitle();
            if (fastPayTitle2 == null) {
                fastPayTitle2 = "";
            }
            bv7Var.L.setText(fastPayTitle2);
            bv7 bv7Var2 = (bv7) this.c;
            if (bv7Var2 == null) {
                i2 = 0;
            } else {
                ImageView imageView = bv7Var2.v;
                ImageView imageView2 = bv7Var2.w;
                TextView textView = bv7Var2.I;
                TextView textView2 = bv7Var2.K;
                if (!xxa.a.n0() || A().l1.getUiStyle() == 2 || A().l1.getUiStyle() == 3) {
                    String fastPaySubTitle = A().l1.getFastPaySubTitle();
                    String str2 = fastPaySubTitle != null ? fastPaySubTitle : "";
                    if (!StringsKt.M(str2, "-F_P-", false)) {
                        i2 = 0;
                        textView2.getClass();
                        textView2.setVisibility(8);
                        imageView2.getClass();
                        imageView2.setVisibility(8);
                        textView.getClass();
                        textView.setVisibility(8);
                        imageView.getClass();
                        imageView.setVisibility(8);
                    } else if (A().l1.getUiStyle() == 2 || A().l1.getUiStyle() == 3) {
                        i2 = 0;
                        textView.getClass();
                        textView.setVisibility(0);
                        imageView.getClass();
                        imageView.setVisibility(0);
                        EpisodeEntity episodeEntity = A().F;
                        textView.setText(d.u(str2, "-F_P-", String.valueOf(episodeEntity != null ? episodeEntity.getUnlock_cost() : 0), false));
                    } else {
                        textView2.getClass();
                        i2 = 0;
                        textView2.setVisibility(0);
                        imageView2.getClass();
                        imageView2.setVisibility(0);
                        EpisodeEntity episodeEntity2 = A().F;
                        textView2.setText(d.u(str2, "-F_P-", String.valueOf(episodeEntity2 != null ? episodeEntity2.getUnlock_cost() : 0), false));
                    }
                } else {
                    Group group = bv7Var2.u;
                    group.getClass();
                    group.setVisibility(8);
                    Group group2 = bv7Var2.t;
                    group2.getClass();
                    group2.setVisibility(8);
                    i2 = 0;
                }
            }
            O();
        } else {
            i2 = 0;
        }
        int size = observableArrayList.size();
        int i7 = i2;
        while (true) {
            if (i7 >= size) {
                obj = null;
                break;
            }
            obj = observableArrayList.get(i7);
            i7++;
            if ((obj instanceof ButtonBean) && ((ButtonBean) obj).getType() == 1) {
                break;
            }
        }
        if (obj != null) {
            AdFromChannel adFromChannel = c.a;
            c.n(CmsAdSdkConst$CmsAdPageName.PLAY_REWARD_UNLOCK);
        }
    }

    public final void H(boolean z) {
        if (this.m != 13) {
            LiveEventBus.get("recharge_success").post("");
            return;
        }
        EpisodeEntity episodeEntity = A().F;
        if (episodeEntity != null) {
            PlayletEntity playletEntity = A().E;
            if (playletEntity != null) {
                playletEntity.setVip_status(1);
            }
            String book_id = episodeEntity.getBook_id();
            String chapter_id = episodeEntity.getChapter_id();
            LiveEventBus.get("recharge_success").post(new fo8(book_id == null ? "" : book_id, chapter_id == null ? "" : chapter_id, "player_dialog", episodeEntity.getSerial_number(), z, "normal"));
        }
    }

    public final void I(boolean z) {
        if (this.m == 13) {
            H(true);
            return;
        }
        EpisodeEntity episodeEntity = A().F;
        if (episodeEntity != null) {
            A().H = episodeEntity.getChapter_id();
            if (z || xxa.a.y() >= episodeEntity.getUnlock_cost()) {
                h hVarA = A();
                String chapter_id = episodeEntity.getChapter_id();
                Integer num = (Integer) A().x.getValue();
                h.i0(hVarA, null, chapter_id, 1, num != null ? num.intValue() : 0, null, 497);
            }
        }
        H(true);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void J(String str) {
        AdvUnlockEntity advUnlock;
        AdvUnlockEntity advUnlock2;
        boolean z;
        String str2;
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", "player");
        PlayletEntity playletEntity = A().E;
        linkedHashMapN.put("_story_id", playletEntity != null ? playletEntity.getBook_id() : null);
        EpisodeEntity episodeEntity = A().F;
        linkedHashMapN.put("_chap_id", episodeEntity != null ? episodeEntity.getChapter_id() : null);
        EpisodeEntity episodeEntity2 = A().F;
        linkedHashMapN.put("_chap_order_id", episodeEntity2 != null ? Integer.valueOf(episodeEntity2.getSerial_number()) : null);
        PlayletEntity playletEntity2 = A().E;
        linkedHashMapN.put("t_book_id", playletEntity2 != null ? playletEntity2.getT_book_id() : null);
        linkedHashMapN.put("play_trace_id", A().R0);
        if (A().l1.getUiStyle() == 2) {
            if ((r1 = str.hashCode()) != -2072531036) {
                z = this.v;
                if (!z && this.w) {
                    str2 = "sub_iap";
                } else if (z) {
                    str2 = AuthenticationTokenClaims.JSON_KEY_SUB;
                } else if (this.w) {
                    str2 = "iap";
                } else {
                    str2 = "non";
                }
                linkedHashMapN.put("highlight_type", str2);
            } else {
                z = this.v;
                if (!z) {
                    if (z) {
                        str2 = AuthenticationTokenClaims.JSON_KEY_SUB;
                    } else if (this.w) {
                        str2 = "iap";
                    } else {
                        str2 = "non";
                    }
                } else if (z) {
                    str2 = AuthenticationTokenClaims.JSON_KEY_SUB;
                } else if (this.w) {
                    str2 = "iap";
                } else {
                    str2 = "non";
                }
                linkedHashMapN.put("highlight_type", str2);
            }
            switch (str.hashCode()) {
                case -1874086864:
                    if (str.equals("reward_claim_show")) {
                        linkedHashMapN.put("guide_position", A().l1.getModule_sort());
                    }
                    break;
                case -1375522528:
                    if (str.equals("ad_claim")) {
                        linkedHashMapN.put("guide_position", A().l1.getModule_sort());
                    }
                    break;
                case 3529469:
                    if (str.equals("show")) {
                        linkedHashMapN.put("guide_position", A().l1.getModule_sort());
                    }
                    break;
                case 1969166012:
                    if (str.equals("ad_claim_show")) {
                        linkedHashMapN.put("guide_position", A().l1.getModule_sort());
                    }
                    break;
                case 2069822252:
                    if (str.equals("reward_claim")) {
                        linkedHashMapN.put("guide_position", A().l1.getModule_sort());
                    }
                    break;
            }
            if (str.equals("show")) {
                linkedHashMapN.put("guide_type", this.u);
            }
            if ((Intrinsics.b(this.u, "ad") && str.equals("show")) || str.equals("ad_claim") || str.equals("ad_claim_show")) {
                EpisodeEntity episodeEntity3 = A().F;
                int adv_limit_times = 0;
                linkedHashMapN.put("ad_used", Integer.valueOf((episodeEntity3 == null || (advUnlock2 = episodeEntity3.getAdvUnlock()) == null) ? 0 : advUnlock2.getAdv_used_times()));
                EpisodeEntity episodeEntity4 = A().F;
                if (episodeEntity4 != null && (advUnlock = episodeEntity4.getAdvUnlock()) != null) {
                    adv_limit_times = advUnlock.getAdv_limit_times();
                }
                linkedHashMapN.put("ad_total", Integer.valueOf(adv_limit_times));
            }
        }
        linkedHashMapN.put("ui_style", Integer.valueOf(A().l1.getUiStyle()));
        lt8.a.I("m_custom_event", "chap_fast_pay_v2_click", linkedHashMapN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(RecyclerView recyclerView) {
        ArrayList arrayList = new ArrayList();
        List<Integer> module_sort = A().l1.getModule_sort();
        List<Integer> list = module_sort;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = module_sort.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue == 1) {
                    arrayList.addAll(C(recyclerView));
                } else if (iIntValue == 2) {
                    arrayList.addAll(D(recyclerView));
                }
            }
        } else if (A().l1.getIapVipSort() == 2) {
            arrayList.addAll(D(recyclerView));
            arrayList.addAll(C(recyclerView));
        } else {
            arrayList.addAll(C(recyclerView));
            arrayList.addAll(D(recyclerView));
        }
        if (!arrayList.isEmpty()) {
            lt8.a.w0("chap_play_scene", "player", arrayList, PopPosition.FAST_PAY.getValue(), Integer.valueOf(A().l1.getPay_mode()), B(), A().l1.getUiStyle());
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
            Object objR = CollectionsKt.R(iFindFirstVisibleItemPosition, this.f2214i);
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
                            HashSet hashSet = this.r;
                            if (type != 1) {
                                if (type == 4 && hashSet.add("reward_claim_show")) {
                                    J("reward_claim_show");
                                }
                            } else if (hashSet.add("ad_claim_show")) {
                                J("ad_claim_show");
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

    public final void L(final boolean z) {
        final Context context = getContext();
        if (context != null) {
            xl0.b(new xl0((AppCompatActivity) context), context, "play_scene_", A().l1.getUnlock_flow(), !u8b.m((Activity) context), null, new Function2() { // from class: com.newleaf.app.android.victor.player.newunlock.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj).intValue();
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    NewRechargeDialog newRechargeDialog = this.a;
                    if (iIntValue == 1 && !zBooleanValue) {
                        newRechargeDialog.H(false);
                        return Unit.a;
                    }
                    if (z) {
                        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                        PlayletEntity playletEntity = newRechargeDialog.A().E;
                        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
                        String str = book_id == null ? "" : book_id;
                        PlayletEntity playletEntity2 = newRechargeDialog.A().E;
                        String t_book_id = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
                        String str2 = t_book_id == null ? "" : t_book_id;
                        EpisodeEntity episodeEntity = newRechargeDialog.A().F;
                        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
                        String str3 = chapter_id == null ? "" : chapter_id;
                        EpisodeEntity episodeEntity2 = newRechargeDialog.A().F;
                        int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
                        String str4 = newRechargeDialog.A().R0;
                        String str5 = newRechargeDialog.A().x1;
                        PlayletEntity playletEntity3 = newRechargeDialog.A().E;
                        Integer book_source = playletEntity3 != null ? playletEntity3.getBook_source() : null;
                        CopyOnWriteArrayList copyOnWriteArrayList = newRechargeDialog.A().t;
                        PlayletEntity playletEntity4 = newRechargeDialog.A().E;
                        com.newleaf.app.android.victor.lottery.a.f(appCompatActivity, str, str2, str3, serial_number, str4, str5, book_source, com.newleaf.app.android.victor.lottery.a.a(copyOnWriteArrayList, playletEntity4 != null ? Integer.valueOf(playletEntity4.getChapter_count()) : null), new NewRechargeDialog$unlockForBuySuccess$1$1$1(newRechargeDialog.A()), new NewRechargeDialog$unlockForBuySuccess$1$1$2(newRechargeDialog));
                    } else {
                        newRechargeDialog.I(false);
                    }
                    return Unit.a;
                }
            }, 184);
        } else {
            I(false);
        }
    }

    public final void M() {
        MaxHeightRecyclerView maxHeightRecyclerView;
        q adapter;
        ObservableArrayList observableArrayList = this.f2214i;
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

    /* JADX WARN: Code duplicated, block: B:85:0x0166  */
    public final void O() {
        ArrayList arrayList;
        ArrayList arrayList2;
        StoreVipOption storeVipOption;
        Object next;
        VipSkuDetail vipSkuDetail;
        VipSkuDetail vipSkuDetail2;
        Object obj;
        Object obj2;
        LoadFailView loadFailView;
        UnlockModelBean unlockModelBean = A().l1;
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        if (!xxa.a.n0() || A().l1.getUiStyle() == 2 || A().l1.getUiStyle() == 3) {
            arrayList3.add(1);
        } else {
            EpisodeEntity episodeEntity = A().F;
            arrayList3.add(new ac0(episodeEntity != null ? episodeEntity.getUnlock_cost() : 0, 1));
        }
        List<SkuDetail> fast_pay_list = unlockModelBean.getFast_pay_list();
        int defaultTab = A().l1.getDefaultTab();
        List<VipSkuDetail> vip_list = A().l1.getVip_list();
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
        List<VipSkuDetail> adVipList = A().l1.getAdVipList();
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
        List<SkuDetail> list = fast_pay_list;
        if (list.isEmpty() && (arrayList == null || !(!arrayList.isEmpty()))) {
            bv7 bv7Var = (bv7) this.c;
            if (bv7Var == null || (loadFailView = bv7Var.s) == null) {
                return;
            }
            loadFailView.j(true);
            return;
        }
        if ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) {
            storeVipOption = null;
        } else {
            String vipBenefitTitle = unlockModelBean.getVipBenefitTitle();
            String adVipBenefitTitle = unlockModelBean.getAdVipBenefitTitle();
            arrayList.getClass();
            storeVipOption = new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, arrayList, arrayList2);
        }
        Iterator<T> it = fast_pay_list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SkuDetail) next).getHighlight());
        if (((SkuDetail) next) != null) {
            this.w = true;
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = arrayList.get(i3);
                    i3++;
                }
            } while (!((VipSkuDetail) obj2).getHighlight());
            vipSkuDetail = (VipSkuDetail) obj2;
        } else {
            vipSkuDetail = null;
        }
        if (vipSkuDetail != null) {
            this.v = true;
        } else {
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                do {
                    if (i2 >= size2) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList2.get(i2);
                        i2++;
                    }
                } while (!((VipSkuDetail) obj).getHighlight());
                vipSkuDetail2 = (VipSkuDetail) obj;
            } else {
                vipSkuDetail2 = null;
            }
            if (vipSkuDetail2 != null) {
                this.v = true;
            }
        }
        List<Integer> module_sort = unlockModelBean.getModule_sort();
        if (module_sort != null && !module_sort.isEmpty()) {
            Iterator<T> it2 = unlockModelBean.getModule_sort().iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            EpisodeEntity episodeEntity2 = A().F;
                            AdvUnlockEntity advUnlock = episodeEntity2 != null ? episodeEntity2.getAdvUnlock() : null;
                            if (advUnlock != null && advUnlock.getAdv_used_times() < advUnlock.getAdv_limit_times() && advUnlock.getAdv_chapters() > 0 && unlockModelBean.getAdv_unlock_module() != null) {
                                this.u = "ad";
                                arrayList3.add(ButtonBean.copy$default(unlockModelBean.getAdv_unlock_module(), 1, null, null, false, 0, 0, 0, null, 254, null));
                            } else if (unlockModelBean.getEarn_reward_module() != null) {
                                this.u = "reward";
                                arrayList3.add(ButtonBean.copy$default(unlockModelBean.getEarn_reward_module(), 4, null, null, false, 0, 0, 0, null, 254, null));
                            }
                        } else if (iIntValue == 4 && unlockModelBean.getEarn_reward_module() != null) {
                            this.u = "reward";
                            arrayList3.add(ButtonBean.copy$default(unlockModelBean.getEarn_reward_module(), 4, null, null, false, 0, 0, 0, null, 254, null));
                        }
                    } else if (storeVipOption != null) {
                        te6.M(arrayList3, storeVipOption, unlockModelBean.getClaimable_subscription_coupons());
                    }
                } else if (!list.isEmpty()) {
                    arrayList3.add(new zb0(fast_pay_list));
                }
            }
        } else if (unlockModelBean.getIapVipSort() == 2) {
            if (storeVipOption != null) {
                te6.M(arrayList3, storeVipOption, unlockModelBean.getClaimable_subscription_coupons());
            }
            if (!list.isEmpty()) {
                arrayList3.add(new zb0(fast_pay_list));
            }
        } else {
            if (!list.isEmpty()) {
                arrayList3.add(new zb0(fast_pay_list));
            }
            if (storeVipOption != null) {
                te6.M(arrayList3, storeVipOption, unlockModelBean.getClaimable_subscription_coupons());
            }
        }
        ObservableArrayList observableArrayList = this.f2214i;
        observableArrayList.setNewData(arrayList3);
        String store_tips = unlockModelBean.getStore_tips();
        if (store_tips == null || store_tips.length() == 0) {
            return;
        }
        observableArrayList.add(unlockModelBean.getStore_tips());
    }

    public final void P() {
        bv7 bv7Var;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        FrameLayout frameLayout;
        F();
        bv7 bv7Var2 = (bv7) this.c;
        if (bv7Var2 != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !u8b.m(activity)) {
                bv7Var2.A.e(goa.e(53.0f));
            } else {
                bv7 bv7Var3 = (bv7) this.c;
                if (bv7Var3 != null && (frameLayout = bv7Var3.B) != null) {
                    jr0.L(new q47(this, 9), frameLayout);
                }
                bv7 bv7Var4 = (bv7) this.c;
                if (bv7Var4 != null && (constraintLayout2 = bv7Var4.q) != null) {
                    jr0.L(new xt6(19), constraintLayout2);
                }
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && u8b.q(activity2) && (bv7Var = (bv7) this.c) != null && (constraintLayout = bv7Var.q) != null) {
                    constraintLayout.setPaddingRelative(0, 0, z69.b, 0);
                }
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || !u8b.n(activity3)) {
            m(false);
        }
        bv7 bv7Var5 = (bv7) this.c;
        if (bv7Var5 != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = bv7Var5.A;
            ImageView imageView = bv7Var5.x;
            Group group = bv7Var5.r;
            Group group2 = bv7Var5.t;
            Group group3 = bv7Var5.u;
            TextView textView = bv7Var5.C;
            int i2 = 8;
            if (A().l1.getUiStyle() == 2 || A().l1.getUiStyle() == 3) {
                group3.getClass();
                group3.setVisibility(8);
                group2.getClass();
                group2.setVisibility(0);
                l lVar = xxa.a;
                boolean zN0 = lVar.n0();
                TextView textView2 = bv7Var5.D;
                if (zN0) {
                    textView2.setText(String.valueOf(lVar.j()));
                    group.getClass();
                    group.setVisibility(0);
                    imageView.getClass();
                    imageView.setVisibility(0);
                    textView.getClass();
                    textView.setVisibility(0);
                    bv7Var5.G.setText(ji1.p(R.string.d_coin, Integer.valueOf(lVar.k())));
                    bv7Var5.F.setText(ji1.p(R.string.d_bonus_v2, Integer.valueOf(lVar.h())));
                    textView.setText(String.valueOf(lVar.g()));
                } else {
                    textView2.setText(String.valueOf(lVar.y()));
                    group.getClass();
                    group.setVisibility(8);
                    imageView.getClass();
                    imageView.setVisibility(8);
                    textView.getClass();
                    textView.setVisibility(8);
                    TextView textView3 = bv7Var5.J;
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
            maxHeightRecyclerView.post(new zo6(this, 14));
            goa.n(new q47(this, 7), bv7Var5.y);
            bv7Var5.s.setOnClickRefresh(new q47(this, i2));
            maxHeightRecyclerView.post(new oi5(25, this, maxHeightRecyclerView));
            J("show");
            if (A().l1.getUiStyle() == 3) {
                J("jump_store_bth_show");
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function2 function2;
        dialogInterface.getClass();
        if (!this.n && this.x) {
            J("close_click");
        }
        ((xc) this.t.getValue()).c();
        this.s.clear();
        this.r.clear();
        if (this.x && (function2 = this.k) != null) {
            function2.invoke(Boolean.valueOf(this.n), Boolean.FALSE);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        final int i2 = 1;
        LiveEventBus.get("recharge_success").observe(this, new jc7(this) { // from class: r47
            public final /* synthetic */ NewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i3 = i2;
                NewRechargeDialog newRechargeDialog = this.b;
                switch (i3) {
                    case 0:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = newRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                    case 1:
                        newRechargeDialog.M();
                        break;
                    case 2:
                        newRechargeDialog.M();
                        break;
                    case 3:
                        newRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 4:
                        if (newRechargeDialog.A().l1.getPay_mode() == 4 || newRechargeDialog.A().l1.getPay_mode() == 5) {
                            newRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) newRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) newRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            newRechargeDialog.F();
                            newRechargeDialog.O();
                            bv7 bv7Var3 = (bv7) newRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                newRechargeDialog.K(maxHeightRecyclerView);
                            }
                            newRechargeDialog.J("show");
                            if (newRechargeDialog.A().l1.getUiStyle() == 3) {
                                newRechargeDialog.J("jump_store_bth_show");
                            }
                        }
                        break;
                    default:
                        try {
                            List list = obj instanceof List ? (List) obj : null;
                            if (list != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (obj3 instanceof VipSkuDetail) {
                                        arrayList.add(obj3);
                                    }
                                }
                                zy5 zy5Var = zy5.a;
                                zy5.a.f("reelshort", "christmas vip,size==>" + arrayList.size() + " list==>" + arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                List<VipSkuDetail> vip_list = newRechargeDialog.A().l1.getVip_list();
                                if (vip_list != null) {
                                    for (VipSkuDetail vipSkuDetail : vip_list) {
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
                                        } while (((VipSkuDetail) obj2).getVip_type() != vipSkuDetail.getVip_type());
                                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj2;
                                        if (vipSkuDetail2 != null) {
                                            BigDecimal realPayPrice = vipSkuDetail2.getRealPayPrice();
                                            BigDecimal realPayPrice2 = vipSkuDetail.getRealPayPrice();
                                            zy5 zy5Var2 = zy5.a;
                                            zy5.a.f("reelshort", "christmas vip,price==>" + realPayPrice + " curPrice==>" + realPayPrice2);
                                            if ((realPayPrice != null ? realPayPrice.compareTo(realPayPrice2) : 0) <= 0) {
                                                vipSkuDetail2.setPriceChangeAnimate(true);
                                                arrayList2.add(vipSkuDetail2);
                                            } else {
                                                arrayList2.add(vipSkuDetail);
                                            }
                                        } else {
                                            arrayList2.add(vipSkuDetail);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    newRechargeDialog.A().l1.setVip_list(arrayList2);
                                    newRechargeDialog.O();
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_PAYPAL_PAY_SUCCESS_NOT_CALLBACK, Pair.class).observe(this, new jc7(this) { // from class: r47
            public final /* synthetic */ NewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i4 = i3;
                NewRechargeDialog newRechargeDialog = this.b;
                switch (i4) {
                    case 0:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = newRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                    case 1:
                        newRechargeDialog.M();
                        break;
                    case 2:
                        newRechargeDialog.M();
                        break;
                    case 3:
                        newRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 4:
                        if (newRechargeDialog.A().l1.getPay_mode() == 4 || newRechargeDialog.A().l1.getPay_mode() == 5) {
                            newRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) newRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) newRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            newRechargeDialog.F();
                            newRechargeDialog.O();
                            bv7 bv7Var3 = (bv7) newRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                newRechargeDialog.K(maxHeightRecyclerView);
                            }
                            newRechargeDialog.J("show");
                            if (newRechargeDialog.A().l1.getUiStyle() == 3) {
                                newRechargeDialog.J("jump_store_bth_show");
                            }
                        }
                        break;
                    default:
                        try {
                            List list = obj instanceof List ? (List) obj : null;
                            if (list != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (obj3 instanceof VipSkuDetail) {
                                        arrayList.add(obj3);
                                    }
                                }
                                zy5 zy5Var = zy5.a;
                                zy5.a.f("reelshort", "christmas vip,size==>" + arrayList.size() + " list==>" + arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                List<VipSkuDetail> vip_list = newRechargeDialog.A().l1.getVip_list();
                                if (vip_list != null) {
                                    for (VipSkuDetail vipSkuDetail : vip_list) {
                                        int size = arrayList.size();
                                        int i5 = 0;
                                        do {
                                            if (i5 >= size) {
                                                obj2 = null;
                                                break;
                                            } else {
                                                obj2 = arrayList.get(i5);
                                                i5++;
                                            }
                                        } while (((VipSkuDetail) obj2).getVip_type() != vipSkuDetail.getVip_type());
                                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj2;
                                        if (vipSkuDetail2 != null) {
                                            BigDecimal realPayPrice = vipSkuDetail2.getRealPayPrice();
                                            BigDecimal realPayPrice2 = vipSkuDetail.getRealPayPrice();
                                            zy5 zy5Var2 = zy5.a;
                                            zy5.a.f("reelshort", "christmas vip,price==>" + realPayPrice + " curPrice==>" + realPayPrice2);
                                            if ((realPayPrice != null ? realPayPrice.compareTo(realPayPrice2) : 0) <= 0) {
                                                vipSkuDetail2.setPriceChangeAnimate(true);
                                                arrayList2.add(vipSkuDetail2);
                                            } else {
                                                arrayList2.add(vipSkuDetail);
                                            }
                                        } else {
                                            arrayList2.add(vipSkuDetail);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    newRechargeDialog.A().l1.setVip_list(arrayList2);
                                    newRechargeDialog.O();
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        LiveEventBus.get(EventBusConfigKt.EVENT_NEW_BATCH_UNLOCK_SUCCESS, Boolean.TYPE).observe(this, new jc7(this) { // from class: r47
            public final /* synthetic */ NewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i5 = i4;
                NewRechargeDialog newRechargeDialog = this.b;
                switch (i5) {
                    case 0:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = newRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                    case 1:
                        newRechargeDialog.M();
                        break;
                    case 2:
                        newRechargeDialog.M();
                        break;
                    case 3:
                        newRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 4:
                        if (newRechargeDialog.A().l1.getPay_mode() == 4 || newRechargeDialog.A().l1.getPay_mode() == 5) {
                            newRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) newRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) newRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            newRechargeDialog.F();
                            newRechargeDialog.O();
                            bv7 bv7Var3 = (bv7) newRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                newRechargeDialog.K(maxHeightRecyclerView);
                            }
                            newRechargeDialog.J("show");
                            if (newRechargeDialog.A().l1.getUiStyle() == 3) {
                                newRechargeDialog.J("jump_store_bth_show");
                            }
                        }
                        break;
                    default:
                        try {
                            List list = obj instanceof List ? (List) obj : null;
                            if (list != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (obj3 instanceof VipSkuDetail) {
                                        arrayList.add(obj3);
                                    }
                                }
                                zy5 zy5Var = zy5.a;
                                zy5.a.f("reelshort", "christmas vip,size==>" + arrayList.size() + " list==>" + arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                List<VipSkuDetail> vip_list = newRechargeDialog.A().l1.getVip_list();
                                if (vip_list != null) {
                                    for (VipSkuDetail vipSkuDetail : vip_list) {
                                        int size = arrayList.size();
                                        int i6 = 0;
                                        do {
                                            if (i6 >= size) {
                                                obj2 = null;
                                                break;
                                            } else {
                                                obj2 = arrayList.get(i6);
                                                i6++;
                                            }
                                        } while (((VipSkuDetail) obj2).getVip_type() != vipSkuDetail.getVip_type());
                                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj2;
                                        if (vipSkuDetail2 != null) {
                                            BigDecimal realPayPrice = vipSkuDetail2.getRealPayPrice();
                                            BigDecimal realPayPrice2 = vipSkuDetail.getRealPayPrice();
                                            zy5 zy5Var2 = zy5.a;
                                            zy5.a.f("reelshort", "christmas vip,price==>" + realPayPrice + " curPrice==>" + realPayPrice2);
                                            if ((realPayPrice != null ? realPayPrice.compareTo(realPayPrice2) : 0) <= 0) {
                                                vipSkuDetail2.setPriceChangeAnimate(true);
                                                arrayList2.add(vipSkuDetail2);
                                            } else {
                                                arrayList2.add(vipSkuDetail);
                                            }
                                        } else {
                                            arrayList2.add(vipSkuDetail);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    newRechargeDialog.A().l1.setVip_list(arrayList2);
                                    newRechargeDialog.O();
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        });
        final int i5 = 4;
        LiveEventBus.get("update_sku_list", String.class).observe(this, new jc7(this) { // from class: r47
            public final /* synthetic */ NewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i6 = i5;
                NewRechargeDialog newRechargeDialog = this.b;
                switch (i6) {
                    case 0:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = newRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                    case 1:
                        newRechargeDialog.M();
                        break;
                    case 2:
                        newRechargeDialog.M();
                        break;
                    case 3:
                        newRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 4:
                        if (newRechargeDialog.A().l1.getPay_mode() == 4 || newRechargeDialog.A().l1.getPay_mode() == 5) {
                            newRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) newRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) newRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            newRechargeDialog.F();
                            newRechargeDialog.O();
                            bv7 bv7Var3 = (bv7) newRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                newRechargeDialog.K(maxHeightRecyclerView);
                            }
                            newRechargeDialog.J("show");
                            if (newRechargeDialog.A().l1.getUiStyle() == 3) {
                                newRechargeDialog.J("jump_store_bth_show");
                            }
                        }
                        break;
                    default:
                        try {
                            List list = obj instanceof List ? (List) obj : null;
                            if (list != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (obj3 instanceof VipSkuDetail) {
                                        arrayList.add(obj3);
                                    }
                                }
                                zy5 zy5Var = zy5.a;
                                zy5.a.f("reelshort", "christmas vip,size==>" + arrayList.size() + " list==>" + arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                List<VipSkuDetail> vip_list = newRechargeDialog.A().l1.getVip_list();
                                if (vip_list != null) {
                                    for (VipSkuDetail vipSkuDetail : vip_list) {
                                        int size = arrayList.size();
                                        int i7 = 0;
                                        do {
                                            if (i7 >= size) {
                                                obj2 = null;
                                                break;
                                            } else {
                                                obj2 = arrayList.get(i7);
                                                i7++;
                                            }
                                        } while (((VipSkuDetail) obj2).getVip_type() != vipSkuDetail.getVip_type());
                                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj2;
                                        if (vipSkuDetail2 != null) {
                                            BigDecimal realPayPrice = vipSkuDetail2.getRealPayPrice();
                                            BigDecimal realPayPrice2 = vipSkuDetail.getRealPayPrice();
                                            zy5 zy5Var2 = zy5.a;
                                            zy5.a.f("reelshort", "christmas vip,price==>" + realPayPrice + " curPrice==>" + realPayPrice2);
                                            if ((realPayPrice != null ? realPayPrice.compareTo(realPayPrice2) : 0) <= 0) {
                                                vipSkuDetail2.setPriceChangeAnimate(true);
                                                arrayList2.add(vipSkuDetail2);
                                            } else {
                                                arrayList2.add(vipSkuDetail);
                                            }
                                        } else {
                                            arrayList2.add(vipSkuDetail);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    newRechargeDialog.A().l1.setVip_list(arrayList2);
                                    newRechargeDialog.O();
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        });
        final int i6 = 5;
        LiveEventBus.get(EventBusConfigKt.EVENT_CHRISTMAS_VIP_SUB_SKU).observe(this, new jc7(this) { // from class: r47
            public final /* synthetic */ NewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i7 = i6;
                NewRechargeDialog newRechargeDialog = this.b;
                switch (i7) {
                    case 0:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = newRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                    case 1:
                        newRechargeDialog.M();
                        break;
                    case 2:
                        newRechargeDialog.M();
                        break;
                    case 3:
                        newRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 4:
                        if (newRechargeDialog.A().l1.getPay_mode() == 4 || newRechargeDialog.A().l1.getPay_mode() == 5) {
                            newRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) newRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) newRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            newRechargeDialog.F();
                            newRechargeDialog.O();
                            bv7 bv7Var3 = (bv7) newRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                newRechargeDialog.K(maxHeightRecyclerView);
                            }
                            newRechargeDialog.J("show");
                            if (newRechargeDialog.A().l1.getUiStyle() == 3) {
                                newRechargeDialog.J("jump_store_bth_show");
                            }
                        }
                        break;
                    default:
                        try {
                            List list = obj instanceof List ? (List) obj : null;
                            if (list != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (obj3 instanceof VipSkuDetail) {
                                        arrayList.add(obj3);
                                    }
                                }
                                zy5 zy5Var = zy5.a;
                                zy5.a.f("reelshort", "christmas vip,size==>" + arrayList.size() + " list==>" + arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                List<VipSkuDetail> vip_list = newRechargeDialog.A().l1.getVip_list();
                                if (vip_list != null) {
                                    for (VipSkuDetail vipSkuDetail : vip_list) {
                                        int size = arrayList.size();
                                        int i8 = 0;
                                        do {
                                            if (i8 >= size) {
                                                obj2 = null;
                                                break;
                                            } else {
                                                obj2 = arrayList.get(i8);
                                                i8++;
                                            }
                                        } while (((VipSkuDetail) obj2).getVip_type() != vipSkuDetail.getVip_type());
                                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj2;
                                        if (vipSkuDetail2 != null) {
                                            BigDecimal realPayPrice = vipSkuDetail2.getRealPayPrice();
                                            BigDecimal realPayPrice2 = vipSkuDetail.getRealPayPrice();
                                            zy5 zy5Var2 = zy5.a;
                                            zy5.a.f("reelshort", "christmas vip,price==>" + realPayPrice + " curPrice==>" + realPayPrice2);
                                            if ((realPayPrice != null ? realPayPrice.compareTo(realPayPrice2) : 0) <= 0) {
                                                vipSkuDetail2.setPriceChangeAnimate(true);
                                                arrayList2.add(vipSkuDetail2);
                                            } else {
                                                arrayList2.add(vipSkuDetail);
                                            }
                                        } else {
                                            arrayList2.add(vipSkuDetail);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    newRechargeDialog.A().l1.setVip_list(arrayList2);
                                    newRechargeDialog.O();
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        });
        Observable<Object> observable = LiveEventBus.get("refresh_ad_num");
        Context context = getContext();
        context.getClass();
        final int i7 = 0;
        observable.observe((AppCompatActivity) context, new jc7(this) { // from class: r47
            public final /* synthetic */ NewRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                MaxHeightRecyclerView maxHeightRecyclerView;
                LoadFailView loadFailView;
                bv7 bv7Var;
                LoadFailView loadFailView2;
                int i8 = i7;
                NewRechargeDialog newRechargeDialog = this.b;
                switch (i8) {
                    case 0:
                        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = newRechargeDialog.o;
                        if (observableListMultiTypeAdapter != null) {
                            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItemCount(), 1);
                        }
                        break;
                    case 1:
                        newRechargeDialog.M();
                        break;
                    case 2:
                        newRechargeDialog.M();
                        break;
                    case 3:
                        newRechargeDialog.dismissAllowingStateLoss();
                        break;
                    case 4:
                        if (newRechargeDialog.A().l1.getPay_mode() == 4 || newRechargeDialog.A().l1.getPay_mode() == 5) {
                            newRechargeDialog.dismissAllowingStateLoss();
                        } else {
                            bv7 bv7Var2 = (bv7) newRechargeDialog.c;
                            if (bv7Var2 != null && (loadFailView = bv7Var2.s) != null && goa.k(loadFailView) && (bv7Var = (bv7) newRechargeDialog.c) != null && (loadFailView2 = bv7Var.s) != null) {
                                loadFailView2.f();
                            }
                            newRechargeDialog.F();
                            newRechargeDialog.O();
                            bv7 bv7Var3 = (bv7) newRechargeDialog.c;
                            if (bv7Var3 != null && (maxHeightRecyclerView = bv7Var3.A) != null) {
                                newRechargeDialog.K(maxHeightRecyclerView);
                            }
                            newRechargeDialog.J("show");
                            if (newRechargeDialog.A().l1.getUiStyle() == 3) {
                                newRechargeDialog.J("jump_store_bth_show");
                            }
                        }
                        break;
                    default:
                        try {
                            List list = obj instanceof List ? (List) obj : null;
                            if (list != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (obj3 instanceof VipSkuDetail) {
                                        arrayList.add(obj3);
                                    }
                                }
                                zy5 zy5Var = zy5.a;
                                zy5.a.f("reelshort", "christmas vip,size==>" + arrayList.size() + " list==>" + arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                List<VipSkuDetail> vip_list = newRechargeDialog.A().l1.getVip_list();
                                if (vip_list != null) {
                                    for (VipSkuDetail vipSkuDetail : vip_list) {
                                        int size = arrayList.size();
                                        int i9 = 0;
                                        do {
                                            if (i9 >= size) {
                                                obj2 = null;
                                                break;
                                            } else {
                                                obj2 = arrayList.get(i9);
                                                i9++;
                                            }
                                        } while (((VipSkuDetail) obj2).getVip_type() != vipSkuDetail.getVip_type());
                                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj2;
                                        if (vipSkuDetail2 != null) {
                                            BigDecimal realPayPrice = vipSkuDetail2.getRealPayPrice();
                                            BigDecimal realPayPrice2 = vipSkuDetail.getRealPayPrice();
                                            zy5 zy5Var2 = zy5.a;
                                            zy5.a.f("reelshort", "christmas vip,price==>" + realPayPrice + " curPrice==>" + realPayPrice2);
                                            if ((realPayPrice != null ? realPayPrice.compareTo(realPayPrice2) : 0) <= 0) {
                                                vipSkuDetail2.setPriceChangeAnimate(true);
                                                arrayList2.add(vipSkuDetail2);
                                            } else {
                                                arrayList2.add(vipSkuDetail);
                                            }
                                        } else {
                                            arrayList2.add(vipSkuDetail);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    newRechargeDialog.A().l1.setVip_list(arrayList2);
                                    newRechargeDialog.O();
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        String book_id;
        String chapter_id;
        Window window;
        WindowManager.LayoutParams attributes;
        String t_book_id;
        ReportBean reportBean = new ReportBean();
        EpisodeEntity episodeEntity = A().F;
        String str = "";
        if (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) {
            book_id = "";
        }
        reportBean.setBookId(book_id);
        EpisodeEntity episodeEntity2 = A().F;
        if (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
            chapter_id = "";
        }
        reportBean.setChapterId(chapter_id);
        EpisodeEntity episodeEntity3 = A().F;
        reportBean.setChapterOrderId(episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : 0);
        EpisodeEntity episodeEntity4 = A().F;
        if (episodeEntity4 != null && (t_book_id = episodeEntity4.getT_book_id()) != null) {
            str = t_book_id;
        }
        reportBean.setTBookId(str);
        reportBean.setPlayTraceId(A().R0);
        reportBean.setTraceId(this.f2213h);
        reportBean.setReportInfo(A().x1);
        reportBean.setPageName("player");
        reportBean.setSceneName("chap_play_scene");
        reportBean.setOrderSrc(B());
        reportBean.setPopPosition(PopPosition.FAST_PAY.getValue());
        reportBean.setUnlockFlow(Integer.valueOf(A().l1.getUnlock_flow()));
        reportBean.setPayMode(Integer.valueOf(A().l1.getPay_mode()));
        reportBean.setQuickBuy(1);
        reportBean.setUiStyle(A().l1.getUiStyle());
        this.q = reportBean;
        rv.Y(this, new t47(this, 4));
        Bundle arguments = getArguments();
        Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("need_show_background", true)) : null;
        v(false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = Intrinsics.b(boolValueOf, Boolean.TRUE) ? 0.65f : 0.0f;
        }
        HashMap map = nk2.a;
        com.newleaf.app.android.victor.common.b bVarA = nk2.a(TabType.PAYWALL);
        qr5 lifecycle = getLifecycle();
        lifecycle.getClass();
        bVarA.j(lifecycle, null, null);
        EpisodeEntity episodeEntity5 = A().F;
        if (episodeEntity5 != null) {
            this.f2213h = ji1.r();
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String strB = B();
            String str2 = this.f2213h;
            String book_id2 = episodeEntity5.getBook_id();
            String chapter_id2 = episodeEntity5.getChapter_id();
            Integer numValueOf = Integer.valueOf(episodeEntity5.getSerial_number());
            String t_book_id2 = episodeEntity5.getT_book_id();
            String str3 = A().R0;
            String str4 = A().x1;
            FragmentActivity activity = getActivity();
            com.newleaf.app.android.victor.report.kissreport.c.F(cVar, TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, "chap_play_scene", "player", strB, "", "", "", "", 0, str2, book_id2, chapter_id2, numValueOf, t_book_id2, 1000, str3, null, null, str4, null, Integer.valueOf(activity != null ? u8b.e(activity) : 0), null, null, null, Integer.valueOf(A().l1.getPay_mode()), null, null, 0, null, null, null, -18153472);
        }
        P();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.player_charge_new_layout;
    }

    public final void z(LinearLayoutManager linearLayoutManager, List list, ArrayList arrayList) {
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
                HashSet hashSet = this.s;
                if (!hashSet.contains(numValueOf) && (report = skuDetail.getReport()) != null && report.length() != 0) {
                    hashSet.add(Integer.valueOf(skuDetail.getGid()));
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
}
