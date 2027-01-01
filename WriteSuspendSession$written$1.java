package io.ktor.utils.io.jvm.nio;

import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSession", f = "WriteSuspendSession.kt", i = {}, l = {30, 32}, m = "written", n = {}, s = {})
final class WriteSuspendSession$written$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WriteSuspendSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteSuspendSession$written$1(WriteSuspendSession writeSuspendSession, Continuation<? super WriteSuspendSession$written$1> continuation) {
        super(continuation);
        this.this$0 = writeSuspendSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        int i2 = this.label | Integer.MIN_VALUE;
        this.label = i2;
        this.this$0.getClass();
        this.label = i2 - Integer.MIN_VALUE;
        Object obj2 = this.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj2);
            throw null;
        }
        if (i3 == 1) {
            b.b(obj2);
            throw null;
        }
        if (i3 == 2) {
            b.b(obj2);
            return Unit.a;
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
