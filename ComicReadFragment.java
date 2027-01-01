package com.crazymaple.reelshort.comic.read.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.constraintlayout.widget.d;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.ComicLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.view.refresh.ComicFootRefreshView;
import com.crazymaple.reelshort.comic.view.refresh.ComicHeadRefreshView;
import com.crazymaple.reelshort.comic.view.refresh.ComicRefreshView;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.ba1;
import defpackage.bbb;
import defpackage.cg1;
import defpackage.cw1;
import defpackage.dg1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.eg1;
import defpackage.fb;
import defpackage.fz3;
import defpackage.gg1;
import defpackage.goa;
import defpackage.ki1;
import defpackage.ob;
import defpackage.rv;
import defpackage.wq8;
import defpackage.wt9;
import defpackage.x57;
import defpackage.yt9;
import defpackage.z69;
import defpackage.zab;
import defpackage.zf1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/reelshort/comic/read/fragment/ComicReadFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lfz3;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicReadFragment extends BaseVMFragment<fz3, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ComicHeadRefreshView f801i;
    public ComicFootRefreshView j;
    public final Lazy k;
    public yt9 l;
    public final Lazy m;
    public final Lazy n;
    public final Lazy o;

    public ComicReadFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment$special$$inlined$activityViewModels$default$2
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
        this.f800h = kotlin.a.b(new ba1(11));
        this.k = kotlin.a.b(new gg1(this, 2));
        this.m = kotlin.a.b(new gg1(this, 3));
        this.n = kotlin.a.b(new ba1(12));
        this.o = kotlin.a.b(new gg1(this, 4));
    }

    public static final void v(ComicReadFragment comicReadFragment) {
        Boolean bool = comicReadFragment.z().R;
        if (bool != null) {
            comicReadFragment.z().W.setValue(Boolean.valueOf(!bool.booleanValue()));
        } else {
            comicReadFragment.z().W.setValue(Boolean.TRUE);
        }
        Object value = comicReadFragment.z().o().getValue();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.b(value, bool2)) {
            return;
        }
        comicReadFragment.z().o().setValue(bool2);
    }

    public final void A(ComicRefreshView comicRefreshView) {
        comicRefreshView.getBinding().v.setItemAnimator(null);
        comicRefreshView.getBinding().v.setLayoutManager(new LinearLayoutManager(comicRefreshView.getContext()));
        RecyclerView recyclerView = comicRefreshView.getBinding().v;
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        recyclerView.setAdapter(new zf1(viewLifecycleOwner, z(), false));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_comic_read;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        z().b0(z().g, z().f808h);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((fz3) k()).q.setDisableScrollingAction(new gg1(this, 5));
        ((fz3) k()).q.setOnComicTouch(new wt9(this, 14));
        ((fz3) k()).q.addOnScrollListener(new ob(this, 6));
        Context context = getContext();
        if (context != null) {
            ComicHeadRefreshView comicHeadRefreshView = new ComicHeadRefreshView(context);
            int i2 = z69.b;
            comicHeadRefreshView.setLoadingHeight(goa.e(20.0f) + goa.e(24.0f) + goa.e(20.0f) + i2);
            d dVar = new d();
            comicHeadRefreshView.getBinding().r.setRotation(180.0f);
            dVar.f(comicHeadRefreshView.getBinding().u);
            dVar.e(comicHeadRefreshView.getBinding().r.getId(), 3);
            dVar.e(comicHeadRefreshView.getBinding().w.getId(), 3);
            dVar.h(comicHeadRefreshView.getBinding().r.getId(), 4, 0, 4, goa.e(16.0f));
            dVar.g(comicHeadRefreshView.getBinding().w.getId(), 4, comicHeadRefreshView.getBinding().r.getId(), 3);
            dVar.h(comicHeadRefreshView.getBinding().t.getId(), 3, 0, 3, goa.e(20.0f) + i2);
            dVar.h(comicHeadRefreshView.getBinding().t.getId(), 4, 0, 4, goa.e(20.0f));
            dVar.b(comicHeadRefreshView.getBinding().u);
            this.f801i = comicHeadRefreshView;
            A(comicHeadRefreshView);
            SmartRefreshLayout smartRefreshLayout = ((fz3) k()).r;
            ComicHeadRefreshView comicHeadRefreshView2 = this.f801i;
            comicHeadRefreshView2.getClass();
            smartRefreshLayout.E(comicHeadRefreshView2);
            ComicFootRefreshView comicFootRefreshView = new ComicFootRefreshView(context);
            comicFootRefreshView.setHeader(false);
            this.j = comicFootRefreshView;
            A(comicFootRefreshView);
            SmartRefreshLayout smartRefreshLayout2 = ((fz3) k()).r;
            ComicFootRefreshView comicFootRefreshView2 = this.j;
            comicFootRefreshView2.getClass();
            smartRefreshLayout2.D(comicFootRefreshView2);
        }
        ((fz3) k()).r.N = false;
        ((fz3) k()).r.O = false;
        ((fz3) k()).r.B = true;
        ((fz3) k()).r.A(true);
        ((fz3) k()).r.L = false;
        ((fz3) k()).r.l = 1.0f;
        ((fz3) k()).r.W = new dg1(this);
        ((fz3) k()).r.C(new dg1(this));
        ((fz3) k()).q.setItemAnimator(null);
        ((fz3) k()).q.setLayoutManager(x());
        ((fz3) k()).q.setAdapter(y());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().a((cg1) this.f800h.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((Handler) this.n.getValue()).removeCallbacks((Runnable) this.o.getValue());
        z().Y();
        z().f0();
        BookChapterEntity bookChapterEntityK = z().k();
        if (bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) {
            return;
        }
        z().e0(bookChapterEntityK, "play_end", z().X());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((Handler) this.n.getValue()).postDelayed((Runnable) this.o.getValue(), 30000L);
        BookChapterEntity bookChapterEntityK = z().k();
        if (bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) {
            return;
        }
        z().e0(bookChapterEntityK, "play_start", 0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        rv.Y(this, new eg1(this, 8));
        z().U.observe(getViewLifecycleOwner(), new fb(14, new eg1(this, 9)));
        z().Y.observe(getViewLifecycleOwner(), new fb(14, new Function1() { // from class: com.crazymaple.reelshort.comic.read.fragment.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    ComicReadFragment comicReadFragment = this.a;
                    comicReadFragment.l().h(null, null, new ComicReadFragment$observe$3$2(comicReadFragment, pair, null));
                }
                return Unit.a;
            }
        }));
        z().a0.observe(getViewLifecycleOwner(), new fb(14, new eg1(this, 0)));
        z().c0.observe(getViewLifecycleOwner(), new fb(14, new eg1(this, 1)));
        z().n().observe(getViewLifecycleOwner(), new fb(14, new eg1(this, 2)));
        z().m().observe(getViewLifecycleOwner(), new fb(14, new eg1(this, 3)));
        z().l().observe(getViewLifecycleOwner(), new fb(14, new eg1(this, 4)));
        z().z().observe(getViewLifecycleOwner(), new fb(14, new eg1(this, 5)));
    }

    public final void w() {
        try {
            yt9 yt9Var = this.l;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            this.l = ki1.C(b.a(this), null, null, new ComicReadFragment$checkPreloadComicResource$1$1(this, null), 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final ComicLayoutManager x() {
        return (ComicLayoutManager) this.k.getValue();
    }

    public final zf1 y() {
        return (zf1) this.m.getValue();
    }

    public final c z() {
        return (c) this.g.getValue();
    }
}
