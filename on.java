package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class on implements fw8 {
    public final AnimatedImageDrawable a;

    public on(AnimatedImageDrawable animatedImageDrawable) {
        this.a = animatedImageDrawable;
    }

    @Override // defpackage.fw8
    public final Class a() {
        return Drawable.class;
    }

    @Override // defpackage.fw8
    public final Object get() {
        return this.a;
    }

    @Override // defpackage.fw8
    public final int getSize() {
        return hya.B(Bitmap.Config.ARGB_8888) * this.a.getIntrinsicHeight() * this.a.getIntrinsicWidth() * 2;
    }

    @Override // defpackage.fw8
    public final void recycle() {
        this.a.stop();
        this.a.clearAnimationCallbacks();
    }
}
