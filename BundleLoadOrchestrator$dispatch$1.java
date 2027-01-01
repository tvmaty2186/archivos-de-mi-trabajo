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
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.orchestrator.BundleLoadOrchestrator", f = "BundleLoadOrchestrator.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6}, l = {84, 96, 98, 106, 110, 114, 129}, m = "dispatch", n = {"decision", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "chosenKey", "decision", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "target", "tKey", "decision", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "target", "tKey", "dl", "it", "$i$a$-let-BundleLoadOrchestrator$dispatch$install$1", "decision", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "target", "tKey", "dl", "install", "decision", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "target", "tKey", "dl", "install", "decision", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "target", "tKey", "dl", "install", "fb", "decision", TJAdUnitConstants.String.BEACON_PARAMS, "surface", "localKey"}, nl = {139, 97, 103, 139, 114, 139, 139}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3"}, v = 2)
final class BundleLoadOrchestrator$dispatch$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleLoadOrchestrator$dispatch$1(a aVar, Continuation<? super BundleLoadOrchestrator$dispatch$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, null, this);
    }
}
