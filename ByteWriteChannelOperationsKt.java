package io.ktor.utils.io;

import defpackage.aa9;
import defpackage.at0;
import defpackage.gha;
import defpackage.gq9;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.pv0;
import defpackage.px8;
import defpackage.ws1;
import defpackage.xz8;
import defpackage.yt9;
import io.ktor.utils.io.core.StringsKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteWriteChannelOperationsKt {
    public static final ByteWriteChannelOperationsKt$NO_CALLBACK$1 a = new Continuation<Object>() { // from class: io.ktor.utils.io.ByteWriteChannelOperationsKt$NO_CALLBACK$1
        public final EmptyCoroutineContext a = EmptyCoroutineContext.INSTANCE;

        @Override // kotlin.coroutines.Continuation
        public final CoroutineContext getContext() {
            return this.a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
        }
    };

    public static final void a(ByteWriteChannel byteWriteChannel, Throwable th) throws Throwable {
        byteWriteChannel.getClass();
        if (th == null) {
            b(new ByteWriteChannelOperationsKt$close$1(byteWriteChannel));
        } else {
            byteWriteChannel.a(th);
        }
    }

    public static final void b(Function1 function1) throws Throwable {
        ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1 = a;
        try {
            Continuation continuationIntercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(function1, byteWriteChannelOperationsKt$NO_CALLBACK$1));
            px8 px8Var = Result.Companion;
            xz8.J(Result.m806constructorimpl(Unit.a), continuationIntercepted);
        } catch (Throwable th) {
            ki1.m(byteWriteChannelOperationsKt$NO_CALLBACK$1, th);
            throw null;
        }
    }

    public static final Object c(ByteWriteChannel byteWriteChannel, byte b, ContinuationImpl continuationImpl) {
        byteWriteChannel.f().p(b);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    public static final Object d(ByteWriteChannel byteWriteChannel, byte[] bArr, int i2, int i3, ContinuationImpl continuationImpl) {
        byteWriteChannel.f().write(bArr, i2, i3);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    public static final Object e(ByteWriteChannel byteWriteChannel, int i2, ContinuationImpl continuationImpl) {
        at0 at0VarF = byteWriteChannel.f();
        aa9 aa9VarN = at0VarF.n(4);
        byte[] bArr = aa9VarN.a;
        int i3 = aa9VarN.c;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        aa9VarN.c = i3 + 4;
        at0VarF.c += 4;
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    public static final Object f(ByteWriteChannel byteWriteChannel, long j, ContinuationImpl continuationImpl) {
        at0 at0VarF = byteWriteChannel.f();
        aa9 aa9VarN = at0VarF.n(8);
        byte[] bArr = aa9VarN.a;
        int i2 = aa9VarN.c;
        bArr[i2] = (byte) ((j >>> 56) & 255);
        bArr[i2 + 1] = (byte) ((j >>> 48) & 255);
        bArr[i2 + 2] = (byte) ((j >>> 40) & 255);
        bArr[i2 + 3] = (byte) ((j >>> 32) & 255);
        bArr[i2 + 4] = (byte) ((j >>> 24) & 255);
        bArr[i2 + 5] = (byte) ((j >>> 16) & 255);
        bArr[i2 + 6] = (byte) ((j >>> 8) & 255);
        bArr[i2 + 7] = (byte) (j & 255);
        aa9VarN.c = i2 + 8;
        at0VarF.c += 8;
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object g(ByteWriteChannel byteWriteChannel, gq9 gq9Var, ContinuationImpl continuationImpl) throws EOFException {
        ByteWriteChannelOperationsKt$writePacket$2 byteWriteChannelOperationsKt$writePacket$2;
        ByteWriteChannel byteWriteChannel2;
        gq9 gq9Var2;
        if (continuationImpl instanceof ByteWriteChannelOperationsKt$writePacket$2) {
            byteWriteChannelOperationsKt$writePacket$2 = (ByteWriteChannelOperationsKt$writePacket$2) continuationImpl;
            int i2 = byteWriteChannelOperationsKt$writePacket$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteWriteChannelOperationsKt$writePacket$2.label = i2 - Integer.MIN_VALUE;
            } else {
                byteWriteChannelOperationsKt$writePacket$2 = new ByteWriteChannelOperationsKt$writePacket$2(continuationImpl);
            }
        } else {
            byteWriteChannelOperationsKt$writePacket$2 = new ByteWriteChannelOperationsKt$writePacket$2(continuationImpl);
        }
        Object obj = byteWriteChannelOperationsKt$writePacket$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = byteWriteChannelOperationsKt$writePacket$2.label;
        if (i3 == 0) {
            b.b(obj);
            byteWriteChannel2 = byteWriteChannel;
            gq9Var2 = gq9Var;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gq9 gq9Var3 = (gq9) byteWriteChannelOperationsKt$writePacket$2.L$1;
            ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) byteWriteChannelOperationsKt$writePacket$2.L$0;
            b.b(obj);
            gq9Var2 = gq9Var3;
            byteWriteChannel2 = byteWriteChannel3;
        }
        while (!gq9Var2.exhausted()) {
            at0 at0VarF = byteWriteChannel2.f();
            long j = gq9Var2.getBuffer().c;
            at0VarF.getClass();
            if (j < 0) {
                gha.i(ij6.l(j, "byteCount (", ") < 0"));
                return null;
            }
            long j2 = j;
            while (j2 > 0) {
                long jQ = gq9Var2.q(at0VarF, j2);
                if (jQ == -1) {
                    throw new EOFException(jl5.g(j - j2, " were read.", ij6.r(j, "Source exhausted before reading ", " bytes. Only ")));
                }
                j2 -= jQ;
            }
            byteWriteChannelOperationsKt$writePacket$2.L$0 = byteWriteChannel2;
            byteWriteChannelOperationsKt$writePacket$2.L$1 = gq9Var2;
            byteWriteChannelOperationsKt$writePacket$2.label = 1;
            if (ByteWriteChannelKt.b(byteWriteChannel2, byteWriteChannelOperationsKt$writePacket$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }

    public static final Object h(ByteWriteChannel byteWriteChannel, short s, ContinuationImpl continuationImpl) {
        byteWriteChannel.f().r(s);
        Object objB = ByteWriteChannelKt.b(byteWriteChannel, continuationImpl);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    public static final Object i(ByteChannel byteChannel, String str, Continuation continuation) {
        StringsKt.c(byteChannel.f(), str);
        Object objB = ByteWriteChannelKt.b(byteChannel, (ContinuationImpl) continuation);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    public static final WriterJob j(ws1 ws1Var, CoroutineContext coroutineContext, Function2 function2) {
        ws1Var.getClass();
        coroutineContext.getClass();
        ByteChannel byteChannel = new ByteChannel(false);
        yt9 yt9VarC = ki1.C(ws1Var, coroutineContext, null, new ByteWriteChannelOperationsKt$writer$job$1(function2, byteChannel, null), 2);
        yt9VarC.r(new pv0(byteChannel, 1));
        return new WriterJob(byteChannel, yt9VarC);
    }

    public static /* synthetic */ WriterJob k(ws1 ws1Var, CoroutineContext coroutineContext, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return j(ws1Var, coroutineContext, function2);
    }
}
