package com.newleaf.app.android.victor.rewards.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/EmailVerifyCodeResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "add_bonus", "", "email", "", "<init>", "(ILjava/lang/String;)V", "getAdd_bonus", "()I", "getEmail", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EmailVerifyCodeResp extends BaseBean {
    private final int add_bonus;

    @Nullable
    private final String email;

    public EmailVerifyCodeResp(int i2, @Nullable String str) {
        this.add_bonus = i2;
        this.email = str;
    }

    public static /* synthetic */ EmailVerifyCodeResp copy$default(EmailVerifyCodeResp emailVerifyCodeResp, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = emailVerifyCodeResp.add_bonus;
        }
        if ((i3 & 2) != 0) {
            str = emailVerifyCodeResp.email;
        }
        return emailVerifyCodeResp.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdd_bonus() {
        return this.add_bonus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final EmailVerifyCodeResp copy(int add_bonus, @Nullable String email) {
        return new EmailVerifyCodeResp(add_bonus, email);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailVerifyCodeResp)) {
            return false;
        }
        EmailVerifyCodeResp emailVerifyCodeResp = (EmailVerifyCodeResp) other;
        return this.add_bonus == emailVerifyCodeResp.add_bonus && Intrinsics.b(this.email, emailVerifyCodeResp.email);
    }

    public final int getAdd_bonus() {
        return this.add_bonus;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.add_bonus) * 31;
        String str = this.email;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EmailVerifyCodeResp(add_bonus=" + this.add_bonus + ", email=" + this.email + ")";
    }
}
