package com.newleaf.app.android.victor.player.ad;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/VideoCardDeliveryRules;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_scope", "", "book_id", "", "book_source", "episode_no", "", "trigger_timing", "paid_start", "frequency", "<init>", "(ILjava/lang/String;ILjava/util/List;III)V", "getBook_scope", "()I", "getBook_id", "()Ljava/lang/String;", "getBook_source", "getEpisode_no", "()Ljava/util/List;", "getTrigger_timing", "getPaid_start", "getFrequency", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VideoCardDeliveryRules extends BaseBean {

    @Nullable
    private final String book_id;
    private final int book_scope;
    private final int book_source;

    @Nullable
    private final List<Integer> episode_no;
    private final int frequency;
    private final int paid_start;
    private final int trigger_timing;

    public /* synthetic */ VideoCardDeliveryRules(int i2, String str, int i3, List list, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i2, (i7 & 2) != 0 ? null : str, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? null : list, (i7 & 16) != 0 ? 0 : i4, (i7 & 32) != 0 ? 0 : i5, (i7 & 64) != 0 ? 0 : i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoCardDeliveryRules copy$default(VideoCardDeliveryRules videoCardDeliveryRules, int i2, String str, int i3, List list, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = videoCardDeliveryRules.book_scope;
        }
        if ((i7 & 2) != 0) {
            str = videoCardDeliveryRules.book_id;
        }
        if ((i7 & 4) != 0) {
            i3 = videoCardDeliveryRules.book_source;
        }
        if ((i7 & 8) != 0) {
            list = videoCardDeliveryRules.episode_no;
        }
        if ((i7 & 16) != 0) {
            i4 = videoCardDeliveryRules.trigger_timing;
        }
        if ((i7 & 32) != 0) {
            i5 = videoCardDeliveryRules.paid_start;
        }
        if ((i7 & 64) != 0) {
            i6 = videoCardDeliveryRules.frequency;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = i4;
        int i11 = i3;
        return videoCardDeliveryRules.copy(i2, str, i11, list, i10, i8, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBook_scope() {
        return this.book_scope;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBook_source() {
        return this.book_source;
    }

    @Nullable
    public final List<Integer> component4() {
        return this.episode_no;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTrigger_timing() {
        return this.trigger_timing;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPaid_start() {
        return this.paid_start;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final VideoCardDeliveryRules copy(int book_scope, @Nullable String book_id, int book_source, @Nullable List<Integer> episode_no, int trigger_timing, int paid_start, int frequency) {
        return new VideoCardDeliveryRules(book_scope, book_id, book_source, episode_no, trigger_timing, paid_start, frequency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoCardDeliveryRules)) {
            return false;
        }
        VideoCardDeliveryRules videoCardDeliveryRules = (VideoCardDeliveryRules) other;
        return this.book_scope == videoCardDeliveryRules.book_scope && Intrinsics.b(this.book_id, videoCardDeliveryRules.book_id) && this.book_source == videoCardDeliveryRules.book_source && Intrinsics.b(this.episode_no, videoCardDeliveryRules.episode_no) && this.trigger_timing == videoCardDeliveryRules.trigger_timing && this.paid_start == videoCardDeliveryRules.paid_start && this.frequency == videoCardDeliveryRules.frequency;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getBook_scope() {
        return this.book_scope;
    }

    public final int getBook_source() {
        return this.book_source;
    }

    @Nullable
    public final List<Integer> getEpisode_no() {
        return this.episode_no;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final int getPaid_start() {
        return this.paid_start;
    }

    public final int getTrigger_timing() {
        return this.trigger_timing;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.book_scope) * 31;
        String str = this.book_id;
        int iD = ij6.d(this.book_source, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        List<Integer> list = this.episode_no;
        return Integer.hashCode(this.frequency) + ij6.d(this.paid_start, ij6.d(this.trigger_timing, (iD + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.book_scope;
        String str = this.book_id;
        int i3 = this.book_source;
        List<Integer> list = this.episode_no;
        int i4 = this.trigger_timing;
        int i5 = this.paid_start;
        int i6 = this.frequency;
        StringBuilder sbN = dv9.n(i2, "VideoCardDeliveryRules(book_scope=", ", book_id=", str, ", book_source=");
        sbN.append(i3);
        sbN.append(", episode_no=");
        sbN.append(list);
        sbN.append(", trigger_timing=");
        dv9.r(i4, i5, ", paid_start=", ", frequency=", sbN);
        return js1.k(sbN, ")", i6);
    }

    public VideoCardDeliveryRules(int i2, @Nullable String str, int i3, @Nullable List<Integer> list, int i4, int i5, int i6) {
        this.book_scope = i2;
        this.book_id = str;
        this.book_source = i3;
        this.episode_no = list;
        this.trigger_timing = i4;
        this.paid_start = i5;
        this.frequency = i6;
    }

    public VideoCardDeliveryRules() {
        this(0, null, 0, null, 0, 0, 0, 127, null);
    }
}
