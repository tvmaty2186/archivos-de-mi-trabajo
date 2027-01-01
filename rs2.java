package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.TryCrashStaggeredGridLayoutManager;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rs2 extends s {
    public final StaggeredGridLayoutManager a;
    public final c b;
    public final int c;
    public final boolean d;
    public final boolean e;

    public rs2(TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager, c cVar, boolean z, boolean z2, int i2) {
        cVar = (i2 & 2) != 0 ? null : cVar;
        z = (i2 & 8) != 0 ? false : z;
        z2 = (i2 & 16) != 0 ? false : z2;
        tryCrashStaggeredGridLayoutManager.getClass();
        this.a = tryCrashStaggeredGridLayoutManager;
        this.b = cVar;
        this.c = 0;
        this.d = z;
        this.e = z2;
    }

    public static /* synthetic */ void g(rs2 rs2Var, Rect rect, int i2, int i3, int i4) {
        rs2Var.f(rect, i2, i3, i4, hf4.d());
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
        List<Object> items;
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
        if (!layoutParams2.f) {
            c cVar = this.b;
            int i2 = cVar != null ? cVar.v : this.c;
            boolean z = this.d;
            if (i2 == 9) {
                if (!z) {
                    g(this, rect, hf4.f(), layoutParams2.a(), ((Number) hf4.d.getValue()).intValue());
                    return;
                } else {
                    f(rect, z69.a(4.0f), layoutParams2.a(), z69.a(4.0f), z69.a(8.0f));
                    u8b.c(rect);
                    return;
                }
            }
            if (i2 == 10) {
                if (z) {
                    f(rect, z69.a(4.0f), layoutParams2.a(), z69.a(4.0f), z69.a(8.0f));
                    return;
                } else {
                    f(rect, hf4.f(), layoutParams2.a(), hf4.f(), this.e ? z69.a(8.0f) : hf4.d());
                    return;
                }
            }
            if (i2 != 12) {
                g(this, rect, ((Number) hf4.a.getValue()).intValue(), layoutParams2.a(), ((Number) hf4.d.getValue()).intValue());
                return;
            } else if (z) {
                f(rect, z69.a(4.0f), layoutParams2.a(), z69.a(4.0f), z69.a(8.0f));
                return;
            } else {
                g(this, rect, hf4.f(), layoutParams2.a(), ((Number) hf4.d.getValue()).intValue());
                return;
            }
        }
        q adapter = recyclerView.getAdapter();
        Object objR = null;
        MultiTypeAdapter multiTypeAdapter = adapter instanceof MultiTypeAdapter ? (MultiTypeAdapter) adapter : null;
        if (multiTypeAdapter != null && (items = multiTypeAdapter.getItems()) != null) {
            objR = CollectionsKt.R(childLayoutPosition, items);
        }
        if (objR instanceof pd9) {
            rect.set(0, childLayoutPosition == 0 ? 0 : z69.a(24.0f), 0, 0);
            return;
        }
        if (objR instanceof qf4) {
            rect.left = 0;
            rect.top = z69.a(4.0f);
            rect.right = 0;
            rect.bottom = 0;
            return;
        }
        if (objR instanceof xd4) {
            rect.left = 0;
            rect.top = ((xd4) objR).a == 0 ? 0 : z69.a(8.0f);
            rect.right = 0;
            rect.bottom = 0;
            return;
        }
        rect.left = 0;
        rect.top = childLayoutPosition == 0 ? 0 : hf4.d();
        rect.right = 0;
        rect.bottom = 0;
    }
}
