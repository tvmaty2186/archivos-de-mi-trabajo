package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class o01 extends s {
    public final Paint a;
    public List b;

    public o01() {
        Paint paint = new Paint();
        this.a = paint;
        this.b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        Canvas canvas2;
        super.onDrawOver(canvas, recyclerView, wp8Var);
        float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
        Paint paint = this.a;
        paint.setStrokeWidth(dimension);
        for (mm5 mm5Var : this.b) {
            paint.setColor(ce1.b(mm5Var.c, -65281, -16776961));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).z()) {
                canvas2 = canvas;
                canvas2.drawLine(mm5Var.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).j.i(), mm5Var.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).j.d(), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).j.f(), mm5Var.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).j.g(), mm5Var.b, paint);
            }
            canvas = canvas2;
        }
    }
}
