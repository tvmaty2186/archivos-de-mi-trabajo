package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.preference.PreferenceFragmentCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s48 extends s {
    public Drawable a;
    public int b;
    public boolean c = true;
    public final /* synthetic */ PreferenceFragmentCompat d;

    public s48(PreferenceFragmentCompat preferenceFragmentCompat) {
        this.d = preferenceFragmentCompat;
    }

    public final boolean f(RecyclerView recyclerView, View view) {
        recyclerView.getChildViewHolder(view);
        return false;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        if (f(recyclerView, view)) {
            rect.bottom = this.b;
        }
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        if (this.a == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        int width = recyclerView.getWidth();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            if (f(recyclerView, childAt)) {
                int height = childAt.getHeight() + ((int) childAt.getY());
                this.a.setBounds(0, height, width, this.b + height);
                this.a.draw(canvas);
            }
        }
    }
}
