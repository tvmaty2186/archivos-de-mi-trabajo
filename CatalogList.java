package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JE\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/CatalogList;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "landing_chapter_id", "", "chapter_update_at", "", "chapter_update_v2", "earlyAccessDescBean", "Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "chapter_lists", "", "Lcom/newleaf/app/android/victor/player/bean/CatalogBean;", "<init>", "(Ljava/lang/String;JJLcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;Ljava/util/List;)V", "getLanding_chapter_id", "()Ljava/lang/String;", "setLanding_chapter_id", "(Ljava/lang/String;)V", "getChapter_update_at", "()J", "setChapter_update_at", "(J)V", "getChapter_update_v2", "setChapter_update_v2", "getEarlyAccessDescBean", "()Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;", "setEarlyAccessDescBean", "(Lcom/newleaf/app/android/victor/player/bean/EarlyAccessDescBean;)V", "getChapter_lists", "()Ljava/util/List;", "setChapter_lists", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CatalogList extends BaseBean {

    @NotNull
    private List<CatalogBean> chapter_lists;
    private long chapter_update_at;
    private long chapter_update_v2;

    @SerializedName("early_access_description")
    @Nullable
    private EarlyAccessDescBean earlyAccessDescBean;

    @Nullable
    private String landing_chapter_id;

    public /* synthetic */ CatalogList(String str, long j, long j2, EarlyAccessDescBean earlyAccessDescBean, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j, (i2 & 4) != 0 ? 0L : j2, (i2 & 8) != 0 ? null : earlyAccessDescBean, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CatalogList copy$default(CatalogList catalogList, String str, long j, long j2, EarlyAccessDescBean earlyAccessDescBean, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = catalogList.landing_chapter_id;
        }
        if ((i2 & 2) != 0) {
            j = catalogList.chapter_update_at;
        }
        if ((i2 & 4) != 0) {
            j2 = catalogList.chapter_update_v2;
        }
        if ((i2 & 8) != 0) {
            earlyAccessDescBean = catalogList.earlyAccessDescBean;
        }
        if ((i2 & 16) != 0) {
            list = catalogList.chapter_lists;
        }
        long j3 = j2;
        return catalogList.copy(str, j, j3, earlyAccessDescBean, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanding_chapter_id() {
        return this.landing_chapter_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getChapter_update_at() {
        return this.chapter_update_at;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getChapter_update_v2() {
        return this.chapter_update_v2;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EarlyAccessDescBean getEarlyAccessDescBean() {
        return this.earlyAccessDescBean;
    }

    @NotNull
    public final List<CatalogBean> component5() {
        return this.chapter_lists;
    }

    @NotNull
    public final CatalogList copy(@Nullable String landing_chapter_id, long chapter_update_at, long chapter_update_v2, @Nullable EarlyAccessDescBean earlyAccessDescBean, @NotNull List<CatalogBean> chapter_lists) {
        chapter_lists.getClass();
        return new CatalogList(landing_chapter_id, chapter_update_at, chapter_update_v2, earlyAccessDescBean, chapter_lists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogList)) {
            return false;
        }
        CatalogList catalogList = (CatalogList) other;
        return Intrinsics.b(this.landing_chapter_id, catalogList.landing_chapter_id) && this.chapter_update_at == catalogList.chapter_update_at && this.chapter_update_v2 == catalogList.chapter_update_v2 && Intrinsics.b(this.earlyAccessDescBean, catalogList.earlyAccessDescBean) && Intrinsics.b(this.chapter_lists, catalogList.chapter_lists);
    }

    @NotNull
    public final List<CatalogBean> getChapter_lists() {
        return this.chapter_lists;
    }

    public final long getChapter_update_at() {
        return this.chapter_update_at;
    }

    public final long getChapter_update_v2() {
        return this.chapter_update_v2;
    }

    @Nullable
    public final EarlyAccessDescBean getEarlyAccessDescBean() {
        return this.earlyAccessDescBean;
    }

    @Nullable
    public final String getLanding_chapter_id() {
        return this.landing_chapter_id;
    }

    public int hashCode() {
        String str = this.landing_chapter_id;
        int iC = y02.c(y02.c((str == null ? 0 : str.hashCode()) * 31, 31, this.chapter_update_at), 31, this.chapter_update_v2);
        EarlyAccessDescBean earlyAccessDescBean = this.earlyAccessDescBean;
        return this.chapter_lists.hashCode() + ((iC + (earlyAccessDescBean != null ? earlyAccessDescBean.hashCode() : 0)) * 31);
    }

    public final void setChapter_lists(@NotNull List<CatalogBean> list) {
        list.getClass();
        this.chapter_lists = list;
    }

    public final void setChapter_update_at(long j) {
        this.chapter_update_at = j;
    }

    public final void setChapter_update_v2(long j) {
        this.chapter_update_v2 = j;
    }

    public final void setEarlyAccessDescBean(@Nullable EarlyAccessDescBean earlyAccessDescBean) {
        this.earlyAccessDescBean = earlyAccessDescBean;
    }

    public final void setLanding_chapter_id(@Nullable String str) {
        this.landing_chapter_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.landing_chapter_id;
        long j = this.chapter_update_at;
        long j2 = this.chapter_update_v2;
        EarlyAccessDescBean earlyAccessDescBean = this.earlyAccessDescBean;
        List<CatalogBean> list = this.chapter_lists;
        StringBuilder sb = new StringBuilder("CatalogList(landing_chapter_id=");
        sb.append(str);
        sb.append(", chapter_update_at=");
        sb.append(j);
        ij6.y(sb, j2, ", chapter_update_v2=", ", earlyAccessDescBean=");
        sb.append(earlyAccessDescBean);
        sb.append(", chapter_lists=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public CatalogList(@Nullable String str, long j, long j2, @Nullable EarlyAccessDescBean earlyAccessDescBean, @NotNull List<CatalogBean> list) {
        list.getClass();
        this.landing_chapter_id = str;
        this.chapter_update_at = j;
        this.chapter_update_v2 = j2;
        this.earlyAccessDescBean = earlyAccessDescBean;
        this.chapter_lists = list;
    }
}
