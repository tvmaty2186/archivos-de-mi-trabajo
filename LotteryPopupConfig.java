package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ju\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\nHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/bean/LotteryPopupConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "config_id", "", "activity_url", "activity_id", "version", "md5", "trigger_timings", "", "", "trigger_books", "Lcom/newleaf/app/android/victor/bean/LotteryTriggerBook;", "frequency", "Lcom/newleaf/app/android/victor/bean/LotteryPopupFrequency;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/LotteryPopupFrequency;)V", "getConfig_id", "()Ljava/lang/String;", "getActivity_url", "getActivity_id", "getVersion", "getMd5", "getTrigger_timings", "()Ljava/util/List;", "getTrigger_books", "getFrequency", "()Lcom/newleaf/app/android/victor/bean/LotteryPopupFrequency;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotteryPopupConfig extends BaseBean {

    @Nullable
    private final String activity_id;

    @Nullable
    private final String activity_url;

    @Nullable
    private final String config_id;

    @Nullable
    private final LotteryPopupFrequency frequency;

    @Nullable
    private final String md5;

    @Nullable
    private final List<LotteryTriggerBook> trigger_books;

    @Nullable
    private final List<Integer> trigger_timings;

    @Nullable
    private final String version;

    public /* synthetic */ LotteryPopupConfig(String str, String str2, String str3, String str4, String str5, List list, List list2, LotteryPopupFrequency lotteryPopupFrequency, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : list2, (i2 & 128) != 0 ? null : lotteryPopupFrequency);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LotteryPopupConfig copy$default(LotteryPopupConfig lotteryPopupConfig, String str, String str2, String str3, String str4, String str5, List list, List list2, LotteryPopupFrequency lotteryPopupFrequency, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = lotteryPopupConfig.config_id;
        }
        if ((i2 & 2) != 0) {
            str2 = lotteryPopupConfig.activity_url;
        }
        if ((i2 & 4) != 0) {
            str3 = lotteryPopupConfig.activity_id;
        }
        if ((i2 & 8) != 0) {
            str4 = lotteryPopupConfig.version;
        }
        if ((i2 & 16) != 0) {
            str5 = lotteryPopupConfig.md5;
        }
        if ((i2 & 32) != 0) {
            list = lotteryPopupConfig.trigger_timings;
        }
        if ((i2 & 64) != 0) {
            list2 = lotteryPopupConfig.trigger_books;
        }
        if ((i2 & 128) != 0) {
            lotteryPopupFrequency = lotteryPopupConfig.frequency;
        }
        List list3 = list2;
        LotteryPopupFrequency lotteryPopupFrequency2 = lotteryPopupFrequency;
        String str6 = str5;
        List list4 = list;
        return lotteryPopupConfig.copy(str, str2, str3, str4, str6, list4, list3, lotteryPopupFrequency2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfig_id() {
        return this.config_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActivity_url() {
        return this.activity_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    @Nullable
    public final List<Integer> component6() {
        return this.trigger_timings;
    }

    @Nullable
    public final List<LotteryTriggerBook> component7() {
        return this.trigger_books;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LotteryPopupFrequency getFrequency() {
        return this.frequency;
    }

    @NotNull
    public final LotteryPopupConfig copy(@Nullable String config_id, @Nullable String activity_url, @Nullable String activity_id, @Nullable String version, @Nullable String md5, @Nullable List<Integer> trigger_timings, @Nullable List<LotteryTriggerBook> trigger_books, @Nullable LotteryPopupFrequency frequency) {
        return new LotteryPopupConfig(config_id, activity_url, activity_id, version, md5, trigger_timings, trigger_books, frequency);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotteryPopupConfig)) {
            return false;
        }
        LotteryPopupConfig lotteryPopupConfig = (LotteryPopupConfig) other;
        return Intrinsics.b(this.config_id, lotteryPopupConfig.config_id) && Intrinsics.b(this.activity_url, lotteryPopupConfig.activity_url) && Intrinsics.b(this.activity_id, lotteryPopupConfig.activity_id) && Intrinsics.b(this.version, lotteryPopupConfig.version) && Intrinsics.b(this.md5, lotteryPopupConfig.md5) && Intrinsics.b(this.trigger_timings, lotteryPopupConfig.trigger_timings) && Intrinsics.b(this.trigger_books, lotteryPopupConfig.trigger_books) && Intrinsics.b(this.frequency, lotteryPopupConfig.frequency);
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

    @Nullable
    public final LotteryPopupFrequency getFrequency() {
        return this.frequency;
    }

    @Nullable
    public final String getMd5() {
        return this.md5;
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
        String str = this.config_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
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
        LotteryPopupFrequency lotteryPopupFrequency = this.frequency;
        return iHashCode7 + (lotteryPopupFrequency != null ? lotteryPopupFrequency.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.config_id;
        String str2 = this.activity_url;
        String str3 = this.activity_id;
        String str4 = this.version;
        String str5 = this.md5;
        List<Integer> list = this.trigger_timings;
        List<LotteryTriggerBook> list2 = this.trigger_books;
        LotteryPopupFrequency lotteryPopupFrequency = this.frequency;
        StringBuilder sbO = dv9.o("LotteryPopupConfig(config_id=", str, ", activity_url=", str2, ", activity_id=");
        dv9.x(sbO, str3, ", version=", str4, ", md5=");
        js1.t(sbO, str5, ", trigger_timings=", list, ", trigger_books=");
        sbO.append(list2);
        sbO.append(", frequency=");
        sbO.append(lotteryPopupFrequency);
        sbO.append(")");
        return sbO.toString();
    }

    public LotteryPopupConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable List<Integer> list, @Nullable List<LotteryTriggerBook> list2, @Nullable LotteryPopupFrequency lotteryPopupFrequency) {
        this.config_id = str;
        this.activity_url = str2;
        this.activity_id = str3;
        this.version = str4;
        this.md5 = str5;
        this.trigger_timings = list;
        this.trigger_books = list2;
        this.frequency = lotteryPopupFrequency;
    }

    public LotteryPopupConfig() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
