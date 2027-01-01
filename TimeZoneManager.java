package com.cms.ad.sdk.device;

import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cms/ad/sdk/device/TimeZoneManager;", "", "<init>", "()V", "TAG", "", "getTimeZoneOffset", "getTimeZoneOffsetInMinutes", "", "getTimeZoneOffsetString", "getTimeZoneId", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeZoneManager {

    @NotNull
    public static final TimeZoneManager INSTANCE = new TimeZoneManager();

    @NotNull
    private static final String TAG = "TimeZoneManager";

    private TimeZoneManager() {
    }

    @NotNull
    public final String getTimeZoneId() {
        String id = TimeZone.getDefault().getID();
        id.getClass();
        return id;
    }

    @NotNull
    public final String getTimeZoneOffset() {
        return String.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3600000);
    }

    public final int getTimeZoneOffsetInMinutes() {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 60000;
    }

    @NotNull
    public final String getTimeZoneOffsetString() {
        int timeZoneOffsetInMinutes = getTimeZoneOffsetInMinutes();
        return String.format(Locale.US, "%s%02d:%02d", Arrays.copyOf(new Object[]{timeZoneOffsetInMinutes >= 0 ? Marker.ANY_NON_NULL_MARKER : "-", Integer.valueOf(Math.abs(timeZoneOffsetInMinutes) / 60), Integer.valueOf(Math.abs(timeZoneOffsetInMinutes) % 60)}, 3));
    }
}
