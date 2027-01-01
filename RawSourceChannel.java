package io.ktor.utils.io.jvm.javaio;

import defpackage.at0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ss1;
import defpackage.sy4;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.yh5;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.CloseToken;
import io.ktor.utils.io.CloseToken$wrapCause$1;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/jvm/javaio/RawSourceChannel;", "Lio/ktor/utils/io/ByteReadChannel;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RawSourceChannel implements ByteReadChannel {
    public final sy4 b;
    public final CoroutineContext c;
    public CloseToken d;
    public final at0 e;
    public final yh5 f;
    public final CoroutineContext g;

    public RawSourceChannel(sy4 sy4Var, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.b = sy4Var;
        this.c = coroutineContext;
        this.e = new at0();
        yh5 yh5Var = new yh5((xh5) coroutineContext.get(xj6.f4567h));
        this.f = yh5Var;
        this.g = coroutineContext.plus(yh5Var).plus(new ss1("RawSourceChannel"));
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final void a(Throwable th) {
        if (this.d != null) {
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "Channel was cancelled";
        }
        c.b(message, th, this.f);
        this.b.close();
        String message2 = th.getMessage();
        this.d = new CloseToken(new IOException(message2 != null ? message2 : "Channel was cancelled", th));
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel
    public final Throwable b() {
        CloseToken closeToken = this.d;
        if (closeToken != null) {
            return closeToken.a(CloseToken$wrapCause$1.INSTANCE);
        }
        return null;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    /* JADX INFO: renamed from: g, reason: from getter */
    public final at0 getE() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteReadChannel
    public final Object h(int i2, ContinuationImpl continuationImpl) {
        RawSourceChannel$awaitContent$1 rawSourceChannel$awaitContent$1;
        if (continuationImpl instanceof RawSourceChannel$awaitContent$1) {
            rawSourceChannel$awaitContent$1 = (RawSourceChannel$awaitContent$1) continuationImpl;
            int i3 = rawSourceChannel$awaitContent$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rawSourceChannel$awaitContent$1.label = i3 - Integer.MIN_VALUE;
            } else {
                rawSourceChannel$awaitContent$1 = new RawSourceChannel$awaitContent$1(this, continuationImpl);
            }
        } else {
            rawSourceChannel$awaitContent$1 = new RawSourceChannel$awaitContent$1(this, continuationImpl);
        }
        Object obj = rawSourceChannel$awaitContent$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = rawSourceChannel$awaitContent$1.label;
        if (i4 == 0) {
            b.b(obj);
            if (this.d != null) {
                return Boxing.boxBoolean(true);
            }
            RawSourceChannel$awaitContent$2 rawSourceChannel$awaitContent$2 = new RawSourceChannel$awaitContent$2(this, i2, null);
            rawSourceChannel$awaitContent$1.I$0 = i2;
            rawSourceChannel$awaitContent$1.label = 1;
            if (ki1.S(this.g, rawSourceChannel$awaitContent$2, rawSourceChannel$awaitContent$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = rawSourceChannel$awaitContent$1.I$0;
            b.b(obj);
        }
        return Boxing.boxBoolean(this.e.c >= ((long) i2));
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public final boolean i() {
        return this.d != null && this.e.exhausted();
    }
}
