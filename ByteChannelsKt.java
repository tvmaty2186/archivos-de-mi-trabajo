package io.ktor.util;

import defpackage.hb;
import defpackage.ki1;
import defpackage.ws1;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteChannelsKt {
    public static final Pair a(ByteReadChannel byteReadChannel, ws1 ws1Var) {
        byteReadChannel.getClass();
        ws1Var.getClass();
        ByteChannel byteChannel = new ByteChannel(true);
        ByteChannel byteChannel2 = new ByteChannel(true);
        ki1.C(ws1Var, null, null, new ByteChannelsKt$split$1(byteReadChannel, byteChannel, byteChannel2, null), 3).r(new hb(14, byteChannel, byteChannel2));
        return new Pair(byteChannel, byteChannel2);
    }
}
