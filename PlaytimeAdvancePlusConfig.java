package io.adjoe.sdk.custom;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.js1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001c\u0018\u00002\u00020\u0001B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R$\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R$\u0010\"\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R$\u0010%\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\u0018R$\u0010(\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018R\u0017\u0010+\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018R\u0017\u0010.\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b,\u0010\u0016\u001a\u0004\b-\u0010\u0018¨\u0006/"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeAdvancePlusConfig;", "", "Lorg/json/JSONObject;", "json", "", "sequentialKey", "bonusKey", "<init>", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V", "sequentialEventsJson", "bonusEventsJson", "(Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "", "Lio/adjoe/sdk/custom/PlaytimeAdvancePlusEvent;", "getSequentialEvents", "()Ljava/util/List;", "getBonusEvents", "toString", "()Ljava/lang/String;", "", "<set-?>", "c", "I", "getTotalCoins", "()I", "totalCoins", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTotalCoinsWithoutPromotion", "totalCoinsWithoutPromotion", "e", "getTotalSequentialCoins", "totalSequentialCoins", "f", "getTotalSequentialCoinsWithoutPromotion", "totalSequentialCoinsWithoutPromotion", "g", "getTotalBonusCoins", "totalBonusCoins", "h", "getTotalBonusCoinsWithoutPromotion", "totalBonusCoinsWithoutPromotion", "i", "getHighestSequentialEventCoins", "highestSequentialEventCoins", "j", "getHighestBonusEventCoins", "highestBonusEventCoins", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeAdvancePlusConfig {
    public final ArrayList a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int totalCoins;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int totalCoinsWithoutPromotion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int totalSequentialCoins;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int totalSequentialCoinsWithoutPromotion;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int totalBonusCoins;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int totalBonusCoinsWithoutPromotion;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int highestSequentialEventCoins;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int highestBonusEventCoins;

    public PlaytimeAdvancePlusConfig(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) throws JSONException {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        int iOptInt4;
        Integer numValueOf;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        this.a = new ArrayList();
        this.b = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("Events")) != null) {
            int length = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i2);
                jSONObject3.getClass();
                this.a.add(new PlaytimeAdvancePlusEvent(jSONObject3));
            }
        }
        if (jSONObject2 != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("Events")) != null) {
            int length2 = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i3);
                jSONObject4.getClass();
                this.b.add(new PlaytimeAdvancePlusEvent(jSONObject4));
            }
        }
        if (jSONObject != null) {
            iOptInt2 = jSONObject.optInt("TotalCoinsPossible", 0);
            iOptInt = jSONObject.optInt("TotalCoinsWithoutPromotion", iOptInt2);
        } else {
            iOptInt = 0;
            iOptInt2 = 0;
        }
        if (jSONObject2 != null) {
            iOptInt4 = jSONObject2.optInt("TotalCoinsPossible", 0);
            iOptInt3 = jSONObject2.optInt("TotalCoinsWithoutPromotion", iOptInt4);
        } else {
            iOptInt3 = 0;
            iOptInt4 = 0;
        }
        this.totalCoinsWithoutPromotion = iOptInt + iOptInt3;
        this.totalCoins = iOptInt2 + iOptInt4;
        Iterator it = this.b.iterator();
        Integer num = null;
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((PlaytimeAdvancePlusEvent) it.next()).coins);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((PlaytimeAdvancePlusEvent) it.next()).coins);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        this.highestBonusEventCoins = numValueOf != null ? numValueOf.intValue() : 0;
        Iterator it2 = this.a.iterator();
        if (it2.hasNext()) {
            Integer numValueOf3 = Integer.valueOf(((PlaytimeAdvancePlusEvent) it2.next()).coins);
            loop2: while (true) {
                num = numValueOf3;
                do {
                    if (!it2.hasNext()) {
                        break loop2;
                    } else {
                        numValueOf3 = Integer.valueOf(((PlaytimeAdvancePlusEvent) it2.next()).coins);
                    }
                } while (num.compareTo(numValueOf3) >= 0);
            }
        }
        this.highestSequentialEventCoins = num != null ? num.intValue() : 0;
        this.totalSequentialCoins = iOptInt2;
        this.totalSequentialCoinsWithoutPromotion = iOptInt;
        this.totalBonusCoins = iOptInt4;
        this.totalBonusCoinsWithoutPromotion = iOptInt3;
    }

    @NotNull
    public final List<PlaytimeAdvancePlusEvent> getBonusEvents() {
        return this.b;
    }

    public final int getHighestBonusEventCoins() {
        return this.highestBonusEventCoins;
    }

    public final int getHighestSequentialEventCoins() {
        return this.highestSequentialEventCoins;
    }

    @NotNull
    public final List<PlaytimeAdvancePlusEvent> getSequentialEvents() {
        return this.a;
    }

    public final int getTotalBonusCoins() {
        return this.totalBonusCoins;
    }

    public final int getTotalBonusCoinsWithoutPromotion() {
        return this.totalBonusCoinsWithoutPromotion;
    }

    public final int getTotalCoins() {
        return this.totalCoins;
    }

    public final int getTotalCoinsWithoutPromotion() {
        return this.totalCoinsWithoutPromotion;
    }

    public final int getTotalSequentialCoins() {
        return this.totalSequentialCoins;
    }

    public final int getTotalSequentialCoinsWithoutPromotion() {
        return this.totalSequentialCoinsWithoutPromotion;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeAdvancePlusConfig{\n\ttotalCoins=");
        sb.append(this.totalCoins);
        sb.append("\n\ttotalCoinsWithoutPromotion=");
        sb.append(this.totalCoinsWithoutPromotion);
        sb.append("\n\tsequentialEvents=[ ");
        if (this.a.isEmpty()) {
            sb.append("\n\tEmpty");
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            sb.append(((PlaytimeAdvancePlusEvent) obj).toString());
            sb.append(",");
        }
        sb.append("\n\t],\n\t bonusEvents=[ ");
        if (this.b.isEmpty()) {
            sb.append("\n\tEmpty");
        }
        ArrayList arrayList2 = this.b;
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append(((PlaytimeAdvancePlusEvent) obj2).toString());
            sb.append(",");
        }
        sb.append("\n\t],\n\t highestBonusEventCoins=");
        sb.append(this.highestBonusEventCoins);
        sb.append("\n\t highestSequentialEventCoins=");
        return js1.k(sb, "\n\t}", this.highestSequentialEventCoins);
    }

    public PlaytimeAdvancePlusConfig(@NotNull JSONObject jSONObject, @Nullable String str, @Nullable String str2) throws JSONException {
        jSONObject.getClass();
        this.a = new ArrayList();
        this.b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                jSONObject2.getClass();
                this.a.add(new PlaytimeAdvancePlusEvent(jSONObject2));
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str2);
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i3);
                jSONObject3.getClass();
                this.b.add(new PlaytimeAdvancePlusEvent(jSONObject3));
            }
        }
        int iOptInt = jSONObject.optInt("TotalCoins", 0);
        this.totalCoins = iOptInt;
        this.totalCoinsWithoutPromotion = jSONObject.optInt("TotalCoinsWithoutPromotion", iOptInt);
        int iOptInt2 = jSONObject.optInt("TotalSequentialCoins", 0);
        this.totalSequentialCoins = iOptInt2;
        this.totalSequentialCoinsWithoutPromotion = jSONObject.optInt("TotalSequentialCoinsWithoutPromotion", iOptInt2);
        int iOptInt3 = jSONObject.optInt("TotalBonusCoins", 0);
        this.totalBonusCoins = iOptInt3;
        this.totalBonusCoinsWithoutPromotion = jSONObject.optInt("TotalBonusCoinsWithoutPromotion", iOptInt3);
        this.highestBonusEventCoins = jSONObject.optInt("HighestBonusEventCoins");
        this.highestSequentialEventCoins = jSONObject.optInt("HighestSequentialEventCoins");
    }
}
