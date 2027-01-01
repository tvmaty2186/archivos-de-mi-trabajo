package com.newleaf.app.android.victor.dialog.web;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog", f = "ChristmasWebDialog.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 336}, m = "initWebFragment", n = {"loadUrl", "it", "$i$a$-let-ChristmasWebDialog$initWebFragment$loadUrl$1", "loadUrl", "$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 337}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "Z$0"}, v = 2)
final class ChristmasWebDialog$initWebFragment$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChristmasWebDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChristmasWebDialog$initWebFragment$1(ChristmasWebDialog christmasWebDialog, Continuation<? super ChristmasWebDialog$initWebFragment$1> continuation) {
        super(continuation);
        this.this$0 = christmasWebDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ChristmasWebDialog.F(this.this$0, this);
    }
}
