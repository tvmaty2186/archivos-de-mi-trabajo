package io.adjoe.sdk.custom;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dd1;
import defpackage.e05;
import defpackage.jg8;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010 \u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001f\u0010\nR\u0017\u0010#\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\"\u0010\nR*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lio/adjoe/sdk/custom/AppDetails;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "a", "Ljava/lang/String;", "getPlatform", "()Ljava/lang/String;", "platform", "", "b", "I", "getAndroidVersion", "()I", "androidVersion", "c", "getRating", CampaignEx.JSON_KEY_STAR, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getNumOfRatings", "numOfRatings", "e", "getSize", TJAdUnitConstants.String.SIZE, "f", "getInstalls", "installs", "g", "getAgeRating", "ageRating", "h", "getCategory", "category", "", "Lio/adjoe/sdk/custom/CategoryTranslation;", "i", "Ljava/util/List;", "getCategoryTranslations", "()Ljava/util/List;", "setCategoryTranslations", "(Ljava/util/List;)V", "categoryTranslations", "", "j", "Z", "getHasInAppPurchases", "()Z", "hasInAppPurchases", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AppDetails {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String platform;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int androidVersion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String rating;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String numOfRatings;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String size;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String installs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String ageRating;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final String category;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public List categoryTranslations;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean hasInAppPurchases;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    public AppDetails(@Nullable JSONObject jSONObject) {
        ?? arrayList;
        if (jSONObject == null) {
            zg0.p("Null Json Object");
            throw null;
        }
        String strOptString = jSONObject.optString("Platform");
        strOptString.getClass();
        this.platform = strOptString;
        this.androidVersion = jSONObject.optInt("AndroidVersion");
        String strOptString2 = jSONObject.optString("Rating");
        strOptString2.getClass();
        this.rating = strOptString2;
        String strOptString3 = jSONObject.optString("NumOfRatings");
        strOptString3.getClass();
        this.numOfRatings = strOptString3;
        String strOptString4 = jSONObject.optString("Size");
        strOptString4.getClass();
        this.size = strOptString4;
        String strOptString5 = jSONObject.optString("Installs");
        strOptString5.getClass();
        this.installs = strOptString5;
        String strOptString6 = jSONObject.optString("AgeRating");
        strOptString6.getClass();
        this.ageRating = strOptString6;
        String strOptString7 = jSONObject.optString("Category");
        strOptString7.getClass();
        this.category = strOptString7;
        this.hasInAppPurchases = jSONObject.optBoolean("HasInAppPurchases");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("CategoryTranslations");
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeJ = jg8.j(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList(dd1.o(intRangeJ, 10));
            e05 it = intRangeJ.iterator();
            while (it.c) {
                arrayList.add(new CategoryTranslation(jSONArrayOptJSONArray.getJSONObject(it.nextInt())));
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        this.categoryTranslations = arrayList;
    }

    @NotNull
    public final String getAgeRating() {
        return this.ageRating;
    }

    public final int getAndroidVersion() {
        return this.androidVersion;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final List<CategoryTranslation> getCategoryTranslations() {
        return this.categoryTranslations;
    }

    public final boolean getHasInAppPurchases() {
        return this.hasInAppPurchases;
    }

    @NotNull
    public final String getInstalls() {
        return this.installs;
    }

    @NotNull
    public final String getNumOfRatings() {
        return this.numOfRatings;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    public final String getRating() {
        return this.rating;
    }

    @NotNull
    public final String getSize() {
        return this.size;
    }

    public final void setCategoryTranslations(@Nullable List<CategoryTranslation> list) {
        this.categoryTranslations = list;
    }
}
