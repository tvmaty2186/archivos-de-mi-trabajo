package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import com.mbridge.msdk.MBridgeConstans;
import com.opensource.svgaplayer.SVGAImageView;
import defpackage.ds5;
import defpackage.g7a;
import defpackage.qr5;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/view/WrapperSVGAImageView;", "Lcom/opensource/svgaplayer/SVGAImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lds5;", "lifecycleOwner", "", "setLifecycleOwner", "(Lds5;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WrapperSVGAImageView extends SVGAImageView {
    public ds5 n;
    public boolean o;
    public final g7a p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapperSVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.p = new g7a(1, this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o = true;
        d();
    }

    @Override // com.opensource.svgaplayer.SVGAImageView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        qr5 lifecycle;
        super.onDetachedFromWindow();
        this.o = false;
        ds5 ds5Var = this.n;
        if (ds5Var != null && (lifecycle = ds5Var.getLifecycle()) != null) {
            lifecycle.c(this.p);
        }
        e(this.clearsAfterStop);
    }

    public final void setLifecycleOwner(@NotNull ds5 lifecycleOwner) {
        lifecycleOwner.getClass();
        this.n = lifecycleOwner;
        lifecycleOwner.getLifecycle().a(this.p);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapperSVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
