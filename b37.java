package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b37 extends AnimatorListenerAdapter {
    public final /* synthetic */ NewMyListEditView a;
    public final /* synthetic */ View b;

    public b37(NewMyListEditView newMyListEditView, View view) {
        this.a = newMyListEditView;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        animator.getClass();
        NewMyListEditView newMyListEditView = this.a;
        newMyListEditView.setVisibility(4);
        newMyListEditView.setTranslationY(0.0f);
        View view = this.b;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = 0;
        view.setLayoutParams(layoutParams);
        tbb tbbVar = newMyListEditView.s;
        if (tbbVar != null && (recyclerView2 = tbbVar.q) != null) {
            ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
            if (layoutParams2 == null) {
                j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            } else {
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = z69.a(12.0f);
                recyclerView2.setLayoutParams(layoutParams3);
            }
        }
        tbb tbbVar2 = newMyListEditView.s;
        if (tbbVar2 != null && (recyclerView = tbbVar2.q) != null) {
            recyclerView.scrollToPosition(0);
        }
        newMyListEditView.r();
    }
}
