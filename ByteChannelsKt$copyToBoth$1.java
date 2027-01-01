package io.ktor.util;

import defpackage.ws1;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", f = "ByteChannels.kt", i = {1}, l = {64, 66, 67, 81, 82, 81, 82, 81, 82}, m = "invokeSuspend", n = {"it"}, s = {"L$4"})
final class ByteChannelsKt$copyToBoth$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ByteWriteChannel $first;
    final /* synthetic */ ByteWriteChannel $second;
    final /* synthetic */ ByteReadChannel $this_copyToBoth;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelsKt$copyToBoth$1(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Continuation<? super ByteChannelsKt$copyToBoth$1> continuation) {
        super(2, continuation);
        this.$this_copyToBoth = byteReadChannel;
        this.$first = byteWriteChannel;
        this.$second = byteWriteChannel2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ByteChannelsKt$copyToBoth$1(this.$this_copyToBoth, this.$first, this.$second, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ByteChannelsKt$copyToBoth$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c A[Catch: all -> 0x006e, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x00f5, B:26:0x0074, B:28:0x007c, B:30:0x0084, B:32:0x008c, B:35:0x00a5, B:52:0x00fd, B:53:0x0100, B:54:0x0101, B:62:0x012b, B:21:0x006a, B:46:0x00f3, B:36:0x00ae, B:45:0x00ea, B:50:0x00fb), top: B:91:0x006a, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x00f5, B:26:0x0074, B:28:0x007c, B:30:0x0084, B:32:0x008c, B:35:0x00a5, B:52:0x00fd, B:53:0x0100, B:54:0x0101, B:62:0x012b, B:21:0x006a, B:46:0x00f3, B:36:0x00ae, B:45:0x00ea, B:50:0x00fb), top: B:91:0x006a, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x011f  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006e, blocks: (B:47:0x00f5, B:26:0x0074, B:28:0x007c, B:30:0x0084, B:32:0x008c, B:35:0x00a5, B:52:0x00fd, B:53:0x0100, B:54:0x0101, B:62:0x012b, B:21:0x006a, B:46:0x00f3, B:36:0x00ae, B:45:0x00ea, B:50:0x00fb), top: B:91:0x006a, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0182  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0128, code lost:
    
        if (r9.d(r8) == r0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0155, code lost:
    
        if (r9.d(r8) == r0) goto L78;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e8 -> B:85:0x00f3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.ByteChannelsKt$copyToBoth$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
