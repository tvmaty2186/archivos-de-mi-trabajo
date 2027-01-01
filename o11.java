package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.hall.category.CategoryFilterActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o11 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ CategoryFilterActivity b;

    public /* synthetic */ o11(CategoryFilterActivity categoryFilterActivity, int i2) {
        this.a = i2;
        this.b = categoryFilterActivity;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        CategoryFilterActivity categoryFilterActivity = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                int i11 = CategoryFilterActivity.J;
                ((w6) categoryFilterActivity.C()).q.setPadding(0, view.getMeasuredHeight(), 0, 0);
                return;
            default:
                view.removeOnLayoutChangeListener(this);
                FrameLayout frameLayout = categoryFilterActivity.F;
                if (frameLayout == null) {
                    Intrinsics.h("filterView");
                    throw null;
                }
                frameLayout.setTranslationY(-frameLayout.getMeasuredHeight());
                FrameLayout frameLayout2 = categoryFilterActivity.F;
                if (frameLayout2 == null) {
                    Intrinsics.h("filterView");
                    throw null;
                }
                frameLayout2.setAlpha(0.0f);
                FrameLayout frameLayout3 = categoryFilterActivity.F;
                if (frameLayout3 != null) {
                    frameLayout3.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).withEndAction(new c6(categoryFilterActivity, 11)).start();
                    return;
                } else {
                    Intrinsics.h("filterView");
                    throw null;
                }
        }
    }
}
