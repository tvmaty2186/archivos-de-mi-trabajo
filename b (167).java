package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.moloco.sdk.internal.publisher.w;
import defpackage.al1;
import defpackage.hw6;
import defpackage.to8;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements v {
    public final String a;

    public b(String str) {
        this.a = str;
    }

    public final void a(View view) {
        view.getClass();
        Bitmap bitmapB = com.facebook.appevents.i.b(this.a);
        if (bitmapB == null) {
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(w.b(null).getResources(), bitmapB);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        bitmapDrawable.setTileModeXY(tileMode, tileMode);
        bitmapDrawable.setTargetDensity(w.b(null).getResources().getDisplayMetrics());
        view.setForeground(bitmapDrawable);
        view.setClickable(false);
        view.setFocusable(false);
        view.setContentDescription("Watermark Overlay");
        view.setTag("Watermark Overlay");
    }

    public final void b(final androidx.compose.runtime.internal.a aVar, al1 al1Var, final int i2) {
        int i3;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(412679763);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (dVar.e(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar.e(this) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && dVar.x()) {
            dVar.J();
        } else {
            com.facebook.appevents.i.k(this.a, hw6.S(dVar, 586795374, new com.moloco.sdk.internal.publisher.nativead.ui.g(aVar, i4)), dVar, 48);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i5 = i2 | 1;
                    this.a.b(aVar, (al1) obj, i5);
                    return Unit.a;
                }
            };
        }
    }
}
