package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.bean.BillRecordTitleModel;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment;
import com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bl0 extends s {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ bl0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        int i2 = this.a;
        Object obj = this.b;
        int i3 = 0;
        rect.getClass();
        wp8Var.getClass();
        switch (i2) {
            case 0:
                Object objR = CollectionsKt.R(recyclerView.getChildLayoutPosition(view), ((a) obj).f2310h);
                if (objR == null) {
                    super.getItemOffsets(rect, view, recyclerView, wp8Var);
                } else if (!(objR instanceof BillRecordTitleModel)) {
                    rect.set(0, 0, 0, 0);
                } else {
                    rect.set(0, z69.a(16.0f), 0, z69.a(8.0f));
                }
                break;
            case 1:
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                rect.setEmpty();
                if (childAdapterPosition >= 0 && childAdapterPosition < wp8Var.b() - 1) {
                    i3 = ((td9) obj).d;
                }
                if (recyclerView.getLayoutDirection() != 1) {
                    rect.right = i3;
                } else {
                    rect.left = i3;
                }
                break;
            default:
                int childAdapterPosition2 = recyclerView.getChildAdapterPosition(view);
                rect.set(0, 0, 0, goa.e(4.0f));
                if (childAdapterPosition2 != -1) {
                    int iE = goa.e(5.0f);
                    int i4 = ((UgcSelectSeriesBookFragment) obj).j;
                    int i5 = childAdapterPosition2 % i4;
                    rect.left = (i5 * iE) / i4;
                    rect.right = iE - (((i5 + 1) * iE) / i4);
                    break;
                }
                break;
        }
    }
}
