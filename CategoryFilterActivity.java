package com.newleaf.app.android.victor.hall.category;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.hall.category.CategoryFilterActivity;
import com.newleaf.app.android.victor.hall.category.b;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import defpackage.asa;
import defpackage.fb;
import defpackage.goa;
import defpackage.ji1;
import defpackage.k21;
import defpackage.l11;
import defpackage.lg4;
import defpackage.lt8;
import defpackage.nu4;
import defpackage.o11;
import defpackage.u8b;
import defpackage.w6;
import defpackage.w69;
import defpackage.xc0;
import defpackage.ya;
import defpackage.z69;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/category/CategoryFilterActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lw6;", "Lcom/newleaf/app/android/victor/hall/category/b;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CategoryFilterActivity extends BaseVMActivity<w6, b> {
    public static final /* synthetic */ int J = 0;
    public final Lazy E;
    public FrameLayout F;
    public ViewGroup G;
    public final Rect H;
    public final Rect I;

    public CategoryFilterActivity() {
        super(0);
        this.E = kotlin.a.b(new xc0(20));
        this.H = new Rect();
        this.I = new Rect();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_category_filter;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        b bVar = (b) D();
        boolean zO = O();
        bVar.u = zO;
        bVar.g.setValue(UIStatus.STATE_SHOW_LOADING);
        bVar.h("api/ms/hall/getBooksBySearchBar", new k21(bVar, 1), new CategoryViewModel$initNetData$2(bVar, zO, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        FrameLayout categoryFilterViewV2;
        ViewGroup categoryFilterStickyViewV2;
        ((w6) C()).A.setBackground(N());
        if (O()) {
            ((w6) C()).d.setBackgroundColor(ji1.g(R.color.rs_fills_backgrounds_bg_1));
            ((w6) C()).y.w.setTextColor(ji1.g(R.color.rs_texticon_default_primary));
            nu4.c(((w6) C()).y.q, ColorStateList.valueOf(ji1.g(R.color.rs_texticon_default_primary)));
        }
        final int i2 = 2;
        AttributeSet attributeSet = null;
        if (O()) {
            categoryFilterViewV2 = new CategoryFilterViewV2(this, attributeSet, i2, null == true ? 1 : 0);
            ((w6) C()).u.removeView(((w6) C()).t);
            ((w6) C()).u.addView(categoryFilterViewV2, new ViewGroup.LayoutParams(-1, -2));
        } else {
            categoryFilterViewV2 = ((w6) C()).t;
            categoryFilterViewV2.getClass();
        }
        this.F = categoryFilterViewV2;
        if (O()) {
            categoryFilterStickyViewV2 = new CategoryFilterStickyViewV2(this, null);
            ConstraintLayout constraintLayout = ((w6) C()).s;
            constraintLayout.getClass();
            ViewParent parent = constraintLayout.getParent();
            parent.getClass();
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(constraintLayout);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            categoryFilterStickyViewV2.setId(constraintLayout.getId());
            categoryFilterStickyViewV2.setVisibility(constraintLayout.getVisibility());
            categoryFilterStickyViewV2.setElevation(constraintLayout.getElevation());
            viewGroup.removeView(constraintLayout);
            viewGroup.addView(categoryFilterStickyViewV2, iIndexOfChild, layoutParams);
        } else {
            categoryFilterStickyViewV2 = ((w6) C()).s;
            categoryFilterStickyViewV2.getClass();
        }
        this.G = categoryFilterStickyViewV2;
        final int i3 = 1;
        new w69(this, new l11(this, i3));
        ((w6) C()).y.w.setTextSize(16.0f);
        ((w6) C()).y.w.setText(ji1.o(R.string.categories_page_title));
        ImageView imageView = ((w6) C()).y.r;
        imageView.getClass();
        imageView.setVisibility(8);
        goa.n(new Function0(this) { // from class: m11
            public final /* synthetic */ CategoryFilterActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CategoryFilterActivity categoryFilterActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = CategoryFilterActivity.J;
                        ((b) categoryFilterActivity.D()).p();
                        ((b) categoryFilterActivity.D()).m.setValue(Boolean.TRUE);
                        FrameLayout frameLayout = categoryFilterActivity.F;
                        if (frameLayout != null) {
                            frameLayout.post(new z4(categoryFilterActivity, 29));
                            return Unit.a;
                        }
                        Intrinsics.h("filterView");
                        throw null;
                    case 1:
                        int i6 = CategoryFilterActivity.J;
                        categoryFilterActivity.finish();
                        return Unit.a;
                    default:
                        int i7 = CategoryFilterActivity.J;
                        ((b) categoryFilterActivity.D()).j.setValue(Boolean.TRUE);
                        FrameLayout frameLayout2 = ((w6) categoryFilterActivity.C()).u;
                        frameLayout2.getClass();
                        u8b.a(frameLayout2, -1, Integer.valueOf(((w6) categoryFilterActivity.C()).u.getMeasuredHeight()));
                        FrameLayout frameLayout3 = categoryFilterActivity.F;
                        if (frameLayout3 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout3.setBackgroundResource(categoryFilterActivity.O() ? R.color.rs_fills_backgrounds_bg_1 : R.color.backgrounds_background_1);
                        FrameLayout frameLayout4 = ((w6) categoryFilterActivity.C()).u;
                        FrameLayout frameLayout5 = categoryFilterActivity.F;
                        if (frameLayout5 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout4.removeView(frameLayout5);
                        FrameLayout frameLayout6 = ((w6) categoryFilterActivity.C()).r;
                        FrameLayout frameLayout7 = categoryFilterActivity.F;
                        if (frameLayout7 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout6.addView(frameLayout7);
                        FrameLayout frameLayout8 = ((w6) categoryFilterActivity.C()).r;
                        frameLayout8.getClass();
                        frameLayout8.setVisibility(0);
                        FrameLayout frameLayout9 = ((w6) categoryFilterActivity.C()).r;
                        frameLayout9.getClass();
                        if (!frameLayout9.isLaidOut() || frameLayout9.isLayoutRequested()) {
                            frameLayout9.addOnLayoutChangeListener(new o11(categoryFilterActivity, 1));
                        } else {
                            FrameLayout frameLayout10 = categoryFilterActivity.F;
                            if (frameLayout10 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout10.setTranslationY(-frameLayout10.getMeasuredHeight());
                            FrameLayout frameLayout11 = categoryFilterActivity.F;
                            if (frameLayout11 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout11.setAlpha(0.0f);
                            FrameLayout frameLayout12 = categoryFilterActivity.F;
                            if (frameLayout12 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout12.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).withEndAction(new c6(categoryFilterActivity, 11)).start();
                        }
                        categoryFilterActivity.L();
                        return Unit.a;
                }
            }
        }, ((w6) C()).y.q);
        FragmentContainerView fragmentContainerView = ((w6) C()).v;
        fragmentContainerView.getClass();
        u8b.a(fragmentContainerView, -1, Integer.valueOf(z69.h()));
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        int id = ((w6) C()).v.getId();
        CategoryFilterFragment categoryFilterFragment = new CategoryFilterFragment();
        Bundle bundle = new Bundle();
        g gVar = g.a;
        bundle.putBoolean("first_launch", g.R());
        categoryFilterFragment.setArguments(bundle);
        Unit unit = Unit.a;
        aVar.d(id, categoryFilterFragment, "fragment");
        final int i4 = 0;
        aVar.f(false);
        View view = ((w6) C()).y.d;
        view.getClass();
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new o11(this, i4));
        } else {
            ((w6) C()).q.setPadding(0, view.getMeasuredHeight(), 0, 0);
        }
        ((w6) C()).x.setOnScroll(new l11(this, 6));
        ((w6) C()).x.setCanIntercept(new ya(this, 3));
        ((w6) C()).w.setAsyncBackground(true);
        ((w6) C()).w.setDark(true);
        ((w6) C()).w.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((w6) C()).w.g(getLifecycle());
        ((w6) C()).w.setOnClickRefresh(new Function0() { // from class: com.newleaf.app.android.victor.hall.category.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = CategoryFilterActivity.J;
                b bVar = (b) this.a.D();
                boolean z = bVar.u;
                bVar.u = z;
                bVar.g.setValue(UIStatus.STATE_SHOW_LOADING);
                bVar.h("api/ms/hall/getBooksBySearchBar", new k21(bVar, 1), new CategoryViewModel$initNetData$2(bVar, z, null));
                return Unit.a;
            }
        });
        ViewGroup viewGroup2 = this.G;
        if (viewGroup2 == null) {
            Intrinsics.h("filterBarView");
            throw null;
        }
        goa.n(new Function0(this) { // from class: m11
            public final /* synthetic */ CategoryFilterActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                CategoryFilterActivity categoryFilterActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = CategoryFilterActivity.J;
                        ((b) categoryFilterActivity.D()).p();
                        ((b) categoryFilterActivity.D()).m.setValue(Boolean.TRUE);
                        FrameLayout frameLayout = categoryFilterActivity.F;
                        if (frameLayout != null) {
                            frameLayout.post(new z4(categoryFilterActivity, 29));
                            return Unit.a;
                        }
                        Intrinsics.h("filterView");
                        throw null;
                    case 1:
                        int i7 = CategoryFilterActivity.J;
                        categoryFilterActivity.finish();
                        return Unit.a;
                    default:
                        int i8 = CategoryFilterActivity.J;
                        ((b) categoryFilterActivity.D()).j.setValue(Boolean.TRUE);
                        FrameLayout frameLayout2 = ((w6) categoryFilterActivity.C()).u;
                        frameLayout2.getClass();
                        u8b.a(frameLayout2, -1, Integer.valueOf(((w6) categoryFilterActivity.C()).u.getMeasuredHeight()));
                        FrameLayout frameLayout3 = categoryFilterActivity.F;
                        if (frameLayout3 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout3.setBackgroundResource(categoryFilterActivity.O() ? R.color.rs_fills_backgrounds_bg_1 : R.color.backgrounds_background_1);
                        FrameLayout frameLayout4 = ((w6) categoryFilterActivity.C()).u;
                        FrameLayout frameLayout5 = categoryFilterActivity.F;
                        if (frameLayout5 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout4.removeView(frameLayout5);
                        FrameLayout frameLayout6 = ((w6) categoryFilterActivity.C()).r;
                        FrameLayout frameLayout7 = categoryFilterActivity.F;
                        if (frameLayout7 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout6.addView(frameLayout7);
                        FrameLayout frameLayout8 = ((w6) categoryFilterActivity.C()).r;
                        frameLayout8.getClass();
                        frameLayout8.setVisibility(0);
                        FrameLayout frameLayout9 = ((w6) categoryFilterActivity.C()).r;
                        frameLayout9.getClass();
                        if (!frameLayout9.isLaidOut() || frameLayout9.isLayoutRequested()) {
                            frameLayout9.addOnLayoutChangeListener(new o11(categoryFilterActivity, 1));
                        } else {
                            FrameLayout frameLayout10 = categoryFilterActivity.F;
                            if (frameLayout10 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout10.setTranslationY(-frameLayout10.getMeasuredHeight());
                            FrameLayout frameLayout11 = categoryFilterActivity.F;
                            if (frameLayout11 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout11.setAlpha(0.0f);
                            FrameLayout frameLayout12 = categoryFilterActivity.F;
                            if (frameLayout12 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout12.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).withEndAction(new c6(categoryFilterActivity, 11)).start();
                        }
                        categoryFilterActivity.L();
                        return Unit.a;
                }
            }
        }, viewGroup2);
        Function0<Unit> function0 = new Function0(this) { // from class: m11
            public final /* synthetic */ CategoryFilterActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                CategoryFilterActivity categoryFilterActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = CategoryFilterActivity.J;
                        ((b) categoryFilterActivity.D()).p();
                        ((b) categoryFilterActivity.D()).m.setValue(Boolean.TRUE);
                        FrameLayout frameLayout = categoryFilterActivity.F;
                        if (frameLayout != null) {
                            frameLayout.post(new z4(categoryFilterActivity, 29));
                            return Unit.a;
                        }
                        Intrinsics.h("filterView");
                        throw null;
                    case 1:
                        int i7 = CategoryFilterActivity.J;
                        categoryFilterActivity.finish();
                        return Unit.a;
                    default:
                        int i8 = CategoryFilterActivity.J;
                        ((b) categoryFilterActivity.D()).j.setValue(Boolean.TRUE);
                        FrameLayout frameLayout2 = ((w6) categoryFilterActivity.C()).u;
                        frameLayout2.getClass();
                        u8b.a(frameLayout2, -1, Integer.valueOf(((w6) categoryFilterActivity.C()).u.getMeasuredHeight()));
                        FrameLayout frameLayout3 = categoryFilterActivity.F;
                        if (frameLayout3 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout3.setBackgroundResource(categoryFilterActivity.O() ? R.color.rs_fills_backgrounds_bg_1 : R.color.backgrounds_background_1);
                        FrameLayout frameLayout4 = ((w6) categoryFilterActivity.C()).u;
                        FrameLayout frameLayout5 = categoryFilterActivity.F;
                        if (frameLayout5 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout4.removeView(frameLayout5);
                        FrameLayout frameLayout6 = ((w6) categoryFilterActivity.C()).r;
                        FrameLayout frameLayout7 = categoryFilterActivity.F;
                        if (frameLayout7 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        frameLayout6.addView(frameLayout7);
                        FrameLayout frameLayout8 = ((w6) categoryFilterActivity.C()).r;
                        frameLayout8.getClass();
                        frameLayout8.setVisibility(0);
                        FrameLayout frameLayout9 = ((w6) categoryFilterActivity.C()).r;
                        frameLayout9.getClass();
                        if (!frameLayout9.isLaidOut() || frameLayout9.isLayoutRequested()) {
                            frameLayout9.addOnLayoutChangeListener(new o11(categoryFilterActivity, 1));
                        } else {
                            FrameLayout frameLayout10 = categoryFilterActivity.F;
                            if (frameLayout10 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout10.setTranslationY(-frameLayout10.getMeasuredHeight());
                            FrameLayout frameLayout11 = categoryFilterActivity.F;
                            if (frameLayout11 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout11.setAlpha(0.0f);
                            FrameLayout frameLayout12 = categoryFilterActivity.F;
                            if (frameLayout12 == null) {
                                Intrinsics.h("filterView");
                                throw null;
                            }
                            frameLayout12.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).withEndAction(new c6(categoryFilterActivity, 11)).start();
                        }
                        categoryFilterActivity.L();
                        return Unit.a;
                }
            }
        };
        FrameLayout frameLayout = this.F;
        if (frameLayout == null) {
            Intrinsics.h("filterView");
            throw null;
        }
        if (frameLayout instanceof CategoryFilterViewV2) {
            ((CategoryFilterViewV2) frameLayout).setOnClickListener(function0);
        } else if (frameLayout instanceof CategoryFilterView) {
            ((CategoryFilterView) frameLayout).setOnClickListener(function0);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((b) D()).k.observe(this, new fb(10, new l11(this, 0)));
        ((b) D()).j.observe(this, new fb(10, new l11(this, 2)));
        ((b) D()).l.observe(this, new fb(10, new l11(this, 3)));
        ((b) D()).m.observe(this, new fb(10, new l11(this, 4)));
        ((b) D()).n.observe(this, new fb(10, new l11(this, 5)));
    }

    public final void K() {
        FrameLayout frameLayout = ((w6) C()).r;
        frameLayout.getClass();
        if (goa.k(frameLayout)) {
            return;
        }
        FrameLayout frameLayout2 = this.F;
        if (frameLayout2 == null) {
            Intrinsics.h("filterView");
            throw null;
        }
        Rect rect = this.H;
        frameLayout2.getLocalVisibleRect(rect);
        CustomNestedScrollView customNestedScrollView = ((w6) C()).x;
        Rect rect2 = this.I;
        customNestedScrollView.getLocalVisibleRect(rect2);
        if (rect2.intersect(rect)) {
            L();
            return;
        }
        ViewGroup viewGroup = this.G;
        if (viewGroup == null) {
            Intrinsics.h("filterBarView");
            throw null;
        }
        if (viewGroup.getVisibility() == 4) {
            ViewGroup viewGroup2 = this.G;
            if (viewGroup2 == null) {
                Intrinsics.h("filterBarView");
                throw null;
            }
            viewGroup2.setVisibility(0);
            ViewGroup viewGroup3 = this.G;
            if (viewGroup3 == null) {
                Intrinsics.h("filterBarView");
                throw null;
            }
            viewGroup3.setAlpha(0.0f);
            ViewGroup viewGroup4 = this.G;
            if (viewGroup4 != null) {
                viewGroup4.animate().alpha(1.0f).setDuration(300L).start();
            } else {
                Intrinsics.h("filterBarView");
                throw null;
            }
        }
    }

    public final void L() {
        ViewGroup viewGroup = this.G;
        if (viewGroup == null) {
            Intrinsics.h("filterBarView");
            throw null;
        }
        if (viewGroup.getVisibility() == 4) {
            return;
        }
        ViewGroup viewGroup2 = this.G;
        if (viewGroup2 == null) {
            Intrinsics.h("filterBarView");
            throw null;
        }
        viewGroup2.animate().cancel();
        ViewGroup viewGroup3 = this.G;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(4);
        } else {
            Intrinsics.h("filterBarView");
            throw null;
        }
    }

    public final void M() {
        FrameLayout frameLayout = ((w6) C()).r;
        frameLayout.getClass();
        if (goa.k(frameLayout)) {
            FrameLayout frameLayout2 = ((w6) C()).r;
            frameLayout2.getClass();
            frameLayout2.setVisibility(4);
            FrameLayout frameLayout3 = this.F;
            if (frameLayout3 == null) {
                Intrinsics.h("filterView");
                throw null;
            }
            frameLayout3.setBackgroundResource(R.color.transparent);
            FrameLayout frameLayout4 = ((w6) C()).r;
            FrameLayout frameLayout5 = this.F;
            if (frameLayout5 == null) {
                Intrinsics.h("filterView");
                throw null;
            }
            frameLayout4.removeView(frameLayout5);
            FrameLayout frameLayout6 = ((w6) C()).u;
            FrameLayout frameLayout7 = this.F;
            if (frameLayout7 == null) {
                Intrinsics.h("filterView");
                throw null;
            }
            frameLayout6.addView(frameLayout7);
            FrameLayout frameLayout8 = ((w6) C()).u;
            frameLayout8.getClass();
            u8b.a(frameLayout8, -1, -2);
            K();
        }
    }

    public final Drawable N() {
        if (!O()) {
            return new lg4();
        }
        return new asa(new float[]{0.0f, 0.41444f, 0.82889f}, new int[]{Color.parseColor("#66AD0D0D"), Color.parseColor("#00AD0D0D"), 0});
    }

    public final boolean O() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((b) D()).g("main_scene", "categories");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "categories", this.D, null, false, null, com.newleaf.app.android.victor.fcm.b.d, 56);
        com.newleaf.app.android.victor.fcm.b.d = null;
        lt8.a.s1("categories");
    }
}
