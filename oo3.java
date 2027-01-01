package defpackage;

import com.google.firebase.installations.remote.InstallationResponse$ResponseCode;
import com.google.firebase.installations.remote.TokenResult$ResponseCode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class oo3 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[TokenResult$ResponseCode.values().length];
        b = iArr;
        try {
            iArr[TokenResult$ResponseCode.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[TokenResult$ResponseCode.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[TokenResult$ResponseCode.AUTH_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[InstallationResponse$ResponseCode.values().length];
        a = iArr2;
        try {
            iArr2[InstallationResponse$ResponseCode.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[InstallationResponse$ResponseCode.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
