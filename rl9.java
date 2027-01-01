package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rl9 extends s {
    public int a;
    public final int b;
    public int c;
    public final int d;
    public final int e;
    public final boolean f;

    public rl9(int i2, int i3, int i4, int i5) {
        this.f = false;
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
    }

    public final void f(Rect rect, int i2, int i3) {
        int i4 = this.b;
        int i5 = this.e;
        if (i5 != 0 && i2 == i3 - 1) {
            rect.left = this.a;
            rect.top = i4;
            rect.right = this.c;
            rect.bottom = i5;
            return;
        }
        if (this.f && i3 != 0 && i3 - 1 == i2) {
            rect.set(0, 0, 0, 0);
            return;
        }
        rect.top = i4;
        rect.left = this.a;
        rect.right = this.c;
        rect.bottom = this.d;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        f(rect, recyclerView.getChildLayoutPosition(view), recyclerView.getAdapter().getItemCount());
    }

    public rl9(int i2, int i3, int i4, int i5, int i6) {
        this(i3, i4, i5, 0);
        this.e = i2;
    }

    public rl9(int i2, int i3, int i4, boolean z) {
        this(i2, 0, i3, i4);
        this.f = z;
    }
}
