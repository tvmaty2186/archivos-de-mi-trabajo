package com.newleaf.app.android.victor.skin;

import defpackage.ex0;
import defpackage.j2b;
import defpackage.jd7;
import defpackage.kp2;
import defpackage.m55;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.ow8;
import defpackage.uw8;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.skin.FestivalSkinManager$downloadSkin$1", f = "FestivalSkinManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FestivalSkinManager$downloadSkin$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FestivalSkinManager$downloadSkin$1(String str, b bVar, Continuation<? super FestivalSkinManager$downloadSkin$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FestivalSkinManager$downloadSkin$1(this.$url, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FestivalSkinManager$downloadSkin$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            String str = b.c;
            String str2 = ex0.a;
            File file = new File(str);
            if (file.exists()) {
                if (file.isFile()) {
                    ex0.c(str);
                } else {
                    ex0.b(str);
                }
            }
            ex0.c(str + ".zip");
            mu8 mu8Var = new mu8();
            mu8Var.h(this.$url);
            mu8Var.d();
            ou8 ou8VarB = mu8Var.b();
            uw8 uw8Var = new uw8(0, 10, 10, 19);
            jd7 jd7Var = ow8.a;
            ow8.b(ou8VarB, uw8Var, new kp2(this.$url, this.this$0), 4);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
