package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nl9 extends s {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public nl9(int i2, int i3, int i4, int i5) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.getClass();
        wp8Var.getClass();
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        v layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            int i2 = gridLayoutManager.b;
            int itemCount = gridLayoutManager.getItemCount();
            int i3 = i2 - 1;
            int i4 = this.a * i3;
            int i5 = this.b;
            float f = ((i5 * 2) + i4) / i2;
            float f2 = i5;
            float f3 = ((((f - f2) - f2) * (childLayoutPosition % i2)) / i3) + f2;
            float f4 = f - f3;
            if (childLayoutPosition / i2 == (itemCount - 1) / i2) {
                rect.left = (int) f3;
                rect.top = 0;
                rect.right = (int) f4;
                rect.bottom = this.d;
            } else {
                rect.left = (int) f3;
                rect.top = 0;
                rect.right = (int) f4;
                rect.bottom = this.c;
            }
            u8b.c(rect);
        }
    }
}
