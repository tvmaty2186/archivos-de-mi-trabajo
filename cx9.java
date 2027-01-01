package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.SkuDetail;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cx9 extends s {
    public final zx9 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public cx9(zx9 zx9Var, int i2, int i3, int i4, int i5) {
        this.a = zx9Var;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.getClass();
        wp8Var.getClass();
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        ObservableArrayList observableArrayList = this.a.g;
        boolean z = CollectionsKt.R(childLayoutPosition, observableArrayList) instanceof SkuDetail;
        int i2 = this.c;
        if (!z) {
            rect.set(i2, 0, i2, this.d);
            return;
        }
        int size = observableArrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            T t = observableArrayList.get(i4);
            i4++;
            if (t instanceof SkuDetail) {
                int i5 = childLayoutPosition - i3;
                int i6 = this.b;
                int i7 = i6 - 1;
                int i8 = this.e;
                float f = i2;
                float f2 = ((2.0f * f) + (i7 * i8)) / i6;
                int i9 = i5 % i6;
                int i10 = i5 / i6;
                float f3 = ((((f2 - f) - f) * i9) / i7) + f;
                rect.set((int) f3, 0, (int) (f2 - f3), i8);
                u8b.c(rect);
            }
            i3++;
        }
        i3 = -1;
        int i11 = childLayoutPosition - i3;
        int i12 = this.b;
        int i13 = i12 - 1;
        int i14 = this.e;
        float f4 = i2;
        float f5 = ((2.0f * f4) + (i13 * i14)) / i12;
        int i15 = i11 % i12;
        int i16 = i11 / i12;
        float f6 = ((((f5 - f4) - f4) * i15) / i13) + f4;
        rect.set((int) f6, 0, (int) (f5 - f6), i14);
        u8b.c(rect);
    }
}
