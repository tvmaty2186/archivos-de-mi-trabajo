package com.facebook.ads.internal.api;

import android.view.View;
import androidx.annotation.Keep;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public interface AdComponentViewParentApi extends AdComponentView {
    void bringChildToFront(View view);

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onMeasure(int i2, int i3);

    void onVisibilityChanged(View view, int i2);

    void setMeasuredDimension(int i2, int i3);
}
