package com.cms.ad.sdk.core;

import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.newleaf.app.android.victor.config.ModuleConfig;
import defpackage.zg0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&JH\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&JR\u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u000fH&J@\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u000f2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&JT\u0010\u001d\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u000f2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J2\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J8\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&JX\u0010 \u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J0\u0010!\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J0\u0010\"\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&J0\u0010#\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/core/SubDisplayPointLifecycle;", "", "getSlotCommonParams", "", "", "inputMap", "startRequestSubDisplayPoint", "", "startTime", "", ModuleConfig.REQUEST_TYPE, "Lcom/cms/ad/sdk/api/Const$RequestType;", "endRequestSubDisplayPoint", "endTime", "success", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "adnSlotPoint", "Lcom/cms/ad/sdk/core/AdSlotPoint;", "adnUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "responseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "endRequestSubDisplayPointForEndPoint", "needCheckAllAdUnitState", "canShowStart", "isInnerCall", "mapForPoint", "canShowEnd", "receiveShowRequest", "showStart", "showEnd", "click", "close", "earnMoney", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SubDisplayPointLifecycle {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void canShowEnd$default(SubDisplayPointLifecycle subDisplayPointLifecycle, long j, boolean z, AdError adError, AdUnitState adUnitState, ResponseInfo responseInfo, boolean z2, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: canShowEnd");
            return;
        }
        if ((i2 & 4) != 0) {
            adError = null;
        }
        subDisplayPointLifecycle.canShowEnd(j, z, adError, adUnitState, responseInfo, z2, (i2 & 64) != 0 ? b.d() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void canShowStart$default(SubDisplayPointLifecycle subDisplayPointLifecycle, long j, AdUnitState adUnitState, ResponseInfo responseInfo, boolean z, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: canShowStart");
            return;
        }
        if ((i2 & 16) != 0) {
            map = b.d();
        }
        subDisplayPointLifecycle.canShowStart(j, adUnitState, responseInfo, z, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void click$default(SubDisplayPointLifecycle subDisplayPointLifecycle, AdUnitState adUnitState, ResponseInfo responseInfo, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: click");
            return;
        }
        if ((i2 & 4) != 0) {
            map = b.d();
        }
        subDisplayPointLifecycle.click(adUnitState, responseInfo, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void close$default(SubDisplayPointLifecycle subDisplayPointLifecycle, AdUnitState adUnitState, ResponseInfo responseInfo, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: close");
            return;
        }
        if ((i2 & 4) != 0) {
            map = b.d();
        }
        subDisplayPointLifecycle.close(adUnitState, responseInfo, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void earnMoney$default(SubDisplayPointLifecycle subDisplayPointLifecycle, AdUnitState adUnitState, ResponseInfo responseInfo, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: earnMoney");
            return;
        }
        if ((i2 & 4) != 0) {
            map = b.d();
        }
        subDisplayPointLifecycle.earnMoney(adUnitState, responseInfo, map);
    }

    static /* synthetic */ void endRequestSubDisplayPoint$default(SubDisplayPointLifecycle subDisplayPointLifecycle, long j, boolean z, AdError adError, AdSlotPoint adSlotPoint, AdUnitState adUnitState, ResponseInfo responseInfo, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: endRequestSubDisplayPoint");
            return;
        }
        if ((i2 & 4) != 0) {
            adError = null;
        }
        if ((i2 & 8) != 0) {
            adSlotPoint = null;
        }
        if ((i2 & 16) != 0) {
            adUnitState = null;
        }
        if ((i2 & 32) != 0) {
            responseInfo = null;
        }
        subDisplayPointLifecycle.endRequestSubDisplayPoint(j, z, adError, adSlotPoint, adUnitState, responseInfo);
    }

    static /* synthetic */ void endRequestSubDisplayPointForEndPoint$default(SubDisplayPointLifecycle subDisplayPointLifecycle, long j, boolean z, AdError adError, AdSlotPoint adSlotPoint, AdUnitState adUnitState, ResponseInfo responseInfo, boolean z2, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: endRequestSubDisplayPointForEndPoint");
            return;
        }
        if ((i2 & 4) != 0) {
            adError = null;
        }
        if ((i2 & 8) != 0) {
            adSlotPoint = null;
        }
        if ((i2 & 16) != 0) {
            adUnitState = null;
        }
        if ((i2 & 32) != 0) {
            responseInfo = null;
        }
        if ((i2 & 64) != 0) {
            z2 = true;
        }
        subDisplayPointLifecycle.endRequestSubDisplayPointForEndPoint(j, z, adError, adSlotPoint, adUnitState, responseInfo, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Map getSlotCommonParams$default(SubDisplayPointLifecycle subDisplayPointLifecycle, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: getSlotCommonParams");
            return null;
        }
        if ((i2 & 1) != 0) {
            map = null;
        }
        return subDisplayPointLifecycle.getSlotCommonParams(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void receiveShowRequest$default(SubDisplayPointLifecycle subDisplayPointLifecycle, AdUnitState adUnitState, ResponseInfo responseInfo, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: receiveShowRequest");
            return;
        }
        if ((i2 & 2) != 0) {
            responseInfo = null;
        }
        if ((i2 & 4) != 0) {
            map = b.d();
        }
        subDisplayPointLifecycle.receiveShowRequest(adUnitState, responseInfo, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showEnd$default(SubDisplayPointLifecycle subDisplayPointLifecycle, long j, AdUnitState adUnitState, boolean z, AdError adError, AdSlotPoint adSlotPoint, ResponseInfo responseInfo, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: showEnd");
            return;
        }
        if ((i2 & 8) != 0) {
            adError = null;
        }
        if ((i2 & 16) != 0) {
            adSlotPoint = null;
        }
        if ((i2 & 64) != 0) {
            map = b.d();
        }
        subDisplayPointLifecycle.showEnd(j, adUnitState, z, adError, adSlotPoint, responseInfo, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showStart$default(SubDisplayPointLifecycle subDisplayPointLifecycle, long j, AdUnitState adUnitState, ResponseInfo responseInfo, Map map, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: showStart");
            return;
        }
        if ((i2 & 8) != 0) {
            map = b.d();
        }
        subDisplayPointLifecycle.showStart(j, adUnitState, responseInfo, map);
    }

    void canShowEnd(long endTime, boolean success, @Nullable AdError adError, @NotNull AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, boolean isInnerCall, @NotNull Map<String, String> mapForPoint);

    void canShowStart(long startTime, @NotNull AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, boolean isInnerCall, @NotNull Map<String, String> mapForPoint);

    void click(@NotNull AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, @NotNull Map<String, String> mapForPoint);

    void close(@NotNull AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, @NotNull Map<String, String> mapForPoint);

    void earnMoney(@NotNull AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, @NotNull Map<String, String> mapForPoint);

    void endRequestSubDisplayPoint(long endTime, boolean success, @Nullable AdError adError, @Nullable AdSlotPoint adnSlotPoint, @Nullable AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo);

    void endRequestSubDisplayPointForEndPoint(long endTime, boolean success, @Nullable AdError adError, @Nullable AdSlotPoint adnSlotPoint, @Nullable AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, boolean needCheckAllAdUnitState);

    @NotNull
    Map<String, Object> getSlotCommonParams(@Nullable Map<String, ? extends Object> inputMap);

    void receiveShowRequest(@NotNull AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, @NotNull Map<String, String> mapForPoint);

    void showEnd(long endTime, @NotNull AdUnitState adnUnitState, boolean success, @Nullable AdError adError, @Nullable AdSlotPoint adnSlotPoint, @Nullable ResponseInfo responseInfo, @NotNull Map<String, String> mapForPoint);

    void showStart(long startTime, @NotNull AdUnitState adnUnitState, @Nullable ResponseInfo responseInfo, @NotNull Map<String, String> mapForPoint);

    void startRequestSubDisplayPoint(long startTime, @NotNull Const.RequestType requestType);
}
