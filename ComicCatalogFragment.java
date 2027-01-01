package com.crazymaple.reelshort.comic.catalog;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RefreshFooterViewV2;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.cd1;
import defpackage.cw1;
import defpackage.dd0;
import defpackage.dv9;
import defpackage.dz3;
import defpackage.ebb;
import defpackage.ee1;
import defpackage.f0;
import defpackage.fbb;
import defpackage.fe;
import defpackage.fh4;
import defpackage.goa;
import defpackage.hf1;
import defpackage.if1;
import defpackage.jf1;
import defpackage.ji1;
import defpackage.kf1;
import defpackage.lb0;
import defpackage.lf1;
import defpackage.ob;
import defpackage.rv;
import defpackage.ts9;
import defpackage.u81;
import defpackage.u8b;
import defpackage.wq8;
import defpackage.x57;
import defpackage.yo0;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zab;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/reelshort/comic/catalog/ComicCatalogFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ldz3;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicCatalogFragment extends BaseVMFragment<dz3, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zab f796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f797i;
    public int j;
    public String k;
    public String l;
    public String m;
    public final ObservableArrayList n;
    public int o;
    public int p;
    public final int q;
    public boolean r;

    public ComicCatalogFragment() {
        super(true);
        final jf1 jf1Var = new jf1(this, 0);
        final Lazy lazyA = a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) jf1Var.invoke();
            }
        });
        final Function0 function0 = null;
        this.g = new zab(wq8.a(com.crazymaple.reelshort.comic.bookdetails.viewmodel.a.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment$special$$inlined$viewModels$default$3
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
        this.f796h = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.comic.catalog.ComicCatalogFragment$special$$inlined$activityViewModels$default$2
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
        this.f797i = a.b(new jf1(this, 1));
        this.j = CatalogOpenType.DETAIL.getValue();
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = new ObservableArrayList();
        this.o = 1;
        this.p = 1;
        this.q = 50;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_comic_catalog_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        String string;
        String string2;
        String string3;
        Bundle arguments = getArguments();
        this.j = arguments != null ? arguments.getInt("entry_type") : CatalogOpenType.DETAIL.getValue();
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string = arguments2.getString("book_id")) == null) {
            string = "";
        }
        this.k = string;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("t_book_id")) == null) {
            string2 = "";
        }
        this.l = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string3 = arguments4.getString("volume_id")) != null) {
            str = string3;
        }
        this.m = str;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            int i2 = arguments5.getInt("first_page_index");
            if (i2 < 1) {
                i2 = 1;
            }
            this.o = i2;
            this.p = i2;
        }
        String str2 = this.k;
        String str3 = this.m;
        int i3 = this.o;
        int i4 = this.p;
        StringBuilder sbO = dv9.o("ComicCatalogFragment   initData curBookId=", str2, "  volumeId=", str3, "  mPreviousPageIndex=");
        sbO.append(i3);
        sbO.append("  mNextPageIndex=");
        sbO.append(i4);
        rv.S("ComicCatalogDialog", sbO.toString());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        int i2 = 1;
        ((dz3) k()).q.setAsyncBackground(true);
        ((dz3) k()).q.setEmptyErrorMsg(getString(R.string.data_is_empty));
        int i3 = 2;
        ((dz3) k()).q.setOnClickRefresh(new jf1(this, i3));
        Context context = getContext();
        if (context != null) {
            ((dz3) k()).r.E(new RefreshHeaderView(context, null));
            ((dz3) k()).r.D(new RefreshFooterViewV2(context, null));
            ((dz3) k()).r.B = true;
            ((dz3) k()).r.A(true);
            ((dz3) k()).r.L = false;
            ((dz3) k()).r.K = false;
            ((dz3) k()).r.W = new kf1(this);
            ((dz3) k()).r.C(new kf1(this));
        }
        Context context2 = getContext();
        if (context2 != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.n);
            observableListMultiTypeAdapter.register(BookCatalog.class, (ItemViewDelegate) new lf1(x(), new ee1(i2, this, context2)));
            ((dz3) k()).s.setLayoutManager(new LinearLayoutManager(context2));
            MaxHeightRecyclerView maxHeightRecyclerView = ((dz3) k()).s;
            maxHeightRecyclerView.getClass();
            lb0.Y(maxHeightRecyclerView, new ts9(ji1.g(R.color.line_divider), z69.a(0.5f), 0.0f, 0.0f));
            ((dz3) k()).s.setAdapter(observableListMultiTypeAdapter);
            ((dz3) k()).s.setItemAnimator(null);
            MaxHeightRecyclerView maxHeightRecyclerView2 = ((dz3) k()).s;
            maxHeightRecyclerView2.getClass();
            u8b.r(goa.e(4.0f), maxHeightRecyclerView2);
            ((dz3) k()).s.addOnScrollListener(new ob(this, 5));
        }
        v();
        rv.Y(this, new hf1(this, i3));
        y();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((x57) l()).c.observe(this, new f0(12, new yo0(17)));
    }

    public final void v() {
        try {
            ((dz3) k()).d.post(new u81(this, 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int w(List list) {
        try {
            dd0 dd0VarX = x();
            String strC = dd0VarX != null ? dd0VarX.C() : null;
            if (strC != null && strC.length() > 0) {
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (Intrinsics.b(((BookCatalog) obj).getChapterId(), strC)) {
                        return i2;
                    }
                    i2 = i3;
                }
            }
            return 0;
        } catch (Exception e) {
            rv.S("ComicCatalogDialog", "ComicCatalogFragment   findTargetPosition  error=" + e);
            return 0;
        }
    }

    public final dd0 x() {
        try {
            int i2 = this.j;
            if (i2 == CatalogOpenType.DETAIL.getValue()) {
                return (com.crazymaple.reelshort.comic.bookdetails.viewmodel.a) this.g.getValue();
            }
            if (i2 == CatalogOpenType.READ.getValue()) {
                return (c) this.f796h.getValue();
            }
            return null;
        } catch (Exception e) {
            yz0.n(e, "ComicCatalogFragment   getViewMode error=", "ComicCatalogDialog");
            return null;
        }
    }

    public final void y() {
        if (this.r) {
            return;
        }
        this.r = true;
        ((dz3) k()).q.k();
        ((com.crazymaple.reelshort.common.catalogmanager.a) this.f797i.getValue()).D(b.a(this), this.k, this.m, Integer.valueOf(this.o), Integer.valueOf(this.q), new hf1(this, 1), new fe(this, 3));
    }

    public final void z(boolean z) {
        int i2;
        if (this.r) {
            return;
        }
        this.r = true;
        if (z) {
            i2 = this.p + 1;
        } else {
            int i3 = this.o - 1;
            i2 = i3 >= 1 ? i3 : 1;
        }
        int i4 = 0;
        ((com.crazymaple.reelshort.common.catalogmanager.a) this.f797i.getValue()).D(b.a(this), this.k, this.m, Integer.valueOf(i2), Integer.valueOf(this.q), new hf1(this, i4), new if1(this, z, i2, i4));
    }
}
