package io.ktor.utils.io;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.mj1;
import defpackage.px8;
import defpackage.ws1;
import defpackage.yh5;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.c;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt$writer$job$1", f = "ByteWriteChannelOperations.kt", i = {0, 0, 1, 3, 5}, l = {179, PsExtractor.PRIVATE_STREAM_1, 190, PsExtractor.PRIVATE_STREAM_1, 190, PsExtractor.PRIVATE_STREAM_1, 190}, m = "invokeSuspend", n = {"$this$launch", "nested", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$0", "L$0"})
final class ByteWriteChannelOperationsKt$writer$job$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<WriterScope, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ ByteChannel $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteWriteChannelOperationsKt$writer$job$1(Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object> function2, ByteChannel byteChannel, Continuation<? super ByteWriteChannelOperationsKt$writer$job$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$channel = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ByteWriteChannelOperationsKt$writer$job$1 byteWriteChannelOperationsKt$writer$job$1 = new ByteWriteChannelOperationsKt$writer$job$1(this.$block, this.$channel, continuation);
        byteWriteChannelOperationsKt$writer$job$1.L$0 = obj;
        return byteWriteChannelOperationsKt$writer$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ByteWriteChannelOperationsKt$writer$job$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e A[Catch: all -> 0x00b0, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:28:0x0090, B:30:0x009e), top: B:73:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [xh5] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ByteChannel byteChannel;
        Unit unit;
        ByteChannel byteChannel2;
        Throwable th;
        Throwable th2;
        ws1 ws1Var;
        yh5 yh5Var;
        ByteChannel byteChannel3;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            try {
                switch (r1) {
                    case 0:
                        b.b(obj);
                        ws1Var = (ws1) this.L$0;
                        yh5 yh5Var2 = new yh5(c.f(ws1Var.getB()));
                        Function2<WriterScope, Continuation<? super Unit>, Object> function2 = this.$block;
                        WriterScope writerScope = new WriterScope(this.$channel, ws1Var.getB().plus(yh5Var2));
                        this.L$0 = ws1Var;
                        this.L$1 = yh5Var2;
                        this.label = 1;
                        r1 = yh5Var2;
                        if (function2.invoke(writerScope, this) != coroutine_suspended) {
                            yh5Var = (yh5) r1;
                            yh5Var.x0();
                            try {
                                if (c.f(ws1Var.getB()).isCancelled()) {
                                    this.$channel.a(c.f(ws1Var.getB()).Z());
                                }
                                this.L$0 = ws1Var;
                                this.L$1 = null;
                                this.label = 2;
                                if (yh5Var.m0(this) != coroutine_suspended) {
                                    byteChannel3 = this.$channel;
                                    px8 px8Var = Result.Companion;
                                    this.L$0 = null;
                                    this.label = 3;
                                    if (byteChannel3.d(this) == coroutine_suspended) {
                                    }
                                    unit = Unit.a;
                                    Result.m806constructorimpl(unit);
                                    return Unit.a;
                                }
                                break;
                            } catch (Throwable th3) {
                                r1 = yh5Var;
                                th = th3;
                                try {
                                    c.b("Exception thrown while writing to channel", th, r1);
                                    this.$channel.a(th);
                                    this.L$0 = ws1Var;
                                    this.L$1 = null;
                                    this.label = 4;
                                    if (((d) r1).m0(this) != coroutine_suspended) {
                                        byteChannel = this.$channel;
                                        px8 px8Var2 = Result.Companion;
                                        this.L$0 = null;
                                        this.label = 5;
                                        if (byteChannel.d(this) == coroutine_suspended) {
                                        }
                                        unit = Unit.a;
                                        Result.m806constructorimpl(unit);
                                        return Unit.a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    this.L$0 = ws1Var;
                                    this.L$1 = th;
                                    this.label = 6;
                                    if (((d) r1).m0(this) != coroutine_suspended) {
                                        byteChannel2 = this.$channel;
                                        try {
                                            px8 px8Var3 = Result.Companion;
                                            this.L$0 = th;
                                            this.L$1 = null;
                                            this.label = 7;
                                            if (byteChannel2.d(this) != coroutine_suspended) {
                                                th2 = th;
                                                Result.m806constructorimpl(Unit.a);
                                                throw th2;
                                            }
                                        } catch (Throwable th5) {
                                            Throwable th6 = th;
                                            th = th5;
                                            th2 = th6;
                                            px8 px8Var4 = Result.Companion;
                                            js1.u(th);
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        mj1 mj1Var = (mj1) this.L$1;
                        ws1Var = (ws1) this.L$0;
                        b.b(obj);
                        r1 = mj1Var;
                        yh5Var = (yh5) r1;
                        yh5Var.x0();
                        if (c.f(ws1Var.getB()).isCancelled()) {
                            this.$channel.a(c.f(ws1Var.getB()).Z());
                            break;
                        }
                        this.L$0 = ws1Var;
                        this.L$1 = null;
                        this.label = 2;
                        if (yh5Var.m0(this) != coroutine_suspended) {
                            byteChannel3 = this.$channel;
                            px8 px8Var5 = Result.Companion;
                            this.L$0 = null;
                            this.label = 3;
                            if (byteChannel3.d(this) == coroutine_suspended) {
                            }
                            unit = Unit.a;
                            Result.m806constructorimpl(unit);
                            return Unit.a;
                        }
                        return coroutine_suspended;
                    case 2:
                        b.b(obj);
                        byteChannel3 = this.$channel;
                        px8 px8Var6 = Result.Companion;
                        this.L$0 = null;
                        this.label = 3;
                        if (byteChannel3.d(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        unit = Unit.a;
                        Result.m806constructorimpl(unit);
                        return Unit.a;
                    case 3:
                        b.b(obj);
                        unit = Unit.a;
                        Result.m806constructorimpl(unit);
                        return Unit.a;
                    case 4:
                        b.b(obj);
                        byteChannel = this.$channel;
                        px8 px8Var7 = Result.Companion;
                        this.L$0 = null;
                        this.label = 5;
                        if (byteChannel.d(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        unit = Unit.a;
                        Result.m806constructorimpl(unit);
                        return Unit.a;
                    case 5:
                        b.b(obj);
                        unit = Unit.a;
                        Result.m806constructorimpl(unit);
                        return Unit.a;
                    case 6:
                        Throwable th7 = (Throwable) this.L$1;
                        b.b(obj);
                        th = th7;
                        byteChannel2 = this.$channel;
                        px8 px8Var8 = Result.Companion;
                        this.L$0 = th;
                        this.L$1 = null;
                        this.label = 7;
                        if (byteChannel2.d(this) != coroutine_suspended) {
                            th2 = th;
                            Result.m806constructorimpl(Unit.a);
                            throw th2;
                        }
                        return coroutine_suspended;
                    case 7:
                        th2 = (Throwable) this.L$0;
                        try {
                            b.b(obj);
                            Result.m806constructorimpl(Unit.a);
                            throw th2;
                        } catch (Throwable th8) {
                            th = th8;
                            px8 px8Var9 = Result.Companion;
                            js1.u(th);
                            throw th2;
                        }
                    default:
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            px8 px8Var10 = Result.Companion;
            js1.u(th10);
        }
    }
}
