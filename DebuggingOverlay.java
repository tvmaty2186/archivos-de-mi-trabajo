package com.facebook.react.views.debuggingoverlay;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.lga;
import defpackage.qba;
import defpackage.s20;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;", "Landroid/view/View;", "", "Llga;", "traceUpdates", "", "setTraceUpdates", "(Ljava/util/List;)V", "", "Landroid/graphics/RectF;", "elementsRectangles", "setHighlightedElementsRectangles", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebuggingOverlay extends View {
    public final Paint a;
    public final HashMap b;
    public final HashMap c;
    public final Paint d;
    public List e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebuggingOverlay(qba qbaVar) {
        super(qbaVar);
        qbaVar.getClass();
        Paint paint = new Paint();
        this.a = paint;
        this.b = new HashMap();
        this.c = new HashMap();
        Paint paint2 = new Paint();
        this.d = paint2;
        this.e = new ArrayList();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(6.0f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-859248897);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        for (Object obj : this.b.values()) {
            obj.getClass();
            lga lgaVar = (lga) obj;
            int i2 = lgaVar.c;
            Paint paint = this.a;
            paint.setColor(i2);
            canvas.drawRect(lgaVar.b, paint);
            int i3 = lgaVar.a;
            s20 s20Var = new s20(this, i3, 4);
            Integer numValueOf = Integer.valueOf(i3);
            HashMap map = this.c;
            if (!map.containsKey(numValueOf)) {
                map.put(Integer.valueOf(i3), s20Var);
                UiThreadUtil.runOnUiThread(s20Var, 2000L);
            }
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            canvas.drawRect((RectF) it.next(), this.d);
        }
    }

    public final void setHighlightedElementsRectangles(@NotNull List<RectF> elementsRectangles) {
        elementsRectangles.getClass();
        this.e = elementsRectangles;
        invalidate();
    }

    public final void setTraceUpdates(@NotNull List<lga> traceUpdates) {
        traceUpdates.getClass();
        for (lga lgaVar : traceUpdates) {
            int i2 = lgaVar.a;
            Integer numValueOf = Integer.valueOf(i2);
            HashMap map = this.c;
            if (map.containsKey(numValueOf)) {
                Runnable runnable = (Runnable) map.get(Integer.valueOf(i2));
                if (runnable != null) {
                    UiThreadUtil.removeOnUiThread(runnable);
                }
                map.remove(Integer.valueOf(i2));
            }
            this.b.put(Integer.valueOf(i2), lgaVar);
        }
        invalidate();
    }
}
