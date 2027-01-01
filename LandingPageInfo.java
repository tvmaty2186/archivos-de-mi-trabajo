package com.newleaf.app.android.victor.hall.bean;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.ji1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020%J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u001d\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J_\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0014\u0010.\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0083\u0004J\n\u00101\u001a\u00020\bHÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001d¨\u00063"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/LandingPageInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "default_book", "Lcom/newleaf/app/android/victor/hall/bean/DefaultBook;", "default_choose", "", "list", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "Lkotlin/collections/ArrayList;", "episode_source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/DefaultBook;ILjava/util/ArrayList;I)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getDefault_book", "()Lcom/newleaf/app/android/victor/hall/bean/DefaultBook;", "setDefault_book", "(Lcom/newleaf/app/android/victor/hall/bean/DefaultBook;)V", "getDefault_choose", "()I", "setDefault_choose", "(I)V", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getEpisode_source", "setEpisode_source", "hasBookList", "", "isDefaultValid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LandingPageInfo extends BaseBean {

    @Nullable
    private DefaultBook default_book;
    private int default_choose;
    private int episode_source;

    @Nullable
    private ArrayList<HallBookBean> list;

    @Nullable
    private String subtitle;

    @Nullable
    private String title;

    public /* synthetic */ LandingPageInfo(String str, String str2, DefaultBook defaultBook, int i2, ArrayList arrayList, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? null : defaultBook, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? null : arrayList, (i4 & 32) != 0 ? 0 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LandingPageInfo copy$default(LandingPageInfo landingPageInfo, String str, String str2, DefaultBook defaultBook, int i2, ArrayList arrayList, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = landingPageInfo.title;
        }
        if ((i4 & 2) != 0) {
            str2 = landingPageInfo.subtitle;
        }
        if ((i4 & 4) != 0) {
            defaultBook = landingPageInfo.default_book;
        }
        if ((i4 & 8) != 0) {
            i2 = landingPageInfo.default_choose;
        }
        if ((i4 & 16) != 0) {
            arrayList = landingPageInfo.list;
        }
        if ((i4 & 32) != 0) {
            i3 = landingPageInfo.episode_source;
        }
        ArrayList arrayList2 = arrayList;
        int i5 = i3;
        return landingPageInfo.copy(str, str2, defaultBook, i2, arrayList2, i5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DefaultBook getDefault_book() {
        return this.default_book;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDefault_choose() {
        return this.default_choose;
    }

    @Nullable
    public final ArrayList<HallBookBean> component5() {
        return this.list;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getEpisode_source() {
        return this.episode_source;
    }

    @NotNull
    public final LandingPageInfo copy(@Nullable String title, @Nullable String subtitle, @Nullable DefaultBook default_book, int default_choose, @Nullable ArrayList<HallBookBean> list, int episode_source) {
        return new LandingPageInfo(title, subtitle, default_book, default_choose, list, episode_source);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LandingPageInfo)) {
            return false;
        }
        LandingPageInfo landingPageInfo = (LandingPageInfo) other;
        return Intrinsics.b(this.title, landingPageInfo.title) && Intrinsics.b(this.subtitle, landingPageInfo.subtitle) && Intrinsics.b(this.default_book, landingPageInfo.default_book) && this.default_choose == landingPageInfo.default_choose && Intrinsics.b(this.list, landingPageInfo.list) && this.episode_source == landingPageInfo.episode_source;
    }

    @Nullable
    public final DefaultBook getDefault_book() {
        return this.default_book;
    }

    public final int getDefault_choose() {
        return this.default_choose;
    }

    public final int getEpisode_source() {
        return this.episode_source;
    }

    @Nullable
    public final ArrayList<HallBookBean> getList() {
        return this.list;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final boolean hasBookList() {
        return !ji1.s(this.list);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DefaultBook defaultBook = this.default_book;
        int iD = ij6.d(this.default_choose, (iHashCode2 + (defaultBook == null ? 0 : defaultBook.hashCode())) * 31, 31);
        ArrayList<HallBookBean> arrayList = this.list;
        return Integer.hashCode(this.episode_source) + ((iD + (arrayList != null ? arrayList.hashCode() : 0)) * 31);
    }

    public final boolean isDefaultValid() {
        DefaultBook defaultBook = this.default_book;
        if (defaultBook == null) {
            return false;
        }
        defaultBook.getClass();
        return !TextUtils.isEmpty(defaultBook.getBook_id());
    }

    public final void setDefault_book(@Nullable DefaultBook defaultBook) {
        this.default_book = defaultBook;
    }

    public final void setDefault_choose(int i2) {
        this.default_choose = i2;
    }

    public final void setEpisode_source(int i2) {
        this.episode_source = i2;
    }

    public final void setList(@Nullable ArrayList<HallBookBean> arrayList) {
        this.list = arrayList;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        DefaultBook defaultBook = this.default_book;
        int i2 = this.default_choose;
        ArrayList<HallBookBean> arrayList = this.list;
        int i3 = this.episode_source;
        StringBuilder sbO = dv9.o("LandingPageInfo(title=", str, ", subtitle=", str2, ", default_book=");
        sbO.append(defaultBook);
        sbO.append(", default_choose=");
        sbO.append(i2);
        sbO.append(", list=");
        sbO.append(arrayList);
        sbO.append(", episode_source=");
        sbO.append(i3);
        sbO.append(")");
        return sbO.toString();
    }

    public LandingPageInfo(@Nullable String str, @Nullable String str2, @Nullable DefaultBook defaultBook, int i2, @Nullable ArrayList<HallBookBean> arrayList, int i3) {
        this.title = str;
        this.subtitle = str2;
        this.default_book = defaultBook;
        this.default_choose = i2;
        this.list = arrayList;
        this.episode_source = i3;
    }

    public LandingPageInfo() {
        this(null, null, null, 0, null, 0, 63, null);
    }
}
