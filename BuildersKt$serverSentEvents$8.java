package io.ktor.client.plugins.sse;

import defpackage.abc;
import defpackage.j2b;
import defpackage.m55;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.util.AttributeKey;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.sse.BuildersKt", f = "builders.kt", i = {0, 1}, l = {648, 650}, m = "serverSentEvents-Mswn-_c", n = {"block", "session"}, s = {"L$0", "L$0"})
final class BuildersKt$serverSentEvents$8 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public BuildersKt$serverSentEvents$8(Continuation<? super BuildersKt$serverSentEvents$8> continuation) {
        super(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        ClientSSESessionWithDeserialization clientSSESessionWithDeserialization;
        this.result = obj;
        int i2 = this.label | Integer.MIN_VALUE;
        this.label = i2;
        AttributeKey attributeKey = BuildersKt.a;
        this.label = i2 - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj);
            this.L$0 = null;
            this.label = 1;
            HttpClientPluginKt.a(null, SSEKt.b);
            throw null;
        }
        try {
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                clientSSESessionWithDeserialization = (ClientSSESessionWithDeserialization) this.L$0;
                try {
                    b.b(obj);
                    abc.m(clientSSESessionWithDeserialization, null);
                    return Unit.a;
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    throw BuildersKt.a(clientSSESessionWithDeserialization.b.f(), th);
                }
            }
            Function2 function2 = (Function2) this.L$0;
            b.b(obj);
            ClientSSESessionWithDeserialization clientSSESessionWithDeserialization2 = (ClientSSESessionWithDeserialization) obj;
            try {
                this.L$0 = clientSSESessionWithDeserialization2;
                this.label = 2;
                if (function2.invoke(clientSSESessionWithDeserialization2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                clientSSESessionWithDeserialization = clientSSESessionWithDeserialization2;
                abc.m(clientSSESessionWithDeserialization, null);
                return Unit.a;
            } catch (CancellationException e2) {
                throw e2;
            } catch (Throwable th3) {
                th = th3;
                clientSSESessionWithDeserialization = clientSSESessionWithDeserialization2;
                throw BuildersKt.a(clientSSESessionWithDeserialization.b.f(), th);
            }
        } catch (Throwable th4) {
            abc.m(this, null);
            throw th4;
        }
    }
}
