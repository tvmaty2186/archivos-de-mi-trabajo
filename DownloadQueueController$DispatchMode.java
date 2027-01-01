package com.newleaf.app.android.victor.download;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"com/newleaf/app/android/victor/download/DownloadQueueController$DispatchMode", "", "Lcom/newleaf/app/android/victor/download/DownloadQueueController$DispatchMode;", "QUEUED", "IMMEDIATE", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DownloadQueueController$DispatchMode {
    public static final DownloadQueueController$DispatchMode IMMEDIATE;
    public static final DownloadQueueController$DispatchMode QUEUED;
    public static final /* synthetic */ DownloadQueueController$DispatchMode[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        DownloadQueueController$DispatchMode downloadQueueController$DispatchMode = new DownloadQueueController$DispatchMode("QUEUED", 0);
        QUEUED = downloadQueueController$DispatchMode;
        DownloadQueueController$DispatchMode downloadQueueController$DispatchMode2 = new DownloadQueueController$DispatchMode("IMMEDIATE", 1);
        IMMEDIATE = downloadQueueController$DispatchMode2;
        DownloadQueueController$DispatchMode[] downloadQueueController$DispatchModeArr = {downloadQueueController$DispatchMode, downloadQueueController$DispatchMode2};
        a = downloadQueueController$DispatchModeArr;
        b = kotlin.enums.a.a(downloadQueueController$DispatchModeArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static DownloadQueueController$DispatchMode valueOf(String str) {
        return (DownloadQueueController$DispatchMode) Enum.valueOf(DownloadQueueController$DispatchMode.class, str);
    }

    public static DownloadQueueController$DispatchMode[] values() {
        return (DownloadQueueController$DispatchMode[]) a.clone();
    }
}
