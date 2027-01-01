package com.newleaf.app.android.victor.library.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.viewmodel.e;
import defpackage.ds5;
import defpackage.goa;
import defpackage.h63;
import defpackage.i5;
import defpackage.j2b;
import defpackage.mlb;
import defpackage.ql9;
import defpackage.ubb;
import defpackage.v37;
import defpackage.w7b;
import defpackage.x27;
import defpackage.z02;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/library/widget/NewMyListWatchListEditView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/library/viewmodel/e;", "w", "Lcom/newleaf/app/android/victor/library/viewmodel/e;", "getViewModel", "()Lcom/newleaf/app/android/victor/library/viewmodel/e;", "setViewModel", "(Lcom/newleaf/app/android/victor/library/viewmodel/e;)V", "viewModel", "Lds5;", "x", "Lds5;", "getLifecycleOwner", "()Lds5;", "setLifecycleOwner", "(Lds5;)V", "lifecycleOwner", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewMyListWatchListEditView extends ConstraintLayout {
    public static final /* synthetic */ int z = 0;
    public ubb s;
    public ObservableListMultiTypeAdapter t;
    public NewMyListDeleteView u;
    public final LinkedHashSet v;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public e viewModel;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public ds5 lifecycleOwner;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListWatchListEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.v = new LinkedHashSet();
    }

    @Nullable
    public final ds5 getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @Nullable
    public final e getViewModel() {
        return this.viewModel;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        TextView textView;
        super.onAttachedToWindow();
        if (this.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_new_my_list_watchlist_edit_layout, this, true);
            w7bVarC.getClass();
            this.s = (ubb) w7bVarC;
        }
        ubb ubbVar = this.s;
        if (ubbVar == null || (textView = ubbVar.r) == null) {
            return;
        }
        goa.n(new v37(this, 0), textView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        RecyclerView recyclerView;
        ubb ubbVar = this.s;
        if (ubbVar != null && (recyclerView = ubbVar.q) != null) {
            recyclerView.setAdapter(null);
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.t;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.t = null;
        super.onDetachedFromWindow();
    }

    public final void q() {
        View view;
        RecyclerView recyclerView;
        if (getVisibility() == 4) {
            return;
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.FALSE);
        NewMyListDeleteView newMyListDeleteView = this.u;
        if (newMyListDeleteView != null) {
            newMyListDeleteView.q();
        }
        ubb ubbVar = this.s;
        if (ubbVar != null && (recyclerView = ubbVar.q) != null) {
            recyclerView.stopScroll();
        }
        if (this.y - getY() <= 0.0f) {
            r();
            return;
        }
        float translationY = getTranslationY();
        int iE = goa.e(40.0f);
        ubb ubbVar2 = this.s;
        if (ubbVar2 == null || (view = ubbVar2.t) == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new x27(this, translationY, view, iE, 1));
        valueAnimatorOfFloat.addListener(new i5(this, 12));
        valueAnimatorOfFloat.start();
    }

    public final void r() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        View view;
        setVisibility(4);
        setTranslationY(0.0f);
        ubb ubbVar = this.s;
        if (ubbVar != null && (view = ubbVar.t) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = 0;
                view.setLayoutParams(layoutParams);
            }
        }
        ubb ubbVar2 = this.s;
        if (ubbVar2 != null && (recyclerView2 = ubbVar2.q) != null) {
            ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
            if (layoutParams2 == null) {
                j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            } else {
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = goa.e(12.0f);
                recyclerView2.setLayoutParams(layoutParams3);
            }
        }
        this.v.clear();
        e eVar = this.viewModel;
        if (eVar != null) {
            eVar.A = false;
        }
        ubb ubbVar3 = this.s;
        if (ubbVar3 != null && (recyclerView = ubbVar3.q) != null) {
            recyclerView.scrollToPosition(0);
        }
        t();
    }

    public final void s(int i2) {
        RecyclerView recyclerView;
        TextView textView;
        if (this.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_new_my_list_watchlist_edit_layout, this, true);
            w7bVarC.getClass();
            this.s = (ubb) w7bVarC;
        }
        ubb ubbVar = this.s;
        if (ubbVar != null && (textView = ubbVar.r) != null) {
            goa.n(new v37(this, 0), textView);
        }
        e eVar = this.viewModel;
        if (eVar == null) {
            return;
        }
        if (this.t == null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(eVar.w);
            observableListMultiTypeAdapter.register(SeriesCombineInfo.class, (ItemViewDelegate) new mlb(this.lifecycleOwner, new h63(26, eVar, this), new NewMyListWatchListEditView$initRecyclerView$1$2(this)));
            this.t = observableListMultiTypeAdapter;
        }
        ubb ubbVar2 = this.s;
        if (ubbVar2 == null || (recyclerView = ubbVar2.q) == null) {
            return;
        }
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.addItemDecoration(new ql9(0, 0, 0, goa.e(12.0f), 0, goa.e(i2), null, 87));
        }
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.t);
    }

    public final void setLifecycleOwner(@Nullable ds5 ds5Var) {
        this.lifecycleOwner = ds5Var;
    }

    public final void setViewModel(@Nullable e eVar) {
        this.viewModel = eVar;
    }

    public final void t() {
        e eVar = this.viewModel;
        if (eVar == null) {
            return;
        }
        boolean z2 = eVar.A;
        LinkedHashSet linkedHashSet = this.v;
        int iMax = z2 ? Math.max(eVar.y, linkedHashSet.size()) : linkedHashSet.size();
        NewMyListDeleteView newMyListDeleteView = this.u;
        if (newMyListDeleteView != null) {
            newMyListDeleteView.r(iMax, eVar.A);
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.t;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMyListWatchListEditView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMyListWatchListEditView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ NewMyListWatchListEditView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
