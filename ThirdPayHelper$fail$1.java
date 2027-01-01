package com.newleaf.app.android.victor.paylib.webpay;

import defpackage.j2b;
import defpackage.m55;
import defpackage.nc8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.webpay.ThirdPayHelper$fail$1", f = "ThirdPayHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ThirdPayHelper$fail$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $errorCode;
    final /* synthetic */ String $message;
    final /* synthetic */ int $type;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPayHelper$fail$1(a aVar, int i2, String str, int i3, Continuation<? super ThirdPayHelper$fail$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$type = i2;
        this.$message = str;
        this.$errorCode = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdPayHelper$fail$1(this.this$0, this.$type, this.$message, this.$errorCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ThirdPayHelper$fail$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        nc8 nc8Var = this.this$0.d;
        if (nc8Var != null) {
            int i2 = this.$type;
            String str = this.$message;
            if (str == null) {
                str = "";
            }
            nc8Var.N(i2, str, Boxing.boxInt(this.$errorCode), this.this$0.a);
        }
        a aVar = this.this$0;
        aVar.d = null;
        aVar.a = null;
        aVar.b = null;
        aVar.c = null;
        return Unit.a;
    }
}
