package com.crazymaple.im.service;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.client.Options;
import com.crazymaple.im.event.ConnectedEvent;
import com.crazymaple.im.event.ConnectingEvent;
import com.crazymaple.im.event.DisconnectedEvent;
import com.crazymaple.im.event.ErrorEvent;
import com.crazymaple.im.event.EventListener;
import com.crazymaple.im.event.MessageEvent;
import com.crazymaple.im.event.ServerPublicationEvent;
import com.crazymaple.im.model.PublishResult;
import com.crazymaple.im.subscription.Subscription;
import com.crazymaple.im.subscription.SubscriptionEventListener;
import com.crazymaple.im.subscription.SubscriptionOptions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ!\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016¢\u0006\u0004\b\"\u0010#JG\u0010\"\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010&\u001a\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016¢\u0006\u0004\b\"\u0010'J!\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J)\u00104\u001a\u0002032\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u0002002\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u000203H\u0016¢\u0006\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/crazymaple/im/service/ClientManagedClient;", "Lcom/crazymaple/im/service/ManagedClient;", "", "endpoint", "Lcom/crazymaple/im/client/Options;", "options", "Lcom/crazymaple/im/service/ManagedClientListener;", "managedListener", "<init>", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;Lcom/crazymaple/im/service/ManagedClientListener;)V", "", "connect", "()V", "trigger", "(Ljava/lang/String;)V", "onNetworkAvailable", "disconnect", "reason", "", "awaitMilliseconds", "", "closeGracefully", "(Ljava/lang/String;J)Z", "close", "(J)Z", "", "data", "Lcom/crazymaple/im/callback/CompletionCallback;", "cb", "send", "([BLcom/crazymaple/im/callback/CompletionCallback;)V", AppsFlyerProperties.CHANNEL, "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/PublishResult;", "publish", "(Ljava/lang/String;[BLcom/crazymaple/im/callback/ResultCallback;)V", "sendMs", "messageId", "messageType", "(Ljava/lang/String;[BJLjava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", BidResponsed.KEY_TOKEN, "refreshConnectionToken", "(Ljava/lang/String;Lcom/crazymaple/im/callback/CompletionCallback;)V", "updateConnectionData", "([B)V", "Lcom/crazymaple/im/client/ClientState;", "state", "()Lcom/crazymaple/im/client/ClientState;", "Lcom/crazymaple/im/subscription/SubscriptionOptions;", "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/crazymaple/im/service/ManagedSubscription;", "newSubscription", "(Ljava/lang/String;Lcom/crazymaple/im/subscription/SubscriptionOptions;Lcom/crazymaple/im/subscription/SubscriptionEventListener;)Lcom/crazymaple/im/service/ManagedSubscription;", "subscription", "removeSubscription", "(Lcom/crazymaple/im/service/ManagedSubscription;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class ClientManagedClient implements ManagedClient {
    public final ManagedClientListener a;
    public final Client b;

    public ClientManagedClient(@NotNull String str, @NotNull Options options, @NotNull ManagedClientListener managedClientListener) {
        str.getClass();
        options.getClass();
        managedClientListener.getClass();
        this.a = managedClientListener;
        this.b = new Client(str, options, new EventListener() { // from class: com.crazymaple.im.service.ClientManagedClient$createEventListener$1
            @Override // com.crazymaple.im.event.EventListener
            public void onConnected(@Nullable Client client, @Nullable ConnectedEvent event) {
                this.a.a.onConnected();
            }

            @Override // com.crazymaple.im.event.EventListener
            public void onConnecting(@Nullable Client client, @Nullable ConnectingEvent event) {
                this.a.a.onConnecting();
            }

            @Override // com.crazymaple.im.event.EventListener
            public void onDisconnected(@Nullable Client client, @Nullable DisconnectedEvent event) {
                ManagedClientListener managedClientListener2 = this.a.a;
                int code = event != null ? event.getCode() : 0;
                String reason = event != null ? event.getReason() : null;
                if (reason == null) {
                    reason = "";
                }
                managedClientListener2.onDisconnected(code, reason);
            }

            @Override // com.crazymaple.im.event.EventListener
            public void onError(@Nullable Client client, @Nullable ErrorEvent event) {
                this.a.a.onError(event != null ? event.getError() : null);
            }

            @Override // com.crazymaple.im.event.EventListener
            public void onMessage(@Nullable Client client, @Nullable MessageEvent event) {
                byte[] data;
                StringBuilder sb = new StringBuilder("WebSocketServiceonMessage: ");
                sb.append(event != null ? event.getData() : null);
                ClientLogger.d("CMS_IM_LOG", sb.toString());
                if (event == null || (data = event.getData()) == null) {
                    return;
                }
                this.a.a.onRawMessage(data);
            }

            @Override // com.crazymaple.im.event.EventListener
            public void onPublication(@Nullable Client client, @Nullable ServerPublicationEvent event) {
                if (event != null) {
                    this.a.a.onPublication(event.getChannel(), event.getData());
                }
            }
        });
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public boolean close(long awaitMilliseconds) {
        return this.b.close(awaitMilliseconds);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public boolean closeGracefully(@Nullable String reason, long awaitMilliseconds) {
        return this.b.closeGracefully(reason, awaitMilliseconds);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void connect(@NotNull String trigger) {
        trigger.getClass();
        this.b.connect$module_im_release(trigger);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void disconnect() {
        this.b.disconnect();
    }

    @Override // com.crazymaple.im.service.ManagedClient
    @NotNull
    public ManagedSubscription newSubscription(@NotNull String channel, @NotNull SubscriptionOptions options, @Nullable SubscriptionEventListener listener) {
        channel.getClass();
        options.getClass();
        return new ClientManagedSubscription(this.b.newSubscription(channel, options, listener));
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void onNetworkAvailable() {
        this.b.onNetworkAvailable$module_im_release();
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void publish(@NotNull String channel, @NotNull byte[] data, long sendMs, @Nullable String messageId, @NotNull String messageType, @NotNull ResultCallback<PublishResult> cb) {
        channel.getClass();
        data.getClass();
        messageType.getClass();
        cb.getClass();
        this.b.publish$module_im_release(channel, data, sendMs, messageId, messageType, cb);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void refreshConnectionToken(@NotNull String token, @Nullable CompletionCallback cb) {
        token.getClass();
        this.b.refreshConnectionToken(token, cb);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void removeSubscription(@NotNull ManagedSubscription subscription) {
        Subscription subscription2;
        subscription.getClass();
        ClientManagedSubscription clientManagedSubscription = subscription instanceof ClientManagedSubscription ? (ClientManagedSubscription) subscription : null;
        if (clientManagedSubscription == null || (subscription2 = clientManagedSubscription.getSubscription()) == null) {
            return;
        }
        this.b.removeSubscription(subscription2);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void send(@NotNull byte[] data, @NotNull CompletionCallback cb) {
        data.getClass();
        cb.getClass();
        this.b.send(data, cb);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    @NotNull
    public ClientState state() {
        return this.b.getJ();
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void updateConnectionData(@NotNull byte[] data) {
        data.getClass();
        this.b.updateConnectData(data);
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void connect() {
        this.b.connect();
    }

    @Override // com.crazymaple.im.service.ManagedClient
    public void publish(@NotNull String channel, @NotNull byte[] data, @NotNull ResultCallback<PublishResult> cb) {
        channel.getClass();
        data.getClass();
        cb.getClass();
        this.b.publish(channel, data, cb);
    }
}
