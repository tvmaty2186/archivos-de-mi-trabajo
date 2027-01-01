package io.ktor.utils.io.core;

import defpackage.at0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u001a\b\u0007\u0010\u0004\"\u00020\u00002\u00020\u0000B\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003¨\u0006\u0005"}, d2 = {"Lat0;", "Lff2;", "message", "\n    We're migrating to the new kotlinx-io library.\n    This declaration is deprecated and will be removed in Ktor 4.0.0\n    If you have any problems with migration, please contact us in \n    https://youtrack.jetbrains.com/issue/KTOR-6030/Migrate-to-new-kotlinx.io-library\n    ", "BytePacketBuilder", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BytePacketBuilderKt {
    public static void a(at0 at0Var, byte[] bArr) {
        int length = bArr.length;
        at0Var.getClass();
        bArr.getClass();
        at0Var.write(bArr, 0, length);
    }
}
