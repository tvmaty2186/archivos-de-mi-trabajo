package io.adjoe.sdk.custom;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.dv9;
import defpackage.e05;
import defpackage.ij6;
import defpackage.jg8;
import defpackage.qub;
import defpackage.v10;
import io.adjoe.core.net.l6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013JH\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0005\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0013R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010\u0013¨\u0006."}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAConfig;", "", "", "cpa", "", "isCpa", "", "totalCoins", "", "Lio/adjoe/sdk/custom/PlaytimeCPAEvent;", "events", "totalCoinsWithoutPromotion", "<init>", "(FZILjava/util/List;I)V", "component1", "()F", "component2", "()Z", "component3", "()I", "component4", "()Ljava/util/List;", "component5", "copy", "(FZILjava/util/List;I)Lio/adjoe/sdk/custom/PlaytimeCPAConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "getCpa", "b", "Z", "c", "I", "getTotalCoins", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "getEvents", "e", "getTotalCoinsWithoutPromotion", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeCPAConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float cpa;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isCpa;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int totalCoins;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List events;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int totalCoinsWithoutPromotion;

    public PlaytimeCPAConfig(float f, boolean z, int i2, @NotNull List<PlaytimeCPAEvent> list, int i3) {
        list.getClass();
        this.cpa = f;
        this.isCpa = z;
        this.totalCoins = i2;
        this.events = list;
        this.totalCoinsWithoutPromotion = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaytimeCPAConfig copy$default(PlaytimeCPAConfig playtimeCPAConfig, float f, boolean z, int i2, List list, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            f = playtimeCPAConfig.cpa;
        }
        if ((i4 & 2) != 0) {
            z = playtimeCPAConfig.isCpa;
        }
        if ((i4 & 4) != 0) {
            i2 = playtimeCPAConfig.totalCoins;
        }
        if ((i4 & 8) != 0) {
            list = playtimeCPAConfig.events;
        }
        if ((i4 & 16) != 0) {
            i3 = playtimeCPAConfig.totalCoinsWithoutPromotion;
        }
        int i5 = i3;
        int i6 = i2;
        return playtimeCPAConfig.copy(f, z, i6, list, i5);
    }

    @Nullable
    public static final PlaytimeCPAConfig fromJson(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        return INSTANCE.fromJson(jSONObject, jSONObject2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getCpa() {
        return this.cpa;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCpa() {
        return this.isCpa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalCoins() {
        return this.totalCoins;
    }

    @NotNull
    public final List<PlaytimeCPAEvent> component4() {
        return this.events;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTotalCoinsWithoutPromotion() {
        return this.totalCoinsWithoutPromotion;
    }

    @NotNull
    public final PlaytimeCPAConfig copy(float cpa, boolean isCpa, int totalCoins, @NotNull List<PlaytimeCPAEvent> events, int totalCoinsWithoutPromotion) {
        events.getClass();
        return new PlaytimeCPAConfig(cpa, isCpa, totalCoins, events, totalCoinsWithoutPromotion);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeCPAConfig)) {
            return false;
        }
        PlaytimeCPAConfig playtimeCPAConfig = (PlaytimeCPAConfig) other;
        return Float.compare(this.cpa, playtimeCPAConfig.cpa) == 0 && this.isCpa == playtimeCPAConfig.isCpa && this.totalCoins == playtimeCPAConfig.totalCoins && Intrinsics.b(this.events, playtimeCPAConfig.events) && this.totalCoinsWithoutPromotion == playtimeCPAConfig.totalCoinsWithoutPromotion;
    }

    public final float getCpa() {
        return this.cpa;
    }

    @NotNull
    public final List<PlaytimeCPAEvent> getEvents() {
        return this.events;
    }

    public final int getTotalCoins() {
        return this.totalCoins;
    }

    public final int getTotalCoinsWithoutPromotion() {
        return this.totalCoinsWithoutPromotion;
    }

    public final int hashCode() {
        return Integer.hashCode(this.totalCoinsWithoutPromotion) + dv9.a(ij6.d(this.totalCoins, qub.a(Float.hashCode(this.cpa) * 31, 31, this.isCpa), 31), 31, this.events);
    }

    public final boolean isCpa() {
        return this.isCpa;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeCPAConfig(cpa=");
        sb.append(this.cpa);
        sb.append(", isCpa=");
        sb.append(this.isCpa);
        sb.append(", totalCoins=");
        sb.append(this.totalCoins);
        sb.append(", events=");
        sb.append(this.events);
        sb.append(", totalCoinsWithoutPromotion=");
        return v10.g(sb, this.totalCoinsWithoutPromotion, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCPAConfig$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeCPAConfig;", "cpaConfigJson", "Lorg/json/JSONObject;", "campaignJson", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final PlaytimeCPAConfig fromJson(@Nullable JSONObject cpaConfigJson, @Nullable JSONObject campaignJson) throws JSONException {
            if (cpaConfigJson == null || campaignJson == null) {
                return null;
            }
            int iOptInt = cpaConfigJson.optInt("TotalCoinsPossible", 0);
            int iOptInt2 = cpaConfigJson.optInt("TotalCoinsPossibleWithoutPromotion", iOptInt);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = cpaConfigJson.optJSONArray("Events");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            Float fA = l6.a(campaignJson, "CPA");
            float fFloatValue = fA != null ? fA.floatValue() : 0.0f;
            boolean zOptBoolean = campaignJson.optBoolean("IsCPA", false);
            e05 it = jg8.j(0, jSONArrayOptJSONArray.length()).iterator();
            while (it.c) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(it.nextInt());
                PlaytimeCPAEvent.Companion companion = PlaytimeCPAEvent.INSTANCE;
                jSONObject.getClass();
                arrayList.add(companion.fromJson(jSONObject));
            }
            return new PlaytimeCPAConfig(fFloatValue, zOptBoolean, iOptInt, arrayList, iOptInt2);
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
