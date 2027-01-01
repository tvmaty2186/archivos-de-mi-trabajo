package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import defpackage.l2c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class u extends FrameLayout {
    public final d0 a;
    public final d0 b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar, d0 d0Var, d0 d0Var2) {
        super(context);
        context.getClass();
        sVar.getClass();
        this.a = d0Var;
        this.b = d0Var2;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.moloco_vast_icon_max_size);
        this.c = dimensionPixelSize;
        if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.c cVarB = com.facebook.appevents.m.b(context, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) sVar);
            if (cVarB != null) {
                addView(cVarB, new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        if (!(sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r)) {
            l2c.g();
            throw null;
        }
        ImageView imageViewC = h1.c(context, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r) sVar);
        imageViewC.setLayoutParams(new ViewGroup.LayoutParams(Math.min(imageViewC.getLayoutParams().width, dimensionPixelSize), Math.min(imageViewC.getLayoutParams().height, dimensionPixelSize)));
        imageViewC.setOnClickListener(new com.facebook.y(this, 3));
        addView(imageViewC);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.invoke();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int i4 = this.c;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(size, i4), View.MeasureSpec.getMode(i2) == 1073741824 ? Integer.MIN_VALUE : View.MeasureSpec.getMode(i2)), View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i3), i4), View.MeasureSpec.getMode(i3) != 1073741824 ? View.MeasureSpec.getMode(i3) : Integer.MIN_VALUE));
    }
}
