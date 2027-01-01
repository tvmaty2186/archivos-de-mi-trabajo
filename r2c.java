package defpackage;

import io.bidmachine.rendering.model.EventTaskType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class r2c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EventTaskType.values().length];
        try {
            iArr[EventTaskType.Track.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EventTaskType.Open.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EventTaskType.NotifyOpen.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EventTaskType.Skip.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EventTaskType.Close.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EventTaskType.Mute.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EventTaskType.UnMute.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[EventTaskType.Repeat.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[EventTaskType.Show.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[EventTaskType.Hide.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[EventTaskType.Progress.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[EventTaskType.Schedule.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[EventTaskType.Start.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[EventTaskType.LockVisibility.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[EventTaskType.UnlockVisibility.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[EventTaskType.SimulateClick.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[EventTaskType.OpenPrivacySheet.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[EventTaskType.ToggleStateGroups.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[EventTaskType.Expand.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[EventTaskType.Collapse.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[EventTaskType.ReportClick.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[EventTaskType.Play.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[EventTaskType.Pause.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[EventTaskType.ChangeLayout.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[EventTaskType.ChangeActivity.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[EventTaskType.RequestPermission.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        a = iArr;
    }
}
