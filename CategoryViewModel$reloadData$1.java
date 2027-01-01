package com.newleaf.app.android.victor.hall.category;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel", f = "CategoryViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_MIDPOINT_VALUE, 367, EventTypeExtended.EVENT_TYPE_EXTENDED_SKIP_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE, TTAdConstant.IMAGE_LIST_CODE, EventTypeExtended.EVENT_TYPE_EXTENDED_CLOSE_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_LOADED_VALUE, 623}, m = "reloadData", n = {TJAdUnitConstants.String.BEACON_PARAMS, "isClick", "$i$f$runOnMain", TJAdUnitConstants.String.BEACON_PARAMS, "isClick", "page", TJAdUnitConstants.String.BEACON_PARAMS, "resp", "items", "isClick", "page", "$i$f$runOnMain", TJAdUnitConstants.String.BEACON_PARAMS, "resp", "items", "isClick", "page", "$i$f$runOnMain", TJAdUnitConstants.String.BEACON_PARAMS, "resp", "items", "isClick", "page", TJAdUnitConstants.String.BEACON_PARAMS, "resp", "isClick", "page", "$i$f$runOnMain", TJAdUnitConstants.String.BEACON_PARAMS, "error", "isClick", "$i$f$runOnMain", TJAdUnitConstants.String.BEACON_PARAMS, "<unused var>", "isClick", "$i$f$runOnMain"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE, 376, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE, TTAdConstant.PACKAGE_NAME_CODE, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE, 622, 626}, s = {"L$0", "Z$0", "I$0", "L$0", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0"}, v = 2)
final class CategoryViewModel$reloadData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$reloadData$1(b bVar, Continuation<? super CategoryViewModel$reloadData$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return b.k(this.this$0, false, null, this);
    }
}
