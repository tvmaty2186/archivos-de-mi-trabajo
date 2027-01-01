package io.ktor.utils.io;

import defpackage.at0;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/CountedByteReadChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CountedByteReadChannel implements ByteReadChannel {
    public final ByteReadChannel b;
    public final at0 c;
    public long d;
    public long e;

    public CountedByteReadChannel(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.b = byteReadChannel;
        this.c = new at0();
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable b() {
        return this.b.b();
    }

    public final void c() {
        d();
        this.d += this.c.k(this.b.getB());
    }

    public final void d() {
        long j = this.e;
        long j2 = this.d;
        long j3 = this.c.c;
        this.e = (j2 - j3) + j;
        this.d = j3;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: g */
    public final at0 getB() {
        c();
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteReadChannel
    public final Object h(int i2, ContinuationImpl continuationImpl) {
        CountedByteReadChannel$awaitContent$1 countedByteReadChannel$awaitContent$1;
        if (continuationImpl instanceof CountedByteReadChannel$awaitContent$1) {
            countedByteReadChannel$awaitContent$1 = (CountedByteReadChannel$awaitContent$1) continuationImpl;
            int i3 = countedByteReadChannel$awaitContent$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                countedByteReadChannel$awaitContent$1.label = i3 - Integer.MIN_VALUE;
            } else {
                countedByteReadChannel$awaitContent$1 = new CountedByteReadChannel$awaitContent$1(this, continuationImpl);
            }
        } else {
            countedByteReadChannel$awaitContent$1 = new CountedByteReadChannel$awaitContent$1(this, continuationImpl);
        }
        Object objH = countedByteReadChannel$awaitContent$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = countedByteReadChannel$awaitContent$1.label;
        if (i4 == 0) {
            b.b(objH);
            c();
            if (this.c.c >= i2) {
                return Boxing.boxBoolean(true);
            }
            countedByteReadChannel$awaitContent$1.label = 1;
            objH = this.b.h(i2, countedByteReadChannel$awaitContent$1);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objH);
        }
        if (!((Boolean) objH).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        c();
        return Boxing.boxBoolean(true);
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean i() {
        return this.c.exhausted() && this.b.i();
    }
}
