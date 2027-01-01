package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J]\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u001b\u0010\u001aR\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/Cast;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "actor_id", "", "actor_name", "actor_pic", "book_count", "", "is_follow", "openSeeAll", ModuleConfig.BOOK_INFO, "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;)V", "getActor_id", "()Ljava/lang/String;", "setActor_id", "(Ljava/lang/String;)V", "getActor_name", "setActor_name", "getActor_pic", "setActor_pic", "getBook_count", "()I", "setBook_count", "(I)V", "set_follow", "getOpenSeeAll", "getBook_info", "()Ljava/util/List;", "setBook_info", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Cast extends BaseBean {

    @Nullable
    private String actor_id;

    @Nullable
    private String actor_name;

    @Nullable
    private String actor_pic;
    private int book_count;

    @Nullable
    private List<HallBookBean> book_info;
    private int is_follow;

    @SerializedName("see_all")
    private final int openSeeAll;

    public Cast(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, @Nullable List<HallBookBean> list) {
        this.actor_id = str;
        this.actor_name = str2;
        this.actor_pic = str3;
        this.book_count = i2;
        this.is_follow = i3;
        this.openSeeAll = i4;
        this.book_info = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cast copy$default(Cast cast, String str, String str2, String str3, int i2, int i3, int i4, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = cast.actor_id;
        }
        if ((i5 & 2) != 0) {
            str2 = cast.actor_name;
        }
        if ((i5 & 4) != 0) {
            str3 = cast.actor_pic;
        }
        if ((i5 & 8) != 0) {
            i2 = cast.book_count;
        }
        if ((i5 & 16) != 0) {
            i3 = cast.is_follow;
        }
        if ((i5 & 32) != 0) {
            i4 = cast.openSeeAll;
        }
        if ((i5 & 64) != 0) {
            list = cast.book_info;
        }
        int i6 = i4;
        List list2 = list;
        int i7 = i3;
        String str4 = str3;
        return cast.copy(str, str2, str4, i2, i7, i6, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActor_id() {
        return this.actor_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActor_name() {
        return this.actor_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActor_pic() {
        return this.actor_pic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBook_count() {
        return this.book_count;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIs_follow() {
        return this.is_follow;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getOpenSeeAll() {
        return this.openSeeAll;
    }

    @Nullable
    public final List<HallBookBean> component7() {
        return this.book_info;
    }

    @NotNull
    public final Cast copy(@Nullable String actor_id, @Nullable String actor_name, @Nullable String actor_pic, int book_count, int is_follow, int openSeeAll, @Nullable List<HallBookBean> book_info) {
        return new Cast(actor_id, actor_name, actor_pic, book_count, is_follow, openSeeAll, book_info);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cast)) {
            return false;
        }
        Cast cast = (Cast) other;
        return Intrinsics.b(this.actor_id, cast.actor_id) && Intrinsics.b(this.actor_name, cast.actor_name) && Intrinsics.b(this.actor_pic, cast.actor_pic) && this.book_count == cast.book_count && this.is_follow == cast.is_follow && this.openSeeAll == cast.openSeeAll && Intrinsics.b(this.book_info, cast.book_info);
    }

    @Nullable
    public final String getActor_id() {
        return this.actor_id;
    }

    @Nullable
    public final String getActor_name() {
        return this.actor_name;
    }

    @Nullable
    public final String getActor_pic() {
        return this.actor_pic;
    }

    public final int getBook_count() {
        return this.book_count;
    }

    @Nullable
    public final List<HallBookBean> getBook_info() {
        return this.book_info;
    }

    public final int getOpenSeeAll() {
        return this.openSeeAll;
    }

    public int hashCode() {
        String str = this.actor_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actor_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actor_pic;
        int iD = ij6.d(this.openSeeAll, ij6.d(this.is_follow, ij6.d(this.book_count, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31), 31);
        List<HallBookBean> list = this.book_info;
        return iD + (list != null ? list.hashCode() : 0);
    }

    public final int is_follow() {
        return this.is_follow;
    }

    public final void setActor_id(@Nullable String str) {
        this.actor_id = str;
    }

    public final void setActor_name(@Nullable String str) {
        this.actor_name = str;
    }

    public final void setActor_pic(@Nullable String str) {
        this.actor_pic = str;
    }

    public final void setBook_count(int i2) {
        this.book_count = i2;
    }

    public final void setBook_info(@Nullable List<HallBookBean> list) {
        this.book_info = list;
    }

    public final void set_follow(int i2) {
        this.is_follow = i2;
    }

    @NotNull
    public String toString() {
        String str = this.actor_id;
        String str2 = this.actor_name;
        String str3 = this.actor_pic;
        int i2 = this.book_count;
        int i3 = this.is_follow;
        int i4 = this.openSeeAll;
        List<HallBookBean> list = this.book_info;
        StringBuilder sbO = dv9.o("Cast(actor_id=", str, ", actor_name=", str2, ", actor_pic=");
        yz0.l(i2, str3, ", book_count=", ", is_follow=", sbO);
        dv9.r(i3, i4, ", openSeeAll=", ", book_info=", sbO);
        return dv9.m(sbO, list, ")");
    }

    public /* synthetic */ Cast(String str, String str2, String str3, int i2, int i3, int i4, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i2, i3, (i5 & 32) != 0 ? 1 : i4, list);
    }
}
