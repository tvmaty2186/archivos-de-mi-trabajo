package com.cms.ad.sdk.api;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cms.ad.sdk.api.CmsAdSdk$Companion", f = "CmsAdSdk.kt", i = {0, 0, 0, 0, 0, 0}, l = {85}, m = "getSplashInstance", n = {"subDisplayPointIds", "$this$forEach$iv", "element$iv", "subDisplayPointId", "$i$f$forEach", "$i$a$-forEach-CmsAdSdk$Companion$getSplashInstance$3"}, nl = {86}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
public final class CmsAdSdk$Companion$getSplashInstance$2 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CmsAdSdk.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmsAdSdk$Companion$getSplashInstance$2(CmsAdSdk.Companion companion, Continuation<? super CmsAdSdk$Companion$getSplashInstance$2> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getSplashInstance((List<String>) null, this);
    }
}
