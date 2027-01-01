package io.adjoe.sdk.custom;

import defpackage.ff2;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.internal.PlaytimePromoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078GX\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCampaignResponse;", "", "", "Lio/adjoe/sdk/internal/PlaytimePartnerApp;", "partnerApps", "", "coinsSum", "Lio/adjoe/sdk/internal/PlaytimePromoEvent;", "promoEvent", "<init>", "(Ljava/util/List;ILio/adjoe/sdk/internal/PlaytimePromoEvent;)V", "(Ljava/util/List;Lio/adjoe/sdk/internal/PlaytimePromoEvent;)V", "", "hasPromoEvent", "()Z", "Ljava/util/List;", "<set-?>", "a", "I", "getCoinsSum", "()I", "Lio/adjoe/sdk/internal/PlaytimePromoEvent;", "getPromoEvent$annotations", "()V", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeCampaignResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final PlaytimeCampaignResponse b = new PlaytimeCampaignResponse(EmptyList.INSTANCE, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int coinsSum;

    @NotNull
    public final List<PlaytimePartnerApp> partnerApps;

    @Nullable
    public final PlaytimePromoEvent promoEvent;

    /* JADX WARN: Multi-variable type inference failed */
    public PlaytimeCampaignResponse(@NotNull List<? extends PlaytimePartnerApp> list, int i2, @Nullable PlaytimePromoEvent playtimePromoEvent) {
        list.getClass();
        this.partnerApps = list;
        this.coinsSum = i2;
        this.promoEvent = playtimePromoEvent;
    }

    public final int getCoinsSum() {
        return this.coinsSum;
    }

    public final boolean hasPromoEvent() {
        return this.promoEvent != null;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCampaignResponse$Companion;", "", "()V", "EMPTY", "Lio/adjoe/sdk/custom/PlaytimeCampaignResponse;", "getEMPTY", "()Lio/adjoe/sdk/custom/PlaytimeCampaignResponse;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PlaytimeCampaignResponse getEMPTY() {
            return PlaytimeCampaignResponse.b;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaytimeCampaignResponse(@NotNull List<? extends PlaytimePartnerApp> list, @Nullable PlaytimePromoEvent playtimePromoEvent) {
        this(list, 0, playtimePromoEvent);
        list.getClass();
    }

    @ff2
    public static /* synthetic */ void getPromoEvent$annotations() {
    }
}
