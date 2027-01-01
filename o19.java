package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o19 extends en0 {
    public final /* synthetic */ ImageView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o19(ImageView imageView) {
        super(imageView, 1);
        this.e = imageView;
    }

    @Override // defpackage.en0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void h(Drawable drawable) {
        super.h(drawable);
        if (drawable != null) {
            this.e.setVisibility(0);
        }
    }

    @Override // defpackage.en0, defpackage.q7a
    public final void i(Drawable drawable) {
        super.i(drawable);
        this.e.setVisibility(8);
    }
}
