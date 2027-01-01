package com.cms.ad.sdk.core;

import com.cms.ad.sdk.api.AdError;
import defpackage.zg0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J:\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001a\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0014H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/core/AdUnitLifecycle;", "", "getUnitCommonParams", "", "", "startRequestAdUnit", "", "startTime", "", "isAdUnitLoading", "", "endRequestAdUnit", "endTime", "success", "adError", "Lcom/cms/ad/sdk/api/AdError;", "map", "adnUnitAction", "eventName", "json", "Lorg/json/JSONObject;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AdUnitLifecycle {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void adnUnitAction$default(AdUnitLifecycle adUnitLifecycle, String str, JSONObject jSONObject, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: adnUnitAction");
            return;
        }
        if ((i2 & 2) != 0) {
            jSONObject = new JSONObject();
        }
        adUnitLifecycle.adnUnitAction(str, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void endRequestAdUnit$default(AdUnitLifecycle adUnitLifecycle, long j, boolean z, AdError adError, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: endRequestAdUnit");
            return;
        }
        if ((i2 & 4) != 0) {
            adError = null;
        }
        AdError adError2 = adError;
        if ((i2 & 8) != 0) {
            map = b.d();
        }
        adUnitLifecycle.endRequestAdUnit(j, z, adError2, map);
    }

    void adnUnitAction(@NotNull String eventName, @NotNull JSONObject json);

    void endRequestAdUnit(long endTime, boolean success, @Nullable AdError adError, @NotNull Map<String, String> map);

    @NotNull
    Map<String, Object> getUnitCommonParams();

    void startRequestAdUnit(long startTime, boolean isAdUnitLoading);
}
