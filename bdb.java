package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bdb implements ViewTreeObserver.OnPreDrawListener {
    public final zcb a = new zcb();
    public qza b;
    public View c;
    public boolean d;

    public final void a() {
        ImageView imageView;
        Drawable drawable;
        Matrix.ScaleToFit scaleToFit;
        float f;
        float fB;
        float fB2;
        View view = this.c;
        if (view == null || this.b == null || this.d) {
            return;
        }
        zcb zcbVar = this.a;
        Rect rect = zcbVar.c;
        Rect rect2 = zcbVar.d;
        Rect rect3 = zcbVar.b;
        Rect rect4 = zcbVar.a;
        boolean z = false;
        if (view.getWindowToken() != null) {
            Rect rect5 = zcb.f4718i;
            rect5.set(rect4);
            int[] iArr = zcb.e;
            view.getLocationOnScreen(iArr);
            rect4.set(0, 0, view.getWidth(), view.getHeight());
            rect4.offset(iArr[0], iArr[1]);
            rect3.set(view.getPaddingLeft(), view.getPaddingTop(), view.getWidth() - view.getPaddingRight(), view.getHeight() - view.getPaddingBottom());
            rect3.offset(iArr[0], iArr[1]);
            if (!view.getGlobalVisibleRect(rect)) {
                rect.set(rect4.centerX(), rect4.centerY(), rect4.centerX() + 1, rect4.centerY() + 1);
            }
            if (!(view instanceof ImageView) || (drawable = (imageView = (ImageView) view).getDrawable()) == null) {
                rect2.set(rect3);
            } else {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                ImageView.ScaleType scaleType = imageView.getScaleType();
                int iWidth = rect3.width();
                int iHeight = rect3.height();
                Matrix imageMatrix = imageView.getImageMatrix();
                Matrix matrix = zcb.f;
                RectF rectF = pu4.a;
                if (ImageView.ScaleType.CENTER == scaleType) {
                    matrix.setTranslate((iWidth - intrinsicWidth) * 0.5f, (iHeight - intrinsicHeight) * 0.5f);
                } else if (ImageView.ScaleType.CENTER_CROP == scaleType) {
                    if (intrinsicWidth * iHeight > iWidth * intrinsicHeight) {
                        f = iHeight / intrinsicHeight;
                        fB2 = ij6.b(intrinsicWidth, f, iWidth, 0.5f);
                        fB = 0.0f;
                    } else {
                        f = iWidth / intrinsicWidth;
                        fB = ij6.b(intrinsicHeight, f, iHeight, 0.5f);
                        fB2 = 0.0f;
                    }
                    matrix.setScale(f, f);
                    matrix.postTranslate(fB2, fB);
                } else if (ImageView.ScaleType.CENTER_INSIDE == scaleType) {
                    float fMin = (intrinsicWidth > iWidth || intrinsicHeight > iHeight) ? Math.min(iWidth / intrinsicWidth, iHeight / intrinsicHeight) : 1.0f;
                    float fB3 = ij6.b(intrinsicWidth, fMin, iWidth, 0.5f);
                    float fB4 = ij6.b(intrinsicHeight, fMin, iHeight, 0.5f);
                    matrix.setScale(fMin, fMin);
                    matrix.postTranslate(fB3, fB4);
                } else {
                    int i2 = ou4.a[scaleType.ordinal()];
                    if (i2 == 1) {
                        scaleToFit = Matrix.ScaleToFit.FILL;
                    } else if (i2 == 2) {
                        scaleToFit = Matrix.ScaleToFit.START;
                    } else if (i2 != 3) {
                        scaleToFit = i2 != 4 ? null : Matrix.ScaleToFit.END;
                    } else {
                        scaleToFit = Matrix.ScaleToFit.CENTER;
                    }
                    if (scaleToFit == null) {
                        matrix.set(imageMatrix);
                    } else {
                        RectF rectF2 = pu4.a;
                        rectF2.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
                        RectF rectF3 = pu4.b;
                        rectF3.set(0.0f, 0.0f, iWidth, iHeight);
                        matrix.setRectToRect(rectF2, rectF3, scaleToFit);
                    }
                }
                RectF rectF4 = zcb.g;
                rectF4.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
                RectF rectF5 = zcb.f4717h;
                matrix.mapRect(rectF5, rectF4);
                rect2.left = rect3.left + ((int) rectF5.left);
                rect2.top = rect3.top + ((int) rectF5.top);
                rect2.right = rect3.left + ((int) rectF5.right);
                rect2.bottom = rect3.top + ((int) rectF5.bottom);
            }
            z = !rect5.equals(rect4);
        }
        if (z) {
            Object obj = this.b.a;
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a();
        return true;
    }
}
