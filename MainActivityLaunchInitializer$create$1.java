package com.newleaf.app.android.victor.task.victor.activity;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.task.victor.activity.MainActivityLaunchInitializer", f = "MainActivityStartupInitializers.kt", i = {0, 0, 0}, l = {336}, m = "create", n = {"context", "activity", "task"}, nl = {337}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class MainActivityLaunchInitializer$create$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MainActivityLaunchInitializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivityLaunchInitializer$create$1(MainActivityLaunchInitializer mainActivityLaunchInitializer, Continuation<? super MainActivityLaunchInitializer$create$1> continuation) {
        super(continuation);
        this.this$0 = mainActivityLaunchInitializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, this);
    }
}
