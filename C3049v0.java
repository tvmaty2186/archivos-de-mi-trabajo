package io.adjoe.foundation;

import android.util.Base64;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3049v0 {
    public final byte[] a;

    public C3049v0(byte[] bArr) {
        bArr.getClass();
        this.a = bArr;
    }

    public final String a() {
        String strEncodeToString = Base64.encodeToString(this.a, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3049v0) && Intrinsics.b(this.a, ((C3049v0) obj).a);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + 1191417822;
    }

    public final String toString() {
        return "LogEncryptionResult(data=" + Arrays.toString(this.a) + ", algorithm=RSA-OAEP-256+AES-256-GCM)";
    }
}
