package com.crazymaple.reelshort.common.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/BookChapterOfflinePopup;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "show_text", "", "button_text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getShow_text", "()Ljava/lang/String;", "getButton_text", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookChapterOfflinePopup extends BaseBean {

    @Nullable
    private final String button_text;

    @Nullable
    private final String show_text;

    public /* synthetic */ BookChapterOfflinePopup(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ BookChapterOfflinePopup copy$default(BookChapterOfflinePopup bookChapterOfflinePopup, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bookChapterOfflinePopup.show_text;
        }
        if ((i2 & 2) != 0) {
            str2 = bookChapterOfflinePopup.button_text;
        }
        return bookChapterOfflinePopup.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShow_text() {
        return this.show_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButton_text() {
        return this.button_text;
    }

    @NotNull
    public final BookChapterOfflinePopup copy(@Nullable String show_text, @Nullable String button_text) {
        return new BookChapterOfflinePopup(show_text, button_text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookChapterOfflinePopup)) {
            return false;
        }
        BookChapterOfflinePopup bookChapterOfflinePopup = (BookChapterOfflinePopup) other;
        return Intrinsics.b(this.show_text, bookChapterOfflinePopup.show_text) && Intrinsics.b(this.button_text, bookChapterOfflinePopup.button_text);
    }

    @Nullable
    public final String getButton_text() {
        return this.button_text;
    }

    @Nullable
    public final String getShow_text() {
        return this.show_text;
    }

    public int hashCode() {
        String str = this.show_text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.button_text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return jl5.i("BookChapterOfflinePopup(show_text=", this.show_text, ", button_text=", this.button_text, ")");
    }

    public BookChapterOfflinePopup(@Nullable String str, @Nullable String str2) {
        this.show_text = str;
        this.button_text = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookChapterOfflinePopup() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
