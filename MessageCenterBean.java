package com.newleaf.app.android.victor.profile.message.common;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0002\u001a\u00020\fJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/profile/message/common/MessageCenterBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isFinished", "", "list", "", "Lcom/newleaf/app/android/victor/profile/message/common/MessageInfo;", "<init>", "(ILjava/util/List;)V", "()I", "getList", "()Ljava/util/List;", "", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MessageCenterBean extends BaseBean {

    @SerializedName("is_finished")
    private final int isFinished;

    @Nullable
    private final List<MessageInfo> list;

    public /* synthetic */ MessageCenterBean(int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessageCenterBean copy$default(MessageCenterBean messageCenterBean, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = messageCenterBean.isFinished;
        }
        if ((i3 & 2) != 0) {
            list = messageCenterBean.list;
        }
        return messageCenterBean.copy(i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    @Nullable
    public final List<MessageInfo> component2() {
        return this.list;
    }

    @NotNull
    public final MessageCenterBean copy(int isFinished, @Nullable List<MessageInfo> list) {
        return new MessageCenterBean(isFinished, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageCenterBean)) {
            return false;
        }
        MessageCenterBean messageCenterBean = (MessageCenterBean) other;
        return this.isFinished == messageCenterBean.isFinished && Intrinsics.b(this.list, messageCenterBean.list);
    }

    @Nullable
    public final List<MessageInfo> getList() {
        return this.list;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isFinished) * 31;
        List<MessageInfo> list = this.list;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    /* JADX INFO: renamed from: isFinished, reason: collision with other method in class */
    public final boolean m495isFinished() {
        return this.isFinished == 1;
    }

    @NotNull
    public String toString() {
        return "MessageCenterBean(isFinished=" + this.isFinished + ", list=" + this.list + ")";
    }

    public final int isFinished() {
        return this.isFinished;
    }

    public MessageCenterBean(int i2, @Nullable List<MessageInfo> list) {
        this.isFinished = i2;
        this.list = list;
    }
}
