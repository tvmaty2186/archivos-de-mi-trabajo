package com.newleaf.app.android.victor.deeplink;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.DeeplinkManager$jumpActionV2$1", f = "DeeplinkManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DeeplinkManager$jumpActionV2$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeeplinkManager$jumpActionV2$1(b bVar, Continuation<? super DeeplinkManager$jumpActionV2$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeeplinkManager$jumpActionV2$1 deeplinkManager$jumpActionV2$1 = new DeeplinkManager$jumpActionV2$1(this.this$0, continuation);
        deeplinkManager$jumpActionV2$1.L$0 = obj;
        return deeplinkManager$jumpActionV2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((DeeplinkManager$jumpActionV2$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.e(DescriptorProtos$Edition.EDITION_99998_TEST_ONLY_VALUE);
        rv.S(this.this$0.a, "--jumpActionV2 Exception=" + errException);
        return Unit.a;
    }
}
