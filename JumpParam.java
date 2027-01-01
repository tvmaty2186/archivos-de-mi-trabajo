package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/JumpParam;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "url", "", "url_title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getUrl_title", "setUrl_title", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JumpParam extends BaseBean {

    @NotNull
    private String url;

    @NotNull
    private String url_title;

    public JumpParam(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.url = str;
        this.url_title = str2;
    }

    public static /* synthetic */ JumpParam copy$default(JumpParam jumpParam, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = jumpParam.url;
        }
        if ((i2 & 2) != 0) {
            str2 = jumpParam.url_title;
        }
        return jumpParam.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl_title() {
        return this.url_title;
    }

    @NotNull
    public final JumpParam copy(@NotNull String url, @NotNull String url_title) {
        url.getClass();
        url_title.getClass();
        return new JumpParam(url, url_title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JumpParam)) {
            return false;
        }
        JumpParam jumpParam = (JumpParam) other;
        return Intrinsics.b(this.url, jumpParam.url) && Intrinsics.b(this.url_title, jumpParam.url_title);
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getUrl_title() {
        return this.url_title;
    }

    public int hashCode() {
        return this.url_title.hashCode() + (this.url.hashCode() * 31);
    }

    public final void setUrl(@NotNull String str) {
        str.getClass();
        this.url = str;
    }

    public final void setUrl_title(@NotNull String str) {
        str.getClass();
        this.url_title = str;
    }

    @NotNull
    public String toString() {
        return jl5.i("JumpParam(url=", this.url, ", url_title=", this.url_title, ")");
    }
}
