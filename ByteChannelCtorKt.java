package io.ktor.utils.io;

import defpackage.at0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteChannelCtorKt {
    public static SourceByteReadChannel a(byte[] bArr) {
        int length = bArr.length;
        bArr.getClass();
        at0 at0Var = new at0();
        at0Var.write(bArr, 0, length);
        return new SourceByteReadChannel(at0Var);
    }
}
