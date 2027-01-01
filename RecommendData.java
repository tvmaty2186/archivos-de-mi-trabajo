package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003Ji\u0010(\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020\bHÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016¨\u0006/"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/RecommendData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "books", "", "Lcom/newleaf/app/android/victor/player/bean/RecommendBook;", "trigger_chapter_id", "", "trigger_chapter_index", "", "trigger_seconds", "title", "exit_recommend_num", "pop_interval_num", "insert_screen_adv", "trigger_times", "<init>", "(Ljava/util/List;Ljava/lang/String;IILjava/lang/String;IIII)V", "getBooks", "()Ljava/util/List;", "getTrigger_chapter_id", "()Ljava/lang/String;", "getTrigger_chapter_index", "()I", "getTrigger_seconds", "getTitle", "getExit_recommend_num", "getPop_interval_num", "getInsert_screen_adv", "setInsert_screen_adv", "(I)V", "getTrigger_times", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecommendData extends BaseBean {

    @NotNull
    private final List<RecommendBook> books;
    private final int exit_recommend_num;
    private int insert_screen_adv;
    private final int pop_interval_num;

    @NotNull
    private final String title;

    @NotNull
    private final String trigger_chapter_id;
    private final int trigger_chapter_index;
    private final int trigger_seconds;
    private final int trigger_times;

    public /* synthetic */ RecommendData(List list, String str, int i2, int i3, String str2, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i8 & 2) != 0 ? "" : str, (i8 & 4) != 0 ? 0 : i2, (i8 & 8) != 0 ? 0 : i3, (i8 & 16) != 0 ? "" : str2, (i8 & 32) != 0 ? 0 : i4, (i8 & 64) != 0 ? 0 : i5, (i8 & 128) != 0 ? 0 : i6, (i8 & 256) != 0 ? 0 : i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendData copy$default(RecommendData recommendData, List list, String str, int i2, int i3, String str2, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = recommendData.books;
        }
        if ((i8 & 2) != 0) {
            str = recommendData.trigger_chapter_id;
        }
        if ((i8 & 4) != 0) {
            i2 = recommendData.trigger_chapter_index;
        }
        if ((i8 & 8) != 0) {
            i3 = recommendData.trigger_seconds;
        }
        if ((i8 & 16) != 0) {
            str2 = recommendData.title;
        }
        if ((i8 & 32) != 0) {
            i4 = recommendData.exit_recommend_num;
        }
        if ((i8 & 64) != 0) {
            i5 = recommendData.pop_interval_num;
        }
        if ((i8 & 128) != 0) {
            i6 = recommendData.insert_screen_adv;
        }
        if ((i8 & 256) != 0) {
            i7 = recommendData.trigger_times;
        }
        int i9 = i6;
        int i10 = i7;
        int i11 = i4;
        int i12 = i5;
        String str3 = str2;
        int i13 = i2;
        return recommendData.copy(list, str, i13, i3, str3, i11, i12, i9, i10);
    }

    @NotNull
    public final List<RecommendBook> component1() {
        return this.books;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrigger_chapter_id() {
        return this.trigger_chapter_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTrigger_chapter_index() {
        return this.trigger_chapter_index;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTrigger_seconds() {
        return this.trigger_seconds;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getExit_recommend_num() {
        return this.exit_recommend_num;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPop_interval_num() {
        return this.pop_interval_num;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getInsert_screen_adv() {
        return this.insert_screen_adv;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTrigger_times() {
        return this.trigger_times;
    }

    @NotNull
    public final RecommendData copy(@NotNull List<RecommendBook> books, @NotNull String trigger_chapter_id, int trigger_chapter_index, int trigger_seconds, @NotNull String title, int exit_recommend_num, int pop_interval_num, int insert_screen_adv, int trigger_times) {
        books.getClass();
        trigger_chapter_id.getClass();
        title.getClass();
        return new RecommendData(books, trigger_chapter_id, trigger_chapter_index, trigger_seconds, title, exit_recommend_num, pop_interval_num, insert_screen_adv, trigger_times);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendData)) {
            return false;
        }
        RecommendData recommendData = (RecommendData) other;
        return Intrinsics.b(this.books, recommendData.books) && Intrinsics.b(this.trigger_chapter_id, recommendData.trigger_chapter_id) && this.trigger_chapter_index == recommendData.trigger_chapter_index && this.trigger_seconds == recommendData.trigger_seconds && Intrinsics.b(this.title, recommendData.title) && this.exit_recommend_num == recommendData.exit_recommend_num && this.pop_interval_num == recommendData.pop_interval_num && this.insert_screen_adv == recommendData.insert_screen_adv && this.trigger_times == recommendData.trigger_times;
    }

    @NotNull
    public final List<RecommendBook> getBooks() {
        return this.books;
    }

    public final int getExit_recommend_num() {
        return this.exit_recommend_num;
    }

    public final int getInsert_screen_adv() {
        return this.insert_screen_adv;
    }

    public final int getPop_interval_num() {
        return this.pop_interval_num;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTrigger_chapter_id() {
        return this.trigger_chapter_id;
    }

    public final int getTrigger_chapter_index() {
        return this.trigger_chapter_index;
    }

    public final int getTrigger_seconds() {
        return this.trigger_seconds;
    }

    public final int getTrigger_times() {
        return this.trigger_times;
    }

    public int hashCode() {
        return Integer.hashCode(this.trigger_times) + ij6.d(this.insert_screen_adv, ij6.d(this.pop_interval_num, ij6.d(this.exit_recommend_num, y02.d(ij6.d(this.trigger_seconds, ij6.d(this.trigger_chapter_index, y02.d(this.books.hashCode() * 31, 31, this.trigger_chapter_id), 31), 31), 31, this.title), 31), 31), 31);
    }

    public final void setInsert_screen_adv(int i2) {
        this.insert_screen_adv = i2;
    }

    @NotNull
    public String toString() {
        List<RecommendBook> list = this.books;
        String str = this.trigger_chapter_id;
        int i2 = this.trigger_chapter_index;
        int i3 = this.trigger_seconds;
        String str2 = this.title;
        int i4 = this.exit_recommend_num;
        int i5 = this.pop_interval_num;
        int i6 = this.insert_screen_adv;
        int i7 = this.trigger_times;
        StringBuilder sb = new StringBuilder("RecommendData(books=");
        sb.append(list);
        sb.append(", trigger_chapter_id=");
        sb.append(str);
        sb.append(", trigger_chapter_index=");
        dv9.r(i2, i3, ", trigger_seconds=", ", title=", sb);
        yz0.l(i4, str2, ", exit_recommend_num=", ", pop_interval_num=", sb);
        dv9.r(i5, i6, ", insert_screen_adv=", ", trigger_times=", sb);
        return js1.k(sb, ")", i7);
    }

    public RecommendData(@NotNull List<RecommendBook> list, @NotNull String str, int i2, int i3, @NotNull String str2, int i4, int i5, int i6, int i7) {
        list.getClass();
        str.getClass();
        str2.getClass();
        this.books = list;
        this.trigger_chapter_id = str;
        this.trigger_chapter_index = i2;
        this.trigger_seconds = i3;
        this.title = str2;
        this.exit_recommend_num = i4;
        this.pop_interval_num = i5;
        this.insert_screen_adv = i6;
        this.trigger_times = i7;
    }
}
