package io.bidmachine.rendering.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.gd3;
import defpackage.ul5;
import defpackage.x20;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b$\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006'"}, d2 = {"Lio/bidmachine/rendering/model/EventTaskType;", "", "Lul5;", "", TJKeyValueStorageKt.KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "Companion", "gd3", "Track", "Open", "NotifyOpen", "Skip", "Close", "Mute", "UnMute", "Repeat", "Show", "Hide", "Progress", "Schedule", "Start", "LockVisibility", "UnlockVisibility", "SimulateClick", "OpenPrivacySheet", "ToggleStateGroups", "Expand", "Collapse", "RequestPermission", "ReportClick", "Play", "Pause", "ChangeLayout", "ChangeActivity", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum EventTaskType implements ul5 {
    Track("track"),
    Open("open"),
    NotifyOpen("notify_open"),
    Skip("skip"),
    Close("close"),
    Mute(CampaignEx.JSON_NATIVE_VIDEO_MUTE),
    UnMute(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE),
    Repeat("repeat"),
    Show("show"),
    Hide("hide"),
    Progress("progress"),
    Schedule("schedule"),
    Start("start"),
    LockVisibility("lock_visibility"),
    UnlockVisibility("unlock_visibility"),
    SimulateClick("simulate_click"),
    OpenPrivacySheet("open_privacy_sheet"),
    ToggleStateGroups("toggle_state_groups"),
    Expand("expand"),
    Collapse("collapse"),
    RequestPermission("request_permission"),
    ReportClick("report_click"),
    Play("play"),
    Pause(CampaignEx.JSON_NATIVE_VIDEO_PAUSE),
    ChangeLayout("change_layout"),
    ChangeActivity("change_activity");


    @NotNull
    public static final gd3 Companion = new gd3();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String key;

    EventTaskType(String str) {
        this.key = str;
    }

    @Nullable
    public static final EventTaskType get(@Nullable String str) {
        Companion.getClass();
        return (EventTaskType) x20.l(values(), str);
    }

    @Override // defpackage.ul5
    @NotNull
    public String getKey() {
        return this.key;
    }
}
