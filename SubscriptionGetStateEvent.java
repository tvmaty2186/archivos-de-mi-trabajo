package com.crazymaple.im.subscription;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/crazymaple/im/subscription/SubscriptionGetStateEvent;", "", "", AppsFlyerProperties.CHANNEL, "<init>", "(Ljava/lang/String;)V", "getChannel", "()Ljava/lang/String;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SubscriptionGetStateEvent {
    public final String a;

    public SubscriptionGetStateEvent(@Nullable String str) {
        this.a = str;
    }

    @Nullable
    /* JADX INFO: renamed from: getChannel, reason: from getter */
    public final String getA() {
        return this.a;
    }
}
