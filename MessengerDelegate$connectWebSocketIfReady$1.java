package com.crazymaple.im.core;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_STATUS, "Lcom/crazymaple/im/core/ConnectStatus;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class MessengerDelegate$connectWebSocketIfReady$1 extends Lambda implements Function1<ConnectStatus, Unit> {
    final /* synthetic */ MessengerDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerDelegate$connectWebSocketIfReady$1(MessengerDelegate messengerDelegate) {
        super(1);
        this.this$0 = messengerDelegate;
    }

    public final void invoke(@NotNull ConnectStatus connectStatus) {
        connectStatus.getClass();
        MessengerDelegate.access$updateStatus(this.this$0, connectStatus);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ConnectStatus) obj);
        return Unit.a;
    }
}
