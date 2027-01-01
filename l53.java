package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.d;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l53 extends s {
    public final /* synthetic */ int a;
    public final Object b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public l53(d dVar, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = dVar;
                this.c = z69.c ? 4 : 3;
                this.d = z69.a(5.0f);
                this.e = z69.a(16.0f);
                this.f = z69.a(11.0f);
                break;
            default:
                dVar.getClass();
                this.b = dVar;
                this.c = z69.c ? 4 : 3;
                this.d = z69.a(5.0f);
                this.e = z69.a(16.0f);
                this.f = z69.a(11.0f);
                break;
        }
    }

    public int f(int i2) {
        int i3 = 0;
        for (int i4 = i2 - 1; -1 < i4; i4--) {
            Object objR = CollectionsKt.R(i4, ((ObservableListMultiTypeAdapter) this.b).getItems());
            if (objR instanceof s58) {
                break;
            }
            if (objR instanceof r58) {
                i3++;
            }
        }
        return i3 % 2;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        int i2 = this.a;
        int i3 = -1;
        int i4 = this.f;
        int i5 = this.e;
        int i6 = this.d;
        int i7 = this.c;
        Object obj = this.b;
        switch (i2) {
            case 0:
                rect.getClass();
                wp8Var.getClass();
                int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
                if (((LibraryBookBean) CollectionsKt.R(childLayoutPosition, ((d) obj).p)) == null) {
                    rect.set(0, 0, 0, i4);
                } else {
                    int i8 = i7 - 1;
                    float f = i5;
                    float f2 = ((2.0f * f) + (i6 * i8)) / i7;
                    int i9 = childLayoutPosition % i7;
                    int i10 = childLayoutPosition / i7;
                    float f3 = ((((f2 - f) - f) * i9) / i8) + f;
                    rect.set((int) f3, 0, (int) (f2 - f3), i4);
                    u8b.c(rect);
                }
                break;
            case 1:
                rect.getClass();
                wp8Var.getClass();
                int childLayoutPosition2 = recyclerView.getChildLayoutPosition(view);
                ObservableArrayList observableArrayList = ((d) obj).n;
                us6 us6Var = (us6) CollectionsKt.R(childLayoutPosition2, observableArrayList);
                if ((us6Var instanceof rs6) || (us6Var instanceof ss6)) {
                    int size = observableArrayList.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size) {
                        T t = observableArrayList.get(i12);
                        i12++;
                        us6 us6Var2 = (us6) t;
                        if ((us6Var2 instanceof rs6) || (us6Var2 instanceof ss6)) {
                            i3 = i11;
                            break;
                        }
                        i11++;
                    }
                    int i13 = childLayoutPosition2 - i3;
                    int i14 = i7 - 1;
                    float f4 = i5;
                    float f5 = ((2.0f * f4) + (i6 * i14)) / i7;
                    int i15 = i13 % i7;
                    int i16 = i13 / i7;
                    float f6 = ((((f5 - f4) - f4) * i15) / i14) + f4;
                    rect.set((int) f6, 0, (int) (f5 - f6), i4);
                    u8b.c(rect);
                } else {
                    rect.set(0, 0, 0, i4);
                }
                break;
            default:
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = (ObservableListMultiTypeAdapter) obj;
                rect.getClass();
                wp8Var.getClass();
                rect.set(0, 0, 0, 0);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition != -1) {
                    Object objR = CollectionsKt.R(childAdapterPosition, observableListMultiTypeAdapter.getItems());
                    if (objR instanceof s58) {
                        rect.top = i7;
                    } else if (objR instanceof r58) {
                        rect.top = i6;
                        if (f(childAdapterPosition) < 1) {
                            rect.right = i5;
                        }
                    }
                    int iH = cd1.h(observableListMultiTypeAdapter.getItems());
                    if (childAdapterPosition == iH || (childAdapterPosition == iH - 1 && (CollectionsKt.R(childAdapterPosition, observableListMultiTypeAdapter.getItems()) instanceof r58) && (CollectionsKt.R(iH, observableListMultiTypeAdapter.getItems()) instanceof r58) && f(iH) == 1)) {
                        rect.bottom = i4;
                    }
                    u8b.c(rect);
                    break;
                }
                break;
        }
    }

    public l53(ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        this.a = 2;
        observableListMultiTypeAdapter.getClass();
        this.b = observableListMultiTypeAdapter;
        this.c = goa.e(24.0f);
        this.d = goa.e(8.0f);
        this.e = goa.e(8.0f);
        this.f = goa.e(16.0f);
    }
}
