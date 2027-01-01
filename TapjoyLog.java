package com.tapjoy;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.i98;
import defpackage.l2c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Lcom/tapjoy/TapjoyLog;", "", "", "enable", "", "setDebugEnabled", "(Z)V", "Lcom/tapjoy/TJLogLevel;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "isOverwrite", "setLoggingLevel", "(Lcom/tapjoy/TJLogLevel;Z)V", "getLoggingLevel", "()Lcom/tapjoy/TJLogLevel;", "", NotificationCompat.CATEGORY_MESSAGE, "i", "(Ljava/lang/String;)V", "error", "e", "w", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Z", "isLoggingEnabled", "()Z", "setLoggingEnabled", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TapjoyLog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static boolean isLoggingEnabled;

    @NotNull
    public static final TapjoyLog INSTANCE = new TapjoyLog();
    public static TJLogLevel b = TJLogLevel.ERROR;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TJLogLevel.values().length];
            try {
                iArr[TJLogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TJLogLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TJLogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TJLogLevel.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static void a(TJLogLevel tJLogLevel, String str) {
        int i2;
        if (b.ordinal() > tJLogLevel.ordinal()) {
            return;
        }
        int i3 = 6;
        if (str.length() <= 4096) {
            int i4 = WhenMappings.$EnumSwitchMapping$0[tJLogLevel.ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    i3 = 5;
                } else if (i4 == 3) {
                    i3 = 4;
                } else {
                    if (i4 != 4) {
                        l2c.g();
                        return;
                    }
                    i3 = 3;
                }
            }
            Log.println(i3, "TapjoyLog", str);
            return;
        }
        int length = str.length() / 4096;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            int i6 = i5 * 4096;
            int i7 = i5 + 1;
            int length2 = i7 * 4096;
            if (length2 > str.length()) {
                length2 = str.length();
            }
            int i8 = WhenMappings.$EnumSwitchMapping$0[tJLogLevel.ordinal()];
            if (i8 == 1) {
                i2 = 6;
            } else if (i8 == 2) {
                i2 = 5;
            } else if (i8 == 3) {
                i2 = 4;
            } else {
                if (i8 != 4) {
                    l2c.g();
                    return;
                }
                i2 = 3;
            }
            Log.println(i2, "TapjoyLog", str.substring(i6, length2));
            if (i5 == length) {
                return;
            } else {
                i5 = i7;
            }
        }
    }

    public static final void d(@Nullable String msg) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.DEBUG;
        if (msg == null) {
            msg = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, msg);
    }

    public static final void e(@Nullable String error) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.ERROR;
        if (error == null) {
            error = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, error);
    }

    @NotNull
    public static final TJLogLevel getLoggingLevel() {
        return b;
    }

    public static final void i(@Nullable String msg) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.INFO;
        if (msg == null) {
            msg = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, msg);
    }

    public static final void setDebugEnabled(boolean enable) {
        isLoggingEnabled = enable;
        if (TapjoyAppSettings.INSTANCE.getLoggingLevel() != null) {
            d("setLoggingLevel -- log setting already persisted");
        } else {
            b = isLoggingEnabled ? TJLogLevel.DEBUG : TJLogLevel.INFO;
        }
    }

    public static final void setLoggingLevel(@NotNull TJLogLevel level, boolean isOverwrite) {
        level.getClass();
        if (!isOverwrite && TapjoyAppSettings.INSTANCE.getLoggingLevel() != null) {
            d("setLoggingLevel -- log setting already persisted");
            return;
        }
        b = level;
        if (level == TJLogLevel.DEBUG) {
            new Handler(Looper.getMainLooper()).post(new i98(8));
        }
        d("logThreshold=" + b);
    }

    public static final void w(@Nullable String msg) {
        TapjoyLog tapjoyLog = INSTANCE;
        TJLogLevel tJLogLevel = TJLogLevel.WARNING;
        if (msg == null) {
            msg = "";
        }
        tapjoyLog.getClass();
        a(tJLogLevel, msg);
    }

    public final boolean isLoggingEnabled() {
        return isLoggingEnabled;
    }

    public final void setLoggingEnabled(boolean z) {
        isLoggingEnabled = z;
    }

    public static final void a() {
        d("Enabling WebView debugging");
        WebView.setWebContentsDebuggingEnabled(true);
    }
}
