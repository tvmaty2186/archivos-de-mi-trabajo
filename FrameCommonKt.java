package io.ktor.websocket;

import defpackage.at0;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.StringsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-websockets"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FrameCommonKt {
    public static final CloseReason a(Frame.Close close) {
        byte[] bArr = close.c;
        if (bArr.length < 2) {
            return null;
        }
        at0 at0Var = new at0();
        BytePacketBuilderKt.a(at0Var, bArr);
        return new CloseReason(at0Var.readShort(), StringsKt.a(at0Var, null, 3));
    }
}
