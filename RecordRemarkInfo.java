package com.newleaf.app.android.victor.profile.record;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/profile/record/RecordRemarkInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "book_title", "chapter_id", "chapter_name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBook_id", "()Ljava/lang/String;", "setBook_id", "(Ljava/lang/String;)V", "getBook_title", "setBook_title", "getChapter_id", "setChapter_id", "getChapter_name", "setChapter_name", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordRemarkInfo extends BaseBean {

    @Nullable
    private String book_id;

    @Nullable
    private String book_title;

    @Nullable
    private String chapter_id;

    @Nullable
    private String chapter_name;

    public RecordRemarkInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.book_id = str;
        this.book_title = str2;
        this.chapter_id = str3;
        this.chapter_name = str4;
    }

    public static /* synthetic */ RecordRemarkInfo copy$default(RecordRemarkInfo recordRemarkInfo, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recordRemarkInfo.book_id;
        }
        if ((i2 & 2) != 0) {
            str2 = recordRemarkInfo.book_title;
        }
        if ((i2 & 4) != 0) {
            str3 = recordRemarkInfo.chapter_id;
        }
        if ((i2 & 8) != 0) {
            str4 = recordRemarkInfo.chapter_name;
        }
        return recordRemarkInfo.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChapter_name() {
        return this.chapter_name;
    }

    @NotNull
    public final RecordRemarkInfo copy(@Nullable String book_id, @Nullable String book_title, @Nullable String chapter_id, @Nullable String chapter_name) {
        return new RecordRemarkInfo(book_id, book_title, chapter_id, chapter_name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordRemarkInfo)) {
            return false;
        }
        RecordRemarkInfo recordRemarkInfo = (RecordRemarkInfo) other;
        return Intrinsics.b(this.book_id, recordRemarkInfo.book_id) && Intrinsics.b(this.book_title, recordRemarkInfo.book_title) && Intrinsics.b(this.chapter_id, recordRemarkInfo.chapter_id) && Intrinsics.b(this.chapter_name, recordRemarkInfo.chapter_name);
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @Nullable
    public final String getChapter_name() {
        return this.chapter_name;
    }

    public int hashCode() {
        String str = this.book_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.book_title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chapter_id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.chapter_name;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setBook_id(@Nullable String str) {
        this.book_id = str;
    }

    public final void setBook_title(@Nullable String str) {
        this.book_title = str;
    }

    public final void setChapter_id(@Nullable String str) {
        this.chapter_id = str;
    }

    public final void setChapter_name(@Nullable String str) {
        this.chapter_name = str;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.book_title;
        return v10.j(dv9.o("RecordRemarkInfo(book_id=", str, ", book_title=", str2, ", chapter_id="), this.chapter_id, ", chapter_name=", this.chapter_name, ")");
    }
}
