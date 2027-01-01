package com.unity3d.ads.adplayer.webviewpool;

import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\bH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\bH¦@¢\u0006\u0002\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;", "", "initialize", "", TJAdUnitConstants.String.SIZE, "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireFreshEntry", "Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireForShow", "resetEntry", "entry", "(Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueueRecycled", "release", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebViewPool {
    @Nullable
    Object acquireForShow(@NotNull Continuation<? super PoolEntry> continuation);

    @Nullable
    Object acquireFreshEntry(@NotNull Continuation<? super PoolEntry> continuation);

    @Nullable
    Object enqueueRecycled(@NotNull PoolEntry poolEntry, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object initialize(int i2, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object release(@NotNull PoolEntry poolEntry, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object resetEntry(@NotNull PoolEntry poolEntry, @NotNull Continuation<? super PoolEntry> continuation);
}
