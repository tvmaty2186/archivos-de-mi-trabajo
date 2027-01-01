package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003Jª\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010?J\u0014\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0083\u0004J\n\u0010D\u001a\u00020\bHÖ\u0081\u0004J\n\u0010E\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010$R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u0013\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010$¨\u0006F"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PlayInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "PlayURL", "", "Duration", "Fps", "Encode", "Dpi", "", "Bitrate", "MultiBit", "MultiBitrate", "MultiDpi", "MultiMap", "", "Lcom/newleaf/app/android/victor/bean/PlayMapInfo;", "backupInfo", "Lcom/newleaf/app/android/victor/bean/BackupInfo;", "CurrentMapInfo", "StartPlayPostion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/util/List;Lcom/newleaf/app/android/victor/bean/BackupInfo;Lcom/newleaf/app/android/victor/bean/PlayMapInfo;I)V", "getPlayURL", "()Ljava/lang/String;", "getDuration", "getFps", "getEncode", "getDpi", "()I", "getBitrate", "getMultiBit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMultiBitrate", "getMultiDpi", "setMultiDpi", "(I)V", "getMultiMap", "()Ljava/util/List;", "getBackupInfo", "()Lcom/newleaf/app/android/victor/bean/BackupInfo;", "setBackupInfo", "(Lcom/newleaf/app/android/victor/bean/BackupInfo;)V", "getCurrentMapInfo", "()Lcom/newleaf/app/android/victor/bean/PlayMapInfo;", "setCurrentMapInfo", "(Lcom/newleaf/app/android/victor/bean/PlayMapInfo;)V", "getStartPlayPostion", "setStartPlayPostion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/util/List;Lcom/newleaf/app/android/victor/bean/BackupInfo;Lcom/newleaf/app/android/victor/bean/PlayMapInfo;I)Lcom/newleaf/app/android/victor/bean/PlayInfo;", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayInfo extends BaseBean {

    @Nullable
    private final String Bitrate;

    @Nullable
    private PlayMapInfo CurrentMapInfo;
    private final int Dpi;

    @Nullable
    private final String Duration;

    @Nullable
    private final String Encode;

    @Nullable
    private final String Fps;

    @Nullable
    private final Integer MultiBit;

    @Nullable
    private final String MultiBitrate;
    private int MultiDpi;

    @Nullable
    private final List<PlayMapInfo> MultiMap;

    @Nullable
    private final String PlayURL;
    private int StartPlayPostion;

    @Nullable
    private BackupInfo backupInfo;

    public /* synthetic */ PlayInfo(String str, String str2, String str3, String str4, int i2, String str5, Integer num, String str6, int i3, List list, BackupInfo backupInfo, PlayMapInfo playMapInfo, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i2, str5, num, str6, i3, list, (i5 & 1024) != 0 ? null : backupInfo, playMapInfo, (i5 & 4096) != 0 ? 0 : i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayInfo copy$default(PlayInfo playInfo, String str, String str2, String str3, String str4, int i2, String str5, Integer num, String str6, int i3, List list, BackupInfo backupInfo, PlayMapInfo playMapInfo, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = playInfo.PlayURL;
        }
        return playInfo.copy(str, (i5 & 2) != 0 ? playInfo.Duration : str2, (i5 & 4) != 0 ? playInfo.Fps : str3, (i5 & 8) != 0 ? playInfo.Encode : str4, (i5 & 16) != 0 ? playInfo.Dpi : i2, (i5 & 32) != 0 ? playInfo.Bitrate : str5, (i5 & 64) != 0 ? playInfo.MultiBit : num, (i5 & 128) != 0 ? playInfo.MultiBitrate : str6, (i5 & 256) != 0 ? playInfo.MultiDpi : i3, (i5 & 512) != 0 ? playInfo.MultiMap : list, (i5 & 1024) != 0 ? playInfo.backupInfo : backupInfo, (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? playInfo.CurrentMapInfo : playMapInfo, (i5 & 4096) != 0 ? playInfo.StartPlayPostion : i4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlayURL() {
        return this.PlayURL;
    }

    @Nullable
    public final List<PlayMapInfo> component10() {
        return this.MultiMap;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final BackupInfo getBackupInfo() {
        return this.backupInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PlayMapInfo getCurrentMapInfo() {
        return this.CurrentMapInfo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getStartPlayPostion() {
        return this.StartPlayPostion;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDuration() {
        return this.Duration;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFps() {
        return this.Fps;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEncode() {
        return this.Encode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDpi() {
        return this.Dpi;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBitrate() {
        return this.Bitrate;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMultiBit() {
        return this.MultiBit;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMultiBitrate() {
        return this.MultiBitrate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getMultiDpi() {
        return this.MultiDpi;
    }

    @NotNull
    public final PlayInfo copy(@Nullable String PlayURL, @Nullable String Duration, @Nullable String Fps, @Nullable String Encode, int Dpi, @Nullable String Bitrate, @Nullable Integer MultiBit, @Nullable String MultiBitrate, int MultiDpi, @Nullable List<PlayMapInfo> MultiMap, @Nullable BackupInfo backupInfo, @Nullable PlayMapInfo CurrentMapInfo, int StartPlayPostion) {
        return new PlayInfo(PlayURL, Duration, Fps, Encode, Dpi, Bitrate, MultiBit, MultiBitrate, MultiDpi, MultiMap, backupInfo, CurrentMapInfo, StartPlayPostion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayInfo)) {
            return false;
        }
        PlayInfo playInfo = (PlayInfo) other;
        return Intrinsics.b(this.PlayURL, playInfo.PlayURL) && Intrinsics.b(this.Duration, playInfo.Duration) && Intrinsics.b(this.Fps, playInfo.Fps) && Intrinsics.b(this.Encode, playInfo.Encode) && this.Dpi == playInfo.Dpi && Intrinsics.b(this.Bitrate, playInfo.Bitrate) && Intrinsics.b(this.MultiBit, playInfo.MultiBit) && Intrinsics.b(this.MultiBitrate, playInfo.MultiBitrate) && this.MultiDpi == playInfo.MultiDpi && Intrinsics.b(this.MultiMap, playInfo.MultiMap) && Intrinsics.b(this.backupInfo, playInfo.backupInfo) && Intrinsics.b(this.CurrentMapInfo, playInfo.CurrentMapInfo) && this.StartPlayPostion == playInfo.StartPlayPostion;
    }

    @Nullable
    public final BackupInfo getBackupInfo() {
        return this.backupInfo;
    }

    @Nullable
    public final String getBitrate() {
        return this.Bitrate;
    }

    @Nullable
    public final PlayMapInfo getCurrentMapInfo() {
        return this.CurrentMapInfo;
    }

    public final int getDpi() {
        return this.Dpi;
    }

    @Nullable
    public final String getDuration() {
        return this.Duration;
    }

    @Nullable
    public final String getEncode() {
        return this.Encode;
    }

    @Nullable
    public final String getFps() {
        return this.Fps;
    }

    @Nullable
    public final Integer getMultiBit() {
        return this.MultiBit;
    }

    @Nullable
    public final String getMultiBitrate() {
        return this.MultiBitrate;
    }

    public final int getMultiDpi() {
        return this.MultiDpi;
    }

    @Nullable
    public final List<PlayMapInfo> getMultiMap() {
        return this.MultiMap;
    }

    @Nullable
    public final String getPlayURL() {
        return this.PlayURL;
    }

    public final int getStartPlayPostion() {
        return this.StartPlayPostion;
    }

    public int hashCode() {
        String str = this.PlayURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.Duration;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Fps;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.Encode;
        int iD = ij6.d(this.Dpi, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.Bitrate;
        int iHashCode4 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.MultiBit;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.MultiBitrate;
        int iD2 = ij6.d(this.MultiDpi, (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        List<PlayMapInfo> list = this.MultiMap;
        int iHashCode6 = (iD2 + (list == null ? 0 : list.hashCode())) * 31;
        BackupInfo backupInfo = this.backupInfo;
        int iHashCode7 = (iHashCode6 + (backupInfo == null ? 0 : backupInfo.hashCode())) * 31;
        PlayMapInfo playMapInfo = this.CurrentMapInfo;
        return Integer.hashCode(this.StartPlayPostion) + ((iHashCode7 + (playMapInfo != null ? playMapInfo.hashCode() : 0)) * 31);
    }

    public final void setBackupInfo(@Nullable BackupInfo backupInfo) {
        this.backupInfo = backupInfo;
    }

    public final void setCurrentMapInfo(@Nullable PlayMapInfo playMapInfo) {
        this.CurrentMapInfo = playMapInfo;
    }

    public final void setMultiDpi(int i2) {
        this.MultiDpi = i2;
    }

    public final void setStartPlayPostion(int i2) {
        this.StartPlayPostion = i2;
    }

    @NotNull
    public String toString() {
        String str = this.PlayURL;
        String str2 = this.Duration;
        String str3 = this.Fps;
        String str4 = this.Encode;
        int i2 = this.Dpi;
        String str5 = this.Bitrate;
        Integer num = this.MultiBit;
        String str6 = this.MultiBitrate;
        int i3 = this.MultiDpi;
        List<PlayMapInfo> list = this.MultiMap;
        BackupInfo backupInfo = this.backupInfo;
        PlayMapInfo playMapInfo = this.CurrentMapInfo;
        int i4 = this.StartPlayPostion;
        StringBuilder sbO = dv9.o("PlayInfo(PlayURL=", str, ", Duration=", str2, ", Fps=");
        dv9.x(sbO, str3, ", Encode=", str4, ", Dpi=");
        y02.p(i2, ", Bitrate=", str5, ", MultiBit=", sbO);
        sbO.append(num);
        sbO.append(", MultiBitrate=");
        sbO.append(str6);
        sbO.append(", MultiDpi=");
        sbO.append(i3);
        sbO.append(", MultiMap=");
        sbO.append(list);
        sbO.append(", backupInfo=");
        sbO.append(backupInfo);
        sbO.append(", CurrentMapInfo=");
        sbO.append(playMapInfo);
        sbO.append(", StartPlayPostion=");
        return js1.k(sbO, ")", i4);
    }

    public PlayInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, @Nullable String str5, @Nullable Integer num, @Nullable String str6, int i3, @Nullable List<PlayMapInfo> list, @Nullable BackupInfo backupInfo, @Nullable PlayMapInfo playMapInfo, int i4) {
        this.PlayURL = str;
        this.Duration = str2;
        this.Fps = str3;
        this.Encode = str4;
        this.Dpi = i2;
        this.Bitrate = str5;
        this.MultiBit = num;
        this.MultiBitrate = str6;
        this.MultiDpi = i3;
        this.MultiMap = list;
        this.backupInfo = backupInfo;
        this.CurrentMapInfo = playMapInfo;
        this.StartPlayPostion = i4;
    }
}
