package io.bidmachine.iab.vast.view;

import android.util.Log;
import android.view.TextureView;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class IabVideoTexture extends TextureView {
    public int a;
    public int b;

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int defaultSize = View.getDefaultSize(this.a, i2);
        int defaultSize2 = View.getDefaultSize(this.b, i3);
        if (this.a > 0 && this.b > 0) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            int size2 = View.MeasureSpec.getSize(i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i5 = this.a;
                int i6 = i5 * size2;
                int i7 = this.b;
                int i8 = size * i7;
                if (i6 < i8) {
                    defaultSize = i6 / i7;
                } else {
                    if (i6 > i8) {
                        defaultSize2 = i8 / i5;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else if (mode == 1073741824) {
                int i9 = (this.b * size) / this.a;
                if (mode2 != Integer.MIN_VALUE || i9 <= size2) {
                    defaultSize2 = i9;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                int i10 = this.a;
                if (mode2 == 1073741824) {
                    i4 = (i10 * size2) / this.b;
                    if (mode == Integer.MIN_VALUE && i4 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i11 = this.b;
                    if (mode2 != Integer.MIN_VALUE || i11 <= size2) {
                        size2 = i11;
                        i4 = i10;
                    } else {
                        i4 = (size2 * i10) / i11;
                    }
                    if (mode == Integer.MIN_VALUE && i4 > size) {
                        defaultSize2 = (i11 * size) / i10;
                        defaultSize = size;
                    }
                }
                defaultSize = i4;
                defaultSize2 = size2;
            }
        }
        Log.e("Size", defaultSize + "/" + defaultSize2);
        setMeasuredDimension(defaultSize, defaultSize2);
    }
}
