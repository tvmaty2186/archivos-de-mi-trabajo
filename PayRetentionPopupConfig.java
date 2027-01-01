package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PayRetentionPopupConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "daily_limit", "", "comments", "", "Lcom/newleaf/app/android/victor/bean/PayRetentionComment;", "<init>", "(ILjava/util/List;)V", "getDaily_limit", "()I", "setDaily_limit", "(I)V", "getComments", "()Ljava/util/List;", "setComments", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayRetentionPopupConfig extends BaseBean {

    @Nullable
    private List<PayRetentionComment> comments;
    private int daily_limit;

    public /* synthetic */ PayRetentionPopupConfig(int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayRetentionPopupConfig copy$default(PayRetentionPopupConfig payRetentionPopupConfig, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = payRetentionPopupConfig.daily_limit;
        }
        if ((i3 & 2) != 0) {
            list = payRetentionPopupConfig.comments;
        }
        return payRetentionPopupConfig.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDaily_limit() {
        return this.daily_limit;
    }

    @Nullable
    public final List<PayRetentionComment> component2() {
        return this.comments;
    }

    @NotNull
    public final PayRetentionPopupConfig copy(int daily_limit, @Nullable List<PayRetentionComment> comments) {
        return new PayRetentionPopupConfig(daily_limit, comments);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayRetentionPopupConfig)) {
            return false;
        }
        PayRetentionPopupConfig payRetentionPopupConfig = (PayRetentionPopupConfig) other;
        return this.daily_limit == payRetentionPopupConfig.daily_limit && Intrinsics.b(this.comments, payRetentionPopupConfig.comments);
    }

    @Nullable
    public final List<PayRetentionComment> getComments() {
        return this.comments;
    }

    public final int getDaily_limit() {
        return this.daily_limit;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.daily_limit) * 31;
        List<PayRetentionComment> list = this.comments;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setComments(@Nullable List<PayRetentionComment> list) {
        this.comments = list;
    }

    public final void setDaily_limit(int i2) {
        this.daily_limit = i2;
    }

    @NotNull
    public String toString() {
        return "PayRetentionPopupConfig(daily_limit=" + this.daily_limit + ", comments=" + this.comments + ")";
    }

    public PayRetentionPopupConfig(int i2, @Nullable List<PayRetentionComment> list) {
        this.daily_limit = i2;
        this.comments = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PayRetentionPopupConfig() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }
}
