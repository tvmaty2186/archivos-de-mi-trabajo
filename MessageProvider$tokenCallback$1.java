package com.crazymaple.im.core;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.token.CmImTokens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/crazymaple/im/core/MessageProvider$tokenCallback$1", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/token/CmImTokens;", "result", "", "onSuccess", "(Lcom/crazymaple/im/token/CmImTokens;)V", "", "error", "onFail", "(Ljava/lang/Throwable;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MessageProvider$tokenCallback$1 implements ResultCallback<CmImTokens> {
    public final /* synthetic */ ResultCallback a;
    public final /* synthetic */ MessageProvider b;

    public MessageProvider$tokenCallback$1(ResultCallback resultCallback, MessageProvider messageProvider) {
        this.a = resultCallback;
        this.b = messageProvider;
    }

    @Override // com.crazymaple.im.callback.ResultCallback
    public void onFail(@NotNull final Throwable error) {
        error.getClass();
        ClientLogger.d("CMS_IM_LOG", "tokenCallback onFail = " + error.getMessage());
        final ResultCallback resultCallback = this.a;
        if (resultCallback == null) {
            return;
        }
        this.b.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$tokenCallback$1$onFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m372invoke() {
                resultCallback.onFail(error);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m372invoke();
                return Unit.a;
            }
        });
    }

    @Override // com.crazymaple.im.callback.ResultCallback
    public void onSuccess(@NotNull final CmImTokens result) {
        result.getClass();
        final ResultCallback resultCallback = this.a;
        if (resultCallback == null) {
            return;
        }
        this.b.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$tokenCallback$1$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m373invoke() {
                resultCallback.onSuccess(result);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m373invoke();
                return Unit.a;
            }
        });
    }
}
