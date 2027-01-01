package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountReasonInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "content", "", "id", "", "<init>", "(Ljava/lang/String;I)V", "getContent", "()Ljava/lang/String;", "getId", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountReasonInfo extends BaseBean {

    @Nullable
    private final String content;
    private final int id;

    public /* synthetic */ DeleteAccountReasonInfo(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0 : i2);
    }

    public static /* synthetic */ DeleteAccountReasonInfo copy$default(DeleteAccountReasonInfo deleteAccountReasonInfo, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = deleteAccountReasonInfo.content;
        }
        if ((i3 & 2) != 0) {
            i2 = deleteAccountReasonInfo.id;
        }
        return deleteAccountReasonInfo.copy(str, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    public final DeleteAccountReasonInfo copy(@Nullable String content, int id) {
        return new DeleteAccountReasonInfo(content, id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountReasonInfo)) {
            return false;
        }
        DeleteAccountReasonInfo deleteAccountReasonInfo = (DeleteAccountReasonInfo) other;
        return Intrinsics.b(this.content, deleteAccountReasonInfo.content) && this.id == deleteAccountReasonInfo.id;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.content;
        return Integer.hashCode(this.id) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return k5c.h(this.id, "DeleteAccountReasonInfo(content=", this.content, ", id=", ")");
    }

    public DeleteAccountReasonInfo(@Nullable String str, int i2) {
        this.content = str;
        this.id = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeleteAccountReasonInfo() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }
}
