package com.newleaf.app.android.victor.login.phone.viewmodel;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.phone.viewmodel.BasePhoneLoginViewModel$startSmsCodeCountDown$1", f = "BasePhoneLoginViewModel.kt", i = {0}, l = {194}, m = "invokeSuspend", n = {"second"}, nl = {191}, s = {"I$0"}, v = 2)
final class BasePhoneLoginViewModel$startSmsCodeCountDown$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePhoneLoginViewModel$startSmsCodeCountDown$1(a aVar, Continuation<? super BasePhoneLoginViewModel$startSmsCodeCountDown$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePhoneLoginViewModel$startSmsCodeCountDown$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BasePhoneLoginViewModel$startSmsCodeCountDown$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:14:0x003d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002f -> B:15:0x003e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003b -> B:15:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = -1
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 != r3) goto L12
            int r1 = r6.I$0
            kotlin.b.b(r7)
            goto L3e
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L19:
            kotlin.b.b(r7)
            com.newleaf.app.android.victor.login.phone.viewmodel.a r7 = r6.this$0
            int r7 = r7.f2134h
            int r7 = r7 - r3
            r1 = r7
        L22:
            if (r2 >= r1) goto L40
            com.newleaf.app.android.victor.login.phone.viewmodel.a r7 = r6.this$0
            mr6 r7 = r7.j
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r7.postValue(r4)
            if (r1 <= 0) goto L3e
            r6.I$0 = r1
            r6.label = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = defpackage.l8c.e(r4, r6)
            if (r7 != r0) goto L3e
            return r0
        L3e:
            int r1 = r1 + r2
            goto L22
        L40:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.phone.viewmodel.BasePhoneLoginViewModel$startSmsCodeCountDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
