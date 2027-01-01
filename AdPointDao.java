package com.cms.ad.sdk.store;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H§@¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u001c\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H§@¢\u0006\u0002\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/store/AdPointDao;", "", "getAll", "", "Lcom/cms/ad/sdk/store/AdPoint;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPointFromTime", "time", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPointsByLimit", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "adPoint", "(Lcom/cms/ad/sdk/store/AdPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "deleteByPointId", "pointId", "deleteByIds", "ids", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AdPointDao {
    @Nullable
    Object deleteByIds(@NotNull List<Integer> list, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object deleteByPointId(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object getAll(@NotNull Continuation<? super List<AdPoint>> continuation);

    @Nullable
    Object getPointFromTime(@NotNull String str, @NotNull Continuation<? super AdPoint> continuation);

    @Nullable
    Object getPointsByLimit(int i2, @NotNull Continuation<? super List<AdPoint>> continuation);

    @Nullable
    Object insert(@NotNull AdPoint adPoint, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object update(@NotNull AdPoint adPoint, @NotNull Continuation<? super Unit> continuation);
}
