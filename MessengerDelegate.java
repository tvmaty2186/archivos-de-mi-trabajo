package com.crazymaple.im.core;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Options;
import com.crazymaple.im.exception.DuplicateSubscriptionException;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.service.WebSocketService;
import com.crazymaple.im.subscription.SubscriptionEventListener;
import com.crazymaple.im.subscription.SubscriptionOptions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0010J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0015\u0010\u001aJ)\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J)\u0010(\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u0010J\u0017\u0010+\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010\u0010J)\u0010,\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b,\u0010\u001fJ%\u0010/\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020.0-H\u0016¢\u0006\u0004\b/\u00100J-\u00103\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u0002012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002020-H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J!\u0010<\u001a\u00020\b2\u0010\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010:\u0018\u000109H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/crazymaple/im/core/MessengerDelegate;", "Lcom/crazymaple/im/core/ISocketMessenger;", "<init>", "()V", "", "webSocketHost", "Lcom/crazymaple/im/client/Options;", "options", "", "connect", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;)V", "trigger", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;Ljava/lang/String;)V", "disconnect", "reason", "close", "(Ljava/lang/String;)V", "Lcom/crazymaple/im/core/IMMessage;", "message", "Lcom/crazymaple/im/callback/CompletionCallback;", "cb", "sendMessage", "(Lcom/crazymaple/im/core/IMMessage;Lcom/crazymaple/im/callback/CompletionCallback;)V", "text", "Lcom/crazymaple/im/core/SendResult;", "sendResult", "(Lcom/crazymaple/im/core/IMMessage;Lcom/crazymaple/im/core/SendResult;)V", AppsFlyerProperties.CHANNEL, "", "data", "publish", "(Ljava/lang/String;[BLcom/crazymaple/im/callback/CompletionCallback;)V", BidResponsed.KEY_TOKEN, "refreshConnectionToken", "(Ljava/lang/String;Lcom/crazymaple/im/callback/CompletionCallback;)V", "updateConnectionData", "([B)V", "Lcom/crazymaple/im/subscription/SubscriptionOptions;", "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "subscribe", "(Ljava/lang/String;Lcom/crazymaple/im/subscription/SubscriptionOptions;Lcom/crazymaple/im/subscription/SubscriptionEventListener;)V", "unsubscribe", "removeSubscription", "publishFromSubscription", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/PresenceStatsResult;", "presenceStats", "(Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/HistoryOptions;", "Lcom/crazymaple/im/model/HistoryResult;", "history", "(Ljava/lang/String;Lcom/crazymaple/im/model/HistoryOptions;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/core/MsgReceiveListener;", "msgReceiveListener", "setReceiveListener", "(Lcom/crazymaple/im/core/MsgReceiveListener;)V", "Lkotlin/Function0;", "", "provider", "setServerTimeProvider", "(Lkotlin/jvm/functions/Function0;)V", "checkIMState", "onNetworkAvailable", "", "isIMConnectSuccess", "()Z", "Lcom/crazymaple/im/core/ConnectStatus;", "currentStatus", "()Lcom/crazymaple/im/core/ConnectStatus;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MessengerDelegate implements ISocketMessenger {
    public String b;
    public MsgReceiveListener d;
    public final WebSocketService a = new WebSocketService(null, null, null, 7, null);
    public Options c = new Options();
    public ConnectStatus e = ConnectStatus.DISCONNECTED;

    public static final void access$updateStatus(MessengerDelegate messengerDelegate, ConnectStatus connectStatus) {
        messengerDelegate.e = connectStatus;
        MsgReceiveListener msgReceiveListener = messengerDelegate.d;
        if (msgReceiveListener != null) {
            msgReceiveListener.onConnectStatus(connectStatus);
        }
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void checkIMState() {
        String str = this.b;
        if (str == null) {
            return;
        }
        this.a.connectWebSocketWithTrigger$module_im_release(str, this.c, "reconnect", new MessengerDelegate$connectWebSocketIfReady$1(this));
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public synchronized void close(@Nullable String reason) {
        this.a.close(reason);
        this.a.clearListeners();
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public synchronized void connect(@NotNull String webSocketHost, @NotNull Options options, @NotNull String trigger) {
        webSocketHost.getClass();
        options.getClass();
        trigger.getClass();
        this.b = webSocketHost;
        this.c = options;
        WebSocketService webSocketService = this.a;
        webSocketService.setReceiveMsgEvent(new Function1<IMMessage, Unit>() { // from class: com.crazymaple.im.core.MessengerDelegate$configureServiceCallbacks$1
            {
                super(1);
            }

            public final void invoke(@NotNull IMMessage iMMessage) {
                iMMessage.getClass();
                MsgReceiveListener msgReceiveListener = this.this$0.d;
                if (msgReceiveListener != null) {
                    msgReceiveListener.onReceiveMessage(iMMessage);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IMMessage) obj);
                return Unit.a;
            }
        });
        webSocketService.setConnectStatusEvent(new Function1<ConnectStatus, Unit>() { // from class: com.crazymaple.im.core.MessengerDelegate$configureServiceCallbacks$2
            {
                super(1);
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
        });
        webSocketService.setDisconnectEvent(new Function2<Integer, String, Unit>() { // from class: com.crazymaple.im.core.MessengerDelegate$configureServiceCallbacks$3
            {
                super(2);
            }

            public final void invoke(int i2, @NotNull String str) {
                str.getClass();
                MsgReceiveListener msgReceiveListener = this.this$0.d;
                if (msgReceiveListener != null) {
                    msgReceiveListener.onDisconnected(i2, str);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).intValue(), (String) obj2);
                return Unit.a;
            }
        });
        String str = this.b;
        if (str != null) {
            this.a.connectWebSocketWithTrigger$module_im_release(str, this.c, trigger, new MessengerDelegate$connectWebSocketIfReady$1(this));
        }
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    @NotNull
    /* JADX INFO: renamed from: currentStatus, reason: from getter */
    public ConnectStatus getE() {
        return this.e;
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public synchronized void disconnect() {
        this.a.cancel();
        this.a.clearListeners();
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void history(@NotNull String channel, @NotNull HistoryOptions options, @NotNull ResultCallback<HistoryResult> cb) {
        channel.getClass();
        options.getClass();
        cb.getClass();
        this.a.history(channel, options, cb);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public boolean isIMConnectSuccess() {
        return this.e == ConnectStatus.CONNECTED;
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void onNetworkAvailable() {
        this.a.onNetworkAvailable();
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void presenceStats(@NotNull String channel, @NotNull ResultCallback<PresenceStatsResult> cb) {
        channel.getClass();
        cb.getClass();
        this.a.presenceStats(channel, cb);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void publish(@NotNull String channel, @NotNull byte[] data, @Nullable CompletionCallback cb) {
        channel.getClass();
        data.getClass();
        this.a.publish(channel, data, cb);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void publishFromSubscription(@NotNull String channel, @NotNull byte[] data, @Nullable CompletionCallback cb) {
        channel.getClass();
        data.getClass();
        this.a.publishFromSubscription(channel, data, cb);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void refreshConnectionToken(@NotNull String token, @Nullable CompletionCallback cb) {
        token.getClass();
        this.a.refreshConnectionToken(token, cb);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void removeSubscription(@NotNull String channel) {
        channel.getClass();
        this.a.removeSubscription(channel);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void sendMessage(@NotNull final IMMessage message, @Nullable final SendResult sendResult) {
        message.getClass();
        this.a.sendMessage(message, new CompletionCallback() { // from class: com.crazymaple.im.core.MessengerDelegate.sendMessage.1
            @Override // com.crazymaple.im.callback.CompletionCallback
            public void onFail(@NotNull Throwable error) {
                error.getClass();
                SendResult sendResult2 = sendResult;
                if (sendResult2 != null) {
                    String message2 = error.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    sendResult2.onFailed(message2);
                }
            }

            @Override // com.crazymaple.im.callback.CompletionCallback
            public void onSuccess() {
                SendResult sendResult2 = sendResult;
                if (sendResult2 != null) {
                    String body = message.getBody();
                    if (body == null) {
                        body = "";
                    }
                    sendResult2.onSuccess(body);
                }
            }
        });
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void setReceiveListener(@Nullable MsgReceiveListener msgReceiveListener) {
        this.d = msgReceiveListener;
        if (msgReceiveListener != null) {
            msgReceiveListener.onConnectStatus(this.e);
        }
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void setServerTimeProvider(@Nullable Function0<Long> provider) {
        this.a.setServerTimeProvider$module_im_release(provider);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void subscribe(@NotNull String channel, @NotNull SubscriptionOptions options, @Nullable SubscriptionEventListener listener) throws DuplicateSubscriptionException, IOException {
        channel.getClass();
        options.getClass();
        this.a.subscribe(channel, options, listener);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void unsubscribe(@NotNull String channel) {
        channel.getClass();
        this.a.unsubscribe(channel);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void updateConnectionData(@NotNull byte[] data) {
        data.getClass();
        this.a.updateConnectionData(data);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void sendMessage(@NotNull String text) {
        text.getClass();
        WebSocketService.sendMessage$default(this.a, text, (CompletionCallback) null, 2, (Object) null);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public void sendMessage(@NotNull IMMessage message, @Nullable CompletionCallback cb) {
        message.getClass();
        this.a.sendMessage(message, cb);
    }

    @Override // com.crazymaple.im.core.ISocketMessenger
    public synchronized void connect(@NotNull String webSocketHost, @NotNull Options options) {
        webSocketHost.getClass();
        options.getClass();
        connect(webSocketHost, options, "cold_start");
    }
}
