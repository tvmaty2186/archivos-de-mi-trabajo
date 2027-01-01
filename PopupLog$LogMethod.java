package razerdp.util.log;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class PopupLog$LogMethod {
    public static final /* synthetic */ PopupLog$LogMethod[] a;
    public static final PopupLog$LogMethod d;
    public static final PopupLog$LogMethod e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PopupLog$LogMethod f4034i;
    public static final PopupLog$LogMethod v;
    public static final PopupLog$LogMethod w;

    static {
        PopupLog$LogMethod popupLog$LogMethod = new PopupLog$LogMethod("i", 0);
        f4034i = popupLog$LogMethod;
        PopupLog$LogMethod popupLog$LogMethod2 = new PopupLog$LogMethod(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, 1);
        d = popupLog$LogMethod2;
        PopupLog$LogMethod popupLog$LogMethod3 = new PopupLog$LogMethod("w", 2);
        w = popupLog$LogMethod3;
        PopupLog$LogMethod popupLog$LogMethod4 = new PopupLog$LogMethod("e", 3);
        e = popupLog$LogMethod4;
        PopupLog$LogMethod popupLog$LogMethod5 = new PopupLog$LogMethod("v", 4);
        v = popupLog$LogMethod5;
        a = new PopupLog$LogMethod[]{popupLog$LogMethod, popupLog$LogMethod2, popupLog$LogMethod3, popupLog$LogMethod4, popupLog$LogMethod5};
    }

    public static PopupLog$LogMethod valueOf(String str) {
        return (PopupLog$LogMethod) Enum.valueOf(PopupLog$LogMethod.class, str);
    }

    public static PopupLog$LogMethod[] values() {
        return (PopupLog$LogMethod[]) a.clone();
    }
}
