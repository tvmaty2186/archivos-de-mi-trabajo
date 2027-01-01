package com.newleaf.app.android.victor.marketing.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.bean.LotteryPopupFrequency;
import com.newleaf.app.android.victor.bean.LotteryTriggerBook;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010!\u001a\u00020\"J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0089\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00064"}, d2 = {"Lcom/newleaf/app/android/victor/marketing/bean/LotterySceneEntry;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "scene", "", "display_order", "config_id", "", "activity_url", "activity_id", "version", "md5", "trigger_timings", "", "trigger_books", "Lcom/newleaf/app/android/victor/bean/LotteryTriggerBook;", "frequency", "Lcom/newleaf/app/android/victor/marketing/bean/LotterySceneFrequency;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/marketing/bean/LotterySceneFrequency;)V", "getScene", "()I", "getDisplay_order", "getConfig_id", "()Ljava/lang/String;", "getActivity_url", "getActivity_id", "getVersion", "getMd5", "getTrigger_timings", "()Ljava/util/List;", "getTrigger_books", "getFrequency", "()Lcom/newleaf/app/android/victor/marketing/bean/LotterySceneFrequency;", "toPopupConfig", "Lcom/newleaf/app/android/victor/bean/LotteryPopupConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotterySceneEntry extends BaseBean {

    @Nullable
    private final String activity_id;

    @Nullable
    private final String activity_url;

    @Nullable
    private final String config_id;
    private final int display_order;

    @Nullable
    private final LotterySceneFrequency frequency;

    @Nullable
    private final String md5;
    private final int scene;

    @Nullable
    private final List<LotteryTriggerBook> trigger_books;

    @Nullable
    private final List<Integer> trigger_timings;

    @Nullable
    private final String version;

    public /* synthetic */ LotterySceneEntry(int i2, int i3, String str, String str2, String str3, String str4, String str5, List list, List list2, LotterySceneFrequency lotterySceneFrequency, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? null : str, (i4 & 8) != 0 ? null : str2, (i4 & 16) != 0 ? null : str3, (i4 & 32) != 0 ? null : str4, (i4 & 64) != 0 ? null : str5, (i4 & 128) != 0 ? null : list, (i4 & 256) != 0 ? null : list2, (i4 & 512) != 0 ? null : lotterySceneFrequency);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LotterySceneEntry copy$default(LotterySceneEntry lotterySceneEntry, int i2, int i3, String str, String str2, String str3, String str4, String str5, List list, List list2, LotterySceneFrequency lotterySceneFrequency, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = lotterySceneEntry.scene;
        }
        if ((i4 & 2) != 0) {
            i3 = lotterySceneEntry.display_order;
        }
        if ((i4 & 4) != 0) {
            str = lotterySceneEntry.config_id;
        }
        if ((i4 & 8) != 0) {
            str2 = lotterySceneEntry.activity_url;
        }
        if ((i4 & 16) != 0) {
            str3 = lotterySceneEntry.activity_id;
        }
        if ((i4 & 32) != 0) {
            str4 = lotterySceneEntry.version;
        }
        if ((i4 & 64) != 0) {
            str5 = lotterySceneEntry.md5;
        }
        if ((i4 & 128) != 0) {
            list = lotterySceneEntry.trigger_timings;
        }
        if ((i4 & 256) != 0) {
            list2 = lotterySceneEntry.trigger_books;
        }
        if ((i4 & 512) != 0) {
            lotterySceneFrequency = lotterySceneEntry.frequency;
        }
        List list3 = list2;
        LotterySceneFrequency lotterySceneFrequency2 = lotterySceneFrequency;
        String str6 = str5;
        List list4 = list;
        String str7 = str3;
        String str8 = str4;
        return lotterySceneEntry.copy(i2, i3, str, str2, str7, str8, str6, list4, list3, lotterySceneFrequency2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getScene() {
        return this.scene;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LotterySceneFrequency getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDisplay_order() {
        return this.display_order;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfig_id() {
        return this.config_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getActivity_url() {
        return this.activity_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    @Nullable
    public final List<Integer> component8() {
        return this.trigger_timings;
    }

    @Nullable
    public final List<LotteryTriggerBook> component9() {
        return this.trigger_books;
    }

    @NotNull
    public final LotterySceneEntry copy(int scene, int display_order, @Nullable String config_id, @Nullable String activity_url, @Nullable String activity_id, @Nullable String version, @Nullable String md5, @Nullable List<Integer> trigger_timings, @Nullable List<LotteryTriggerBook> trigger_books, @Nullable LotterySceneFrequency frequency) {
        return new LotterySceneEntry(scene, display_order, config_id, activity_url, activity_id, version, md5, trigger_timings, trigger_books, frequency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotterySceneEntry)) {
            return false;
        }
        LotterySceneEntry lotterySceneEntry = (LotterySceneEntry) other;
        return this.scene == lotterySceneEntry.scene && this.display_order == lotterySceneEntry.display_order && Intrinsics.b(this.config_id, lotterySceneEntry.config_id) && Intrinsics.b(this.activity_url, lotterySceneEntry.activity_url) && Intrinsics.b(this.activity_id, lotterySceneEntry.activity_id) && Intrinsics.b(this.version, lotterySceneEntry.version) && Intrinsics.b(this.md5, lotterySceneEntry.md5) && Intrinsics.b(this.trigger_timings, lotterySceneEntry.trigger_timings) && Intrinsics.b(this.trigger_books, lotterySceneEntry.trigger_books) && Intrinsics.b(this.frequency, lotterySceneEntry.frequency);
    }

    @Nullable
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    public final String getActivity_url() {
        return this.activity_url;
    }

    @Nullable
    public final String getConfig_id() {
        return this.config_id;
    }

    public final int getDisplay_order() {
        return this.display_order;
    }

    @Nullable
    public final LotterySceneFrequency getFrequency() {
        return this.frequency;
    }

    @Nullable
    public final String getMd5() {
        return this.md5;
    }

    public final int getScene() {
        return this.scene;
    }

    @Nullable
    public final List<LotteryTriggerBook> getTrigger_books() {
        return this.trigger_books;
    }

    @Nullable
    public final List<Integer> getTrigger_timings() {
        return this.trigger_timings;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iD = ij6.d(this.display_order, Integer.hashCode(this.scene) * 31, 31);
        String str = this.config_id;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.activity_url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.activity_id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.version;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.md5;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Integer> list = this.trigger_timings;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<LotteryTriggerBook> list2 = this.trigger_books;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LotterySceneFrequency lotterySceneFrequency = this.frequency;
        return iHashCode7 + (lotterySceneFrequency != null ? lotterySceneFrequency.hashCode() : 0);
    }

    @NotNull
    public final LotteryPopupConfig toPopupConfig() {
        String str = this.config_id;
        String str2 = this.activity_url;
        String str3 = this.activity_id;
        String str4 = this.version;
        String str5 = this.md5;
        List<Integer> list = this.trigger_timings;
        List<LotteryTriggerBook> list2 = this.trigger_books;
        LotterySceneFrequency lotterySceneFrequency = this.frequency;
        Integer daily_limit = lotterySceneFrequency != null ? lotterySceneFrequency.getDaily_limit() : null;
        LotterySceneFrequency lotterySceneFrequency2 = this.frequency;
        Integer interval_minutes = lotterySceneFrequency2 != null ? lotterySceneFrequency2.getInterval_minutes() : null;
        LotterySceneFrequency lotterySceneFrequency3 = this.frequency;
        return new LotteryPopupConfig(str, str2, str3, str4, str5, list, list2, new LotteryPopupFrequency(daily_limit, interval_minutes, lotterySceneFrequency3 != null ? lotterySceneFrequency3.getChapter_progress() : null));
    }

    @NotNull
    public String toString() {
        int i2 = this.scene;
        int i3 = this.display_order;
        String str = this.config_id;
        String str2 = this.activity_url;
        String str3 = this.activity_id;
        String str4 = this.version;
        String str5 = this.md5;
        List<Integer> list = this.trigger_timings;
        List<LotteryTriggerBook> list2 = this.trigger_books;
        LotterySceneFrequency lotterySceneFrequency = this.frequency;
        StringBuilder sbM = jl5.m(i2, i3, "LotterySceneEntry(scene=", ", display_order=", ", config_id=");
        dv9.x(sbM, str, ", activity_url=", str2, ", activity_id=");
        dv9.x(sbM, str3, ", version=", str4, ", md5=");
        js1.t(sbM, str5, ", trigger_timings=", list, ", trigger_books=");
        sbM.append(list2);
        sbM.append(", frequency=");
        sbM.append(lotterySceneFrequency);
        sbM.append(")");
        return sbM.toString();
    }

    public LotterySceneEntry(int i2, int i3, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable List<Integer> list, @Nullable List<LotteryTriggerBook> list2, @Nullable LotterySceneFrequency lotterySceneFrequency) {
        this.scene = i2;
        this.display_order = i3;
        this.config_id = str;
        this.activity_url = str2;
        this.activity_id = str3;
        this.version = str4;
        this.md5 = str5;
        this.trigger_timings = list;
        this.trigger_books = list2;
        this.frequency = lotterySceneFrequency;
    }

    public LotterySceneEntry() {
        this(0, 0, null, null, null, null, null, null, null, null, 1023, null);
    }
}
