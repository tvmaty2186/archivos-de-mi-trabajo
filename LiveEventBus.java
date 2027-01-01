package com.jeremyliao.liveeventbus;

import androidx.annotation.NonNull;
import com.jeremyliao.liveeventbus.core.Config;
import com.jeremyliao.liveeventbus.core.LiveEvent;
import com.jeremyliao.liveeventbus.core.LiveEventBusCore;
import com.jeremyliao.liveeventbus.core.Observable;
import com.jeremyliao.liveeventbus.core.ObservableConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class LiveEventBus {
    public static Config config() {
        return LiveEventBusCore.get().config();
    }

    public static <T> Observable<T> get(@NonNull String str, @NonNull Class<T> cls) {
        return LiveEventBusCore.get().with(str, cls);
    }

    public static <T> Observable<T> getEx(@NonNull String str) {
        return get(str, Object.class);
    }

    public static ObservableConfig config(@NonNull String str) {
        return LiveEventBusCore.get().config(str);
    }

    public static Observable<Object> get(@NonNull String str) {
        return get(str, Object.class);
    }

    public static <T extends LiveEvent> Observable<T> get(@NonNull Class<T> cls) {
        return get(cls.getName(), cls);
    }
}
