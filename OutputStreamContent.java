package io.ktor.http.content;

import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import io.ktor.http.ContentType;
import io.ktor.utils.io.ByteWriteChannel;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/content/OutputStreamContent;", "Lio/ktor/http/content/OutgoingContent$WriteChannelContent;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OutputStreamContent extends OutgoingContent.WriteChannelContent {
    @Override // io.ktor.http.content.OutgoingContent
    public final Long a() {
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: b */
    public final ContentType getB() {
        return null;
    }

    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    public final Object d(ByteWriteChannel byteWriteChannel, Continuation continuation) throws Throwable {
        Object objS;
        OutputStreamContent$writeTo$2 outputStreamContent$writeTo$2 = new OutputStreamContent$writeTo$2(byteWriteChannel, this, null);
        SuspendLambda suspendLambda = (SuspendLambda) continuation;
        boolean zB = false;
        try {
            Method method = (Method) BlockingBridgeKt.a.getValue();
            if (method != null) {
                zB = Intrinsics.b(method.invoke(null, null), Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
        if (zB) {
            objS = outputStreamContent$writeTo$2.invoke((Object) suspendLambda);
            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                objS = Unit.a;
            }
        } else {
            pa2 pa2Var = ow2.a;
            objS = ki1.S(u82.b, new BlockingBridgeKt$withBlockingAndRedispatch$2(outputStreamContent$writeTo$2, null), suspendLambda);
            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                objS = Unit.a;
            }
            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                objS = Unit.a;
            }
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }
}
