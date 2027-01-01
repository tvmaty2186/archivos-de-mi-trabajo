package com.newleaf.app.android.victor.xbanner.transformers;

import android.view.View;
import defpackage.d7b;
import defpackage.r6b;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class OverLapPageTransformer extends BasePageTransformer {
    private float alphaValue;
    private float scaleValue;

    public OverLapPageTransformer() {
        this.scaleValue = 0.8f;
        this.alphaValue = 1.0f;
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleInvisiblePage(View view, float f) {
        view.setAlpha(1.0f);
        view.setScaleY(this.scaleValue);
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleLeftPage(View view, float f) {
        view.setAlpha(((1.0f - this.alphaValue) * f) + 1.0f);
        WeakHashMap weakHashMap = d7b.a;
        r6b.w(view, f);
        view.setScaleY(Math.max(this.scaleValue, 1.0f - Math.abs(f)));
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleRightPage(View view, float f) {
        view.setAlpha(1.0f - ((1.0f - this.alphaValue) * f));
        WeakHashMap weakHashMap = d7b.a;
        r6b.w(view, -f);
        view.setScaleY(Math.max(this.scaleValue, 1.0f - Math.abs(f)));
    }

    public OverLapPageTransformer(float f, float f2) {
        this.scaleValue = f;
        this.alphaValue = f2;
    }
}
