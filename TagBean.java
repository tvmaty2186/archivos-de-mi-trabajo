package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000f\u001a\u00020\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tagId", "", "tagName", "genreList", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTagId", "()Ljava/lang/String;", "getTagName", "getGenreList", "()Ljava/util/List;", "getGenreListText", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TagBean extends BaseBean {

    @SerializedName("genre_list")
    @Nullable
    private final List<Integer> genreList;

    @SerializedName("tag_id")
    @Nullable
    private final String tagId;

    @SerializedName("tag_name")
    @Nullable
    private final String tagName;

    public TagBean(@Nullable String str, @Nullable String str2, @Nullable List<Integer> list) {
        this.tagId = str;
        this.tagName = str2;
        this.genreList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TagBean copy$default(TagBean tagBean, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tagBean.tagId;
        }
        if ((i2 & 2) != 0) {
            str2 = tagBean.tagName;
        }
        if ((i2 & 4) != 0) {
            list = tagBean.genreList;
        }
        return tagBean.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTagId() {
        return this.tagId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    @Nullable
    public final List<Integer> component3() {
        return this.genreList;
    }

    @NotNull
    public final TagBean copy(@Nullable String tagId, @Nullable String tagName, @Nullable List<Integer> genreList) {
        return new TagBean(tagId, tagName, genreList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagBean)) {
            return false;
        }
        TagBean tagBean = (TagBean) other;
        return Intrinsics.b(this.tagId, tagBean.tagId) && Intrinsics.b(this.tagName, tagBean.tagName) && Intrinsics.b(this.genreList, tagBean.genreList);
    }

    @Nullable
    public final List<Integer> getGenreList() {
        return this.genreList;
    }

    @NotNull
    public final String getGenreListText() {
        List<Integer> list = this.genreList;
        return list != null ? CollectionsKt.U(list, ",", null, null, null, 62) : "";
    }

    @Nullable
    public final String getTagId() {
        return this.tagId;
    }

    @Nullable
    public final String getTagName() {
        return this.tagName;
    }

    public int hashCode() {
        String str = this.tagId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tagName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.genreList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.tagId;
        String str2 = this.tagName;
        return dv9.m(dv9.o("TagBean(tagId=", str, ", tagName=", str2, ", genreList="), this.genreList, ")");
    }
}
