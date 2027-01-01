package io.ktor.client.call;

import defpackage.gq9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r34;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SavedCallKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpClientCall httpClientCall, ContinuationImpl continuationImpl) throws Throwable {
        SavedCallKt$save$1 savedCallKt$save$1;
        if (continuationImpl instanceof SavedCallKt$save$1) {
            savedCallKt$save$1 = (SavedCallKt$save$1) continuationImpl;
            int i2 = savedCallKt$save$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                savedCallKt$save$1.label = i2 - Integer.MIN_VALUE;
            } else {
                savedCallKt$save$1 = new SavedCallKt$save$1(continuationImpl);
            }
        } else {
            savedCallKt$save$1 = new SavedCallKt$save$1(continuationImpl);
        }
        Object objP = savedCallKt$save$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = savedCallKt$save$1.label;
        if (i3 == 0) {
            b.b(objP);
            ByteReadChannel g = httpClientCall.f().getG();
            savedCallKt$save$1.L$0 = httpClientCall;
            savedCallKt$save$1.label = 1;
            objP = ByteReadChannelOperationsKt.p(g, savedCallKt$save$1);
            if (objP == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpClientCall = (HttpClientCall) savedCallKt$save$1.L$0;
            b.b(objP);
        }
        return new SavedHttpCall(httpClientCall.a, httpClientCall.e(), httpClientCall.f(), r34.A((gq9) objP));
    }
}
