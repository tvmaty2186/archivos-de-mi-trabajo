package com.crazymaple.reelshort.novel.read.fragment;

import android.content.Context;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.d;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.widget.refresh.NovelFootRefreshView;
import com.crazymaple.reelshort.novel.widget.refresh.NovelHeadRefreshView;
import com.crazymaple.reelshort.novel.widget.refresh.NovelRefreshView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.util.g;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.aa7;
import defpackage.ba7;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.da7;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.f14;
import defpackage.fo4;
import defpackage.g58;
import defpackage.goa;
import defpackage.r97;
import defpackage.va3;
import defpackage.wq8;
import defpackage.x57;
import defpackage.y97;
import defpackage.z69;
import defpackage.z97;
import defpackage.zab;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/reelshort/novel/read/fragment/NovelReadFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lf14;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NovelReadFragment extends BaseVMFragment<f14, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f825i;
    public NovelHeadRefreshView j;
    public NovelFootRefreshView k;
    public final Lazy l;
    public final Lazy m;

    public NovelReadFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment$special$$inlined$activityViewModels$default$2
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
        this.f824h = kotlin.a.b(new z97(this, 0));
        this.f825i = kotlin.a.b(new z97(this, 2));
        this.l = kotlin.a.b(new r97(5));
        this.m = kotlin.a.b(new z97(this, 4));
    }

    public static final void v(NovelReadFragment novelReadFragment) {
        Boolean bool = novelReadFragment.y().R;
        if (bool != null) {
            novelReadFragment.y().W.setValue(Boolean.valueOf(!bool.booleanValue()));
        } else {
            novelReadFragment.y().W.setValue(Boolean.TRUE);
        }
        Object value = novelReadFragment.y().o().getValue();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.b(value, bool2)) {
            return;
        }
        novelReadFragment.y().o().setValue(bool2);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_novel_read;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        y().d0(y().g, y().f808h);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        FragmentActivity activity;
        ((f14) k()).q.setDisableScrollingAction(new z97(this, 5));
        ((f14) k()).q.setOnUserTouch(new fo4(this));
        ((f14) k()).q.addOnScrollListener(new da7(this, 1));
        Context context = getContext();
        int i2 = 0;
        if (context != null) {
            NovelHeadRefreshView novelHeadRefreshView = new NovelHeadRefreshView(context);
            int i3 = z69.b;
            novelHeadRefreshView.setLoadingHeight(goa.e(20.0f) + goa.e(24.0f) + goa.e(20.0f) + i3);
            d dVar = new d();
            novelHeadRefreshView.getBinding().r.setRotation(180.0f);
            novelHeadRefreshView.getBinding().s.setImageResource(R.color.backgrounds_background_2);
            dVar.f(novelHeadRefreshView.getBinding().u);
            dVar.e(novelHeadRefreshView.getBinding().r.getId(), 3);
            dVar.e(novelHeadRefreshView.getBinding().w.getId(), 3);
            dVar.e(novelHeadRefreshView.getBinding().v.getId(), 3);
            dVar.e(novelHeadRefreshView.getBinding().s.getId(), 3);
            dVar.h(novelHeadRefreshView.getBinding().r.getId(), 4, 0, 4, goa.e(16.0f));
            dVar.g(novelHeadRefreshView.getBinding().w.getId(), 4, novelHeadRefreshView.getBinding().r.getId(), 3);
            dVar.h(novelHeadRefreshView.getBinding().v.getId(), 4, novelHeadRefreshView.getBinding().w.getId(), 3, goa.e(16.0f));
            dVar.g(novelHeadRefreshView.getBinding().s.getId(), 4, 0, 4);
            dVar.g(novelHeadRefreshView.getBinding().s.getId(), 3, novelHeadRefreshView.getBinding().v.getId(), 4);
            dVar.h(novelHeadRefreshView.getBinding().t.getId(), 3, 0, 3, goa.e(20.0f) + i3);
            dVar.h(novelHeadRefreshView.getBinding().t.getId(), 4, 0, 4, goa.e(20.0f));
            dVar.b(novelHeadRefreshView.getBinding().u);
            this.j = novelHeadRefreshView;
            z(novelHeadRefreshView);
            SmartRefreshLayout smartRefreshLayout = ((f14) k()).r;
            NovelHeadRefreshView novelHeadRefreshView2 = this.j;
            novelHeadRefreshView2.getClass();
            smartRefreshLayout.E(novelHeadRefreshView2);
            NovelFootRefreshView novelFootRefreshView = new NovelFootRefreshView(context);
            novelFootRefreshView.setHeader(false);
            this.k = novelFootRefreshView;
            z(novelFootRefreshView);
            SmartRefreshLayout smartRefreshLayout2 = ((f14) k()).r;
            NovelFootRefreshView novelFootRefreshView2 = this.k;
            novelFootRefreshView2.getClass();
            smartRefreshLayout2.D(novelFootRefreshView2);
        }
        ((f14) k()).r.N = false;
        ((f14) k()).r.O = false;
        ((f14) k()).r.B = true;
        ((f14) k()).r.A(true);
        ((f14) k()).r.L = false;
        ((f14) k()).r.l = 1.0f;
        ((f14) k()).r.W = new ba7(this);
        ((f14) k()).r.C(new ba7(this));
        ((f14) k()).q.setItemAnimator(null);
        ((f14) k()).q.setLayoutManager(w());
        ((f14) k()).q.setAdapter(x());
        ((f14) k()).q.addOnScrollListener(new da7(this, i2));
        g gVar = g.a;
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        int iIntValue = g58Var.b(-1, "novel_light_value").intValue();
        if (iIntValue < 0 || (activity = getActivity()) == null) {
            return;
        }
        boolean z = z69.a;
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = iIntValue / 100.0f;
        window.setAttributes(attributes);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((Handler) this.l.getValue()).removeCallbacks((Runnable) this.m.getValue());
        y().Z();
        y().m0();
        BookChapterEntity bookChapterEntityK = y().k();
        if (bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) {
            return;
        }
        y().j0(bookChapterEntityK, "play_end", y().Y());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((Handler) this.l.getValue()).postDelayed((Runnable) this.m.getValue(), 30000L);
        BookChapterEntity bookChapterEntityK = y().k();
        if (bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) {
            return;
        }
        y().j0(bookChapterEntityK, "play_start", 0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        y().U.observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 7)));
        y().Y.observe(getViewLifecycleOwner(), new va3(15, new Function1() { // from class: com.crazymaple.reelshort.novel.read.fragment.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair = (Pair) obj;
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    NovelReadFragment novelReadFragment = this.a;
                    novelReadFragment.l().h(null, null, new NovelReadFragment$observe$2$2(novelReadFragment, pair, null));
                }
                return Unit.a;
            }
        }));
        y().c0.observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 8)));
        y().e0.observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 9)));
        y().Z.observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 10)));
        y().a0.observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 0)));
        y().n().observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 1)));
        y().m().observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 2)));
        y().l().observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 3)));
        y().z().observe(getViewLifecycleOwner(), new va3(15, new aa7(this, 4)));
    }

    public final LinearLayoutManager w() {
        return (LinearLayoutManager) this.f824h.getValue();
    }

    public final y97 x() {
        return (y97) this.f825i.getValue();
    }

    public final c y() {
        return (c) this.g.getValue();
    }

    public final void z(NovelRefreshView novelRefreshView) {
        novelRefreshView.getBinding().v.setItemAnimator(null);
        novelRefreshView.getBinding().v.setLayoutManager(new LinearLayoutManager(novelRefreshView.getContext()));
        RecyclerView recyclerView = novelRefreshView.getBinding().v;
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        recyclerView.setAdapter(new y97(viewLifecycleOwner, y(), false));
        novelRefreshView.getBinding().v.setAlpha(0.5f);
    }
}
