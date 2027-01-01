package defpackage;

import androidx.datastore.preferences.protobuf.ProtoSyntax;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c56 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ProtoSyntax.values().length];
        a = iArr;
        try {
            iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
    }
}
