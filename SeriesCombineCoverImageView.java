package com.newleaf.app.android.victor.hall.discover;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import defpackage.jd9;
import defpackage.m96;
import defpackage.nd9;
import defpackage.pq1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/SeriesCombineCoverImageView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", TJAdUnitConstants.String.ENABLED, "", "setCenterShadowEnabled", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesCombineCoverImageView extends View {
    public final Paint a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final RectF f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f2005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f2006i;
    public Bitmap j;
    public jd9 k;
    public final Drawable l;
    public boolean m;
    public final float n;
    public final float o;
    public float p;
    public boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesCombineCoverImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = new Paint(7);
        Paint paint = new Paint(5);
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new RectF();
        this.g = new Rect();
        Drawable drawable = pq1.getDrawable(context, R.drawable.icon_poster_default);
        this.l = drawable != null ? drawable.mutate() : null;
        this.m = true;
        this.n = -4.0f;
        this.o = 4.0f;
        this.q = true;
    }

    public final void a(Canvas canvas, Bitmap bitmap, RectF rectF, float f) {
        if (bitmap == null || bitmap.isRecycled() || rectF.isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.rotate(f, rectF.centerX(), rectF.centerY());
            canvas.drawBitmap(bitmap, (Rect) null, rectF, this.a);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final void b(List list, LinkedHashMap linkedHashMap) {
        Bitmap bitmap;
        Bitmap bitmap2;
        list.getClass();
        this.m = false;
        List list2 = list;
        boolean z = list2 instanceof Collection;
        Bitmap bitmap3 = null;
        if (!z || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    bitmap = null;
                    break;
                } else if (((nd9) it.next()).a == 0) {
                    bitmap = (Bitmap) linkedHashMap.get(0);
                    break;
                }
            }
        } else {
            bitmap = null;
            break;
        }
        this.f2005h = bitmap;
        if (!z || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    bitmap2 = null;
                    break;
                } else if (((nd9) it2.next()).a == 1) {
                    bitmap2 = (Bitmap) linkedHashMap.get(1);
                    break;
                }
            }
        } else {
            bitmap2 = null;
            break;
        }
        this.f2006i = bitmap2;
        if (!z || !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                if (((nd9) it3.next()).a == 2) {
                    bitmap3 = (Bitmap) linkedHashMap.get(2);
                    break;
                }
            }
        }
        this.j = bitmap3;
        invalidate();
    }

    public final void c() {
        this.m = true;
        this.f2005h = null;
        this.f2006i = null;
        this.j = null;
        invalidate();
    }

    public final void d(jd9 jd9Var) {
        boolean z = this.q;
        Paint paint = this.b;
        if (!z || jd9Var == null) {
            setLayerType(0, null);
            paint.clearShadowLayer();
        } else {
            setLayerType(1, null);
            paint.setShadowLayer(jd9Var.k, 0.0f, jd9Var.l, Color.argb(64, 0, 0, 0));
        }
    }

    public final void e(jd9 jd9Var) {
        if (Intrinsics.b(this.k, jd9Var)) {
            return;
        }
        this.k = jd9Var;
        int i2 = jd9Var.e;
        int i3 = jd9Var.b;
        int i4 = jd9Var.a;
        int i5 = jd9Var.m;
        this.c.set(i2, i5, i2 + i4, i5 + i3);
        int i6 = jd9Var.f;
        int i7 = jd9Var.n;
        this.d.set(i6, i7, i6 + i4, i7 + i3);
        int i8 = jd9Var.g;
        int i9 = jd9Var.f3399i;
        this.e.set(i8, i9, i8 + jd9Var.c, i9 + jd9Var.d);
        this.p = jd9Var.j;
        d(jd9Var);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (!this.m) {
            a(canvas, this.f2005h, this.c, this.n);
            a(canvas, this.f2006i, this.d, this.o);
            Bitmap bitmap = this.j;
            boolean z = this.q;
            RectF rectF = this.e;
            if (z && bitmap != null && !bitmap.isRecycled() && !rectF.isEmpty() && this.p > 0.0f) {
                RectF rectF2 = this.f;
                rectF2.set(rectF);
                int iSave = canvas.save();
                try {
                    canvas.rotate(0.0f, rectF.centerX(), rectF.centerY());
                    float f = this.p;
                    canvas.drawRoundRect(rectF2, f, f, this.b);
                    canvas.restoreToCount(iSave);
                } catch (Throwable th) {
                    canvas.restoreToCount(iSave);
                    throw th;
                }
            }
            a(canvas, this.j, rectF, 0.0f);
            return;
        }
        Drawable drawable = this.l;
        if (drawable != null && getWidth() > 0 && getHeight() > 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            Integer numValueOf = Integer.valueOf(intrinsicWidth);
            if (intrinsicWidth <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : getWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Integer numValueOf2 = intrinsicHeight > 0 ? Integer.valueOf(intrinsicHeight) : null;
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : getHeight();
            float width = getWidth() / getHeight();
            float f2 = iIntValue / iIntValue2;
            Rect rect = this.g;
            if (f2 > width) {
                int iC = m96.c(getHeight() * f2);
                int width2 = (getWidth() - iC) / 2;
                rect.set(width2, 0, iC + width2, getHeight());
            } else {
                int iC2 = m96.c(getWidth() / f2);
                int height = (getHeight() - iC2) / 2;
                rect.set(0, height, getWidth(), iC2 + height);
            }
            int iSave2 = canvas.save();
            try {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                drawable.setBounds(rect);
                drawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        }
    }

    public final void setCenterShadowEnabled(boolean enabled) {
        if (this.q == enabled) {
            return;
        }
        this.q = enabled;
        d(this.k);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SeriesCombineCoverImageView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SeriesCombineCoverImageView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
