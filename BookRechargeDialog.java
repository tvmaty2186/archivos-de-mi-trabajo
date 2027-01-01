package com.crazymaple.reelshort.common.pay;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.newunlock.NewVipListView;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.aa5;
import defpackage.ac0;
import defpackage.bbb;
import defpackage.bv7;
import defpackage.cd1;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.f0;
import defpackage.goa;
import defpackage.gua;
import defpackage.im0;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.pa5;
import defpackage.pp0;
import defpackage.qa5;
import defpackage.qp0;
import defpackage.rl9;
import defpackage.rp0;
import defpackage.rv;
import defpackage.te6;
import defpackage.tp0;
import defpackage.u8b;
import defpackage.v10;
import defpackage.wq8;
import defpackage.xc0;
import defpackage.xp0;
import defpackage.xw5;
import defpackage.z4;
import defpackage.z69;
import defpackage.zab;
import defpackage.zb0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/reelshort/common/pay/BookRechargeDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lbv7;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookRechargeDialog extends BaseBottomDialog<bv7> {
    public final zab k;
    public final zab l;
    public Function1 m;
    public boolean o;
    public ObservableListMultiTypeAdapter p;
    public SkuDetail q;
    public ReportBean u;
    public final Lazy v;
    public final Lazy w;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f812h = kotlin.a.b(new rp0(this, 6));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f813i = "";
    public final ObservableArrayList j = new ObservableArrayList();
    public int n = 11;
    public final ArrayList r = new ArrayList();
    public final Lazy s = kotlin.a.b(new rp0(this, 7));
    public final boolean t = true;

    public BookRechargeDialog() {
        final Function0 function0 = null;
        this.k = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.common.pay.BookRechargeDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.common.pay.BookRechargeDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.common.pay.BookRechargeDialog$special$$inlined$activityViewModels$default$2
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
        this.l = new zab(wq8.a(com.crazymaple.reelshort.novel.read.activity.c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.common.pay.BookRechargeDialog$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.common.pay.BookRechargeDialog$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.common.pay.BookRechargeDialog$special$$inlined$activityViewModels$default$5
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
        this.v = kotlin.a.b(new xc0(10));
        this.w = kotlin.a.b(new rp0(this, 8));
    }

    public static final void y(BookRechargeDialog bookRechargeDialog) {
        SkuDetail skuDetail = bookRechargeDialog.q;
        if (skuDetail != null && skuDetail.needShowToast()) {
            com.newleaf.app.android.victor.common.a.h(skuDetail.getCoins(), bookRechargeDialog.requireActivity(), skuDetail.getBonus());
        }
        if (bookRechargeDialog.isResumed()) {
            bookRechargeDialog.M();
        }
    }

    public final BookChapterEntity A() {
        return C().k();
    }

    public final xw5 B() {
        return (xw5) this.f812h.getValue();
    }

    public final com.crazymaple.reelshort.common.base.a C() {
        return I() ? (com.crazymaple.reelshort.novel.read.activity.c) this.l.getValue() : (c) this.k.getValue();
    }

    public final String D() {
        return I() ? "novel_reader" : "comic_reader";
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
        } while (!(obj instanceof zb0));
        if (obj != null) {
            List list = ((zb0) obj).a;
            if (!list.isEmpty()) {
                c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(observableArrayList.indexOf(obj));
                if (c0VarFindViewHolderForAdapterPosition instanceof QuickMultiTypeViewHolder2.Holder) {
                    QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition;
                    if (holder.getDataBinding() instanceof aa5) {
                        B dataBinding = holder.getDataBinding();
                        dataBinding.getClass();
                        RecyclerView recyclerView2 = ((aa5) dataBinding).s;
                        if (recyclerView2.getLayoutManager() instanceof LinearLayoutManager) {
                            v layoutManager = recyclerView2.getLayoutManager();
                            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                            if (linearLayoutManager != null) {
                                z(linearLayoutManager, list, arrayList);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ArrayList F(RecyclerView recyclerView) {
        c0 c0VarFindViewHolderForAdapterPosition;
        View view;
        RecyclerView recyclerView2;
        List<Object> items;
        ArrayList arrayList = new ArrayList();
        boolean zI = I();
        Object obj = null;
        int i2 = 0;
        ObservableArrayList observableArrayList = this.j;
        if (zI) {
            int size = observableArrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    i2 = -1;
                    break;
                }
                T t = observableArrayList.get(i3);
                i3++;
                if (t instanceof StoreVipOption) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0 && (c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2)) != null && (view = c0VarFindViewHolderForAdapterPosition.itemView) != null && (recyclerView2 = (RecyclerView) view.findViewById(R.id.vip_view)) != null) {
                v layoutManager = recyclerView2.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    q adapter = recyclerView2.getAdapter();
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                    if (observableListMultiTypeAdapter != null && (items = observableListMultiTypeAdapter.getItems()) != null) {
                        z(linearLayoutManager, items, arrayList);
                        return arrayList;
                    }
                }
            }
        } else {
            int size2 = observableArrayList.size();
            while (i2 < size2) {
                Object obj2 = observableArrayList.get(i2);
                i2++;
                if (obj2 instanceof StoreVipOption) {
                    obj = obj2;
                    break;
                }
            }
            if (obj != null) {
                StoreVipOption storeVipOption = (StoreVipOption) obj;
                if (!storeVipOption.getVipList().isEmpty()) {
                    c0 c0VarFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(observableArrayList.indexOf(obj));
                    if (C().D.getUiStyle() == 1) {
                        if (c0VarFindViewHolderForAdapterPosition2 instanceof QuickMultiTypeViewHolder2.Holder) {
                            QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition2;
                            if (holder.getDataBinding() instanceof qa5) {
                                B dataBinding = holder.getDataBinding();
                                dataBinding.getClass();
                                VipListViewV2 vipListViewV2 = ((qa5) dataBinding).u;
                                if (vipListViewV2.getLayoutManager() instanceof LinearLayoutManager) {
                                    v layoutManager2 = vipListViewV2.getLayoutManager();
                                    layoutManager2.getClass();
                                    z((LinearLayoutManager) layoutManager2, storeVipOption.getVipList(), arrayList);
                                    return arrayList;
                                }
                            }
                        }
                    } else if (c0VarFindViewHolderForAdapterPosition2 instanceof QuickMultiTypeViewHolder2.Holder) {
                        QuickMultiTypeViewHolder2.Holder holder2 = (QuickMultiTypeViewHolder2.Holder) c0VarFindViewHolderForAdapterPosition2;
                        if (holder2.getDataBinding() instanceof pa5) {
                            B dataBinding2 = holder2.getDataBinding();
                            dataBinding2.getClass();
                            NewVipListView newVipListView = ((pa5) dataBinding2).t;
                            if (newVipListView.getLayoutManager() instanceof LinearLayoutManager) {
                                v layoutManager3 = newVipListView.getLayoutManager();
                                layoutManager3.getClass();
                                z((LinearLayoutManager) layoutManager3, storeVipOption.getVipList(), arrayList);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void H() {
        bv7 bv7Var = (bv7) this.c;
        if (bv7Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = bv7Var.A;
            if (maxHeightRecyclerView.getItemDecorationCount() == 0) {
                Lazy lazy = this.v;
                u8b.b((rl9) lazy.getValue());
                maxHeightRecyclerView.addItemDecoration((rl9) lazy.getValue());
            }
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.j);
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            String fastPayTitle = C().D.getFastPayTitle();
            String str = fastPayTitle == null ? "" : fastPayTitle;
            String balanceTitle = C().D.getUnlockPanel().getBalanceTitle();
            String str2 = balanceTitle == null ? "" : balanceTitle;
            String balanceSubTitle = C().D.getUnlockPanel().getBalanceSubTitle();
            String str3 = balanceSubTitle == null ? "" : balanceSubTitle;
            String vipOffDiscountText = C().D.getVipOffDiscountText();
            observableListMultiTypeAdapter.register(ac0.class, (ItemViewDelegate) new gua(viewLifecycleOwner, vipOffDiscountText == null ? "" : vipOffDiscountText, str, str2, str3, new rp0(this, 9)));
            ds5 viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            String iapTitle = C().D.getIapTitle();
            String str4 = iapTitle == null ? "" : iapTitle;
            String iapSubTitle = C().D.getIapSubTitle();
            String str5 = iapSubTitle == null ? "" : iapSubTitle;
            String iapViewAll = C().D.getIapViewAll();
            int iapFoldLimit = C().D.getIapFoldLimit();
            int i2 = 0;
            observableListMultiTypeAdapter.register(zb0.class, (ItemViewDelegate) new xp0(viewLifecycleOwner2, new rp0(this, 1), new qp0(this, bv7Var, 0), new rp0(this, 0), new pp0(this, 1), I(), iapViewAll, new qp0(this, bv7Var, 1), iapFoldLimit, str4, str5));
            observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(getViewLifecycleOwner(), null, null, null, this.u, 0, new pp0(this, 2), 190));
            ds5 viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) ll4.N(viewLifecycleOwner3, "chap_play_scene", D(), PopPosition.FAST_PAY.getValue(), C().D.getVipTitle(), C().D.getPay_mode(), "chap_fast_pay_v3", C().D.getVipSubTitle(), C().D.getVipPromoSubTitle(), C().D.getUiStyle(), I() ? C().D.getVipFoldLimit() : 0, new qp0(this, bv7Var, 2), new rp0(this, 2), null, new qp0(this, bv7Var, 3), new pp0(this, i2), 16384));
            ds5 viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) ll4.L(viewLifecycleOwner4));
            ds5 viewLifecycleOwner5 = getViewLifecycleOwner();
            viewLifecycleOwner5.getClass();
            observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) ll4.F(viewLifecycleOwner5));
            this.p = observableListMultiTypeAdapter;
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            maxHeightRecyclerView.setAdapter(this.p);
            maxHeightRecyclerView.addOnScrollListener(new tp0(i2, this, bv7Var));
            String fastPayTitle2 = C().D.getFastPayTitle();
            bv7Var.L.setText(fastPayTitle2 != null ? fastPayTitle2 : "");
            bv7 bv7Var2 = (bv7) this.c;
            if (bv7Var2 != null) {
                Group group = bv7Var2.u;
                group.getClass();
                group.setVisibility(8);
            }
        }
        P();
    }

    public final boolean I() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    public final boolean J() {
        List<Integer> module_sort;
        UnlockModelBean unlockModelBean = C().D;
        Integer num = null;
        Object obj = null;
        num = null;
        if (I() && (module_sort = unlockModelBean.getModule_sort()) != null) {
            for (Object obj2 : module_sort) {
                int iIntValue = ((Number) obj2).intValue();
                if (iIntValue == 1 || iIntValue == 2) {
                    obj = obj2;
                    break;
                }
            }
            num = (Integer) obj;
        }
        if (num != null) {
            if (num.intValue() != 2) {
                return false;
            }
        } else if (unlockModelBean.getIapVipSort() != 2) {
            return false;
        }
        return true;
    }

    public final void K(String str) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", D());
        BookChapterEntity bookChapterEntityA = A();
        linkedHashMapN.put("_story_id", bookChapterEntityA != null ? bookChapterEntityA.getBook_id() : null);
        BookChapterEntity bookChapterEntityA2 = A();
        linkedHashMapN.put("_chap_id", bookChapterEntityA2 != null ? bookChapterEntityA2.getChapter_id() : null);
        BookChapterEntity bookChapterEntityA3 = A();
        linkedHashMapN.put("_chap_order_id", bookChapterEntityA3 != null ? Integer.valueOf(bookChapterEntityA3.getSequence()) : null);
        BookChapterEntity bookChapterEntityA4 = A();
        linkedHashMapN.put("t_book_id", bookChapterEntityA4 != null ? bookChapterEntityA4.getT_book_id() : null);
        linkedHashMapN.put("play_trace_id", C().l);
        lt8.a.I("m_custom_event", "chap_fast_pay_v3_click", linkedHashMapN);
    }

    public final void L(RecyclerView recyclerView) {
        ArrayList arrayList = new ArrayList();
        if (J()) {
            arrayList.addAll(F(recyclerView));
            arrayList.addAll(E(recyclerView));
        } else {
            arrayList.addAll(E(recyclerView));
            arrayList.addAll(F(recyclerView));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        com.newleaf.app.android.victor.report.kissreport.c.x0(lt8.a, "chap_play_scene", D(), arrayList, PopPosition.FAST_PAY.getValue(), Integer.valueOf(C().D.getPay_mode()), "chap_fast_pay_v3", 128);
    }

    public final void M() {
        LiveEventBus.get("recharge_success").post("");
        BookChapterEntity bookChapterEntityA = A();
        if (bookChapterEntityA != null) {
            if (this.n == 13) {
                C().B(bookChapterEntityA.getChapter_id(), bookChapterEntityA.getUnlock_coins(), UnlockMethod.VIP);
            } else {
                C().B(bookChapterEntityA.getChapter_id(), bookChapterEntityA.getUnlock_coins(), UnlockMethod.COINS);
            }
        }
    }

    public final void O() {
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

    public final void P() {
        ArrayList arrayList;
        ArrayList arrayList2;
        LoadFailView loadFailView;
        UnlockModelBean unlockModelBean = C().D;
        ArrayList arrayList3 = new ArrayList();
        BookChapterEntity bookChapterEntityA = A();
        int unlock_coins = bookChapterEntityA != null ? bookChapterEntityA.getUnlock_coins() : 0;
        BookChapterEntity bookChapterEntityA2 = A();
        arrayList3.add(new ac0(unlock_coins, I() ? 4 : 3, Integer.valueOf(bookChapterEntityA2 != null ? bookChapterEntityA2.getOriginal_unlock_coins() : 0)));
        List<SkuDetail> fast_pay_list = unlockModelBean.getFast_pay_list();
        int defaultTab = C().D.getDefaultTab();
        List<VipSkuDetail> vip_list = C().D.getVip_list();
        StoreVipOption storeVipOption = null;
        if (vip_list != null) {
            arrayList = new ArrayList();
            for (Object obj : vip_list) {
                if (((VipSkuDetail) obj).getRecharge_show_subscribe()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        List<VipSkuDetail> adVipList = C().D.getAdVipList();
        if (adVipList != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : adVipList) {
                if (((VipSkuDetail) obj2).getRecharge_show_subscribe()) {
                    arrayList4.add(obj2);
                }
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        List<SkuDetail> list = fast_pay_list;
        if (list.isEmpty() && ((arrayList == null || !(!arrayList.isEmpty())) && (arrayList2 == null || !(!arrayList2.isEmpty())))) {
            bv7 bv7Var = (bv7) this.c;
            if (bv7Var == null || (loadFailView = bv7Var.s) == null) {
                return;
            }
            loadFailView.j(true);
            return;
        }
        if ((arrayList != null && !arrayList.isEmpty()) || (arrayList2 != null && !arrayList2.isEmpty())) {
            ArrayList arrayList5 = arrayList;
            String vipBenefitTitle = unlockModelBean.getVipBenefitTitle();
            List list2 = arrayList5;
            String adVipBenefitTitle = unlockModelBean.getAdVipBenefitTitle();
            if (list2 == null) {
                list2 = EmptyList.INSTANCE;
            }
            storeVipOption = new StoreVipOption(defaultTab, vipBenefitTitle, adVipBenefitTitle, list2, arrayList2);
        }
        if (J()) {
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
        ObservableArrayList observableArrayList = this.j;
        observableArrayList.setNewData(arrayList3);
        String store_tips = unlockModelBean.getStore_tips();
        if (store_tips == null || store_tips.length() == 0) {
            return;
        }
        observableArrayList.add(unlockModelBean.getStore_tips());
    }

    public final void Q() {
        MaxHeightRecyclerView maxHeightRecyclerView;
        MaxHeightRecyclerView maxHeightRecyclerView2;
        LoadFailView loadFailView;
        ImageView imageView;
        MaxHeightRecyclerView maxHeightRecyclerView3;
        Window window;
        bv7 bv7Var;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        FrameLayout frameLayout;
        H();
        FragmentActivity activity = getActivity();
        if (activity == null || !u8b.m(activity)) {
            bv7 bv7Var2 = (bv7) this.c;
            if (bv7Var2 != null && (maxHeightRecyclerView = bv7Var2.A) != null) {
                maxHeightRecyclerView.e(goa.e(53.0f));
            }
            m(false);
        } else {
            bv7 bv7Var3 = (bv7) this.c;
            if (bv7Var3 != null && (frameLayout = bv7Var3.B) != null) {
                jr0.L(new rp0(this, 3), frameLayout);
            }
            bv7 bv7Var4 = (bv7) this.c;
            if (bv7Var4 != null && (constraintLayout2 = bv7Var4.q) != null) {
                jr0.L(new xc0(9), constraintLayout2);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && u8b.q(activity2) && (bv7Var = (bv7) this.c) != null && (constraintLayout = bv7Var.q) != null) {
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
        bv7 bv7Var5 = (bv7) this.c;
        if (bv7Var5 != null && (maxHeightRecyclerView3 = bv7Var5.A) != null) {
            maxHeightRecyclerView3.post(new z4(this, 26));
        }
        bv7 bv7Var6 = (bv7) this.c;
        if (bv7Var6 != null && (imageView = bv7Var6.y) != null) {
            goa.n(new rp0(this, 4), imageView);
        }
        bv7 bv7Var7 = (bv7) this.c;
        if (bv7Var7 != null && (loadFailView = bv7Var7.s) != null) {
            loadFailView.setOnClickRefresh(new rp0(this, 5));
        }
        bv7 bv7Var8 = (bv7) this.c;
        if (bv7Var8 == null || (maxHeightRecyclerView2 = bv7Var8.A) == null) {
            return;
        }
        maxHeightRecyclerView2.post(new im0(2, this, maxHeightRecyclerView2));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function1 function1;
        dialogInterface.getClass();
        this.r.clear();
        if (this.t && (function1 = this.m) != null) {
            function1.invoke(Boolean.valueOf(this.o));
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
        final int i2 = 0;
        LiveEventBus.get("recharge_success").observe(this, new jc7(this) { // from class: sp0
            public final /* synthetic */ BookRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                BookRechargeDialog bookRechargeDialog = this.b;
                switch (i3) {
                    case 0:
                        bookRechargeDialog.O();
                        break;
                    default:
                        bookRechargeDialog.O();
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_PAYPAL_PAY_SUCCESS_NOT_CALLBACK, Pair.class).observe(this, new jc7(this) { // from class: sp0
            public final /* synthetic */ BookRechargeDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                BookRechargeDialog bookRechargeDialog = this.b;
                switch (i4) {
                    case 0:
                        bookRechargeDialog.O();
                        break;
                    default:
                        bookRechargeDialog.O();
                        break;
                }
            }
        });
        C().z().observe(getViewLifecycleOwner(), new f0(10, new pp0(this, 4)));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        String book_id;
        String chapter_id;
        bv7 bv7Var;
        MaxHeightRecyclerView maxHeightRecyclerView;
        String t_book_id;
        Window window;
        WindowManager.LayoutParams attributes;
        rv.Y(this, new pp0(this, 5));
        v(false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.0f;
        }
        BookChapterEntity bookChapterEntityA = A();
        if (bookChapterEntityA != null) {
            this.f813i = ji1.r();
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String strD = D();
            String str = this.f813i;
            String book_id2 = bookChapterEntityA.getBook_id();
            String chapter_id2 = bookChapterEntityA.getChapter_id();
            Integer numValueOf = Integer.valueOf(bookChapterEntityA.getSequence());
            String t_book_id2 = bookChapterEntityA.getT_book_id();
            String str2 = C().l;
            String str3 = C().k;
            FragmentActivity activity = getActivity();
            com.newleaf.app.android.victor.report.kissreport.c.F(cVar, TTEDPEventConstants.EDP_EVENT_NAME_PAY_SHOW, "chap_play_scene", strD, "chap_fast_pay_v3", "", "", "", "", 0, str, book_id2, chapter_id2, numValueOf, t_book_id2, 1000, str2, null, null, str3, null, Integer.valueOf(activity != null ? u8b.e(activity) : 0), null, null, null, null, null, null, 0, null, null, null, -1376256);
        }
        ReportBean reportBean = new ReportBean();
        BookChapterEntity bookChapterEntityA2 = A();
        String str4 = "";
        if (bookChapterEntityA2 == null || (book_id = bookChapterEntityA2.getBook_id()) == null) {
            book_id = "";
        }
        reportBean.setBookId(book_id);
        BookChapterEntity bookChapterEntityA3 = A();
        if (bookChapterEntityA3 == null || (chapter_id = bookChapterEntityA3.getChapter_id()) == null) {
            chapter_id = "";
        }
        reportBean.setChapterId(chapter_id);
        BookChapterEntity bookChapterEntityA4 = A();
        reportBean.setChapterOrderId(bookChapterEntityA4 != null ? Integer.valueOf(bookChapterEntityA4.getSequence()) : 0);
        BookChapterEntity bookChapterEntityA5 = A();
        if (bookChapterEntityA5 != null && (t_book_id = bookChapterEntityA5.getT_book_id()) != null) {
            str4 = t_book_id;
        }
        reportBean.setTBookId(str4);
        reportBean.setTraceId(this.f813i);
        reportBean.setReportInfo(C().k);
        reportBean.setPlayTraceId(C().l);
        reportBean.setPageName(D());
        reportBean.setSceneName(I() ? "main_scene" : "chap_play_scene");
        reportBean.setOrderSrc("chap_fast_pay_v3");
        reportBean.setPopPosition(PopPosition.FAST_PAY.getValue());
        reportBean.setUnlockFlow(Integer.valueOf(C().D.getUnlock_flow()));
        reportBean.setPayMode(Integer.valueOf(C().D.getPay_mode()));
        reportBean.setQuickBuy(1);
        this.u = reportBean;
        Q();
        if (Build.VERSION.SDK_INT <= 27 && (bv7Var = (bv7) this.c) != null && (maxHeightRecyclerView = bv7Var.A) != null) {
            maxHeightRecyclerView.addOnChildAttachStateChangeListener(new a(maxHeightRecyclerView, this, maxHeightRecyclerView));
        }
        C().I = true;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.player_charge_new_layout;
    }

    public final void z(LinearLayoutManager linearLayoutManager, List list, ArrayList arrayList) {
        String report;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null && viewFindViewByPosition.getTag(R.id.key_is_more) == null && viewFindViewByPosition.getGlobalVisibleRect(new Rect())) {
                Object objR = CollectionsKt.R(iFindFirstVisibleItemPosition, list);
                SkuDetail skuDetail = objR instanceof SkuDetail ? (SkuDetail) objR : null;
                if (skuDetail != null) {
                    String str = skuDetail.getGid() + skuDetail.getProduct_id();
                    ArrayList arrayList2 = this.r;
                    if (!arrayList2.contains(str) && (report = skuDetail.getReport()) != null && report.length() != 0) {
                        arrayList2.add(skuDetail.getGid() + skuDetail.getProduct_id());
                        String report2 = skuDetail.getReport();
                        report2.getClass();
                        arrayList.add(report2);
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
}
