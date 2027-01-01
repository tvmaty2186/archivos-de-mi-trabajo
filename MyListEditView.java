package com.newleaf.app.android.victor.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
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
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.view.DeleteLibraryView2;
import defpackage.ds5;
import defpackage.goa;
import defpackage.ht6;
import defpackage.ib;
import defpackage.ibb;
import defpackage.ji1;
import defpackage.l13;
import defpackage.l25;
import defpackage.w7b;
import defpackage.z02;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\b\u0007*\u0001&\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/library/widget/MyListEditView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "count", "", "setDeleteCount", "(I)V", "Lcom/newleaf/app/android/victor/library/viewmodel/d;", "t", "Lcom/newleaf/app/android/victor/library/viewmodel/d;", "getViewModel", "()Lcom/newleaf/app/android/victor/library/viewmodel/d;", "setViewModel", "(Lcom/newleaf/app/android/victor/library/viewmodel/d;)V", "viewModel", "Lds5;", "u", "Lds5;", "getMLifecycleOwner", "()Lds5;", "setMLifecycleOwner", "(Lds5;)V", "mLifecycleOwner", "", "v", "F", "getDownAnimateOffset", "()F", "setDownAnimateOffset", "(F)V", "downAnimateOffset", "ht6", "y", "Lkotlin/Lazy;", "getSmoothScroller", "()Lht6;", "smoothScroller", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyListEditView extends ConstraintLayout {
    public static final /* synthetic */ int z = 0;
    public ibb s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public d viewModel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ds5 mLifecycleOwner;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public float downAnimateOffset;
    public DeleteLibraryView2 w;
    public Pair x;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Lazy smoothScroller;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.smoothScroller = a.b(new ib(context, 7));
    }

    private final ht6 getSmoothScroller() {
        return (ht6) this.smoothScroller.getValue();
    }

    public static final void q(MyListEditView myListEditView, LibraryBookBean libraryBookBean, ImageView imageView, View view) {
        d dVar = myListEditView.viewModel;
        if (dVar != null) {
            ArrayList arrayList = dVar.f2122h;
            libraryBookBean.setCheck(!libraryBookBean.isCheck());
            if (libraryBookBean.isCheck()) {
                if (!arrayList.contains(libraryBookBean)) {
                    arrayList.add(libraryBookBean);
                }
            } else if (arrayList.contains(libraryBookBean)) {
                arrayList.remove(libraryBookBean);
            }
            u(libraryBookBean, imageView, view);
            DeleteLibraryView2 deleteLibraryView2 = myListEditView.w;
            if (deleteLibraryView2 != null) {
                deleteLibraryView2.setSelectAll(arrayList.size() == dVar.p.size());
            }
            myListEditView.setDeleteCount(arrayList.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDeleteCount(int count) {
        DeleteLibraryView2 deleteLibraryView2 = this.w;
        if (deleteLibraryView2 != null) {
            deleteLibraryView2.setDeleteCount(count);
        }
    }

    public static void u(LibraryBookBean libraryBookBean, ImageView imageView, View view) {
        if (libraryBookBean.isCheck()) {
            goa.s(view);
            imageView.setImageResource(R.drawable.icon_item_library_check_true3);
            imageView.setContentDescription(ji1.o(R.string.tags_selected_text));
        } else {
            goa.i(view);
            imageView.setImageResource(R.drawable.icon_item_library_check_none3);
            imageView.setContentDescription(ji1.o(R.string.description_unselected));
        }
    }

    public final float getDownAnimateOffset() {
        return this.downAnimateOffset;
    }

    @Nullable
    public final ds5 getMLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    @Nullable
    public final d getViewModel() {
        return this.viewModel;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        TextView textView;
        super.onAttachedToWindow();
        if (this.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_my_list_layout, this, true);
            w7bVarC.getClass();
            this.s = (ibb) w7bVarC;
        }
        ibb ibbVar = this.s;
        if (ibbVar == null || (textView = ibbVar.r) == null) {
            return;
        }
        goa.n(new l25(this, 5), textView);
    }

    public final void s() {
        RecyclerView recyclerView;
        ArrayList arrayList;
        if (getVisibility() == 4) {
            return;
        }
        if (this.s == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_my_list_layout, this, true);
            w7bVarC.getClass();
            this.s = (ibb) w7bVarC;
        }
        if (this.s != null) {
            setDeleteCount(0);
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.FALSE);
        d dVar = this.viewModel;
        if (dVar != null && (arrayList = dVar.f2122h) != null) {
            arrayList.clear();
        }
        DeleteLibraryView2 deleteLibraryView2 = this.w;
        if (deleteLibraryView2 != null) {
            deleteLibraryView2.r();
        }
        ibb ibbVar = this.s;
        if (ibbVar != null && (recyclerView = ibbVar.q) != null) {
            recyclerView.stopScroll();
        }
        if (this.downAnimateOffset - getY() <= 0.0f) {
            setVisibility(4);
            t();
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        viewPropertyAnimatorAnimate.setDuration(400L);
        viewPropertyAnimatorAnimate.translationY(this.downAnimateOffset);
        viewPropertyAnimatorAnimate.setListener(new l13(3, viewPropertyAnimatorAnimate, this));
        viewPropertyAnimatorAnimate.start();
    }

    public final void setDownAnimateOffset(float f) {
        this.downAnimateOffset = f;
    }

    public final void setMLifecycleOwner(@Nullable ds5 ds5Var) {
        this.mLifecycleOwner = ds5Var;
    }

    public final void setViewModel(@Nullable d dVar) {
        this.viewModel = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        RecyclerView recyclerView;
        q adapter;
        try {
            d dVar = this.viewModel;
            if (dVar != null) {
                ObservableArrayList observableArrayList = dVar.p;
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
                ibb ibbVar = this.s;
                if (ibbVar == null || (recyclerView = ibbVar.q) == null || (adapter = recyclerView.getAdapter()) == null) {
                    return;
                }
                adapter.notifyItemRangeChanged(0, observableArrayList.size());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyListEditView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyListEditView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MyListEditView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
