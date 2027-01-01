package io.adjoe.sdk.custom;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u000f¨\u0006'"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", "", "", "coins", "coinsWithoutPromotion", "", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "id", "name", "<init>", "(IILjava/lang/String;ILjava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(IILjava/lang/String;ILjava/lang/String;)Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCoins", "b", "getCoinsWithoutPromotion", "c", "Ljava/lang/String;", "getDescription", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getId", "e", "getName", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeCPAEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int coins;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int coinsWithoutPromotion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int id;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String name;

    public PlaytimeCPAEvent(int i2, int i3, @NotNull String str, int i4, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.coins = i2;
        this.coinsWithoutPromotion = i3;
        this.description = str;
        this.id = i4;
        this.name = str2;
    }

    public static /* synthetic */ PlaytimeCPAEvent copy$default(PlaytimeCPAEvent playtimeCPAEvent, int i2, int i3, String str, int i4, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = playtimeCPAEvent.coins;
        }
        if ((i5 & 2) != 0) {
            i3 = playtimeCPAEvent.coinsWithoutPromotion;
        }
        if ((i5 & 4) != 0) {
            str = playtimeCPAEvent.description;
        }
        if ((i5 & 8) != 0) {
            i4 = playtimeCPAEvent.id;
        }
        if ((i5 & 16) != 0) {
            str2 = playtimeCPAEvent.name;
        }
        String str3 = str2;
        String str4 = str;
        return playtimeCPAEvent.copy(i2, i3, str4, i4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCoinsWithoutPromotion() {
        return this.coinsWithoutPromotion;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final PlaytimeCPAEvent copy(int coins, int coinsWithoutPromotion, @NotNull String description, int id, @NotNull String name) {
        description.getClass();
        name.getClass();
        return new PlaytimeCPAEvent(coins, coinsWithoutPromotion, description, id, name);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeCPAEvent)) {
            return false;
        }
        PlaytimeCPAEvent playtimeCPAEvent = (PlaytimeCPAEvent) other;
        return this.coins == playtimeCPAEvent.coins && this.coinsWithoutPromotion == playtimeCPAEvent.coinsWithoutPromotion && Intrinsics.b(this.description, playtimeCPAEvent.description) && this.id == playtimeCPAEvent.id && Intrinsics.b(this.name, playtimeCPAEvent.name);
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getCoinsWithoutPromotion() {
        return this.coinsWithoutPromotion;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return this.name.hashCode() + ij6.d(this.id, y02.d(ij6.d(this.coinsWithoutPromotion, Integer.hashCode(this.coins) * 31, 31), 31, this.description), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeCPAEvent(coins=");
        sb.append(this.coins);
        sb.append(", coinsWithoutPromotion=");
        sb.append(this.coinsWithoutPromotion);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", name=");
        return ij6.i(')', this.name, sb);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAEvent$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", "json", "Lorg/json/JSONObject;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PlaytimeCPAEvent fromJson(@NotNull JSONObject json) {
            json.getClass();
            String strOptString = json.optString("Name", "");
            int iOptInt = json.optInt("Coins", 0);
            int iOptInt2 = json.optInt("CoinsWithoutPromotion", 0);
            int iOptInt3 = json.optInt("ID", 0);
            String strOptString2 = json.optString("Description", "");
            strOptString2.getClass();
            strOptString.getClass();
            return new PlaytimeCPAEvent(iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
