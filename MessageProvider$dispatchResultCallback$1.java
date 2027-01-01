package com.crazymaple.im.core;

import com.crazymaple.im.callback.ResultCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/crazymaple/im/core/MessageProvider$dispatchResultCallback$1", "Lcom/crazymaple/im/callback/ResultCallback;", "result", "", "onSuccess", "(Ljava/lang/Object;)V", "", "error", "onFail", "(Ljava/lang/Throwable;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MessageProvider$dispatchResultCallback$1 implements ResultCallback<Object> {
    public final /* synthetic */ MessageProvider a;
    public final /* synthetic */ ResultCallback b;

    public MessageProvider$dispatchResultCallback$1(ResultCallback resultCallback, MessageProvider messageProvider) {
        this.a = messageProvider;
        this.b = resultCallback;
    }

    @Override // com.crazymaple.im.callback.ResultCallback
    public void onFail(@NotNull final Throwable error) {
        error.getClass();
        final ResultCallback resultCallback = this.b;
        this.a.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchResultCallback$1$onFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m360invoke() {
                resultCallback.onFail(error);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m360invoke();
                return Unit.a;
            }
        });
    }

    @Override // com.crazymaple.im.callback.ResultCallback
    public void onSuccess(final Object result) {
        final ResultCallback resultCallback = this.b;
        this.a.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchResultCallback$1$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m361invoke() {
                resultCallback.onSuccess(result);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m361invoke();
                return Unit.a;
            }
        });
    }
}
