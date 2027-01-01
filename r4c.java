package defpackage;

import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.EventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class r4c {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.OnImpression.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventType.OnBillableImpression.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EventType.OnClick.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EventType.OnMute.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EventType.OnUnMute.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EventType.OnPause.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EventType.OnResume.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[EventType.OnSkip.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[EventType.OnClose.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[EventType.OnStart.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[EventType.OnFirstQuartile.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[EventType.OnMidpoint.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[EventType.OnThirdQuartile.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[EventType.OnComplete.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[EventType.OnProgress.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[EventType.OnUseCustomClose.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[EventType.OnScheduled.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[EventType.OnNavigate.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[EventType.OnExpand.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[EventType.OnCollapse.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[EventType.OnClickResolved.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[EventType.OnLayoutChanged.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        a = iArr;
        int[] iArr2 = new int[EventTaskType.values().length];
        try {
            iArr2[EventTaskType.Track.ordinal()] = 1;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr2[EventTaskType.Open.ordinal()] = 2;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr2[EventTaskType.NotifyOpen.ordinal()] = 3;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr2[EventTaskType.Skip.ordinal()] = 4;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr2[EventTaskType.Close.ordinal()] = 5;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr2[EventTaskType.Mute.ordinal()] = 6;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr2[EventTaskType.UnMute.ordinal()] = 7;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr2[EventTaskType.Repeat.ordinal()] = 8;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr2[EventTaskType.Show.ordinal()] = 9;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr2[EventTaskType.Hide.ordinal()] = 10;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr2[EventTaskType.Progress.ordinal()] = 11;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr2[EventTaskType.Schedule.ordinal()] = 12;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr2[EventTaskType.Start.ordinal()] = 13;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr2[EventTaskType.LockVisibility.ordinal()] = 14;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr2[EventTaskType.UnlockVisibility.ordinal()] = 15;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr2[EventTaskType.SimulateClick.ordinal()] = 16;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr2[EventTaskType.OpenPrivacySheet.ordinal()] = 17;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr2[EventTaskType.ToggleStateGroups.ordinal()] = 18;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr2[EventTaskType.Expand.ordinal()] = 19;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr2[EventTaskType.Collapse.ordinal()] = 20;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr2[EventTaskType.RequestPermission.ordinal()] = 21;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr2[EventTaskType.ReportClick.ordinal()] = 22;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr2[EventTaskType.Play.ordinal()] = 23;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr2[EventTaskType.Pause.ordinal()] = 24;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr2[EventTaskType.ChangeLayout.ordinal()] = 25;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr2[EventTaskType.ChangeActivity.ordinal()] = 26;
        } catch (NoSuchFieldError unused48) {
        }
        b = iArr2;
    }
}
