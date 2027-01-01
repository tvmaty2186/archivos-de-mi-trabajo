package io.bidmachine.rendering.model;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.jd3;
import defpackage.ul5;
import defpackage.x20;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, d2 = {"Lio/bidmachine/rendering/model/EventType;", "", "Lul5;", "", TJKeyValueStorageKt.KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "Companion", "jd3", "OnImpression", "OnBillableImpression", "OnClick", "OnClickResolved", "OnMute", "OnUnMute", "OnPause", "OnResume", "OnSkip", "OnClose", "OnStart", "OnFirstQuartile", "OnMidpoint", "OnThirdQuartile", "OnComplete", "OnProgress", "OnUseCustomClose", "OnScheduled", "OnNavigate", "OnExpand", "OnCollapse", "OnLayoutChanged", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum EventType implements ul5 {
    OnImpression("on_impression"),
    OnBillableImpression("on_billable_impression"),
    OnClick("on_click"),
    OnClickResolved("on_click_resolved"),
    OnMute("on_mute"),
    OnUnMute("on_unmute"),
    OnPause("on_pause"),
    OnResume("on_resume"),
    OnSkip("on_skip"),
    OnClose("on_close"),
    OnStart("on_start"),
    OnFirstQuartile("on_first_quartile"),
    OnMidpoint("on_midpoint"),
    OnThirdQuartile("on_third_quartile"),
    OnComplete("on_complete"),
    OnProgress("on_progress"),
    OnUseCustomClose("on_use_custom_close"),
    OnScheduled("on_scheduled"),
    OnNavigate("on_navigate"),
    OnExpand("on_expand"),
    OnCollapse("on_collapse"),
    OnLayoutChanged("on_layout_changed");


    @NotNull
    public static final jd3 Companion = new jd3();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String key;

    EventType(String str) {
        this.key = str;
    }

    @Nullable
    public static final EventType get(@Nullable String str) {
        Companion.getClass();
        return (EventType) x20.l(values(), str);
    }

    @Override // defpackage.ul5
    @NotNull
    public String getKey() {
        return this.key;
    }
}
