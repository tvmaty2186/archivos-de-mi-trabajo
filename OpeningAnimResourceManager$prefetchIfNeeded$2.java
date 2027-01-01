package com.newleaf.app.android.victor.player.opening;

import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.OpeningAnimConfig;
import defpackage.j2b;
import defpackage.m55;
import defpackage.wf7;
import defpackage.ws1;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.opening.OpeningAnimResourceManager$prefetchIfNeeded$2", f = "OpeningAnimResourceManager.kt", i = {0, 0}, l = {265}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {266}, s = {"L$0", "I$0"}, v = 2)
final class OpeningAnimResourceManager$prefetchIfNeeded$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ OpeningAnimConfig $config;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpeningAnimResourceManager$prefetchIfNeeded$2(OpeningAnimConfig openingAnimConfig, Continuation<? super OpeningAnimResourceManager$prefetchIfNeeded$2> continuation) {
        super(2, continuation);
        this.$config = openingAnimConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpeningAnimResourceManager$prefetchIfNeeded$2(this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((OpeningAnimResourceManager$prefetchIfNeeded$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        OpeningAnimConfig openingAnimConfig;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            kotlinx.coroutines.sync.a aVar = i.a;
            OpeningAnimConfig openingAnimConfig2 = this.$config;
            this.L$0 = aVar;
            this.L$1 = openingAnimConfig2;
            this.I$0 = 0;
            this.label = 1;
            if (aVar.a(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = aVar;
            openingAnimConfig = openingAnimConfig2;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            openingAnimConfig = (OpeningAnimConfig) this.L$1;
            mutex = (Mutex) this.L$0;
            kotlin.b.b(obj);
        }
        try {
            kotlinx.coroutines.sync.a aVar2 = i.a;
            i.a(openingAnimConfig);
            File file = new File(new File(AppConfig.INSTANCE.getApplication().getCacheDir(), "opening_anim"), openingAnimConfig.getAnimationVersion());
            i.b = new wf7(i.d(file, "animation.json", openingAnimConfig.getJsonUrl()), i.d(file, "audio.mp3", openingAnimConfig.getAudioUrl()), openingAnimConfig.getAnimationVersion());
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }
}
