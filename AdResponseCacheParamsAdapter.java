package io.bidmachine;

import android.util.Pair;
import defpackage.dd1;
import defpackage.oyb;
import defpackage.t76;
import defpackage.y4c;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lio/bidmachine/AdResponseCacheParamsAdapter;", "Ly4c;", "Lio/bidmachine/AdResponse;", "Loyb;", "cacheParamsAccessor", "<init>", "(Loyb;)V", "input", "", "", "", "getCacheParams", "(Lio/bidmachine/AdResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loyb;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdResponseCacheParamsAdapter implements y4c {

    @NotNull
    private final oyb cacheParamsAccessor;

    public AdResponseCacheParamsAdapter(@NotNull oyb oybVar) {
        oybVar.getClass();
        this.cacheParamsAccessor = oybVar;
    }

    @Nullable
    public Object getCacheParams(@NotNull AdResponse adResponse, @NotNull Continuation<? super Map<String, ? extends Object>> continuation) {
        try {
            oyb oybVar = this.cacheParamsAccessor;
            AdRequestParameters adRequestParameters = adResponse.getAdRequestParameters();
            adRequestParameters.getClass();
            ArrayList arrayListB = ((q) oybVar).b(adRequestParameters);
            ArrayList arrayList = new ArrayList(dd1.o(arrayListB, 10));
            int size = arrayListB.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListB.get(i2);
                i2++;
                Pair pair = (Pair) obj;
                arrayList.add(kotlin.collections.b.h(new kotlin.Pair("price", pair.first), new kotlin.Pair("request_id", pair.second)));
            }
            MapBuilder mapBuilder = new MapBuilder();
            String str = adResponse.responseId;
            str.getClass();
            mapBuilder.put("request_id", str);
            mapBuilder.put("is_bid_cached", Boxing.boxBoolean(adResponse.isCached()));
            mapBuilder.put("price", Boxing.boxDouble(adResponse.getPrice()));
            if (!arrayList.isEmpty()) {
                mapBuilder.put("cache", arrayList);
            }
            return t76.c(new kotlin.Pair("ad_response_cache", mapBuilder.build()));
        } catch (Exception unused) {
            return kotlin.collections.b.d();
        }
    }

    @Override // defpackage.y4c
    public /* bridge */ /* synthetic */ Object getCacheParams(Object obj, Continuation continuation) {
        return getCacheParams((AdResponse) obj, (Continuation<? super Map<String, ? extends Object>>) continuation);
    }
}
