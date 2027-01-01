package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.actor.ActorDetailFragment;
import com.newleaf.app.android.victor.hall.discover.dialog.NegativeFeedBackDialog;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.SimpleStrokeTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gb implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gb(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ActorDetailFragment actorDetailFragment = (ActorDetailFragment) obj2;
                int measuredHeight = ((xy3) actorDetailFragment.k()).C.getMeasuredHeight() - (iArr[1] - actorDetailFragment.v());
                ConstraintLayout constraintLayout = ((xy3) obj).A;
                constraintLayout.getClass();
                u8b.a(constraintLayout, -1, Integer.valueOf(measuredHeight));
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                vk2 vk2Var = (vk2) obj2;
                View view2 = vk2Var.d;
                MaxHeightRecyclerView maxHeightRecyclerView = vk2Var.t;
                int measuredHeight2 = view2.getMeasuredHeight();
                int measuredHeight3 = vk2Var.q.getMeasuredHeight();
                int measuredHeight4 = vk2Var.v.getMeasuredHeight();
                float fG = goa.g(16.0f);
                float fG2 = goa.g(16.0f);
                float fG3 = goa.g(8.0f);
                NegativeFeedBackDialog negativeFeedBackDialog = (NegativeFeedBackDialog) obj;
                int iG = (int) ((((((((negativeFeedBackDialog.n - measuredHeight3) - fG) - measuredHeight4) - fG2) - fG3) - goa.g(8.0f)) - goa.g(16.0f)) - goa.g(34.0f));
                if (iG > 0) {
                    maxHeightRecyclerView.setMaxHeight(iG);
                }
                maxHeightRecyclerView.setNestedScrollingEnabled(measuredHeight2 > negativeFeedBackDialog.n);
                vk2Var.d.post(new gi5(negativeFeedBackDialog, 10));
                break;
            case 2:
                view.removeOnLayoutChangeListener(this);
                RecyclerView recyclerView = (RecyclerView) obj2;
                int width = recyclerView.getWidth();
                if (width > 0) {
                    y08 y08Var = (y08) obj;
                    int i11 = y08Var.j;
                    if (i11 != 0) {
                        if (i11 != width) {
                            y08Var.j = width;
                            recyclerView.post(new gi5(recyclerView, 13));
                            break;
                        }
                    } else {
                        y08Var.j = width;
                        break;
                    }
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                SimpleStrokeTextView simpleStrokeTextView = (SimpleStrokeTextView) obj2;
                simpleStrokeTextView.g = SimpleStrokeTextView.a(simpleStrokeTextView, (String[]) obj);
                simpleStrokeTextView.postInvalidate();
                break;
        }
    }
}
