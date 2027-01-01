package com.airbnb.lottie.model.content;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum PolystarShape$Type {
    STAR(1),
    POLYGON(2);

    private final int value;

    PolystarShape$Type(int i2) {
        this.value = i2;
    }

    public static PolystarShape$Type forValue(int i2) {
        for (PolystarShape$Type polystarShape$Type : values()) {
            if (polystarShape$Type.value == i2) {
                return polystarShape$Type;
            }
        }
        return null;
    }
}
