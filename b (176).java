package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.newleaf.app.android.victor.R;
import defpackage.zo0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class b extends FrameLayout {
    public final o0 a;
    public final ImageButton b;
    public Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o0 o0Var, Context context) {
        super(context, null, 0);
        o0Var.getClass();
        context.getClass();
        this.a = o0Var;
        ImageButton imageButton = new ImageButton(context);
        imageButton.setLayoutParams(new FrameLayout.LayoutParams((int) (context.getResources().getDisplayMetrics().density * 12.0f), (int) (12.0f * context.getResources().getDisplayMetrics().density)));
        imageButton.setImageResource(R.drawable.info_badge);
        imageButton.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageButton.setClipToOutline(true);
        imageButton.setBackground(null);
        imageButton.setOnClickListener(new com.facebook.y(this, 2));
        this.b = imageButton;
        addView(imageButton);
        imageButton.setContentDescription("Ad Badge");
        imageButton.setTag("Ad Badge");
    }

    @NotNull
    public final ImageButton getAdButton() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            float f = getResources().getDisplayMetrics().density;
            int[] iArr = new int[2];
            ImageButton imageButton = this.b;
            imageButton.getLocationOnScreen(iArr);
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c(a$a$c$a.AD_BADGE, new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(iArr[0] / f, iArr[1] / f), new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g(imageButton.getWidth() / f, imageButton.getHeight() / f));
            Function1 function1 = this.c;
            if (function1 != null) {
                function1.invoke(cVar);
            }
        }
    }

    public final void setOnButtonRenderedListener(@NotNull Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, Unit> function1) {
        function1.getClass();
        this.c = function1;
    }

    public final void setPrivacyUrl(@NotNull String str) {
        str.getClass();
        this.b.setOnClickListener(new zo0(14, this, str));
    }
}
