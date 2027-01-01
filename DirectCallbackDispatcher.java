package com.crazymaple.im.core;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/im/core/DirectCallbackDispatcher;", "Lcom/crazymaple/im/core/CallbackDispatcher;", "Ljava/lang/Runnable;", "block", "", "dispatch", "(Ljava/lang/Runnable;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DirectCallbackDispatcher implements CallbackDispatcher {

    @NotNull
    public static final DirectCallbackDispatcher INSTANCE = new DirectCallbackDispatcher();

    @Override // com.crazymaple.im.core.CallbackDispatcher
    public void dispatch(@NotNull Runnable block) {
        block.getClass();
        block.run();
    }
}
