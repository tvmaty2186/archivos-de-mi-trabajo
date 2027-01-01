package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i99 extends s {
    public final int a;
    public final int b;

    public i99(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.getClass();
        wp8Var.getClass();
        v layoutManager = recyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        GridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof GridLayoutManager.LayoutParams ? (GridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        int i2 = layoutParams2.f;
        int i3 = gridLayoutManager.b;
        if (i2 == i3) {
            return;
        }
        int i4 = layoutParams2.e;
        int i5 = this.a;
        int i6 = (i4 * i5) / i3;
        int i7 = i5 - (((i4 + 1) * i5) / i3);
        if (ji1.x()) {
            rect.left = i7;
            rect.right = i6;
        } else {
            rect.left = i6;
            rect.right = i7;
        }
        rect.bottom = this.b;
    }
}
