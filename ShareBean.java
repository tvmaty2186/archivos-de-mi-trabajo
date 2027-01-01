package com.newleaf.app.android.victor.share.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/share/bean/ShareBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "Lcom/newleaf/app/android/victor/share/bean/ShareItem;", "img", "", "name", "", "<init>", "(Lcom/newleaf/app/android/victor/share/bean/ShareItem;ILjava/lang/String;)V", "getId", "()Lcom/newleaf/app/android/victor/share/bean/ShareItem;", "getImg", "()I", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShareBean extends BaseBean {

    @NotNull
    private final ShareItem id;
    private final int img;

    @NotNull
    private final String name;

    public ShareBean(@NotNull ShareItem shareItem, int i2, @NotNull String str) {
        shareItem.getClass();
        str.getClass();
        this.id = shareItem;
        this.img = i2;
        this.name = str;
    }

    public static /* synthetic */ ShareBean copy$default(ShareBean shareBean, ShareItem shareItem, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            shareItem = shareBean.id;
        }
        if ((i3 & 2) != 0) {
            i2 = shareBean.img;
        }
        if ((i3 & 4) != 0) {
            str = shareBean.name;
        }
        return shareBean.copy(shareItem, i2, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ShareItem getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getImg() {
        return this.img;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final ShareBean copy(@NotNull ShareItem id, int img, @NotNull String name) {
        id.getClass();
        name.getClass();
        return new ShareBean(id, img, name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareBean)) {
            return false;
        }
        ShareBean shareBean = (ShareBean) other;
        return this.id == shareBean.id && this.img == shareBean.img && Intrinsics.b(this.name, shareBean.name);
    }

    @NotNull
    public final ShareItem getId() {
        return this.id;
    }

    public final int getImg() {
        return this.img;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + ij6.d(this.img, this.id.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        ShareItem shareItem = this.id;
        int i2 = this.img;
        String str = this.name;
        StringBuilder sb = new StringBuilder("ShareBean(id=");
        sb.append(shareItem);
        sb.append(", img=");
        sb.append(i2);
        sb.append(", name=");
        return dv9.l(sb, str, ")");
    }
}
