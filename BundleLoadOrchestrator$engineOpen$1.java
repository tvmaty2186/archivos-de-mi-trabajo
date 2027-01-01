package com.newleaf.app.android.victor.cmsrn.orchestrator;

import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJKeyValueStorageKt;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.orchestrator.BundleLoadOrchestrator", f = "BundleLoadOrchestrator.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {152, 162}, m = "engineOpen", n = {TJKeyValueStorageKt.KEY, TJAdUnitConstants.String.BEACON_PARAMS, "surface", TJKeyValueStorageKt.KEY, TJAdUnitConstants.String.BEACON_PARAMS, "surface", "props", "$this$engineOpen_u24lambda_u240", "$i$a$-runCatching-BundleLoadOrchestrator$engineOpen$ok$1"}, nl = {AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 162}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
final class BundleLoadOrchestrator$engineOpen$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleLoadOrchestrator$engineOpen$1(a aVar, Continuation<? super BundleLoadOrchestrator$engineOpen$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, null, null, this);
    }
}
