package io.ktor.utils.io.core;

import defpackage.gq9;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u001a\b\u0007\u0010\u0004\"\u00020\u00002\u00020\u0000B\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003¨\u0006\u0005"}, d2 = {"Lgq9;", "Lff2;", "message", "Use Source instead", "ByteReadPacket", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadPacketKt {
    public static final long a(gq9 gq9Var, long j) {
        gq9Var.getClass();
        gq9Var.request(j);
        long jMin = Math.min(j, gq9Var.getBuffer().c);
        gq9Var.getBuffer().skip(jMin);
        return jMin;
    }

    public static final long b(gq9 gq9Var) {
        gq9Var.getClass();
        return gq9Var.getBuffer().c;
    }
}
