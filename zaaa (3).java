package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.DeviceProperties;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.n03;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zaaa extends Button {
    public zaaa(Context context, @Nullable AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    private static final int zab(int i2, int i3, int i4, int i5) {
        if (i2 == 0) {
            return i3;
        }
        if (i2 == 1) {
            return i4;
        }
        if (i2 == 2) {
            return i5;
        }
        j2b.h(dv9.h("Unknown color scheme: ", i2));
        return 0;
    }

    public final void zaa(Resources resources, int i2, int i3) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i4 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i4);
        setMinWidth(i4);
        int iZab = zab(i3, com.newleaf.app.android.victor.R.drawable.common_google_signin_btn_icon_dark, com.newleaf.app.android.victor.R.drawable.common_google_signin_btn_icon_light, com.newleaf.app.android.victor.R.drawable.common_google_signin_btn_icon_light);
        int iZab2 = zab(i3, com.newleaf.app.android.victor.R.drawable.common_google_signin_btn_text_dark, com.newleaf.app.android.victor.R.drawable.common_google_signin_btn_text_light, com.newleaf.app.android.victor.R.drawable.common_google_signin_btn_text_light);
        if (i2 == 0 || i2 == 1) {
            iZab = iZab2;
        } else if (i2 != 2) {
            j2b.h(dv9.h("Unknown button size: ", i2));
            return;
        }
        Drawable drawable = resources.getDrawable(iZab);
        n03.h(drawable, resources.getColorStateList(com.newleaf.app.android.victor.R.color.common_google_signin_btn_tint));
        n03.i(drawable, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawable);
        setTextColor((ColorStateList) Preconditions.checkNotNull(resources.getColorStateList(zab(i3, com.newleaf.app.android.victor.R.color.common_google_signin_btn_text_dark, com.newleaf.app.android.victor.R.color.common_google_signin_btn_text_light, com.newleaf.app.android.victor.R.color.common_google_signin_btn_text_light))));
        if (i2 == 0) {
            setText(resources.getString(com.newleaf.app.android.victor.R.string.common_signin_button_text));
        } else if (i2 == 1) {
            setText(resources.getString(com.newleaf.app.android.victor.R.string.common_signin_button_text_long));
        } else {
            if (i2 != 2) {
                j2b.h(dv9.h("Unknown button size: ", i2));
                return;
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (DeviceProperties.isWearable(getContext())) {
            setGravity(19);
        }
    }
}
