package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class to2 extends s {
    public final GridLayoutManager a;
    public final List b;

    public to2(GridLayoutManager gridLayoutManager, ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        this.a = gridLayoutManager;
        this.b = observableArrayList;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        int childAdapterPosition;
        int iD;
        rect.getClass();
        wp8Var.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        GridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof GridLayoutManager.LayoutParams ? (GridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) == -1) {
            return;
        }
        int i2 = layoutParams2.f;
        GridLayoutManager gridLayoutManager = this.a;
        if (i2 == gridLayoutManager.b) {
            Object objR = CollectionsKt.R(childAdapterPosition, this.b);
            if (objR instanceof qf4) {
                iD = z69.a(4.0f);
            } else if (objR instanceof xd4) {
                if (((xd4) objR).a == 0) {
                    iD = 0;
                } else {
                    iD = z69.a(8.0f);
                }
            } else if (childAdapterPosition == 0) {
                iD = 0;
            } else {
                iD = hf4.d();
            }
            rect.set(0, iD, 0, 0);
            return;
        }
        int iA = z69.a(4.0f);
        int iA2 = z69.a(8.0f);
        int iA3 = z69.a(4.0f);
        int i3 = gridLayoutManager.b;
        int i4 = i3 - 1;
        int i5 = iA2 * 2;
        float f = ((iA * i4) + i5) / i3;
        float f2 = (((f - i5) * layoutParams2.e) / i4) + iA2;
        float f3 = f - f2;
        if (ji1.x()) {
            rect.set((int) f3, 0, (int) f2, iA3);
        } else {
            rect.set((int) f2, 0, (int) f3, iA3);
        }
    }
}
