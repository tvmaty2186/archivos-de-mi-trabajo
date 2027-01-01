package com.crazymaple.reelshort.novel.catalog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.common.catalogmanager.b;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RefreshFooterViewV2;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import com.newleaf.app.android.victor.view.SmartRefreshLayoutV2;
import defpackage.bbb;
import defpackage.bl2;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.ee1;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.goa;
import defpackage.if1;
import defpackage.ji1;
import defpackage.ke1;
import defpackage.l97;
import defpackage.lb0;
import defpackage.m97;
import defpackage.n97;
import defpackage.o97;
import defpackage.ob;
import defpackage.qh;
import defpackage.rv;
import defpackage.sf0;
import defpackage.sr5;
import defpackage.ts9;
import defpackage.u8b;
import defpackage.wq8;
import defpackage.ya;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zab;
import defpackage.zo6;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/reelshort/novel/catalog/NovelCatalogDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lbl2;", "<init>", "()V", "qhc", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NovelCatalogDialog extends BaseBottomDialog<bl2> {
    public String j;
    public BookInfoEntity k;
    public boolean p;
    public final zab q;
    public final zab r;
    public final Lazy s;
    public View t;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f816h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f817i = "";
    public Integer l = Integer.valueOf(CatalogOpenType.DETAIL.getValue());
    public int m = 1;
    public int n = 1;
    public final int o = 50;

    public NovelCatalogDialog() {
        final Function0 function0 = null;
        this.q = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog$special$$inlined$activityViewModels$default$2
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
        final n97 n97Var = new n97(this, 1);
        final Lazy lazyA = a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) n97Var.invoke();
            }
        });
        this.r = new zab(wq8.a(com.crazymaple.reelshort.novel.bookdetails.viewmodel.a.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                bbb defaultViewModelProviderFactory;
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                if (function1 != null && (cw1Var = (cw1) function1.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
        this.s = a.b(new n97(this, 2));
        this.e = false;
    }

    public final sf0 A() {
        try {
            Integer num = this.l;
            int value = CatalogOpenType.DETAIL.getValue();
            if (num != null && num.intValue() == value) {
                return (com.crazymaple.reelshort.novel.bookdetails.viewmodel.a) this.r.getValue();
            }
            int value2 = CatalogOpenType.READ.getValue();
            if (num != null && num.intValue() == value2) {
                return (c) this.q.getValue();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void B(boolean z) {
        int i2;
        if (this.p) {
            return;
        }
        int i3 = 1;
        this.p = true;
        if (z) {
            i2 = this.n + 1;
        } else {
            i2 = this.m - 1;
            if (i2 < 1) {
                i2 = 1;
            }
        }
        b bVar = (b) this.s.getValue();
        sr5 sr5VarA = androidx.lifecycle.b.a(this);
        String str = this.f817i;
        Integer numValueOf = Integer.valueOf(i2);
        int i4 = this.o;
        Integer numValueOf2 = Integer.valueOf(i4);
        m97 m97Var = new m97(this, i3);
        if1 if1Var = new if1(this, z, i2, i3);
        bVar.getClass();
        str.getClass();
        if (!str.equals((String) bVar.a)) {
            m97Var.invoke(new Throwable("bookId not match"));
            return;
        }
        List list = (List) bVar.d.get(i2);
        if (list == null || !(!list.isEmpty())) {
            bVar.B(sr5VarA, str, null, numValueOf, numValueOf2, m97Var, new ke1(numValueOf, 5, numValueOf2, if1Var));
            return;
        }
        BookInfoEntity bookInfoEntity = (BookInfoEntity) bVar.b;
        boolean zIsLoadFinished = bookInfoEntity != null ? bookInfoEntity.isLoadFinished(i2, i4) : false;
        if1Var.invoke(Integer.valueOf(i2), list, Boolean.valueOf(zIsLoadFinished));
        rv.S(bVar.c, "NovelCatalogManagerImpl loadMoreCatalog  hasCache  pageIndex=" + numValueOf + "  list.size=" + list.size() + "  isFinish=" + zIsLoadFinished);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() throws JSONException {
        MaxHeightRecyclerView maxHeightRecyclerView;
        MaxHeightRecyclerView maxHeightRecyclerView2;
        MaxHeightRecyclerView maxHeightRecyclerView3;
        MaxHeightRecyclerView maxHeightRecyclerView4;
        MaxHeightRecyclerView maxHeightRecyclerView5;
        MaxHeightRecyclerView maxHeightRecyclerView6;
        SmartRefreshLayoutV2 smartRefreshLayoutV2;
        SmartRefreshLayoutV2 smartRefreshLayoutV3;
        SmartRefreshLayoutV2 smartRefreshLayoutV4;
        SmartRefreshLayoutV2 smartRefreshLayoutV5;
        SmartRefreshLayoutV2 smartRefreshLayoutV6;
        SmartRefreshLayoutV2 smartRefreshLayoutV7;
        SmartRefreshLayoutV2 smartRefreshLayoutV8;
        SmartRefreshLayoutV2 smartRefreshLayoutV9;
        int i2 = 0;
        v(false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("book_id");
            if (string == null) {
                string = "";
            }
            this.f817i = string;
            String string2 = arguments.getString("chapter_id");
            this.j = string2 != null ? string2 : "";
            this.l = Integer.valueOf(arguments.getInt("entry_type", CatalogOpenType.DETAIL.getValue()));
        }
        m(false);
        rv.Y(this, new m97(this, i2));
        bl2 bl2Var = (bl2) this.c;
        if (bl2Var != null) {
            LoadFailView loadFailView = bl2Var.t;
            if (loadFailView != null) {
                loadFailView.setAsyncBackground(true);
            }
            loadFailView.setEmptyErrorMsg(getString(R.string.data_is_empty));
            loadFailView.setOnClickRefresh(new n97(this, 5));
        }
        bl2 bl2Var2 = (bl2) this.c;
        if (bl2Var2 != null) {
            View view = bl2Var2.d;
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new qh(this, 11));
            } else {
                u();
            }
            goa.n(new n97(this, 3), bl2Var2.s);
            goa.n(new n97(this, 4), bl2Var2.z);
        }
        Context context = getContext();
        if (context != null) {
            bl2 bl2Var3 = (bl2) this.c;
            if (bl2Var3 != null && (smartRefreshLayoutV9 = bl2Var3.u) != null) {
                smartRefreshLayoutV9.E(new RefreshHeaderView(context, null));
            }
            bl2 bl2Var4 = (bl2) this.c;
            if (bl2Var4 != null && (smartRefreshLayoutV8 = bl2Var4.u) != null) {
                smartRefreshLayoutV8.D(new RefreshFooterViewV2(context, null));
            }
            bl2 bl2Var5 = (bl2) this.c;
            if (bl2Var5 != null && (smartRefreshLayoutV7 = bl2Var5.u) != null) {
                smartRefreshLayoutV7.B = true;
            }
            if (bl2Var5 != null && (smartRefreshLayoutV6 = bl2Var5.u) != null) {
                smartRefreshLayoutV6.A(true);
            }
            bl2 bl2Var6 = (bl2) this.c;
            if (bl2Var6 != null && (smartRefreshLayoutV5 = bl2Var6.u) != null) {
                smartRefreshLayoutV5.L = false;
            }
            if (bl2Var6 != null && (smartRefreshLayoutV4 = bl2Var6.u) != null) {
                smartRefreshLayoutV4.K = false;
            }
            if (bl2Var6 != null && (smartRefreshLayoutV3 = bl2Var6.u) != null) {
                smartRefreshLayoutV3.W = new l97(this);
            }
            if (bl2Var6 != null && (smartRefreshLayoutV2 = bl2Var6.u) != null) {
                smartRefreshLayoutV2.C(new l97(this));
            }
        }
        Context context2 = getContext();
        if (context2 != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.f816h);
            observableListMultiTypeAdapter.register(BookCatalog.class, (ItemViewDelegate) new o97(new n97(this, i2), new ee1(13, this, context2)));
            bl2 bl2Var7 = (bl2) this.c;
            if (bl2Var7 != null && (maxHeightRecyclerView6 = bl2Var7.v) != null) {
                maxHeightRecyclerView6.setLayoutManager(new LinearLayoutManager(context2));
            }
            bl2 bl2Var8 = (bl2) this.c;
            if (bl2Var8 != null && (maxHeightRecyclerView5 = bl2Var8.v) != null) {
                lb0.Y(maxHeightRecyclerView5, new ts9(ji1.g(R.color.line_divider), z69.a(0.5f), 0.0f, 0.0f));
            }
            bl2 bl2Var9 = (bl2) this.c;
            if (bl2Var9 != null && (maxHeightRecyclerView4 = bl2Var9.v) != null) {
                maxHeightRecyclerView4.setAdapter(observableListMultiTypeAdapter);
            }
            bl2 bl2Var10 = (bl2) this.c;
            if (bl2Var10 != null && (maxHeightRecyclerView3 = bl2Var10.v) != null) {
                maxHeightRecyclerView3.setItemAnimator(null);
            }
            bl2 bl2Var11 = (bl2) this.c;
            if (bl2Var11 != null && (maxHeightRecyclerView2 = bl2Var11.v) != null) {
                u8b.r(goa.e(4.0f), maxHeightRecyclerView2);
            }
            bl2 bl2Var12 = (bl2) this.c;
            if (bl2Var12 != null && (maxHeightRecyclerView = bl2Var12.v) != null) {
                maxHeightRecyclerView.addOnScrollListener(new ob(this, 21));
            }
        }
        z();
        y();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_novel_catalog_layout;
    }

    public final void y() {
        View view;
        bl2 bl2Var = (bl2) this.c;
        if (bl2Var == null || (view = bl2Var.d) == null) {
            return;
        }
        view.post(new zo6(this, 16));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    public final void z() throws JSONException {
        List list;
        Pair pair;
        Object next;
        LoadFailView loadFailView;
        bl2 bl2Var = (bl2) this.c;
        if (bl2Var != null && (loadFailView = bl2Var.t) != null) {
            loadFailView.k();
        }
        b bVar = (b) this.s.getValue();
        sr5 sr5VarA = androidx.lifecycle.b.a(this);
        String str = this.f817i;
        String str2 = this.j;
        Integer numValueOf = Integer.valueOf(this.o);
        m97 m97Var = new m97(this, 2);
        ya yaVar = new ya(this, 22);
        bVar.getClass();
        str.getClass();
        if (!str.equals((String) bVar.a)) {
            m97Var.invoke(new Throwable("bookId not match"));
            return;
        }
        if (str2 != null) {
            try {
                if (str2.length() > 0) {
                    SparseArray sparseArray = bVar.d;
                    int size = sparseArray.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            list = null;
                            break;
                        }
                        int iKeyAt = sparseArray.keyAt(i3);
                        list = (List) sparseArray.valueAt(i3);
                        Iterator it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!str2.equals(((BookCatalog) next).getChapterId()));
                        if (((BookCatalog) next) != null) {
                            i2 = iKeyAt;
                            break;
                        }
                        i3++;
                    }
                    if (i2 <= 0 || list == null || !(!list.isEmpty())) {
                        pair = null;
                    } else {
                        pair = new Pair(Integer.valueOf(i2), list);
                    }
                } else {
                    pair = null;
                }
            } catch (Exception e) {
                yz0.n(e, "NovelCatalogManagerImpl findPageIndexById error ", bVar.c);
            }
        } else {
            pair = null;
        }
        if (((BookInfoEntity) bVar.b) == null || pair == null) {
            bVar.B(sr5VarA, str, str2, null, numValueOf, m97Var, yaVar);
            return;
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        List list2 = (List) pair.getSecond();
        BookInfoEntity bookInfoEntity = (BookInfoEntity) bVar.b;
        if (bookInfoEntity != null) {
            bookInfoEntity.setCurrentPage(iIntValue);
        }
        yaVar.invoke((BookInfoEntity) bVar.b, list2);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
