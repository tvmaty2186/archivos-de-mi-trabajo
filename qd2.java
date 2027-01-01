package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qd2 extends s {
    public final /* synthetic */ int a = 0;
    public final int b;
    public final int c;
    public final Object d;

    public qd2(ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        this.d = observableArrayList;
        this.b = goa.e(13.0f);
        this.c = goa.e(9.0f);
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        int i2 = this.a;
        int i3 = this.b;
        int i4 = this.c;
        Object obj = this.d;
        switch (i2) {
            case 0:
                rect.getClass();
                wp8Var.getClass();
                rect.set(0, 0, 0, 0);
                Object objR = CollectionsKt.R(recyclerView.getChildAdapterPosition(view), (List) obj);
                if (objR != null) {
                    if (!(objR instanceof td2)) {
                        i3 = i4;
                    }
                    rect.bottom = i3;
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
                    Object objR2 = CollectionsKt.R(childAdapterPosition, observableListMultiTypeAdapter.getItems());
                    if (!(objR2 instanceof or7) && (objR2 instanceof HallBookBean)) {
                        if (childAdapterPosition == cd1.h(observableListMultiTypeAdapter.getItems())) {
                            i3 = i4;
                        }
                        rect.bottom = i3;
                        break;
                    }
                }
                break;
        }
    }

    public qd2(ObservableListMultiTypeAdapter observableListMultiTypeAdapter) {
        observableListMultiTypeAdapter.getClass();
        this.d = observableListMultiTypeAdapter;
        this.b = goa.e(12.0f);
        this.c = goa.e(32.0f);
    }
}
