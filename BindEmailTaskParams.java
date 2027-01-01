package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/BindEmailTaskParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "hasEmailSend", "", "email", "", "scene", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getHasEmailSend", "()Z", "getEmail", "()Ljava/lang/String;", "getScene", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BindEmailTaskParams extends BaseBean {

    @Nullable
    private final String email;
    private final boolean hasEmailSend;

    @NotNull
    private final String scene;

    public BindEmailTaskParams(boolean z, @Nullable String str, @NotNull String str2) {
        str2.getClass();
        this.hasEmailSend = z;
        this.email = str;
        this.scene = str2;
    }

    public static /* synthetic */ BindEmailTaskParams copy$default(BindEmailTaskParams bindEmailTaskParams, boolean z, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = bindEmailTaskParams.hasEmailSend;
        }
        if ((i2 & 2) != 0) {
            str = bindEmailTaskParams.email;
        }
        if ((i2 & 4) != 0) {
            str2 = bindEmailTaskParams.scene;
        }
        return bindEmailTaskParams.copy(z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasEmailSend() {
        return this.hasEmailSend;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    @NotNull
    public final BindEmailTaskParams copy(boolean hasEmailSend, @Nullable String email, @NotNull String scene) {
        scene.getClass();
        return new BindEmailTaskParams(hasEmailSend, email, scene);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindEmailTaskParams)) {
            return false;
        }
        BindEmailTaskParams bindEmailTaskParams = (BindEmailTaskParams) other;
        return this.hasEmailSend == bindEmailTaskParams.hasEmailSend && Intrinsics.b(this.email, bindEmailTaskParams.email) && Intrinsics.b(this.scene, bindEmailTaskParams.scene);
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public final boolean getHasEmailSend() {
        return this.hasEmailSend;
    }

    @NotNull
    public final String getScene() {
        return this.scene;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.hasEmailSend) * 31;
        String str = this.email;
        return this.scene.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        boolean z = this.hasEmailSend;
        String str = this.email;
        String str2 = this.scene;
        StringBuilder sb = new StringBuilder("BindEmailTaskParams(hasEmailSend=");
        sb.append(z);
        sb.append(", email=");
        sb.append(str);
        sb.append(", scene=");
        return dv9.l(sb, str2, ")");
    }
}
