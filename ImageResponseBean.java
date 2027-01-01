package com.newleaf.app.android.victor.upload;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/upload/ImageResponseBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "url", "", "src", "src_size", "resize_oss", "resize_url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getSrc", "setSrc", "getSrc_size", "setSrc_size", "getResize_oss", "setResize_oss", "getResize_url", "setResize_url", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImageResponseBean extends BaseBean {

    @NotNull
    private String resize_oss;

    @NotNull
    private String resize_url;

    @NotNull
    private String src;

    @NotNull
    private String src_size;

    @NotNull
    private String url;

    public ImageResponseBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        do3.r(str, str2, str3, str4, str5);
        this.url = str;
        this.src = str2;
        this.src_size = str3;
        this.resize_oss = str4;
        this.resize_url = str5;
    }

    public static /* synthetic */ ImageResponseBean copy$default(ImageResponseBean imageResponseBean, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = imageResponseBean.url;
        }
        if ((i2 & 2) != 0) {
            str2 = imageResponseBean.src;
        }
        if ((i2 & 4) != 0) {
            str3 = imageResponseBean.src_size;
        }
        if ((i2 & 8) != 0) {
            str4 = imageResponseBean.resize_oss;
        }
        if ((i2 & 16) != 0) {
            str5 = imageResponseBean.resize_url;
        }
        String str6 = str5;
        String str7 = str3;
        return imageResponseBean.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSrc_size() {
        return this.src_size;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResize_oss() {
        return this.resize_oss;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResize_url() {
        return this.resize_url;
    }

    @NotNull
    public final ImageResponseBean copy(@NotNull String url, @NotNull String src, @NotNull String src_size, @NotNull String resize_oss, @NotNull String resize_url) {
        url.getClass();
        src.getClass();
        src_size.getClass();
        resize_oss.getClass();
        resize_url.getClass();
        return new ImageResponseBean(url, src, src_size, resize_oss, resize_url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageResponseBean)) {
            return false;
        }
        ImageResponseBean imageResponseBean = (ImageResponseBean) other;
        return Intrinsics.b(this.url, imageResponseBean.url) && Intrinsics.b(this.src, imageResponseBean.src) && Intrinsics.b(this.src_size, imageResponseBean.src_size) && Intrinsics.b(this.resize_oss, imageResponseBean.resize_oss) && Intrinsics.b(this.resize_url, imageResponseBean.resize_url);
    }

    @NotNull
    public final String getResize_oss() {
        return this.resize_oss;
    }

    @NotNull
    public final String getResize_url() {
        return this.resize_url;
    }

    @NotNull
    public final String getSrc() {
        return this.src;
    }

    @NotNull
    public final String getSrc_size() {
        return this.src_size;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.resize_url.hashCode() + y02.d(y02.d(y02.d(this.url.hashCode() * 31, 31, this.src), 31, this.src_size), 31, this.resize_oss);
    }

    public final void setResize_oss(@NotNull String str) {
        str.getClass();
        this.resize_oss = str;
    }

    public final void setResize_url(@NotNull String str) {
        str.getClass();
        this.resize_url = str;
    }

    public final void setSrc(@NotNull String str) {
        str.getClass();
        this.src = str;
    }

    public final void setSrc_size(@NotNull String str) {
        str.getClass();
        this.src_size = str;
    }

    public final void setUrl(@NotNull String str) {
        str.getClass();
        this.url = str;
    }

    @NotNull
    public String toString() {
        String str = this.url;
        String str2 = this.src;
        String str3 = this.src_size;
        String str4 = this.resize_oss;
        String str5 = this.resize_url;
        StringBuilder sbO = dv9.o("ImageResponseBean(url=", str, ", src=", str2, ", src_size=");
        dv9.x(sbO, str3, ", resize_oss=", str4, ", resize_url=");
        return dv9.l(sbO, str5, ")");
    }
}
