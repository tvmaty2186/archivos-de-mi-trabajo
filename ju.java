package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ju {
    public final ImageView a;
    public zda b;
    public int c = 0;

    public ju(ImageView imageView) {
        this.a = imageView;
    }

    public final void a() {
        zda zdaVar;
        ImageView imageView = this.a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            a13.a(drawable);
        }
        if (drawable == null || (zdaVar = this.b) == null) {
            return;
        }
        gu.e(drawable, zdaVar, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i2) {
        int resourceId;
        ImageView imageView = this.a;
        Context context = imageView.getContext();
        int[] iArr = ef8.g;
        jw jwVarQ = jw.q(context, attributeSet, iArr, i2);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        d7b.n(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) jwVarQ.b, i2, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = jx6.p(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                a13.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                qhc.T(imageView, jwVarQ.g(2));
            }
            if (typedArray.hasValue(3)) {
                qhc.U(imageView, a13.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            jwVarQ.r();
        }
    }

    public final void c(int i2) {
        ImageView imageView = this.a;
        if (i2 != 0) {
            Drawable drawableP = jx6.p(imageView.getContext(), i2);
            if (drawableP != null) {
                a13.a(drawableP);
            }
            imageView.setImageDrawable(drawableP);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
