package com.crazymaple.im.exception;

import com.crazymaple.im.subscription.SubscriptionState;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/im/exception/SubscriptionStateError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "state", "Lcom/crazymaple/im/subscription/SubscriptionState;", "(Lcom/crazymaple/im/subscription/SubscriptionState;)V", "getState", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SubscriptionStateError extends Exception {

    @Nullable
    private final SubscriptionState state;

    public SubscriptionStateError(@Nullable SubscriptionState subscriptionState) {
        this.state = subscriptionState;
    }

    @Nullable
    public final SubscriptionState getState() {
        return this.state;
    }
}
