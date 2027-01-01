package defpackage;

import com.google.firebase.encoders.proto.Protobuf$IntEncoding;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class kb8 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Protobuf$IntEncoding.values().length];
        a = iArr;
        try {
            iArr[Protobuf$IntEncoding.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Protobuf$IntEncoding.SIGNED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Protobuf$IntEncoding.FIXED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
