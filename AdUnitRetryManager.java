package com.cms.ad.sdk.cache;

import android.util.Log;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.net.NetManagerKt;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ki1;
import defpackage.xh5;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/cms/ad/sdk/cache/AdUnitRetryManager;", "", "<init>", "()V", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "maxRetries", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "retryAction", "", "scheduleRetry", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Z", "reset", "(Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "lock", "Ljava/lang/Object;", "", "retryCountMap", "Ljava/util/Map;", "Lxh5;", "retryJobMap", "retryTokenMap", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdUnitRetryManager {

    @NotNull
    private static final String TAG = "CmsAdSdk_AdUnitRetryManager";

    @NotNull
    public static final AdUnitRetryManager INSTANCE = new AdUnitRetryManager();

    @NotNull
    private static final Object lock = new Object();

    @NotNull
    private static final Map<String, Integer> retryCountMap = new LinkedHashMap();

    @NotNull
    private static final Map<String, xh5> retryJobMap = new LinkedHashMap();

    @NotNull
    private static final Map<String, Object> retryTokenMap = new LinkedHashMap();

    private AdUnitRetryManager() {
    }

    public final void reset(@NotNull String adUnitId) {
        adUnitId.getClass();
        synchronized (lock) {
            retryCountMap.remove(adUnitId);
            retryTokenMap.remove(adUnitId);
            xh5 xh5VarRemove = retryJobMap.remove(adUnitId);
            if (xh5VarRemove != null) {
                xh5VarRemove.h(null);
                Unit unit = Unit.a;
            }
        }
    }

    public final boolean scheduleRetry(@NotNull String adUnitId, int maxRetries, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> retryAction) {
        adUnitId.getClass();
        retryAction.getClass();
        synchronized (lock) {
            Map<String, xh5> map = retryJobMap;
            xh5 xh5Var = map.get(adUnitId);
            if (xh5Var != null && xh5Var.isActive()) {
                return false;
            }
            Map<String, Integer> map2 = retryCountMap;
            Integer num = map2.get(adUnitId);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue < maxRetries) {
                int i2 = iIntValue + 1;
                long jCalculateBackoffDelay = NetManagerKt.calculateBackoffDelay(i2);
                Object obj = new Object();
                map2.put(adUnitId, Integer.valueOf(i2));
                retryTokenMap.put(adUnitId, obj);
                map.put(adUnitId, ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdUnitRetryManager$scheduleRetry$1$2(jCalculateBackoffDelay, retryAction, adUnitId, obj, i2, null), 3));
                return true;
            }
            Logger.Companion companion = Logger.INSTANCE;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("广告单元达到重试上限 adUnitId=" + adUnitId + " retryCount=" + iIntValue);
                Log.i("CmsAdSdk_CmsAdSdk_AdUnitRetryManager", sb.toString());
            }
            return false;
        }
    }
}
