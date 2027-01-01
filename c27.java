package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.viewmodel.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c27 extends s {
    public final /* synthetic */ int a;
    public final Object b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public c27(e eVar) {
        this.a = 1;
        eVar.getClass();
        this.b = eVar;
        this.c = z69.a(5.0f);
        this.d = z69.a(4.0f);
        this.e = z69.a(16.0f);
        this.f = z69.a(11.0f);
        this.g = z69.a(32.0f);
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
        int i3 = this.g;
        int i4 = this.f;
        int i5 = this.e;
        int i6 = this.c;
        int i7 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                rect.getClass();
                wp8Var.getClass();
                int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
                e eVar = (e) obj;
                if (((LibraryBookBean) CollectionsKt.R(childLayoutPosition, eVar.v)) == null) {
                    rect.set(0, 0, 0, i4);
                } else {
                    int i8 = i6 - 1;
                    float f = i5;
                    float f2 = ((2.0f * f) + (i7 * i8)) / i6;
                    int i9 = childLayoutPosition % i6;
                    if (childLayoutPosition < ((eVar.v.size() - 1) / i6) * i6) {
                        i3 = i4;
                    }
                    float f3 = ((((f2 - f) - f) * i9) / i8) + f;
                    rect.set((int) f3, 0, (int) (f2 - f3), i3);
                    u8b.c(rect);
                }
                break;
            case 1:
                e eVar2 = (e) obj;
                rect.getClass();
                wp8Var.getClass();
                int childLayoutPosition2 = recyclerView.getChildLayoutPosition(view);
                if (childLayoutPosition2 != -1) {
                    ObservableArrayList observableArrayList = eVar2.t;
                    ObservableArrayList observableArrayList2 = eVar2.t;
                    us6 us6Var = (us6) CollectionsKt.R(childLayoutPosition2, observableArrayList);
                    if ((us6Var instanceof rs6) || (us6Var instanceof ss6)) {
                        v layoutManager = recyclerView.getLayoutManager();
                        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                        int i10 = gridLayoutManager != null ? gridLayoutManager.b : 3;
                        int i11 = childLayoutPosition2;
                        while (i11 > 0) {
                            us6 us6Var2 = (us6) CollectionsKt.R(i11 - 1, observableArrayList2);
                            if (!(us6Var2 instanceof rs6) && !(us6Var2 instanceof ss6)) {
                                break;
                            } else {
                                i11--;
                            }
                        }
                        int i12 = childLayoutPosition2;
                        while (true) {
                            int i13 = i12 + 1;
                            if (i13 >= observableArrayList2.size()) {
                                break;
                            }
                            us6 us6Var3 = (us6) CollectionsKt.R(i13, observableArrayList2);
                            if (!(us6Var3 instanceof rs6) && !(us6Var3 instanceof ss6)) {
                                break;
                            } else {
                                i12 = i13;
                            }
                        }
                        int i14 = childLayoutPosition2 - i11;
                        int i15 = i12 - i11;
                        if (i10 > 1) {
                            int i16 = i10 - 1;
                            float f4 = i5;
                            float f5 = ((2.0f * f4) + (i6 * i16)) / i10;
                            int i17 = i14 % i10;
                            if (i14 < (i15 / i10) * i10) {
                                i3 = i7;
                            }
                            float f6 = ((((f5 - f4) - f4) * i17) / i16) + f4;
                            rect.set((int) f6, 0, (int) (f5 - f6), i3);
                            u8b.c(rect);
                        } else {
                            rect.set(i5, 0, i5, i3);
                            u8b.c(rect);
                        }
                    } else {
                        rect.set(0, 0, 0, i4);
                    }
                    break;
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
                        List listL0 = CollectionsKt.l0(observableListMultiTypeAdapter.getItems(), childAdapterPosition);
                        if (!(listL0 instanceof Collection) || !listL0.isEmpty()) {
                            Iterator it = listL0.iterator();
                            while (it.hasNext()) {
                                if (it.next() instanceof s58) {
                                    i6 = i7;
                                    break;
                                }
                            }
                        }
                        rect.top = i6;
                    } else if (objR instanceof r58) {
                        rect.top = i5;
                        if (f(childAdapterPosition) < 1) {
                            rect.right = i4;
                        }
                    }
                    int iH = cd1.h(observableListMultiTypeAdapter.getItems());
                    if (childAdapterPosition == iH || (childAdapterPosition == iH - 1 && (CollectionsKt.R(childAdapterPosition, observableListMultiTypeAdapter.getItems()) instanceof r58) && (CollectionsKt.R(iH, observableListMultiTypeAdapter.getItems()) instanceof r58) && f(iH) == 1)) {
                        rect.bottom = i3;
                    }
                    u8b.c(rect);
                    break;
                }
                break;
        }
    }

    public c27(ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        this.a = 2;
        this.b = observableListMultiTypeAdapter;
        this.c = goa.e(16.0f);
        this.d = goa.e(24.0f);
        this.e = goa.e(8.0f);
        this.f = goa.e(8.0f);
        this.g = goa.e(16.0f);
    }

    public c27(e eVar, int i2) {
        this.a = 0;
        eVar.getClass();
        this.b = eVar;
        this.c = z69.c ? 4 : 3;
        this.d = z69.a(5.0f);
        this.e = z69.a(16.0f);
        this.f = z69.a(4.0f);
        this.g = z69.a(i2);
    }
}
