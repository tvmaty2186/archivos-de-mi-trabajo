package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ne {
    public static final me a(Context context) {
        context.getClass();
        PackageInfo packageInfo = null;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1) : -1;
        boolean z = intExtra == 2 || intExtra == 5;
        double intExtra2 = ((double) ((intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : -1) * 100)) / ((double) (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1));
        String strE = io.adjoe.sdk.internal.o.e(context);
        String packageName = context.getPackageName();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Exception unused) {
        }
        PackageInfo packageInfo2 = packageInfo;
        CharSequence applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
        applicationLabel.getClass();
        return new me((cf) z3.Z.getValue(), intExtra2, io.adjoe.sdk.internal.o.m(context), z, strE, io.adjoe.sdk.internal.o.c(), Settings.Secure.getString(context.getContentResolver(), "android_id"), packageName, applicationLabel, packageInfo2);
    }

    public static final Long b() {
        if (!Intrinsics.b(Environment.getExternalStorageState(), "mounted")) {
            return null;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
    }

    public static final Long c() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
    }

    public static Long d() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
    }

    public static final Long a() {
        if (!Intrinsics.b(Environment.getExternalStorageState(), "mounted")) {
            return null;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
    }
}
