package defpackage;

import android.view.TextureView;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gd0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ TextureView a;
    public final /* synthetic */ hd0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public gd0(TextureView textureView, hd0 hd0Var, int i2, int i3) {
        this.a = textureView;
        this.b = hd0Var;
        this.c = i2;
        this.d = i3;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        TextureView textureView = this.a;
        int measuredWidth = textureView.getMeasuredWidth();
        Integer numValueOf = Integer.valueOf(measuredWidth);
        if (measuredWidth <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : textureView.getWidth();
        int measuredHeight = textureView.getMeasuredHeight();
        Integer numValueOf2 = measuredHeight > 0 ? Integer.valueOf(measuredHeight) : null;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : textureView.getHeight();
        if (iIntValue <= 0 || iIntValue2 <= 0) {
            return;
        }
        this.b.b(this.c, this.d, iIntValue, iIntValue2);
    }
}
