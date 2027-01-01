package com.facebook.yoga;

import com.facebook.g0;
import com.google.android.gms.ads.AdError;
import com.tiktok.util.TTConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class YogaValue {
    public static final YogaValue c = new YogaValue(Float.NaN, YogaUnit.UNDEFINED);
    public static final YogaValue d;
    public final float a;
    public final YogaUnit b;

    static {
        new YogaValue(0.0f, YogaUnit.POINT);
        d = new YogaValue(Float.NaN, YogaUnit.AUTO);
    }

    public YogaValue(float f, YogaUnit yogaUnit) {
        yogaUnit.getClass();
        this.a = f;
        this.b = yogaUnit;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof YogaValue) {
            YogaValue yogaValue = (YogaValue) obj;
            YogaUnit yogaUnit = yogaValue.b;
            YogaUnit yogaUnit2 = this.b;
            if (yogaUnit2 == yogaUnit) {
                return yogaUnit2 == YogaUnit.UNDEFINED || yogaUnit2 == YogaUnit.AUTO || Float.compare(this.a, yogaValue.a) == 0;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.intValue() + Float.floatToIntBits(this.a);
    }

    public final String toString() {
        int i2 = f.$EnumSwitchMapping$0[this.b.ordinal()];
        if (i2 == 1) {
            return AdError.UNDEFINED_DOMAIN;
        }
        float f = this.a;
        if (i2 == 2) {
            return String.valueOf(f);
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return TTConst.TRACK_TYPE_AUTO;
            }
            g0.e();
            return null;
        }
        return f + "%";
    }
}
