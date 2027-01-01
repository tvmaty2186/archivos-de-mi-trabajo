package com.newleaf.app.android.victor.rewards.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/VideoAdData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bonus", "", "list", "", "Lcom/newleaf/app/android/victor/rewards/bean/VideoAdData$VideoAdInfo;", "<init>", "(ILjava/util/List;)V", "getBonus", "()I", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "VideoAdInfo", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VideoAdData extends BaseBean {
    private final int bonus;

    @Nullable
    private final List<VideoAdInfo> list;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003JY\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001d¨\u0006."}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/VideoAdData$VideoAdInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "times", "", "start_time", "interval", "event_id", "", "end_time", "bonus", "loadAd", "", "enable", "<init>", "(IIILjava/lang/String;IIZZ)V", "getTimes", "()I", "getStart_time", "getInterval", "getEvent_id", "()Ljava/lang/String;", "getEnd_time", "setEnd_time", "(I)V", "getBonus", "setBonus", "getLoadAd", "()Z", "setLoadAd", "(Z)V", "getEnable", "setEnable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VideoAdInfo extends BaseBean {
        private int bonus;
        private boolean enable;
        private int end_time;

        @NotNull
        private final String event_id;
        private final int interval;
        private boolean loadAd;
        private final int start_time;
        private final int times;

        public VideoAdInfo(int i2, int i3, int i4, @NotNull String str, int i5, int i6, boolean z, boolean z2) {
            str.getClass();
            this.times = i2;
            this.start_time = i3;
            this.interval = i4;
            this.event_id = str;
            this.end_time = i5;
            this.bonus = i6;
            this.loadAd = z;
            this.enable = z2;
        }

        public static /* synthetic */ VideoAdInfo copy$default(VideoAdInfo videoAdInfo, int i2, int i3, int i4, String str, int i5, int i6, boolean z, boolean z2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i2 = videoAdInfo.times;
            }
            if ((i7 & 2) != 0) {
                i3 = videoAdInfo.start_time;
            }
            if ((i7 & 4) != 0) {
                i4 = videoAdInfo.interval;
            }
            if ((i7 & 8) != 0) {
                str = videoAdInfo.event_id;
            }
            if ((i7 & 16) != 0) {
                i5 = videoAdInfo.end_time;
            }
            if ((i7 & 32) != 0) {
                i6 = videoAdInfo.bonus;
            }
            if ((i7 & 64) != 0) {
                z = videoAdInfo.loadAd;
            }
            if ((i7 & 128) != 0) {
                z2 = videoAdInfo.enable;
            }
            boolean z3 = z;
            boolean z4 = z2;
            int i8 = i5;
            int i9 = i6;
            return videoAdInfo.copy(i2, i3, i4, str, i8, i9, z3, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTimes() {
            return this.times;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStart_time() {
            return this.start_time;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEvent_id() {
            return this.event_id;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getEnd_time() {
            return this.end_time;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getLoadAd() {
            return this.loadAd;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getEnable() {
            return this.enable;
        }

        @NotNull
        public final VideoAdInfo copy(int times, int start_time, int interval, @NotNull String event_id, int end_time, int bonus, boolean loadAd, boolean enable) {
            event_id.getClass();
            return new VideoAdInfo(times, start_time, interval, event_id, end_time, bonus, loadAd, enable);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoAdInfo)) {
                return false;
            }
            VideoAdInfo videoAdInfo = (VideoAdInfo) other;
            return this.times == videoAdInfo.times && this.start_time == videoAdInfo.start_time && this.interval == videoAdInfo.interval && Intrinsics.b(this.event_id, videoAdInfo.event_id) && this.end_time == videoAdInfo.end_time && this.bonus == videoAdInfo.bonus && this.loadAd == videoAdInfo.loadAd && this.enable == videoAdInfo.enable;
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final int getEnd_time() {
            return this.end_time;
        }

        @NotNull
        public final String getEvent_id() {
            return this.event_id;
        }

        public final int getInterval() {
            return this.interval;
        }

        public final boolean getLoadAd() {
            return this.loadAd;
        }

        public final int getStart_time() {
            return this.start_time;
        }

        public final int getTimes() {
            return this.times;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enable) + qub.a(ij6.d(this.bonus, ij6.d(this.end_time, y02.d(ij6.d(this.interval, ij6.d(this.start_time, Integer.hashCode(this.times) * 31, 31), 31), 31, this.event_id), 31), 31), 31, this.loadAd);
        }

        public final void setBonus(int i2) {
            this.bonus = i2;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setEnd_time(int i2) {
            this.end_time = i2;
        }

        public final void setLoadAd(boolean z) {
            this.loadAd = z;
        }

        @NotNull
        public String toString() {
            int i2 = this.times;
            int i3 = this.start_time;
            int i4 = this.interval;
            String str = this.event_id;
            int i5 = this.end_time;
            int i6 = this.bonus;
            boolean z = this.loadAd;
            boolean z2 = this.enable;
            StringBuilder sbM = jl5.m(i2, i3, "VideoAdInfo(times=", ", start_time=", ", interval=");
            y02.p(i4, ", event_id=", str, ", end_time=", sbM);
            dv9.r(i5, i6, ", bonus=", ", loadAd=", sbM);
            sbM.append(z);
            sbM.append(", enable=");
            sbM.append(z2);
            sbM.append(")");
            return sbM.toString();
        }
    }

    public VideoAdData(int i2, @Nullable List<VideoAdInfo> list) {
        this.bonus = i2;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoAdData copy$default(VideoAdData videoAdData, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = videoAdData.bonus;
        }
        if ((i3 & 2) != 0) {
            list = videoAdData.list;
        }
        return videoAdData.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    public final List<VideoAdInfo> component2() {
        return this.list;
    }

    @NotNull
    public final VideoAdData copy(int bonus, @Nullable List<VideoAdInfo> list) {
        return new VideoAdData(bonus, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoAdData)) {
            return false;
        }
        VideoAdData videoAdData = (VideoAdData) other;
        return this.bonus == videoAdData.bonus && Intrinsics.b(this.list, videoAdData.list);
    }

    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    public final List<VideoAdInfo> getList() {
        return this.list;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.bonus) * 31;
        List<VideoAdInfo> list = this.list;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "VideoAdData(bonus=" + this.bonus + ", list=" + this.list + ")";
    }
}
