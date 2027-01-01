package com.newleaf.app.android.victor.library.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.c;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import defpackage.ct6;
import defpackage.ds5;
import defpackage.gbb;
import defpackage.goa;
import defpackage.i5;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ks6;
import defpackage.m96;
import defpackage.p52;
import defpackage.ql9;
import defpackage.ws6;
import defpackage.xr2;
import defpackage.ya;
import defpackage.ys6;
import defpackage.zo0;
import defpackage.zs6;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/library/widget/MyListBooksEditView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lgbb;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getBinding", "()Lgbb;", "binding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyListBooksEditView extends ConstraintLayout {
    public static final /* synthetic */ int C = 0;
    public ValueAnimator A;
    public float B;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy binding;
    public ObservableListMultiTypeAdapter t;
    public NewMyListDeleteView u;
    public c v;
    public String w;
    public boolean x;
    public final LinkedHashSet y;
    public ValueAnimator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListBooksEditView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.binding = a.b(new xr2(this, 15));
        this.w = "";
        this.y = new LinkedHashSet();
    }

    private final gbb getBinding() {
        return (gbb) this.binding.getValue();
    }

    public static void q(MyListBooksEditView myListBooksEditView, float f, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
        myListBooksEditView.setTranslationY(((myListBooksEditView.B - f) * fFloatValue) + f);
        RecyclerView recyclerView = myListBooksEditView.getBinding().r;
        recyclerView.getClass();
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams == null) {
            j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = m96.c(goa.e(40.0f) * fFloatValue) + goa.e(12.0f);
        recyclerView.setLayoutParams(layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        r(false);
        super.onDetachedFromWindow();
    }

    public final void r(boolean z) {
        if (!z || this.A == null) {
            final float translationY = getTranslationY();
            ValueAnimator valueAnimator = this.z;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.A;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            if (getVisibility() == 0) {
                NewMyListDeleteView newMyListDeleteView = this.u;
                if (newMyListDeleteView != null) {
                    newMyListDeleteView.q();
                }
                NewMyListDeleteView newMyListDeleteView2 = this.u;
                if (newMyListDeleteView2 != null) {
                    newMyListDeleteView2.setOnActionListener(null);
                }
                this.u = null;
                getBinding().r.stopScroll();
                LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.FALSE);
                if (!z || !isAttachedToWindow()) {
                    s();
                    return;
                }
                setTranslationY(translationY);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(400L);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xs6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        MyListBooksEditView.q(this.a, translationY, valueAnimator3);
                    }
                });
                valueAnimatorOfFloat.addListener(new i5(this, 11));
                valueAnimatorOfFloat.start();
                this.A = valueAnimatorOfFloat;
            }
        }
    }

    public final void s() {
        setVisibility(4);
        setTranslationY(0.0f);
        this.B = 0.0f;
        RecyclerView recyclerView = getBinding().r;
        recyclerView.getClass();
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams == null) {
            j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = goa.e(12.0f);
        recyclerView.setLayoutParams(layoutParams2);
        getBinding().r.setAdapter(null);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.t;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.t = null;
        this.y.clear();
        this.x = false;
    }

    public final void t(FragmentActivity fragmentActivity, ds5 ds5Var, c cVar, String str, String str2, int i2, int i3, int i4, RecyclerView recyclerView, int i5) {
        FragmentActivity fragmentActivity2;
        ds5Var.getClass();
        cVar.getClass();
        str.getClass();
        ct6 ct6VarM = cVar.m(str);
        if (ct6VarM == null) {
            return;
        }
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.v = cVar;
        this.w = str;
        this.x = false;
        this.y.clear();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.t;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = new ObservableListMultiTypeAdapter(ct6VarM.a);
        observableListMultiTypeAdapter2.register(LibraryBookBean.class, (ItemViewDelegate) new ws6(ds5Var, str, true, new ks6(this, 1), new ya(this, 17)));
        this.t = observableListMultiTypeAdapter2;
        getBinding().t.setText(str2);
        getBinding().s.setOnClickListener(new zo0(6, ct6VarM, this));
        RecyclerView recyclerView2 = getBinding().r;
        recyclerView2.setItemAnimator(null);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        while (recyclerView2.getItemDecorationCount() > 0) {
            recyclerView2.removeItemDecorationAt(0);
        }
        recyclerView2.addItemDecoration(new ql9(0, 0, 0, goa.e(12.0f), 0, goa.e(i4), null, 87));
        recyclerView2.setAdapter(this.t);
        v layoutManager = recyclerView2.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i2, i3);
        }
        NewMyListDeleteView newMyListDeleteView = (NewMyListDeleteView) fragmentActivity.getWindow().findViewById(R.id.new_my_list_delete_view_id);
        if (newMyListDeleteView == null) {
            fragmentActivity2 = fragmentActivity;
            newMyListDeleteView = new NewMyListDeleteView(fragmentActivity2, null);
            newMyListDeleteView.setId(R.id.new_my_list_delete_view_id);
            fragmentActivity2.getWindow().addContentView(newMyListDeleteView, new ViewGroup.LayoutParams(-1, -1));
        } else {
            fragmentActivity2 = fragmentActivity;
        }
        NewMyListDeleteView newMyListDeleteView2 = newMyListDeleteView;
        newMyListDeleteView2.setOnActionListener(new p52(ct6VarM, this, fragmentActivity2, newMyListDeleteView2, str, cVar));
        newMyListDeleteView2.setVisibility(0);
        this.u = newMyListDeleteView2;
        u();
        setVisibility(0);
        setTranslationY(0.0f);
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i6 = i5 - iArr[1];
        float f = i6 >= 0 ? i6 : 0;
        this.B = f;
        if (f != 0.0f) {
            float alpha = recyclerView.getAlpha();
            setTranslationY(f);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addUpdateListener(new ys6(this, f, recyclerView, alpha));
            valueAnimatorOfFloat.addListener(new zs6(recyclerView, alpha, this));
            valueAnimatorOfFloat.start();
            this.z = valueAnimatorOfFloat;
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.TRUE);
    }

    public final void u() {
        int size;
        ct6 ct6VarM;
        NewMyListDeleteView newMyListDeleteView = this.u;
        if (newMyListDeleteView != null) {
            if (this.x) {
                c cVar = this.v;
                size = (cVar == null || (ct6VarM = cVar.m(this.w)) == null) ? 0 : ct6VarM.c;
            } else {
                size = this.y.size();
            }
            newMyListDeleteView.r(size, this.x);
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.t;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MyListBooksEditView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ MyListBooksEditView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
