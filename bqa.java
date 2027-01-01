package defpackage;

import android.view.View;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bqa extends te5 {
    public final qpa d;
    public final dqa e;

    public bqa(qpa qpaVar, dqa dqaVar) {
        this.a = -1;
        this.d = qpaVar;
        this.e = dqaVar;
    }

    public final void e(RecyclerView recyclerView, c0 c0Var) {
        recyclerView.getClass();
        c0Var.getClass();
        View view = c0Var.itemView;
        Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = d7b.a;
            r6b.s(view, fFloatValue);
        }
        view.setTag(R.id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        View view2 = c0Var.itemView;
        view2.setBackground(null);
        view2.setTranslationZ(0.0f);
        this.e.invoke();
    }

    public final int f(RecyclerView recyclerView, c0 c0Var) {
        recyclerView.getClass();
        c0Var.getClass();
        return c0Var.getBindingAdapterPosition() <= 0 ? 0 : 196611;
    }
}
