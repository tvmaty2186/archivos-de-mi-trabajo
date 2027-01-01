package com.newleaf.app.android.victor.rewards;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.EarnRewardsWebFragment", f = "EarnRewardsWebFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {339}, m = "getLoadUrl", n = {"webInfo", "pageType", "pageParams", "manager", "appEntry", "statusBarHeightParams", "selectTabIndex", "fromPlayerFloating", "isSubValid", "shouldRouterVip"}, nl = {347}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
final class EarnRewardsWebFragment$getLoadUrl$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EarnRewardsWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnRewardsWebFragment$getLoadUrl$1(EarnRewardsWebFragment earnRewardsWebFragment, Continuation<? super EarnRewardsWebFragment$getLoadUrl$1> continuation) {
        super(continuation);
        this.this$0 = earnRewardsWebFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EarnRewardsWebFragment.y(this.this$0, this);
    }
}
