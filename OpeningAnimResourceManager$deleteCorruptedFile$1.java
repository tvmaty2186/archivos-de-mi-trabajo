package com.newleaf.app.android.victor.player.opening;

import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.m55;
import defpackage.px8;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.opening.OpeningAnimResourceManager$deleteCorruptedFile$1", f = "OpeningAnimResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class OpeningAnimResourceManager$deleteCorruptedFile$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $file;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpeningAnimResourceManager$deleteCorruptedFile$1(File file, Continuation<? super OpeningAnimResourceManager$deleteCorruptedFile$1> continuation) {
        super(2, continuation);
        this.$file = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpeningAnimResourceManager$deleteCorruptedFile$1 openingAnimResourceManager$deleteCorruptedFile$1 = new OpeningAnimResourceManager$deleteCorruptedFile$1(this.$file, continuation);
        openingAnimResourceManager$deleteCorruptedFile$1.L$0 = obj;
        return openingAnimResourceManager$deleteCorruptedFile$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((OpeningAnimResourceManager$deleteCorruptedFile$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        File file = this.$file;
        try {
            px8 px8Var = Result.Companion;
            Result.m806constructorimpl(file != null ? Boxing.boxBoolean(file.delete()) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        File file2 = this.$file;
        jl5.t("deleteCorruptedFile ", file2 != null ? file2.getName() : null, "OpeningAnim");
        return Unit.a;
    }
}
