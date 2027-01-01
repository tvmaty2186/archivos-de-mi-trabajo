package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.util.a0;
import defpackage.sz9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k extends LinearLayout {
    public final int a;
    public final int b;
    public final ImageView c;
    public ImageView d;
    public boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context);
        context.getClass();
        int iA = a0.a(context, 20);
        this.a = iA;
        this.b = a0.a(context, 4);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(iA, iA));
        this.c = imageView;
        setOrientation(0);
        setGravity(16);
    }

    public final void a(FrameLayout frameLayout, int i2, o1 o1Var) {
        frameLayout.getClass();
        o1Var.getClass();
        if (getParent() != null) {
            ViewParent parent = getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(this);
        }
        frameLayout.addView(this);
        removeAllViews();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, this.a);
        if (i2 == 0) {
            layoutParams.gravity = 8388659;
        } else if (i2 == 1) {
            layoutParams.gravity = 8388661;
        } else if (i2 == 2) {
            layoutParams.gravity = 8388691;
        } else if (i2 != 3) {
            layoutParams.gravity = 8388661;
        } else {
            layoutParams.gravity = 8388693;
        }
        setLayoutParams(layoutParams);
        addView(this.c);
        this.c.setOnClickListener(new sz9(o1Var, 14));
        o1Var.d(this.c);
        if (o1Var.w()) {
            ImageView imageView = this.d;
            if (imageView == null) {
                imageView = new ImageView(getContext());
                imageView.setAdjustViewBounds(true);
                this.d = imageView;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, this.a);
            if (i2 == 0 || i2 == 2) {
                layoutParams2.setMarginStart(this.b);
                addView(imageView, layoutParams2);
            } else {
                layoutParams2.setMarginEnd(this.b);
                addView(imageView, 0, layoutParams2);
            }
            o1Var.a(imageView);
        }
        frameLayout.requestLayout();
    }

    public static final void a(o1 o1Var, View view) {
        o1Var.getClass();
        o1Var.x();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        removeAllViews();
        this.c.setImageDrawable(null);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        this.d = null;
        if (getParent() != null) {
            ViewParent parent = getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(this);
        }
    }
}
