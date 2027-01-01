package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r88 extends s {
    public final float a = z69.a(0.5f);
    public final float b = z69.a(16.0f);
    public final Paint c;

    public r88() {
        Paint paint = new Paint();
        paint.setColor(ji1.g(R.color.rs_line_default_line_5));
        paint.setStyle(Paint.Style.FILL);
        this.c = paint;
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        Canvas canvas2;
        canvas.getClass();
        recyclerView.getClass();
        wp8Var.getClass();
        int childCount = recyclerView.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = recyclerView.getChildAt(i2);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition < 0 || childAdapterPosition >= wp8Var.b() - 1) {
                canvas2 = canvas;
            } else {
                float bottom = childAt.getBottom();
                float left = childAt.getLeft();
                float f = this.b;
                canvas2 = canvas;
                canvas2.drawRect(left + f, bottom - this.a, childAt.getRight() - f, bottom, this.c);
            }
            i2++;
            canvas = canvas2;
        }
    }
}
