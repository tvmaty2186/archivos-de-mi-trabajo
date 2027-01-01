package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qub;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b1\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010;\u001a\u00020\u000eHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010.J\u0084\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010?J\u0014\u0010@\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0083\u0004J\n\u0010C\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010D\u001a\u00020\u0007HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010*\"\u0004\b+\u0010,R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b2\u0010.\"\u0004\b3\u00100¨\u0006E"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PayPromotionItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "report_channel", "", "vip_type", "", "type", "", "discount_rate", "", "discount_nums", "discount_text", "countdown_des", "is_countdown_enabled", "", "start_time", "", "end_time", "<init>", "(ILjava/util/List;Ljava/lang/String;FILjava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)V", "getReport_channel", "()I", "setReport_channel", "(I)V", "getVip_type", "()Ljava/util/List;", "setVip_type", "(Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getDiscount_rate", "()F", "setDiscount_rate", "(F)V", "getDiscount_nums", "setDiscount_nums", "getDiscount_text", "setDiscount_text", "getCountdown_des", "setCountdown_des", "()Z", "set_countdown_enabled", "(Z)V", "getStart_time", "()Ljava/lang/Long;", "setStart_time", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getEnd_time", "setEnd_time", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ILjava/util/List;Ljava/lang/String;FILjava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/newleaf/app/android/victor/bean/PayPromotionItem;", "equals", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayPromotionItem extends BaseBean {

    @Nullable
    private String countdown_des;
    private int discount_nums;
    private float discount_rate;

    @Nullable
    private String discount_text;

    @Nullable
    private Long end_time;
    private boolean is_countdown_enabled;
    private int report_channel;

    @Nullable
    private Long start_time;

    @Nullable
    private String type;

    @Nullable
    private List<Integer> vip_type;

    public /* synthetic */ PayPromotionItem(int i2, List list, String str, float f, int i3, String str2, String str3, boolean z, Long l, Long l2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? null : list, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? 0.0f : f, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? "" : str2, (i4 & 64) != 0 ? "" : str3, (i4 & 128) != 0 ? false : z, (i4 & 256) != 0 ? null : l, (i4 & 512) != 0 ? null : l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayPromotionItem copy$default(PayPromotionItem payPromotionItem, int i2, List list, String str, float f, int i3, String str2, String str3, boolean z, Long l, Long l2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = payPromotionItem.report_channel;
        }
        if ((i4 & 2) != 0) {
            list = payPromotionItem.vip_type;
        }
        if ((i4 & 4) != 0) {
            str = payPromotionItem.type;
        }
        if ((i4 & 8) != 0) {
            f = payPromotionItem.discount_rate;
        }
        if ((i4 & 16) != 0) {
            i3 = payPromotionItem.discount_nums;
        }
        if ((i4 & 32) != 0) {
            str2 = payPromotionItem.discount_text;
        }
        if ((i4 & 64) != 0) {
            str3 = payPromotionItem.countdown_des;
        }
        if ((i4 & 128) != 0) {
            z = payPromotionItem.is_countdown_enabled;
        }
        if ((i4 & 256) != 0) {
            l = payPromotionItem.start_time;
        }
        if ((i4 & 512) != 0) {
            l2 = payPromotionItem.end_time;
        }
        Long l3 = l;
        Long l4 = l2;
        String str4 = str3;
        boolean z2 = z;
        int i5 = i3;
        String str5 = str2;
        return payPromotionItem.copy(i2, list, str, f, i5, str5, str4, z2, l3, l4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getReport_channel() {
        return this.report_channel;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getEnd_time() {
        return this.end_time;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.vip_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getDiscount_rate() {
        return this.discount_rate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDiscount_nums() {
        return this.discount_nums;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDiscount_text() {
        return this.discount_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountdown_des() {
        return this.countdown_des;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIs_countdown_enabled() {
        return this.is_countdown_enabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getStart_time() {
        return this.start_time;
    }

    @NotNull
    public final PayPromotionItem copy(int report_channel, @Nullable List<Integer> vip_type, @Nullable String type, float discount_rate, int discount_nums, @Nullable String discount_text, @Nullable String countdown_des, boolean is_countdown_enabled, @Nullable Long start_time, @Nullable Long end_time) {
        return new PayPromotionItem(report_channel, vip_type, type, discount_rate, discount_nums, discount_text, countdown_des, is_countdown_enabled, start_time, end_time);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayPromotionItem)) {
            return false;
        }
        PayPromotionItem payPromotionItem = (PayPromotionItem) other;
        return this.report_channel == payPromotionItem.report_channel && Intrinsics.b(this.vip_type, payPromotionItem.vip_type) && Intrinsics.b(this.type, payPromotionItem.type) && Float.compare(this.discount_rate, payPromotionItem.discount_rate) == 0 && this.discount_nums == payPromotionItem.discount_nums && Intrinsics.b(this.discount_text, payPromotionItem.discount_text) && Intrinsics.b(this.countdown_des, payPromotionItem.countdown_des) && this.is_countdown_enabled == payPromotionItem.is_countdown_enabled && Intrinsics.b(this.start_time, payPromotionItem.start_time) && Intrinsics.b(this.end_time, payPromotionItem.end_time);
    }

    @Nullable
    public final String getCountdown_des() {
        return this.countdown_des;
    }

    public final int getDiscount_nums() {
        return this.discount_nums;
    }

    public final float getDiscount_rate() {
        return this.discount_rate;
    }

    @Nullable
    public final String getDiscount_text() {
        return this.discount_text;
    }

    @Nullable
    public final Long getEnd_time() {
        return this.end_time;
    }

    public final int getReport_channel() {
        return this.report_channel;
    }

    @Nullable
    public final Long getStart_time() {
        return this.start_time;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final List<Integer> getVip_type() {
        return this.vip_type;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.report_channel) * 31;
        List<Integer> list = this.vip_type;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.type;
        int iD = ij6.d(this.discount_nums, js1.a(this.discount_rate, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.discount_text;
        int iHashCode3 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countdown_des;
        int iA = qub.a((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.is_countdown_enabled);
        Long l = this.start_time;
        int iHashCode4 = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.end_time;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final boolean is_countdown_enabled() {
        return this.is_countdown_enabled;
    }

    public final void setCountdown_des(@Nullable String str) {
        this.countdown_des = str;
    }

    public final void setDiscount_nums(int i2) {
        this.discount_nums = i2;
    }

    public final void setDiscount_rate(float f) {
        this.discount_rate = f;
    }

    public final void setDiscount_text(@Nullable String str) {
        this.discount_text = str;
    }

    public final void setEnd_time(@Nullable Long l) {
        this.end_time = l;
    }

    public final void setReport_channel(int i2) {
        this.report_channel = i2;
    }

    public final void setStart_time(@Nullable Long l) {
        this.start_time = l;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setVip_type(@Nullable List<Integer> list) {
        this.vip_type = list;
    }

    public final void set_countdown_enabled(boolean z) {
        this.is_countdown_enabled = z;
    }

    @NotNull
    public String toString() {
        int i2 = this.report_channel;
        List<Integer> list = this.vip_type;
        String str = this.type;
        float f = this.discount_rate;
        int i3 = this.discount_nums;
        String str2 = this.discount_text;
        String str3 = this.countdown_des;
        boolean z = this.is_countdown_enabled;
        Long l = this.start_time;
        Long l2 = this.end_time;
        StringBuilder sb = new StringBuilder("PayPromotionItem(report_channel=");
        sb.append(i2);
        sb.append(", vip_type=");
        sb.append(list);
        sb.append(", type=");
        sb.append(str);
        sb.append(", discount_rate=");
        sb.append(f);
        sb.append(", discount_nums=");
        y02.p(i3, ", discount_text=", str2, ", countdown_des=", sb);
        dv9.y(sb, str3, ", is_countdown_enabled=", z, ", start_time=");
        sb.append(l);
        sb.append(", end_time=");
        sb.append(l2);
        sb.append(")");
        return sb.toString();
    }

    public PayPromotionItem(int i2, @Nullable List<Integer> list, @Nullable String str, float f, int i3, @Nullable String str2, @Nullable String str3, boolean z, @Nullable Long l, @Nullable Long l2) {
        this.report_channel = i2;
        this.vip_type = list;
        this.type = str;
        this.discount_rate = f;
        this.discount_nums = i3;
        this.discount_text = str2;
        this.countdown_des = str3;
        this.is_countdown_enabled = z;
        this.start_time = l;
        this.end_time = l2;
    }

    public PayPromotionItem() {
        this(0, null, null, 0.0f, 0, null, null, false, null, null, 1023, null);
    }
}
