package com.crazymaple.im.core;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Options;
import com.crazymaple.im.exception.DuplicateSubscriptionException;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.subscription.SubscriptionEventListener;
import com.crazymaple.im.subscription.SubscriptionOptions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nH&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J&\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u001e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H&J$\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u001dH&J$\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u001dH&J\u001c\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u001dH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H&J\u001c\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u001dH&J\u001c\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0006H&J\u0012\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010*H&J\u001a\u0010+\u001a\u00020\u00032\u0010\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010.\u0018\u00010-H\u0016J&\u0010/\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u000102H&J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H&J\u0010\u00104\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&¨\u00065"}, d2 = {"Lcom/crazymaple/im/core/ISocketMessenger;", "", "checkIMState", "", "close", "reason", "", "connect", "webSocketHost", "options", "Lcom/crazymaple/im/client/Options;", "trigger", "currentStatus", "Lcom/crazymaple/im/core/ConnectStatus;", "disconnect", "history", AppsFlyerProperties.CHANNEL, "Lcom/crazymaple/im/model/HistoryOptions;", "cb", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/HistoryResult;", "isIMConnectSuccess", "", "onNetworkAvailable", "presenceStats", "Lcom/crazymaple/im/model/PresenceStatsResult;", "publish", "data", "", "Lcom/crazymaple/im/callback/CompletionCallback;", "publishFromSubscription", "refreshConnectionToken", BidResponsed.KEY_TOKEN, "removeSubscription", "sendMessage", "message", "Lcom/crazymaple/im/core/IMMessage;", "sendResult", "Lcom/crazymaple/im/core/SendResult;", "text", "setReceiveListener", "msgReceiveListener", "Lcom/crazymaple/im/core/MsgReceiveListener;", "setServerTimeProvider", "provider", "Lkotlin/Function0;", "", "subscribe", "Lcom/crazymaple/im/subscription/SubscriptionOptions;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", "unsubscribe", "updateConnectionData", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ISocketMessenger {
    void checkIMState();

    void close(@Nullable String reason);

    void connect(@NotNull String webSocketHost, @NotNull Options options);

    void connect(@NotNull String webSocketHost, @NotNull Options options, @NotNull String trigger);

    @NotNull
    /* JADX INFO: renamed from: currentStatus */
    ConnectStatus getE();

    void disconnect();

    void history(@NotNull String channel, @NotNull HistoryOptions options, @NotNull ResultCallback<HistoryResult> cb);

    boolean isIMConnectSuccess();

    void onNetworkAvailable();

    void presenceStats(@NotNull String channel, @NotNull ResultCallback<PresenceStatsResult> cb);

    void publish(@NotNull String channel, @NotNull byte[] data, @Nullable CompletionCallback cb);

    void publishFromSubscription(@NotNull String channel, @NotNull byte[] data, @Nullable CompletionCallback cb);

    void refreshConnectionToken(@NotNull String token, @Nullable CompletionCallback cb);

    void removeSubscription(@NotNull String channel);

    void sendMessage(@NotNull IMMessage message, @Nullable CompletionCallback cb);

    void sendMessage(@NotNull IMMessage message, @Nullable SendResult sendResult);

    void sendMessage(@NotNull String text);

    void setReceiveListener(@Nullable MsgReceiveListener msgReceiveListener);

    void setServerTimeProvider(@Nullable Function0<Long> provider);

    void subscribe(@NotNull String channel, @NotNull SubscriptionOptions options, @Nullable SubscriptionEventListener listener) throws DuplicateSubscriptionException;

    void unsubscribe(@NotNull String channel);

    void updateConnectionData(@NotNull byte[] data);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void close$default(ISocketMessenger iSocketMessenger, String str, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: close");
                return;
            }
            if ((i2 & 1) != 0) {
                str = null;
            }
            iSocketMessenger.close(str);
        }

        public static void connect(@NotNull ISocketMessenger iSocketMessenger, @NotNull String str, @NotNull Options options, @NotNull String str2) {
            str.getClass();
            options.getClass();
            str2.getClass();
            iSocketMessenger.connect(str, options);
        }

        public static /* synthetic */ void connect$default(ISocketMessenger iSocketMessenger, String str, Options options, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: connect");
                return;
            }
            if ((i2 & 2) != 0) {
                options = new Options();
            }
            iSocketMessenger.connect(str, options);
        }

        public static void onNetworkAvailable(@NotNull ISocketMessenger iSocketMessenger) {
            iSocketMessenger.checkIMState();
        }

        public static /* synthetic */ void publish$default(ISocketMessenger iSocketMessenger, String str, byte[] bArr, CompletionCallback completionCallback, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: publish");
                return;
            }
            if ((i2 & 4) != 0) {
                completionCallback = null;
            }
            iSocketMessenger.publish(str, bArr, completionCallback);
        }

        public static /* synthetic */ void publishFromSubscription$default(ISocketMessenger iSocketMessenger, String str, byte[] bArr, CompletionCallback completionCallback, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: publishFromSubscription");
                return;
            }
            if ((i2 & 4) != 0) {
                completionCallback = null;
            }
            iSocketMessenger.publishFromSubscription(str, bArr, completionCallback);
        }

        public static /* synthetic */ void refreshConnectionToken$default(ISocketMessenger iSocketMessenger, String str, CompletionCallback completionCallback, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: refreshConnectionToken");
                return;
            }
            if ((i2 & 2) != 0) {
                completionCallback = null;
            }
            iSocketMessenger.refreshConnectionToken(str, completionCallback);
        }

        public static /* synthetic */ void sendMessage$default(ISocketMessenger iSocketMessenger, IMMessage iMMessage, CompletionCallback completionCallback, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: sendMessage");
                return;
            }
            if ((i2 & 2) != 0) {
                completionCallback = null;
            }
            iSocketMessenger.sendMessage(iMMessage, completionCallback);
        }

        public static /* synthetic */ void subscribe$default(ISocketMessenger iSocketMessenger, String str, SubscriptionOptions subscriptionOptions, SubscriptionEventListener subscriptionEventListener, int i2, Object obj) throws DuplicateSubscriptionException {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: subscribe");
                return;
            }
            if ((i2 & 2) != 0) {
                subscriptionOptions = new SubscriptionOptions();
            }
            if ((i2 & 4) != 0) {
                subscriptionEventListener = null;
            }
            iSocketMessenger.subscribe(str, subscriptionOptions, subscriptionEventListener);
        }

        public static /* synthetic */ void sendMessage$default(ISocketMessenger iSocketMessenger, IMMessage iMMessage, SendResult sendResult, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: sendMessage");
                return;
            }
            if ((i2 & 2) != 0) {
                sendResult = null;
            }
            iSocketMessenger.sendMessage(iMMessage, sendResult);
        }

        public static void setServerTimeProvider(@NotNull ISocketMessenger iSocketMessenger, @Nullable Function0<Long> function0) {
        }
    }
}
