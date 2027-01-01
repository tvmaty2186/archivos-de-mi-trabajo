package io.adjoe.sdk;

import com.appsflyer.AdRevenueScheme;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0015J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lio/adjoe/sdk/PlaytimeParams;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "uaNetwork", "Ljava/lang/String;", "uaChannel", "uaSubPublisherEncrypted", "uaSubPublisherCleartext", AdRevenueScheme.PLACEMENT, "promotionTag", "isEmpty", "()Z", "Companion", "Builder", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeParams {

    @NotNull
    public static final PlaytimeParams EMPTY = new PlaytimeParams(new Builder());

    @Nullable
    public final String placement;

    @Nullable
    public String promotionTag;

    @Nullable
    public final String uaChannel;

    @Nullable
    public final String uaNetwork;

    @Nullable
    public final String uaSubPublisherCleartext;

    @Nullable
    public final String uaSubPublisherEncrypted;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lio/adjoe/sdk/PlaytimeParams$Builder;", "", "()V", AdRevenueScheme.PLACEMENT, "", "promotionTag", "uaChannel", "uaNetwork", "uaSubPublisherCleartext", "uaSubPublisherEncrypted", "build", "Lio/adjoe/sdk/PlaytimeParams;", "setPlacement", "setPromotionTag", "setUaChannel", "setUaNetwork", "setUaSubPublisherCleartext", "setUaSubPublisherEncrypted", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        public String placement;

        @Nullable
        public String promotionTag;

        @Nullable
        public String uaChannel;

        @Nullable
        public String uaNetwork;

        @Nullable
        public String uaSubPublisherCleartext;

        @Nullable
        public String uaSubPublisherEncrypted;

        @NotNull
        public final PlaytimeParams build() {
            return new PlaytimeParams(this);
        }

        @NotNull
        public final Builder setPlacement(@Nullable String placement) {
            this.placement = placement;
            return this;
        }

        @NotNull
        public final Builder setPromotionTag(@Nullable String promotionTag) {
            this.promotionTag = promotionTag;
            return this;
        }

        @NotNull
        public final Builder setUaChannel(@Nullable String uaChannel) {
            this.uaChannel = uaChannel;
            return this;
        }

        @NotNull
        public final Builder setUaNetwork(@Nullable String uaNetwork) {
            this.uaNetwork = uaNetwork;
            return this;
        }

        @NotNull
        public final Builder setUaSubPublisherCleartext(@Nullable String uaSubPublisherCleartext) {
            this.uaSubPublisherCleartext = uaSubPublisherCleartext;
            return this;
        }

        @NotNull
        public final Builder setUaSubPublisherEncrypted(@Nullable String uaSubPublisherEncrypted) {
            this.uaSubPublisherEncrypted = uaSubPublisherEncrypted;
            return this;
        }
    }

    public PlaytimeParams(Builder builder) {
        this.placement = builder.placement;
        this.uaNetwork = builder.uaNetwork;
        this.uaChannel = builder.uaChannel;
        this.uaSubPublisherEncrypted = builder.uaSubPublisherEncrypted;
        this.uaSubPublisherCleartext = builder.uaSubPublisherCleartext;
        this.promotionTag = builder.promotionTag;
    }

    public final boolean equals(@Nullable Object other) {
        if (!(other instanceof PlaytimeParams)) {
            return false;
        }
        PlaytimeParams playtimeParams = (PlaytimeParams) other;
        return Intrinsics.b(this.uaNetwork, playtimeParams.uaNetwork) && Intrinsics.b(this.uaChannel, playtimeParams.uaChannel) && Intrinsics.b(this.uaSubPublisherEncrypted, playtimeParams.uaSubPublisherEncrypted) && Intrinsics.b(this.uaSubPublisherCleartext, playtimeParams.uaSubPublisherCleartext);
    }

    public final int hashCode() {
        String str = this.uaNetwork;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.uaChannel;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.uaSubPublisherEncrypted;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.uaSubPublisherCleartext;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isEmpty() {
        String str = this.uaNetwork;
        if (str != null && str.length() != 0) {
            return false;
        }
        String str2 = this.uaChannel;
        if (str2 != null && str2.length() != 0) {
            return false;
        }
        String str3 = this.uaSubPublisherCleartext;
        if (str3 != null && str3.length() != 0) {
            return false;
        }
        String str4 = this.uaSubPublisherEncrypted;
        if (str4 != null && str4.length() != 0) {
            return false;
        }
        String str5 = this.placement;
        if (str5 != null && str5.length() != 0) {
            return false;
        }
        String str6 = this.promotionTag;
        return str6 == null || str6.length() == 0;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeParams(uaNetwork=");
        sb.append(this.uaNetwork);
        sb.append(", uaChannel=");
        sb.append(this.uaChannel);
        sb.append(", uaSubPublisherEncrypted=");
        sb.append(this.uaSubPublisherEncrypted);
        sb.append(", uaSubPublisherCleartext=");
        sb.append(this.uaSubPublisherCleartext);
        sb.append(", placement=");
        sb.append(this.placement);
        sb.append(", promotionTag=");
        return ij6.i(')', this.promotionTag, sb);
    }

    public /* synthetic */ PlaytimeParams(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }
}
