package com.facebook.common.util;

import defpackage.j2b;
import defpackage.kd4;
import defpackage.mka;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum TriState {
    YES,
    NO,
    UNSET;

    public static TriState fromDbValue(int i2) {
        if (i2 != 1) {
            return i2 != 2 ? UNSET : NO;
        }
        return YES;
    }

    public static TriState valueOf(Boolean bool) {
        return bool != null ? valueOf(bool.booleanValue()) : UNSET;
    }

    public boolean asBoolean() {
        int i2 = mka.a[ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        if (i2 != 3) {
            kd4.n(this, "Unrecognized TriState value: ");
            return false;
        }
        j2b.h("No boolean equivalent for UNSET");
        return false;
    }

    public Boolean asBooleanObject() {
        int i2 = mka.a[ordinal()];
        if (i2 == 1) {
            return Boolean.TRUE;
        }
        if (i2 == 2) {
            return Boolean.FALSE;
        }
        if (i2 == 3) {
            return null;
        }
        kd4.n(this, "Unrecognized TriState value: ");
        return null;
    }

    public int getDbValue() {
        int i2 = mka.a[ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                return 3;
            }
        }
        return i3;
    }

    public boolean isSet() {
        return this != UNSET;
    }

    public static TriState valueOf(boolean z) {
        return z ? YES : NO;
    }

    public boolean asBoolean(boolean z) {
        int i2 = mka.a[ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        if (i2 == 3) {
            return z;
        }
        kd4.n(this, "Unrecognized TriState value: ");
        return false;
    }
}
