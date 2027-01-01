package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.s;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dg4 extends s {
    public final StaggeredGridLayoutManager a;
    public final boolean b;

    public dg4(StaggeredGridLayoutManager staggeredGridLayoutManager, boolean z) {
        this.a = staggeredGridLayoutManager;
        this.b = z;
    }

    public final void f(Rect rect, int i2, int i3, int i4, int i5) {
        int i6 = this.a.a;
        int i7 = i6 - 1;
        float f = ((i5 * 2) + (i2 * i7)) / i6;
        float f2 = i3;
        float f3 = i5;
        float f4 = ((((f - f3) - f3) * f2) / i7) + f3;
        rect.set((int) f4, 0, (int) (f - f4), i4);
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.getClass();
        wp8Var.getClass();
        super.getItemOffsets(rect, view, recyclerView, wp8Var);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        if (!(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            rect.left = 0;
            rect.top = childLayoutPosition == 0 ? 0 : hf4.d();
            rect.right = 0;
            rect.bottom = 0;
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        if (layoutParams2.f) {
            rect.left = 0;
            rect.top = childLayoutPosition == 0 ? 0 : hf4.d();
            rect.right = 0;
            rect.bottom = 0;
            return;
        }
        if (this.b) {
            f(rect, goa.e(4.0f), layoutParams2.a(), goa.e(4.0f), goa.e(8.0f));
        } else {
            f(rect, hf4.f(), layoutParams2.a(), hf4.f(), hf4.d());
        }
    }
}
