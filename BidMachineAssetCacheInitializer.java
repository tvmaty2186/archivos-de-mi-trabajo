package io.bidmachine;

import android.content.Context;
import defpackage.ad6;
import defpackage.b72;
import defpackage.bd6;
import defpackage.c33;
import defpackage.d33;
import defpackage.dd1;
import defpackage.h4c;
import defpackage.mr0;
import defpackage.rv;
import defpackage.y20;
import defpackage.yc6;
import defpackage.zc6;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.protobuf.sdk.AssetCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/bidmachine/BidMachineAssetCacheInitializer;", "", "<init>", "()V", "Lio/bidmachine/protobuf/InitResponse;", "initResponse", "Lyc6;", "getMediaFileCacheManagerConfiguration", "(Lio/bidmachine/protobuf/InitResponse;)Lyc6;", "Lio/bidmachine/protobuf/sdk/AssetCache$PolicyLimit;", "Lbd6;", "toPolicyLimit", "(Lio/bidmachine/protobuf/sdk/AssetCache$PolicyLimit;)Lbd6;", "Landroid/content/Context;", "context", "", "configure", "(Landroid/content/Context;Lio/bidmachine/protobuf/InitResponse;)V", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BidMachineAssetCacheInitializer {
    private final yc6 getMediaFileCacheManagerConfiguration(InitResponse initResponse) {
        try {
            if (!initResponse.hasAssetCacheConfiguration()) {
                return null;
            }
            AssetCache.Configuration assetCacheConfiguration = initResponse.getAssetCacheConfiguration();
            AssetCache.CleanConfiguration cleanConfiguration = assetCacheConfiguration.getCleanConfiguration();
            y20 y20Var = new y20(cleanConfiguration.getTriggerOnStartup(), cleanConfiguration.getTriggerOnCaching(), cleanConfiguration.getTriggerOnDiskIssue());
            AssetCache.ConnectionConfiguration connectionConfiguration = assetCacheConfiguration.getConnectionConfiguration();
            c33 c33Var = d33.b;
            long headRequestTimeoutMs = connectionConfiguration.getHeadRequestTimeoutMs();
            DurationUnit durationUnit = DurationUnit.MILLISECONDS;
            mr0 mr0Var = new mr0(rv.q0(headRequestTimeoutMs, durationUnit), rv.q0(connectionConfiguration.getDownloadRequestTimeoutMs(), durationUnit));
            AssetCache.PolicyConfiguration policyConfiguration = assetCacheConfiguration.getPolicyConfiguration();
            AssetCache.PolicyLimit maxPingTimeMs = policyConfiguration.getDownloadPolicy().getMaxPingTimeMs();
            maxPingTimeMs.getClass();
            bd6 policyLimit = toPolicyLimit(maxPingTimeMs);
            AssetCache.PolicyLimit maxFileSizeBytes = policyConfiguration.getDownloadPolicy().getMaxFileSizeBytes();
            maxFileSizeBytes.getClass();
            zc6 zc6Var = new zc6(policyLimit, toPolicyLimit(maxFileSizeBytes));
            List<AssetCache.EvictionPolicy> evictionPoliciesList = policyConfiguration.getEvictionPoliciesList();
            evictionPoliciesList.getClass();
            ArrayList arrayList = new ArrayList(dd1.o(evictionPoliciesList, 10));
            for (AssetCache.EvictionPolicy evictionPolicy : evictionPoliciesList) {
                double score = evictionPolicy.getScore();
                double minDiskAppliedPercent = evictionPolicy.getMinDiskAppliedPercent();
                double maxDiskAppliedPercent = evictionPolicy.getMaxDiskAppliedPercent();
                c33 c33Var2 = d33.b;
                bd6 bd6Var = new bd6(d33.f(rv.q0(evictionPolicy.getMaxTtlSeconds().getThreshold(), DurationUnit.SECONDS)), evictionPolicy.getMaxTtlSeconds().getWeight());
                AssetCache.PolicyLimit minFrequency = evictionPolicy.getMinFrequency();
                minFrequency.getClass();
                bd6 policyLimit2 = toPolicyLimit(minFrequency);
                AssetCache.PolicyLimit maxImageSizeBytes = evictionPolicy.getMaxImageSizeBytes();
                maxImageSizeBytes.getClass();
                bd6 policyLimit3 = toPolicyLimit(maxImageSizeBytes);
                AssetCache.PolicyLimit maxVideoSizeBytes = evictionPolicy.getMaxVideoSizeBytes();
                maxVideoSizeBytes.getClass();
                arrayList.add(new ad6(score, minDiskAppliedPercent, maxDiskAppliedPercent, bd6Var, policyLimit2, policyLimit3, toPolicyLimit(maxVideoSizeBytes)));
            }
            return new yc6(y20Var, mr0Var, new b72(zc6Var, arrayList));
        } catch (Throwable unused) {
            return null;
        }
    }

    private final bd6 toPolicyLimit(AssetCache.PolicyLimit policyLimit) {
        return new bd6(policyLimit.getThreshold(), policyLimit.getWeight());
    }

    public final void configure(@NotNull Context context, @NotNull InitResponse initResponse) {
        context.getClass();
        initResponse.getClass();
        if (io.bidmachine.internal.g.a.compareAndSet(false, true)) {
            io.bidmachine.util.cache.a aVarA = io.bidmachine.internal.g.a(context);
            Lazy lazy = io.bidmachine.internal.g.b;
            io.bidmachine.util.file.a aVar = (io.bidmachine.util.file.a) lazy.getValue();
            h4c h4cVar = new h4c(aVarA);
            aVar.getClass();
            aVar.c.add(h4cVar);
            ((io.bidmachine.util.file.a) lazy.getValue()).a();
        }
        yc6 mediaFileCacheManagerConfiguration = getMediaFileCacheManagerConfiguration(initResponse);
        if (mediaFileCacheManagerConfiguration != null) {
            io.bidmachine.internal.g.a(context).g = mediaFileCacheManagerConfiguration;
        }
        io.bidmachine.internal.g.a(context).j();
    }
}
