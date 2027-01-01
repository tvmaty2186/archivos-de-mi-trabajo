package com.crazymaple.im.core;

import com.crazymaple.im.callback.CompletionCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/crazymaple/im/core/MessageProvider$dispatchCompletionCallback$1", "Lcom/crazymaple/im/callback/CompletionCallback;", "", "onSuccess", "()V", "", "error", "onFail", "(Ljava/lang/Throwable;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MessageProvider$dispatchCompletionCallback$1 implements CompletionCallback {
    public final /* synthetic */ MessageProvider a;
    public final /* synthetic */ CompletionCallback b;

    public MessageProvider$dispatchCompletionCallback$1(MessageProvider messageProvider, CompletionCallback completionCallback) {
        this.a = messageProvider;
        this.b = completionCallback;
    }

    @Override // com.crazymaple.im.callback.CompletionCallback
    public void onFail(@NotNull final Throwable error) {
        error.getClass();
        final CompletionCallback completionCallback = this.b;
        this.a.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchCompletionCallback$1$onFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m357invoke() {
                completionCallback.onFail(error);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m357invoke();
                return Unit.a;
            }
        });
    }

    @Override // com.crazymaple.im.callback.CompletionCallback
    public void onSuccess() {
        final CompletionCallback completionCallback = this.b;
        this.a.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchCompletionCallback$1$onSuccess$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m358invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m358invoke() {
                completionCallback.onSuccess();
            }
        });
    }
}
