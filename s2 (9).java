package com.explorestack.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class s2 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Descriptors.FieldDescriptor.JavaType.values().length];
        a = iArr;
        try {
            iArr[Descriptors.FieldDescriptor.JavaType.MESSAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Descriptors.FieldDescriptor.JavaType.ENUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
