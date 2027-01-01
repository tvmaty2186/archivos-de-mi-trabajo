package io.ktor.utils.io;

import defpackage.at0;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/CountedByteWriteChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CountedByteWriteChannel implements ByteWriteChannel {
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final void a(Throwable th) {
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Throwable b() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object c(Continuation continuation) {
        CountedByteWriteChannel$flush$1 countedByteWriteChannel$flush$1;
        if (continuation instanceof CountedByteWriteChannel$flush$1) {
            countedByteWriteChannel$flush$1 = (CountedByteWriteChannel$flush$1) continuation;
            int i2 = countedByteWriteChannel$flush$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                countedByteWriteChannel$flush$1.label = i2 - Integer.MIN_VALUE;
            } else {
                countedByteWriteChannel$flush$1 = new CountedByteWriteChannel$flush$1(this, continuation);
            }
        } else {
            countedByteWriteChannel$flush$1 = new CountedByteWriteChannel$flush$1(this, continuation);
        }
        Object obj = countedByteWriteChannel$flush$1.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = countedByteWriteChannel$flush$1.label;
        if (i3 == 0) {
            b.b(obj);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final Object d(Continuation continuation) {
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final boolean e() {
        throw null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public final at0 f() {
        throw null;
    }
}
