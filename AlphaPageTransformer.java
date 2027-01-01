package com.newleaf.app.android.victor.xbanner.transformers;

import android.view.View;
import defpackage.d7b;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class AlphaPageTransformer extends BasePageTransformer {
    private float mMinScale = 0.4f;

    public AlphaPageTransformer(float f) {
        setMinScale(f);
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleInvisiblePage(View view, float f) {
        WeakHashMap weakHashMap = d7b.a;
        view.setAlpha(0.0f);
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleLeftPage(View view, float f) {
        float f2 = this.mMinScale;
        view.setAlpha(((f + 1.0f) * (1.0f - f2)) + f2);
    }

    @Override // com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer
    public void handleRightPage(View view, float f) {
        float f2 = this.mMinScale;
        view.setAlpha(((1.0f - f) * (1.0f - f2)) + f2);
    }

    public void setMinScale(float f) {
        if (f < 0.0f || f > 1.0f) {
            return;
        }
        this.mMinScale = f;
    }

    public AlphaPageTransformer() {
    }
}
