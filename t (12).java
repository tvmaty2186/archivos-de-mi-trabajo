package io.adjoe.protection.core;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.annotation.NonNull;
import defpackage.pq1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(26)
public final class t {
    public static boolean a(@NonNull Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) pq1.getSystemService(context, AppOpsManager.class);
        if (appOpsManager == null) {
            return true;
        }
        return (Build.VERSION.SDK_INT >= 29 ? appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName()) : appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName())) != 0;
    }
}
