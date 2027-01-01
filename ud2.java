package defpackage;

import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountNoticeInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ud2 {
    public final DeleteAccountNoticeInfo a;

    public ud2(DeleteAccountNoticeInfo deleteAccountNoticeInfo) {
        deleteAccountNoticeInfo.getClass();
        this.a = deleteAccountNoticeInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ud2) && Intrinsics.b(this.a, ((ud2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DeleteAccountConfirmInfoItemV2(noticeInfo=" + this.a + ")";
    }
}
