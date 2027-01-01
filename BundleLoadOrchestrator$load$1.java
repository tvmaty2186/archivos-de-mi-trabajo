package com.newleaf.app.android.victor.cmsrn.orchestrator;

import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.orchestrator.BundleLoadOrchestrator", f = "BundleLoadOrchestrator.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {43, 44, 45, 55, 60, 60}, m = "load", n = {TJAdUnitConstants.String.BEACON_PARAMS, "surface", "key0", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "key0", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "key0", "manifest", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "key0", "manifest", "decision", "targetVersion", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "key0", "manifest", "decision", "targetVersion", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "key0", "manifest", "decision", "targetVersion"}, nl = {44, 45, 46, 60, 61, 62}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
final class BundleLoadOrchestrator$load$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleLoadOrchestrator$load$1(a aVar, Continuation<? super BundleLoadOrchestrator$load$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, null, this);
    }
}
