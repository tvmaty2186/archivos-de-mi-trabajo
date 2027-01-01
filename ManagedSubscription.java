package com.crazymaple.im.service;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.model.PublishResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\u0016\u0010\r\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH&J\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH&J\b\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0015"}, d2 = {"Lcom/crazymaple/im/service/ManagedSubscription;", "", AppsFlyerProperties.CHANNEL, "", "getChannel", "()Ljava/lang/String;", "history", "", "options", "Lcom/crazymaple/im/model/HistoryOptions;", "cb", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/HistoryResult;", "presenceStats", "Lcom/crazymaple/im/model/PresenceStatsResult;", "publish", "data", "", "Lcom/crazymaple/im/model/PublishResult;", "subscribe", "unsubscribe", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ManagedSubscription {
    @NotNull
    String getChannel();

    void history(@NotNull HistoryOptions options, @NotNull ResultCallback<HistoryResult> cb);

    void presenceStats(@NotNull ResultCallback<PresenceStatsResult> cb);

    void publish(@NotNull byte[] data, @NotNull ResultCallback<PublishResult> cb);

    void subscribe();

    void unsubscribe();
}
