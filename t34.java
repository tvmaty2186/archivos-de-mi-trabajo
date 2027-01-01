package defpackage;

import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.fresco.ImageCacheControl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t34 extends caa {
    public final int b;
    public final ReadableMap c;
    public final t0 d;
    public final Object e;
    public final String f;
    public TextView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uri f4172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4173i;
    public final int j;
    public final pt k;
    public f09 l;

    public t34(Resources resources, int i2, int i3, int i4, Uri uri, ReadableMap readableMap, t0 t0Var, Object obj, String str) {
        t0Var.getClass();
        this.b = i4;
        this.c = readableMap;
        this.d = t0Var;
        this.e = obj;
        this.f = str;
        if (uri == null) {
            uri = Uri.EMPTY;
            uri.getClass();
        }
        this.f4172h = uri;
        this.f4173i = (int) jr0.U(i3);
        this.j = (int) jr0.U(i2);
        this.k = new pt(new e74(resources).a());
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
        canvas.getClass();
        charSequence.getClass();
        paint.getClass();
        if (this.l == null) {
            xt4 xt4VarD = xt4.d(this.f4172h);
            ImageCacheControl imageCacheControl = ImageCacheControl.DEFAULT;
            imageCacheControl.getClass();
            wj8 wj8Var = new wj8(xt4VarD, this.c, imageCacheControl);
            pt ptVar = this.k;
            f13 f13Var = (f13) ptVar.g;
            f13Var.getClass();
            yzb yzbVarE0 = jna.e0(this.f);
            z59 z59VarF = ((d74) f13Var).f(2);
            if (!tv.k(z59VarF.d, yzbVarE0)) {
                z59VarF.d = yzbVarE0;
                z59VarF.w();
                z59VarF.invalidateSelf();
            }
            t0 t0Var = this.d;
            t0Var.b();
            t0Var.g = (d13) ptVar.b;
            Object obj = this.e;
            if (obj != null) {
                t0Var.b = obj;
            }
            t0Var.c = wj8Var;
            ptVar.i(t0Var.a());
            t0Var.b();
            f13 f13Var2 = (f13) ptVar.g;
            f09 f09Var = f13Var2 == null ? null : ((d74) f13Var2).d;
            if (f09Var == null) {
                j2b.h("Required value was null.");
                return;
            }
            f09Var.setBounds(0, 0, this.f4173i, this.j);
            int i7 = this.b;
            if (i7 != 0) {
                if (Build.VERSION.SDK_INT >= 29) {
                    f09Var.setColorFilter(new BlendModeColorFilter(i7, BlendMode.SRC_IN));
                } else {
                    f09Var.setColorFilter(new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN));
                }
            }
            f09Var.setCallback(this.g);
            this.l = f09Var;
        }
        canvas.save();
        f09 f09Var2 = this.l;
        if (f09Var2 == null) {
            j2b.h("Required value was null.");
            return;
        }
        canvas.translate(f, ((i5 + ((int) paint.descent())) - (((int) (paint.descent() - paint.ascent())) / 2)) - (f09Var2.getBounds().height() / 2));
        f09Var2.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        paint.getClass();
        charSequence.getClass();
        if (fontMetricsInt != null) {
            int i4 = -this.j;
            fontMetricsInt.ascent = i4;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i4;
            fontMetricsInt.bottom = 0;
        }
        return this.f4173i;
    }
}
