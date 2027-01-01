package com.newleaf.app.android.victor.library.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.e;
import defpackage.a37;
import defpackage.b37;
import defpackage.ds5;
import defpackage.goa;
import defpackage.ib;
import defpackage.tbb;
import defpackage.w27;
import defpackage.w7b;
import defpackage.x27;
import defpackage.z02;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\b\u0007*\u0001&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/library/widget/NewMyListEditView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleRes", "", "setTitle", "(I)V", "Lcom/newleaf/app/android/victor/library/viewmodel/e;", "t", "Lcom/newleaf/app/android/victor/library/viewmodel/e;", "getViewModel", "()Lcom/newleaf/app/android/victor/library/viewmodel/e;", "setViewModel", "(Lcom/newleaf/app/android/victor/library/viewmodel/e;)V", "viewModel", "Lds5;", "u", "Lds5;", "getMLifecycleOwner", "()Lds5;", "setMLifecycleOwner", "(Lds5;)V", "mLifecycleOwner", "", "v", "F", "getDownAnimateOffset", "()F", "setDownAnimateOffset", "(F)V", "downAnimateOffset", "a37", "x", "Lkotlin/Lazy;", "getSmoothScroller", "()La37;", "smoothScroller", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewMyListEditView extends ConstraintLayout {
    public static final /* synthetic */ int y = 0;
    public tbb s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public e viewModel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ds5 mLifecycleOwner;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public float downAnimateOffset;
    public NewMyListDeleteView w;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy smoothScroller;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.smoothScroller = a.b(new ib(context, 11));
    }

    private final a37 getSmoothScroller() {
        return (a37) this.smoothScroller.getValue();
    }

    public final float getDownAnimateOffset() {
        return this.downAnimateOffset;
    }

    @Nullable
    public final ds5 getMLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    @Nullable
    public final e getViewModel() {
        return this.viewModel;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_new_my_list_layout, this, true);
            w7bVarC.getClass();
            this.s = (tbb) w7bVarC;
        }
        tbb tbbVar = this.s;
        if (tbbVar != null) {
            goa.n(new w27(this, 0), tbbVar.r);
        }
    }

    public final void q() {
        View view;
        RecyclerView recyclerView;
        ArrayList arrayList;
        if (getVisibility() == 4) {
            return;
        }
        if (this.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_new_my_list_layout, this, true);
            w7bVarC.getClass();
            this.s = (tbb) w7bVarC;
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.FALSE);
        e eVar = this.viewModel;
        if (eVar != null && (arrayList = eVar.f2124h) != null) {
            arrayList.clear();
        }
        e eVar2 = this.viewModel;
        if (eVar2 != null) {
            eVar2.z = false;
        }
        NewMyListDeleteView newMyListDeleteView = this.w;
        if (newMyListDeleteView != null) {
            newMyListDeleteView.q();
        }
        tbb tbbVar = this.s;
        if (tbbVar != null && (recyclerView = tbbVar.q) != null) {
            recyclerView.stopScroll();
        }
        if (this.downAnimateOffset - getY() <= 0.0f) {
            setVisibility(4);
            r();
            return;
        }
        float translationY = getTranslationY();
        int iA = z69.a(40.0f);
        tbb tbbVar2 = this.s;
        if (tbbVar2 == null || (view = tbbVar2.t) == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new x27(this, translationY, view, iA, 0));
        valueAnimatorOfFloat.addListener(new b37(this, view));
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        RecyclerView recyclerView;
        q adapter;
        try {
            e eVar = this.viewModel;
            if (eVar != null) {
                ObservableArrayList observableArrayList = eVar.v;
                int size = observableArrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    T t = observableArrayList.get(i2);
                    i2++;
                    LibraryBookBean libraryBookBean = (LibraryBookBean) t;
                    if (libraryBookBean != null) {
                        libraryBookBean.setCheck(false);
                    }
                }
                tbb tbbVar = this.s;
                if (tbbVar == null || (recyclerView = tbbVar.q) == null || (adapter = recyclerView.getAdapter()) == null) {
                    return;
                }
                adapter.notifyItemRangeChanged(0, observableArrayList.size());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void s() {
        e eVar = this.viewModel;
        if (eVar == null) {
            return;
        }
        ArrayList arrayList = eVar.f2124h;
        int iMax = eVar.z ? Math.max(eVar.x, arrayList.size()) : arrayList.size();
        NewMyListDeleteView newMyListDeleteView = this.w;
        if (newMyListDeleteView != null) {
            newMyListDeleteView.r(iMax, eVar.z);
        }
    }

    public final void setDownAnimateOffset(float f) {
        this.downAnimateOffset = f;
    }

    public final void setMLifecycleOwner(@Nullable ds5 ds5Var) {
        this.mLifecycleOwner = ds5Var;
    }

    public final void setTitle(int titleRes) {
        TextView textView;
        if (this.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_new_my_list_layout, this, true);
            w7bVarC.getClass();
            this.s = (tbb) w7bVarC;
        }
        tbb tbbVar = this.s;
        if (tbbVar == null || (textView = tbbVar.s) == null) {
            return;
        }
        textView.setText(titleRes);
    }

    public final void setViewModel(@Nullable e eVar) {
        this.viewModel = eVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMyListEditView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMyListEditView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ NewMyListEditView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
