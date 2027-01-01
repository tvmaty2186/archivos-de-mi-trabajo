package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ts9 extends s {
    public final float a;
    public final float b;
    public final float c;
    public final Paint d;

    public ts9(int i2, float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        Paint paint = new Paint();
        paint.setColor(i2);
        paint.setStyle(Paint.Style.FILL);
        this.d = paint;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.getClass();
        wp8Var.getClass();
        super.getItemOffsets(rect, view, recyclerView, wp8Var);
        rect.set(0, 0, 0, (int) this.a);
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        canvas.getClass();
        recyclerView.getClass();
        wp8Var.getClass();
        super.onDrawOver(canvas, recyclerView, wp8Var);
        int childCount = recyclerView.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            canvas.drawRect(childAt.getLeft() + this.b, childAt.getBottom(), childAt.getRight() - this.c, childAt.getBottom() + this.a, this.d);
        }
    }

    public /* synthetic */ ts9(float f, int i2) {
        this(i2, f, 0.0f, 0.0f);
    }
}
