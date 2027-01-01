package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m27 extends s {
    public final a a;
    public final e27 b;
    public final int c = z69.a(5.0f);
    public final int d = z69.a(4.0f);
    public final int e = z69.a(32.0f);
    public final int f = z69.a(16.0f);

    public m27(a aVar, e27 e27Var) {
        this.a = aVar;
        this.b = e27Var;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        int i2;
        int i3;
        rect.getClass();
        wp8Var.getClass();
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        a aVar = this.a;
        ObservableArrayList observableArrayList = aVar.g;
        boolean z = CollectionsKt.R(childLayoutPosition, observableArrayList) instanceof LibraryBookBean;
        int i4 = this.d;
        if (!z) {
            rect.set(0, 0, 0, i4);
            return;
        }
        List listL0 = CollectionsKt.l0(observableArrayList, childLayoutPosition);
        if ((listL0 instanceof Collection) && listL0.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = listL0.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if ((it.next() instanceof LibraryBookBean) && (i2 = i2 + 1) < 0) {
                    cd1.m();
                    throw null;
                }
            }
        }
        if (observableArrayList == null || !observableArrayList.isEmpty()) {
            int size = observableArrayList.size();
            i3 = 0;
            int i5 = 0;
            while (i5 < size) {
                T t = observableArrayList.get(i5);
                i5++;
                if ((t instanceof LibraryBookBean) && (i3 = i3 + 1) < 0) {
                    cd1.m();
                    throw null;
                }
            }
        } else {
            i3 = 0;
        }
        int iIntValue = ((Number) this.b.invoke()).intValue();
        if (iIntValue < 1) {
            iIntValue = 1;
        }
        if (i2 >= ((i3 - 1) / iIntValue) * iIntValue) {
            i4 = Intrinsics.b(aVar.f2116h.getValue(), Boolean.TRUE) ? this.f : this.e;
        }
        rect.set(this.c, 0, 0, i4);
        u8b.c(rect);
    }
}
