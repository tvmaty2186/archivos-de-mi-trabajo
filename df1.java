package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;
import com.crazymaple.reelshort.common.base.a;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class df1 extends s {
    public final /* synthetic */ int a = 0;
    public final int b = z69.a(5.0f);
    public final int c = z69.a(16.0f);
    public final int d = z69.a(16.0f);
    public final a e;

    public df1(com.crazymaple.reelshort.comic.bookdetails.viewmodel.a aVar) {
        this.e = aVar;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        GridLayoutManager gridLayoutManager;
        int i2;
        int i3 = this.a;
        int i4 = this.b;
        int i5 = this.c;
        int i6 = -1;
        a aVar = this.e;
        int i7 = this.d;
        rect.getClass();
        wp8Var.getClass();
        switch (i3) {
            case 0:
                int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
                ObservableArrayList observableArrayList = ((com.crazymaple.reelshort.comic.bookdetails.viewmodel.a) aVar).V;
                Object objR = CollectionsKt.R(childLayoutPosition, observableArrayList);
                if (objR instanceof BookInfoEntity) {
                    rect.set(0, 0, 0, 0);
                } else if (!(objR instanceof ze1)) {
                    int size = observableArrayList.size();
                    int i8 = 0;
                    int i9 = 0;
                    while (i9 < size) {
                        T t = observableArrayList.get(i9);
                        i9++;
                        if (t instanceof Float) {
                            i6 = i8;
                            break;
                        }
                        i8++;
                    }
                    v layoutManager = recyclerView.getLayoutManager();
                    gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                    i2 = gridLayoutManager != null ? gridLayoutManager.b : 3;
                    int i10 = (childLayoutPosition - i6) % i2;
                    rect.set(v10.b(i4, i10, i2, ((i2 - i10) * i5) / i2), 0, ((((i2 - 1) - i10) * i4) / i2) + (((i10 + 1) * i5) / i2), i7);
                    u8b.c(rect);
                } else {
                    rect.set(0, 0, 0, i7);
                }
                break;
            default:
                int childLayoutPosition2 = recyclerView.getChildLayoutPosition(view);
                ObservableArrayList observableArrayList2 = ((com.crazymaple.reelshort.novel.bookdetails.viewmodel.a) aVar).V;
                Object objR2 = CollectionsKt.R(childLayoutPosition2, observableArrayList2);
                if (objR2 instanceof BookInfoEntity) {
                    rect.set(0, 0, 0, 0);
                } else if (!(objR2 instanceof g97)) {
                    int size2 = observableArrayList2.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size2) {
                        T t2 = observableArrayList2.get(i12);
                        i12++;
                        if (t2 instanceof Float) {
                            i6 = i11;
                            break;
                        }
                        i11++;
                    }
                    v layoutManager2 = recyclerView.getLayoutManager();
                    gridLayoutManager = layoutManager2 instanceof GridLayoutManager ? (GridLayoutManager) layoutManager2 : null;
                    i2 = gridLayoutManager != null ? gridLayoutManager.b : 3;
                    int i13 = (childLayoutPosition2 - i6) % i2;
                    rect.set(v10.b(i4, i13, i2, ((i2 - i13) * i5) / i2), 0, ((((i2 - 1) - i13) * i4) / i2) + (((i13 + 1) * i5) / i2), i7);
                    u8b.c(rect);
                } else {
                    rect.set(0, 0, 0, i7);
                }
                break;
        }
    }

    public df1(com.crazymaple.reelshort.novel.bookdetails.viewmodel.a aVar) {
        this.e = aVar;
    }
}
