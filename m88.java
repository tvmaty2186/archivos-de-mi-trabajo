package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m88 extends s {
    public final /* synthetic */ int a;
    public final int b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m88() {
        this(z69.a(16.0f), 0);
        this.a = 0;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        int i2 = this.a;
        int i3 = this.b;
        rect.getClass();
        wp8Var.getClass();
        switch (i2) {
            case 0:
                if (recyclerView.getChildAdapterPosition(view) > 0) {
                    rect.top = i3;
                }
                break;
            default:
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition != -1 && childAdapterPosition < wp8Var.b() - 1) {
                    WeakHashMap weakHashMap = d7b.a;
                    if (recyclerView.getLayoutDirection() != 1) {
                        rect.right = i3;
                    } else {
                        rect.left = i3;
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m88(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }
}
