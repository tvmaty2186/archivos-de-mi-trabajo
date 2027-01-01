package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ql9 extends s {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final List g;

    public /* synthetic */ ql9(int i2, int i3, int i4, int i5, int i6, int i7, ArrayList arrayList, int i8) {
        this((i8 & 1) != 0 ? 0 : i2, (i8 & 2) != 0 ? 0 : i3, (i8 & 4) != 0 ? 0 : i4, (i8 & 8) != 0 ? 0 : i5, (i8 & 16) != 0 ? 0 : i6, (i8 & 32) != 0 ? 0 : i7, (i8 & 64) != 0 ? null : arrayList);
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.getClass();
        wp8Var.getClass();
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        q adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (itemCount == 0) {
            return;
        }
        v layoutManager = recyclerView.getLayoutManager();
        boolean z = layoutManager instanceof LinearLayoutManager;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = this.b;
        int i5 = this.a;
        if (z) {
            boolean z2 = ((LinearLayoutManager) layoutManager).getOrientation() == 0;
            int i6 = this.e;
            if (i6 == 0 || childLayoutPosition != 0) {
                int i7 = this.f;
                if (i7 == 0 || childLayoutPosition != itemCount - 1) {
                    List list = this.g;
                    if (list != null ? list.contains(Integer.valueOf(childLayoutPosition)) : false) {
                        rect.set(0, 0, 0, 0);
                    } else {
                        rect.top = i4;
                        rect.left = i5;
                        rect.right = i3;
                        rect.bottom = i2;
                    }
                } else {
                    rect.left = i5;
                    rect.top = i4;
                    if (z2) {
                        i3 = i7;
                    }
                    rect.right = i3;
                    if (!z2) {
                        i2 = i7;
                    }
                    rect.bottom = i2;
                }
            } else {
                if (z2) {
                    i5 = i6;
                }
                rect.left = i5;
                if (!z2) {
                    i4 = i6;
                }
                rect.top = i4;
                rect.right = i3;
                rect.bottom = i2;
            }
        } else {
            rect.top = i4;
            rect.left = i5;
            rect.right = i3;
            rect.bottom = i2;
        }
        u8b.c(rect);
    }

    public ql9(int i2, int i3, int i4, int i5, int i6, int i7, List list) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i7;
        this.g = list;
    }
}
