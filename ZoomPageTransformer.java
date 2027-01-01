package com.newleaf.app.android.victor.xbanner.transformers;

import android.view.View;
import defpackage.d7b;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class ZoomPageTransformer extends BasePageTransformer {
    private float mMinScale = 0.85f;
    private float mMinAlpha = 0.65f;

    public ZoomPageTransformer(float f, float f2) {
        setMinAlpha(f);
        setMinScale(f2);
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleInvisiblePage(View view, float f) {
        WeakHashMap weakHashMap = d7b.a;
        view.setAlpha(0.0f);
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleLeftPage(View view, float f) {
        float fMax = Math.max(this.mMinScale, f + 1.0f);
        float f2 = 1.0f - fMax;
        view.setTranslationX(((view.getWidth() * f2) / 2.0f) - (((view.getHeight() * f2) / 2.0f) / 2.0f));
        view.setScaleX(fMax);
        view.setScaleY(fMax);
        float f3 = this.mMinAlpha;
        float f4 = this.mMinScale;
        view.setAlpha(((1.0f - f3) * ((fMax - f4) / (1.0f - f4))) + f3);
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleRightPage(View view, float f) {
        float fMax = Math.max(this.mMinScale, 1.0f - f);
        float f2 = 1.0f - fMax;
        view.setTranslationX((((view.getHeight() * f2) / 2.0f) / 2.0f) + (-((view.getWidth() * f2) / 2.0f)));
        view.setScaleX(fMax);
        view.setScaleY(fMax);
        float f3 = this.mMinAlpha;
        float f4 = this.mMinScale;
        view.setAlpha(((1.0f - f3) * ((fMax - f4) / (1.0f - f4))) + f3);
    }

    public void setMinAlpha(float f) {
        if (f < 0.6f || f > 1.0f) {
            return;
        }
        this.mMinAlpha = f;
    }

    public void setMinScale(float f) {
        if (f < 0.6f || f > 1.0f) {
            return;
        }
        this.mMinScale = f;
    }

    public ZoomPageTransformer() {
    }
}
