package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x27 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ConstraintLayout e;

    public /* synthetic */ x27(ConstraintLayout constraintLayout, float f, View view, int i2, int i3) {
        this.a = i3;
        this.e = constraintLayout;
        this.b = f;
        this.c = view;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        int i2 = this.a;
        int i3 = this.d;
        View view = this.c;
        float f = this.b;
        ConstraintLayout constraintLayout = this.e;
        switch (i2) {
            case 0:
                NewMyListEditView newMyListEditView = (NewMyListEditView) constraintLayout;
                int i4 = NewMyListEditView.y;
                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                newMyListEditView.setTranslationY(((newMyListEditView.downAnimateOffset - f) * fFloatValue) + f);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    break;
                } else {
                    float f2 = i3 * fFloatValue;
                    layoutParams.height = m96.c(f2);
                    view.setLayoutParams(layoutParams);
                    tbb tbbVar = newMyListEditView.s;
                    if (tbbVar != null && (recyclerView = tbbVar.q) != null) {
                        ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
                        if (layoutParams2 == null) {
                            j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        } else {
                            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = m96.c(f2) + z69.a(12.0f);
                            recyclerView.setLayoutParams(layoutParams3);
                        }
                        break;
                    }
                }
                break;
            default:
                NewMyListWatchListEditView newMyListWatchListEditView = (NewMyListWatchListEditView) constraintLayout;
                int i5 = NewMyListWatchListEditView.z;
                float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                newMyListWatchListEditView.setTranslationY(((newMyListWatchListEditView.y - f) * fFloatValue2) + f);
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if (layoutParams4 == null) {
                    j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    break;
                } else {
                    float f3 = i3 * fFloatValue2;
                    layoutParams4.height = m96.c(f3);
                    view.setLayoutParams(layoutParams4);
                    ubb ubbVar = newMyListWatchListEditView.s;
                    if (ubbVar != null && (recyclerView2 = ubbVar.q) != null) {
                        ViewGroup.LayoutParams layoutParams5 = recyclerView2.getLayoutParams();
                        if (layoutParams5 == null) {
                            j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        } else {
                            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                            ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = m96.c(f3) + goa.e(12.0f);
                            recyclerView2.setLayoutParams(layoutParams6);
                        }
                        break;
                    }
                }
                break;
        }
    }
}
