package com.bytedance.adsdk.zb.ycx;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.zb.lt.lud;
import com.google.android.flexbox.FlexItem;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends Paint {
    public ycx(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            super.setAlpha(lud.ycx(i2, 0, 255));
        } else {
            setColor((lud.ycx(i2, 0, 255) << 24) | (getColor() & FlexItem.MAX_SIZE));
        }
    }

    public ycx(int i2) {
        super(i2);
    }

    public ycx() {
    }

    public ycx(int i2, PorterDuff.Mode mode) {
        super(i2);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
