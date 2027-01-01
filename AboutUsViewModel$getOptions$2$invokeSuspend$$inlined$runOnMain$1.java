package com.newleaf.app.android.victor.profile.about;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.g0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.about.AboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1", f = "AboutUsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class AboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ g0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, g0 g0Var) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = g0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1 aboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1 = new AboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0);
        aboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return aboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AboutUsViewModel$getOptions$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<AboutUsOption> aboutUs;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        if (this.$resp$inlined.isSuccess()) {
            AboutUsResponse aboutUsResponse = (AboutUsResponse) this.$resp$inlined.data;
            if (aboutUsResponse != null && (aboutUs = aboutUsResponse.getAboutUs()) != null && (!aboutUs.isEmpty())) {
                List<AboutUsOption> aboutUs2 = ((AboutUsResponse) this.$resp$inlined.data).getAboutUs();
                if (aboutUs2 == null) {
                    aboutUs2 = EmptyList.INSTANCE;
                }
                this.this$0.g.setNewData(aboutUs2);
            }
            this.this$0.b.setValue(Boxing.boxInt(-1));
        } else {
            this.this$0.b.setValue(Boxing.boxInt(11));
        }
        return Unit.a;
    }
}
