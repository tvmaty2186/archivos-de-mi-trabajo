package defpackage;

import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.rendering.view.WatermarkView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ev6 implements View.OnLayoutChangeListener {
    public final WeakReference a;
    public int b;
    public int c;

    public ev6(WatermarkView watermarkView) {
        this.a = new WeakReference(watermarkView);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        View view2;
        if (view == null) {
            return;
        }
        int i10 = i4 - i2;
        int i11 = i5 - i3;
        if ((i10 == this.b && i11 == this.c) || (view2 = (View) this.a.get()) == null) {
            return;
        }
        this.b = i10;
        this.c = i11;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            view2.setLayoutParams(new ViewGroup.LayoutParams(i10, i11));
            return;
        }
        layoutParams.width = i10;
        layoutParams.height = i11;
        view2.requestLayout();
    }
}
