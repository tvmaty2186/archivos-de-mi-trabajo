package defpackage;

import com.explorestack.protobuf.WireFormat$FieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class u56 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[WireFormat$FieldType.values().length];
        a = iArr;
        try {
            iArr[WireFormat$FieldType.MESSAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[WireFormat$FieldType.ENUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[WireFormat$FieldType.GROUP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
