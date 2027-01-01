package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.dv9;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/TagRecommendBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tagId", "", "tagName", "books", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTagId", "()Ljava/lang/String;", "getTagName", "getBooks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TagRecommendBean extends BaseBean {

    @Nullable
    private final List<HallBookBean> books;

    @SerializedName("tag_id")
    @NotNull
    private final String tagId;

    @SerializedName("tag_name")
    @NotNull
    private final String tagName;

    public TagRecommendBean(@NotNull String str, @NotNull String str2, @Nullable List<HallBookBean> list) {
        str.getClass();
        str2.getClass();
        this.tagId = str;
        this.tagName = str2;
        this.books = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TagRecommendBean copy$default(TagRecommendBean tagRecommendBean, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tagRecommendBean.tagId;
        }
        if ((i2 & 2) != 0) {
            str2 = tagRecommendBean.tagName;
        }
        if ((i2 & 4) != 0) {
            list = tagRecommendBean.books;
        }
        return tagRecommendBean.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTagId() {
        return this.tagId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    @Nullable
    public final List<HallBookBean> component3() {
        return this.books;
    }

    @NotNull
    public final TagRecommendBean copy(@NotNull String tagId, @NotNull String tagName, @Nullable List<HallBookBean> books) {
        tagId.getClass();
        tagName.getClass();
        return new TagRecommendBean(tagId, tagName, books);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagRecommendBean)) {
            return false;
        }
        TagRecommendBean tagRecommendBean = (TagRecommendBean) other;
        return Intrinsics.b(this.tagId, tagRecommendBean.tagId) && Intrinsics.b(this.tagName, tagRecommendBean.tagName) && Intrinsics.b(this.books, tagRecommendBean.books);
    }

    @Nullable
    public final List<HallBookBean> getBooks() {
        return this.books;
    }

    @NotNull
    public final String getTagId() {
        return this.tagId;
    }

    @NotNull
    public final String getTagName() {
        return this.tagName;
    }

    public int hashCode() {
        int iD = y02.d(this.tagId.hashCode() * 31, 31, this.tagName);
        List<HallBookBean> list = this.books;
        return iD + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.tagId;
        String str2 = this.tagName;
        return dv9.m(dv9.o("TagRecommendBean(tagId=", str, ", tagName=", str2, ", books="), this.books, ")");
    }

    public /* synthetic */ TagRecommendBean(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : list);
    }
}
