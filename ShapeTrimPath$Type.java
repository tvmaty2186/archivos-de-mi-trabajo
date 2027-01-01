package com.airbnb.lottie.model.content;

import defpackage.dv9;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum ShapeTrimPath$Type {
    SIMULTANEOUSLY,
    INDIVIDUALLY;

    public static ShapeTrimPath$Type forId(int i2) {
        if (i2 == 1) {
            return SIMULTANEOUSLY;
        }
        if (i2 == 2) {
            return INDIVIDUALLY;
        }
        zg0.p(dv9.h("Unknown trim path type ", i2));
        return null;
    }
}
