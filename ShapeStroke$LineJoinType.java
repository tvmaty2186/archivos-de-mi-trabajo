package com.airbnb.lottie.model.content;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum ShapeStroke$LineJoinType {
    MITER,
    ROUND,
    BEVEL;

    public Paint.Join toPaintJoin() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return Paint.Join.MITER;
        }
        if (iOrdinal == 1) {
            return Paint.Join.ROUND;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return Paint.Join.BEVEL;
    }
}
