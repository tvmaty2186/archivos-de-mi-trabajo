package com.cms.ad.sdk.serviceconfig;

import com.appsflyer.AppsFlyerProperties;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/AdChannel;", "", "channelId", "", AppsFlyerProperties.CHANNEL, "enable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getChannelId", "()Ljava/lang/String;", "getChannel", "getEnable", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdChannel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String channel;

    @NotNull
    private final String channelId;
    private final boolean enable;

    public AdChannel(@NotNull String str, @NotNull String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.channelId = str;
        this.channel = str2;
        this.enable = z;
    }

    public static /* synthetic */ AdChannel copy$default(AdChannel adChannel, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adChannel.channelId;
        }
        if ((i2 & 2) != 0) {
            str2 = adChannel.channel;
        }
        if ((i2 & 4) != 0) {
            z = adChannel.enable;
        }
        return adChannel.copy(str, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final AdChannel copy(@NotNull String channelId, @NotNull String channel, boolean enable) {
        channelId.getClass();
        channel.getClass();
        return new AdChannel(channelId, channel, enable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdChannel)) {
            return false;
        }
        AdChannel adChannel = (AdChannel) other;
        return Intrinsics.b(this.channelId, adChannel.channelId) && Intrinsics.b(this.channel, adChannel.channel) && this.enable == adChannel.enable;
    }

    @NotNull
    public final String getChannel() {
        return this.channel;
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enable) + y02.d(this.channelId.hashCode() * 31, 31, this.channel);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdChannel(channelId=");
        sb.append(this.channelId);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(", enable=");
        return v10.k(sb, this.enable, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/AdChannel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cms/ad/sdk/serviceconfig/AdChannel;", "json", "Lorg/json/JSONObject;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AdChannel fromJson(@NotNull JSONObject json) {
            json.getClass();
            String strOptString = json.optString("channel_id");
            strOptString.getClass();
            String strOptString2 = json.optString(AppsFlyerProperties.CHANNEL);
            strOptString2.getClass();
            return new AdChannel(strOptString, strOptString2, json.optInt("enable") == 1);
        }

        private Companion() {
        }
    }
}
