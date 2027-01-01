package com.crazymaple.im.service;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.exception.DuplicateSubscriptionException;
import com.crazymaple.im.model.PublishResult;
import com.crazymaple.im.subscription.SubscriptionEventListener;
import com.crazymaple.im.subscription.SubscriptionOptions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\nH&J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\b\u0010\u0014\u001a\u00020\nH\u0016J&\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H&J@\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u001a\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010 H&J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u000eH&J\u0018\u0010#\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020 H&J\b\u0010$\u001a\u00020%H&J\u0010\u0010&\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H&¨\u0006'"}, d2 = {"Lcom/crazymaple/im/service/ManagedClient;", "", "close", "", "awaitMilliseconds", "", "closeGracefully", "reason", "", "connect", "", "trigger", "disconnect", "newSubscription", "Lcom/crazymaple/im/service/ManagedSubscription;", AppsFlyerProperties.CHANNEL, "options", "Lcom/crazymaple/im/subscription/SubscriptionOptions;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", "onNetworkAvailable", "publish", "data", "", "cb", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/PublishResult;", "sendMs", "messageId", "messageType", "refreshConnectionToken", BidResponsed.KEY_TOKEN, "Lcom/crazymaple/im/callback/CompletionCallback;", "removeSubscription", "subscription", "send", "state", "Lcom/crazymaple/im/client/ClientState;", "updateConnectionData", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ManagedClient {
    boolean close(long awaitMilliseconds);

    boolean closeGracefully(@Nullable String reason, long awaitMilliseconds);

    void connect();

    void connect(@NotNull String trigger);

    void disconnect();

    @NotNull
    ManagedSubscription newSubscription(@NotNull String channel, @NotNull SubscriptionOptions options, @Nullable SubscriptionEventListener listener) throws DuplicateSubscriptionException;

    void onNetworkAvailable();

    void publish(@NotNull String channel, @NotNull byte[] data, long sendMs, @Nullable String messageId, @NotNull String messageType, @NotNull ResultCallback<PublishResult> cb);

    void publish(@NotNull String channel, @NotNull byte[] data, @NotNull ResultCallback<PublishResult> cb);

    void refreshConnectionToken(@NotNull String token, @Nullable CompletionCallback cb);

    void removeSubscription(@NotNull ManagedSubscription subscription);

    void send(@NotNull byte[] data, @NotNull CompletionCallback cb);

    @NotNull
    ClientState state();

    void updateConnectionData(@NotNull byte[] data);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void connect(@NotNull ManagedClient managedClient, @NotNull String str) {
            str.getClass();
            managedClient.connect();
        }

        public static void publish(@NotNull ManagedClient managedClient, @NotNull String str, @NotNull byte[] bArr, long j, @Nullable String str2, @NotNull String str3, @NotNull ResultCallback<PublishResult> resultCallback) {
            str.getClass();
            bArr.getClass();
            str3.getClass();
            resultCallback.getClass();
            managedClient.publish(str, bArr, resultCallback);
        }

        public static void onNetworkAvailable(@NotNull ManagedClient managedClient) {
        }
    }
}
