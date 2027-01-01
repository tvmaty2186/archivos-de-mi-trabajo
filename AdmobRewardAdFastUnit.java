package com.cms.ad.sdk.api;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/cms/ad/sdk/api/AdmobRewardAdFastUnit;", "", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "", TJKeyValueStorageKt.KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUnitId", "()Ljava/lang/String;", "getKey", "getValue", "canUse", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdmobRewardAdFastUnit {

    @NotNull
    private final String key;

    @NotNull
    private final String unitId;

    @NotNull
    private final String value;

    public AdmobRewardAdFastUnit(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        qub.D(str, str2, str3);
        this.unitId = str;
        this.key = str2;
        this.value = str3;
    }

    public static /* synthetic */ AdmobRewardAdFastUnit copy$default(AdmobRewardAdFastUnit admobRewardAdFastUnit, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = admobRewardAdFastUnit.unitId;
        }
        if ((i2 & 2) != 0) {
            str2 = admobRewardAdFastUnit.key;
        }
        if ((i2 & 4) != 0) {
            str3 = admobRewardAdFastUnit.value;
        }
        return admobRewardAdFastUnit.copy(str, str2, str3);
    }

    public final boolean canUse() {
        return this.unitId.length() > 0 && this.key.length() > 0 && this.value.length() > 0;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUnitId() {
        return this.unitId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final AdmobRewardAdFastUnit copy(@NotNull String unitId, @NotNull String key, @NotNull String value) {
        unitId.getClass();
        key.getClass();
        value.getClass();
        return new AdmobRewardAdFastUnit(unitId, key, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdmobRewardAdFastUnit)) {
            return false;
        }
        AdmobRewardAdFastUnit admobRewardAdFastUnit = (AdmobRewardAdFastUnit) other;
        return Intrinsics.b(this.unitId, admobRewardAdFastUnit.unitId) && Intrinsics.b(this.key, admobRewardAdFastUnit.key) && Intrinsics.b(this.value, admobRewardAdFastUnit.value);
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getUnitId() {
        return this.unitId;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + y02.d(this.unitId.hashCode() * 31, 31, this.key);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdmobRewardAdFastUnit(unitId=");
        sb.append(this.unitId);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", value=");
        return ij6.i(')', this.value, sb);
    }
}
