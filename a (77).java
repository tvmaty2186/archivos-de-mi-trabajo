package io.bidmachine.rendering.internal.view.privacy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import com.newleaf.app.android.victor.R;
import defpackage.x20;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends Button {
    public final void setActionIcon(@Nullable Drawable drawable) {
        Drawable drawableMutate;
        Context context = getContext();
        context.getClass();
        int color = context.getColor(R.color.bm_privacy_button_icon_color);
        if (drawable != null) {
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                Context context2 = getContext();
                context2.getClass();
                int iJ = x20.j(context2, 24.0f);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width != iJ || height != iJ) {
                    float f = iJ;
                    float f2 = width;
                    float f3 = height;
                    float fMin = Math.min(f / f2, f / f3);
                    drawable = new BitmapDrawable(getContext().getResources(), Bitmap.createScaledBitmap(bitmap, (int) (f2 * fMin), (int) (f3 * fMin), true));
                }
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setTint(color);
        } else {
            drawableMutate = null;
        }
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableMutate, (Drawable) null);
    }
}
