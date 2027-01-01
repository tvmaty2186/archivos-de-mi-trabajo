package io.adjoe.sdk;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/PlaytimeInitialisationListener;", "", "onInitialisationError", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onInitialisationFinished", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface PlaytimeInitialisationListener {
    void onInitialisationError(@Nullable Exception exception);

    void onInitialisationFinished();
}
