package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.bya;
import defpackage.cy0;
import defpackage.wp8;
import defpackage.xj7;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.recyclerview.widget.s {
    public final Calendar a = bya.g(null);
    public final Calendar b = bya.g(null);
    public final /* synthetic */ MaterialCalendar c;

    public j(MaterialCalendar materialCalendar) {
        this.c = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        if ((recyclerView.getAdapter() instanceof s) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            s sVar = (s) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.c;
            for (xj7 xj7Var : materialCalendar.c.getSelectedRanges()) {
                Object obj = xj7Var.a;
                if (obj != null && xj7Var.b != null) {
                    long jLongValue = ((Long) obj).longValue();
                    Calendar calendar = this.a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = ((Long) xj7Var.b).longValue();
                    Calendar calendar2 = this.b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i2 = calendar.get(1) - sVar.f1032i.d.m().b;
                    int i3 = calendar2.get(1) - sVar.f1032i.d.m().b;
                    View viewFindViewByPosition = gridLayoutManager.findViewByPosition(i2);
                    View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(i3);
                    int i4 = gridLayoutManager.b;
                    int i5 = i2 / i4;
                    int i6 = i3 / i4;
                    for (int i7 = i5; i7 <= i6; i7++) {
                        View viewFindViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.b * i7);
                        if (viewFindViewByPosition3 != null) {
                            int top = viewFindViewByPosition3.getTop() + ((Rect) ((cy0) materialCalendar.f1025h.d).b).top;
                            int bottom = viewFindViewByPosition3.getBottom() - ((Rect) ((cy0) materialCalendar.f1025h.d).b).bottom;
                            canvas.drawRect((i7 != i5 || viewFindViewByPosition == null) ? 0 : (viewFindViewByPosition.getWidth() / 2) + viewFindViewByPosition.getLeft(), top, (i7 != i6 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : (viewFindViewByPosition2.getWidth() / 2) + viewFindViewByPosition2.getLeft(), bottom, (Paint) materialCalendar.f1025h.f2649h);
                        }
                    }
                }
            }
        }
    }
}
