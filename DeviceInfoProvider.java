package io.adjoe.utils;

import android.os.Build;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lio/adjoe/utils/DeviceInfoProvider;", "", "()V", "getDeviceModel", "", "getDeviceName", "getLanguage", "getOSVersion", "utils_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceInfoProvider {
    public final String getDeviceModel() {
        String str = Build.MODEL;
        str.getClass();
        return str;
    }

    public final String getDeviceName() {
        String str = Build.DEVICE;
        str.getClass();
        return str;
    }

    public final String getLanguage() {
        String language = Locale.getDefault().getLanguage();
        language.getClass();
        return language;
    }

    public final String getOSVersion() {
        String str = Build.VERSION.RELEASE;
        str.getClass();
        return str;
    }
}
