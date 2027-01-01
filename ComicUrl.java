package com.crazymaple.reelshort.common.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/ComicUrl;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "pic", "", TJAdUnitConstants.String.WIDTH, "", TJAdUnitConstants.String.HEIGHT, "<init>", "(Ljava/lang/String;II)V", "getPic", "()Ljava/lang/String;", "getWidth", "()I", "getHeight", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ComicUrl extends BaseBean {
    private final int height;

    @Nullable
    private final String pic;
    private final int width;

    public ComicUrl(@Nullable String str, int i2, int i3) {
        this.pic = str;
        this.width = i2;
        this.height = i3;
    }

    public static /* synthetic */ ComicUrl copy$default(ComicUrl comicUrl, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = comicUrl.pic;
        }
        if ((i4 & 2) != 0) {
            i2 = comicUrl.width;
        }
        if ((i4 & 4) != 0) {
            i3 = comicUrl.height;
        }
        return comicUrl.copy(str, i2, i3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final ComicUrl copy(@Nullable String pic, int width, int height) {
        return new ComicUrl(pic, width, height);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComicUrl)) {
            return false;
        }
        ComicUrl comicUrl = (ComicUrl) other;
        return Intrinsics.b(this.pic, comicUrl.pic) && this.width == comicUrl.width && this.height == comicUrl.height;
    }

    public final int getHeight() {
        return this.height;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    public final String getUrl() {
        return this.pic;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.pic;
        return Integer.hashCode(this.height) + ij6.d(this.width, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    @NotNull
    public String toString() {
        String str = this.pic;
        int i2 = this.width;
        return js1.k(v10.l(i2, "ComicUrl(pic=", str, ", width=", ", height="), ")", this.height);
    }
}
