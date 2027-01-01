package com.newleaf.app.android.victor.cmsrn.bundle;

import defpackage.au0;
import defpackage.gz2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ml3;
import defpackage.nl3;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleDownloader$handleAsyncResult$1", f = "BundleDownloader.kt", i = {}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE}, m = "invokeSuspend", n = {}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_COMPLETE_VALUE}, s = {}, v = 2)
final class BundleDownloader$handleAsyncResult$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $costMs;
    final /* synthetic */ String $expectedJsMd5;
    final /* synthetic */ String $expectedZipMd5;
    final /* synthetic */ au0 $key;
    final /* synthetic */ long $operationToken;
    final /* synthetic */ gz2 $req;
    final /* synthetic */ nl3 $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleDownloader$handleAsyncResult$1(au0 au0Var, gz2 gz2Var, long j, nl3 nl3Var, String str, String str2, long j2, Continuation<? super BundleDownloader$handleAsyncResult$1> continuation) {
        super(2, continuation);
        this.$key = au0Var;
        this.$req = gz2Var;
        this.$operationToken = j;
        this.$result = nl3Var;
        this.$expectedZipMd5 = str;
        this.$expectedJsMd5 = str2;
        this.$costMs = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BundleDownloader$handleAsyncResult$1(this.$key, this.$req, this.$operationToken, this.$result, this.$expectedZipMd5, this.$expectedJsMd5, this.$costMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BundleDownloader$handleAsyncResult$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            c cVar = c.a;
            au0 au0Var = this.$key;
            gz2 gz2Var = this.$req;
            long j = this.$operationToken;
            File file = ((ml3) this.$result).a;
            String str = this.$expectedZipMd5;
            String str2 = this.$expectedJsMd5;
            long j2 = this.$costMs;
            this.label = 1;
            if (c.a(cVar, au0Var, gz2Var, j, file, str, str2, j2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
