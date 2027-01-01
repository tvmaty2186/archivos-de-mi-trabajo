package com.alibaba.netspeed.network;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import defpackage.ds5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AppLifecycleObserver implements LifecycleEventObserver {
    private static final String TAG = "AppLifecycleObserver";
    private static boolean isForeground = true;

    public static boolean isAppForeground() {
        return isForeground;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull ds5 ds5Var, @NonNull Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_START) {
            if (isForeground) {
                return;
            }
            isForeground = true;
            Log.c(TAG, "App moved to foreground");
            return;
        }
        if (lifecycle$Event == Lifecycle$Event.ON_STOP && isForeground) {
            isForeground = false;
            Log.c(TAG, "App moved to background");
        }
    }
}
