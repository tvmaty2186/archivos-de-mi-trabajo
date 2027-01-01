package com.google.android.material.appbar;

import android.view.View;
import android.widget.FrameLayout;
import defpackage.d7b;
import defpackage.et;
import defpackage.ktb;
import defpackage.w34;
import defpackage.y02;
import defpackage.zbb;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class d implements et {
    public final /* synthetic */ CollapsingToolbarLayout a;

    public d(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.a = collapsingToolbarLayout;
    }

    @Override // defpackage.et
    public final void a(AppBarLayout appBarLayout, int i2) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.a;
        com.google.android.material.internal.b bVar = collapsingToolbarLayout.k;
        collapsingToolbarLayout.y = i2;
        ktb ktbVar = collapsingToolbarLayout.A;
        int iD = ktbVar != null ? ktbVar.d() : 0;
        int childCount = collapsingToolbarLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = collapsingToolbarLayout.getChildAt(i3);
            CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) childAt.getLayoutParams();
            zbb zbbVarB = CollapsingToolbarLayout.b(childAt);
            int i4 = layoutParams.a;
            if (i4 == 1) {
                zbbVarB.b(w34.o(-i2, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((CollapsingToolbarLayout.LayoutParams) childAt.getLayoutParams())).bottomMargin));
            } else if (i4 == 2) {
                zbbVarB.b(Math.round((-i2) * layoutParams.b));
            }
        }
        collapsingToolbarLayout.d();
        if (collapsingToolbarLayout.p != null && iD > 0) {
            WeakHashMap weakHashMap = d7b.a;
            collapsingToolbarLayout.postInvalidateOnAnimation();
        }
        int height = collapsingToolbarLayout.getHeight();
        WeakHashMap weakHashMap2 = d7b.a;
        int minimumHeight = (height - collapsingToolbarLayout.getMinimumHeight()) - iD;
        float scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
        float f = minimumHeight;
        float fMin = Math.min(1.0f, scrimVisibleHeightTrigger / f);
        bVar.d = fMin;
        bVar.e = y02.a(1.0f, fMin, 0.5f, fMin);
        bVar.f = collapsingToolbarLayout.y + minimumHeight;
        bVar.p(Math.abs(i2) / f);
    }
}
