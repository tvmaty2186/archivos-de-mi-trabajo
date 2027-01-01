package com.newleaf.app.android.victor.interackPlayer.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J?\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogList;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "chapter_progress", "", "chapter_update_at", "", "chapter_list", "", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogBean;", "selected_options", "", "<init>", "(Ljava/lang/String;JLjava/util/List;Ljava/util/List;)V", "getChapter_progress", "()Ljava/lang/String;", "setChapter_progress", "(Ljava/lang/String;)V", "getChapter_update_at", "()J", "setChapter_update_at", "(J)V", "getChapter_list", "()Ljava/util/List;", "setChapter_list", "(Ljava/util/List;)V", "getSelected_options", "setSelected_options", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractCatalogList extends BaseBean {

    @NotNull
    private List<InteractCatalogBean> chapter_list;

    @NotNull
    private String chapter_progress;
    private long chapter_update_at;

    @Nullable
    private List<String> selected_options;

    public /* synthetic */ InteractCatalogList(String str, long j, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j, list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InteractCatalogList copy$default(InteractCatalogList interactCatalogList, String str, long j, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = interactCatalogList.chapter_progress;
        }
        if ((i2 & 2) != 0) {
            j = interactCatalogList.chapter_update_at;
        }
        if ((i2 & 4) != 0) {
            list = interactCatalogList.chapter_list;
        }
        if ((i2 & 8) != 0) {
            list2 = interactCatalogList.selected_options;
        }
        return interactCatalogList.copy(str, j, list, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChapter_progress() {
        return this.chapter_progress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getChapter_update_at() {
        return this.chapter_update_at;
    }

    @NotNull
    public final List<InteractCatalogBean> component3() {
        return this.chapter_list;
    }

    @Nullable
    public final List<String> component4() {
        return this.selected_options;
    }

    @NotNull
    public final InteractCatalogList copy(@NotNull String chapter_progress, long chapter_update_at, @NotNull List<InteractCatalogBean> chapter_list, @Nullable List<String> selected_options) {
        chapter_progress.getClass();
        chapter_list.getClass();
        return new InteractCatalogList(chapter_progress, chapter_update_at, chapter_list, selected_options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractCatalogList)) {
            return false;
        }
        InteractCatalogList interactCatalogList = (InteractCatalogList) other;
        return Intrinsics.b(this.chapter_progress, interactCatalogList.chapter_progress) && this.chapter_update_at == interactCatalogList.chapter_update_at && Intrinsics.b(this.chapter_list, interactCatalogList.chapter_list) && Intrinsics.b(this.selected_options, interactCatalogList.selected_options);
    }

    @NotNull
    public final List<InteractCatalogBean> getChapter_list() {
        return this.chapter_list;
    }

    @NotNull
    public final String getChapter_progress() {
        return this.chapter_progress;
    }

    public final long getChapter_update_at() {
        return this.chapter_update_at;
    }

    @Nullable
    public final List<String> getSelected_options() {
        return this.selected_options;
    }

    public int hashCode() {
        int iA = dv9.a(y02.c(this.chapter_progress.hashCode() * 31, 31, this.chapter_update_at), 31, this.chapter_list);
        List<String> list = this.selected_options;
        return iA + (list == null ? 0 : list.hashCode());
    }

    public final void setChapter_list(@NotNull List<InteractCatalogBean> list) {
        list.getClass();
        this.chapter_list = list;
    }

    public final void setChapter_progress(@NotNull String str) {
        str.getClass();
        this.chapter_progress = str;
    }

    public final void setChapter_update_at(long j) {
        this.chapter_update_at = j;
    }

    public final void setSelected_options(@Nullable List<String> list) {
        this.selected_options = list;
    }

    @NotNull
    public String toString() {
        return "InteractCatalogList(chapter_progress=" + this.chapter_progress + ", chapter_update_at=" + this.chapter_update_at + ", chapter_list=" + this.chapter_list + ", selected_options=" + this.selected_options + ")";
    }

    public InteractCatalogList(@NotNull String str, long j, @NotNull List<InteractCatalogBean> list, @Nullable List<String> list2) {
        str.getClass();
        list.getClass();
        this.chapter_progress = str;
        this.chapter_update_at = j;
        this.chapter_list = list;
        this.selected_options = list2;
    }
}
