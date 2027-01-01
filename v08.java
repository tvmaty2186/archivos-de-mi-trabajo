package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v08 extends s {
    public final int a;
    public final int b;

    public v08(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        int iNextIndex;
        List<Object> items;
        rect.getClass();
        wp8Var.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        GridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof GridLayoutManager.LayoutParams ? (GridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        v layoutManager = recyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            int i2 = gridLayoutManager.b;
            if (layoutParams2.f == i2) {
                rect.set(0, 0, 0, 0);
                return;
            }
            int i3 = layoutParams2.e;
            int i4 = this.a;
            int i5 = (i3 * i4) / i2;
            int i6 = i4 - (((i3 + 1) * i4) / i2);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            q adapter = recyclerView.getAdapter();
            MultiTypeAdapter multiTypeAdapter = adapter instanceof MultiTypeAdapter ? (MultiTypeAdapter) adapter : null;
            if (multiTypeAdapter != null && (items = multiTypeAdapter.getItems()) != null) {
                ListIterator<Object> listIterator = items.listIterator(items.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (listIterator.previous() instanceof HallBookBean) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
            } else {
                iNextIndex = -1;
                break;
            }
            rect.set(i5, 0, i6, (childAdapterPosition == -1 || iNextIndex == -1 || childAdapterPosition / i2 != iNextIndex / i2) ? this.b : 0);
        }
    }
}
