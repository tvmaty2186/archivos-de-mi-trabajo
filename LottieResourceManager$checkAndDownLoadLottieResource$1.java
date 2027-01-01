package com.newleaf.app.android.victor.manager;

import defpackage.j2b;
import defpackage.jv2;
import defpackage.m55;
import defpackage.qf;
import defpackage.r32;
import defpackage.r94;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.LottieResourceManager$checkAndDownLoadLottieResource$1", f = "LottieResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class LottieResourceManager$checkAndDownLoadLottieResource$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieResourceManager$checkAndDownLoadLottieResource$1(String str, Continuation<? super LottieResourceManager$checkAndDownLoadLottieResource$1> continuation) {
        super(2, continuation);
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieResourceManager$checkAndDownLoadLottieResource$1(this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LottieResourceManager$checkAndDownLoadLottieResource$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041 A[Catch: Exception -> 0x0049, TRY_LEAVE, TryCatch #0 {Exception -> 0x0049, blocks: (B:5:0x000a, B:7:0x0014, B:14:0x0036, B:16:0x0041, B:13:0x0033, B:8:0x0018, B:10:0x0022), top: B:24:0x000a, inners: #1 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            if (!r32.z().booleanValue()) {
                Lazy lazy = h.a;
                String str = this.$url;
                try {
                    jv2 jv2Var = (jv2) h.a.getValue();
                    if (jv2Var != null) {
                        jv2Var.c(new r94(str), new qf(str, 9));
                        if (kotlin.text.d.o(this.$url, ".zip", false)) {
                            Lazy lazy2 = h.a;
                            h.c(this.$url);
                        }
                    } else if (kotlin.text.d.o(this.$url, ".zip", false)) {
                        Lazy lazy3 = h.a;
                        h.c(this.$url);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Lazy lazy4 = h.a;
        }
        return Unit.a;
    }
}
