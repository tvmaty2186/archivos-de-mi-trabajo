package com.moloco.sdk.internal;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.ds8;
import defpackage.qu4;
import defpackage.tt4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Object d;

    public c(FrameLayout frameLayout, d dVar, FrameLayout frameLayout2) {
        this.b = frameLayout;
        this.d = dVar;
        this.c = frameLayout2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.a;
        Object obj = this.d;
        View view2 = this.c;
        View view3 = this.b;
        view.getClass();
        switch (i2) {
            case 0:
                ((FrameLayout) view3).removeOnAttachStateChangeListener(this);
                d.a((d) obj, (FrameLayout) view2);
                break;
            default:
                ((ImageView) view3).removeOnAttachStateChangeListener(this);
                ImageView imageView = (ImageView) view2;
                boolean zIsHardwareAccelerated = imageView.isHardwareAccelerated();
                if (!zIsHardwareAccelerated) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r.c();
                }
                coil.b bVarL = ds8.l(imageView.getContext());
                tt4 tt4Var = new tt4(imageView.getContext());
                tt4Var.c = (String) obj;
                tt4Var.d = new qu4(imageView);
                tt4Var.o = null;
                tt4Var.p = null;
                tt4Var.q = null;
                tt4Var.j = Boolean.valueOf(zIsHardwareAccelerated);
                bVarL.b(tt4Var.a());
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
                view.getClass();
                break;
            default:
                view.getClass();
                break;
        }
    }

    public c(ImageView imageView, ImageView imageView2, String str) {
        this.b = imageView;
        this.c = imageView2;
        this.d = str;
    }
}
