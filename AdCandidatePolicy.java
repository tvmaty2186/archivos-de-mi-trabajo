package com.cms.ad.sdk.cache;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007JR\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b¨\u0006\u0013"}, d2 = {"Lcom/cms/ad/sdk/cache/AdCandidatePolicy;", "", "<init>", "()V", "classifyGamPackageCandidate", "Lcom/cms/ad/sdk/cache/GamPackageCandidateGroup;", "unitPackageIds", "", "", "bookPackageIds", "selectCandidates", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "priorityActive", "", "matchedGamCandidates", "unmatchedGamCandidates", "fallbackGamCandidates", "aggregationCandidates", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdCandidatePolicy {

    @NotNull
    public static final AdCandidatePolicy INSTANCE = new AdCandidatePolicy();

    private AdCandidatePolicy() {
    }

    @NotNull
    public final GamPackageCandidateGroup classifyGamPackageCandidate(@NotNull Set<Long> unitPackageIds, @NotNull Set<Long> bookPackageIds) {
        unitPackageIds.getClass();
        bookPackageIds.getClass();
        if (unitPackageIds.isEmpty()) {
            return GamPackageCandidateGroup.FALLBACK;
        }
        Set<Long> set = unitPackageIds;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (bookPackageIds.contains(Long.valueOf(((Number) it.next()).longValue()))) {
                    return GamPackageCandidateGroup.MATCHED;
                }
            }
        }
        return GamPackageCandidateGroup.UNMATCHED;
    }

    @NotNull
    public final <T> List<T> selectCandidates(boolean priorityActive, @NotNull List<? extends T> matchedGamCandidates, @NotNull List<? extends T> unmatchedGamCandidates, @NotNull List<? extends T> fallbackGamCandidates, @NotNull List<? extends T> aggregationCandidates) {
        matchedGamCandidates.getClass();
        unmatchedGamCandidates.getClass();
        fallbackGamCandidates.getClass();
        aggregationCandidates.getClass();
        if (!priorityActive) {
            return CollectionsKt.b0(aggregationCandidates, CollectionsKt.b0(fallbackGamCandidates, CollectionsKt.b0(unmatchedGamCandidates, matchedGamCandidates)));
        }
        List<? extends T> list = matchedGamCandidates;
        if (list.isEmpty()) {
            List<? extends T> list2 = fallbackGamCandidates;
            if (!list2.isEmpty()) {
                aggregationCandidates = list2;
            }
            list = aggregationCandidates;
        }
        return list;
    }
}
