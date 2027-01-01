package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesActivity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "activity_id", "", "activity_img", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getActivity_id", "()Ljava/lang/String;", "getActivity_img", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailSeriesActivity extends BaseBean {

    @Nullable
    private final String activity_id;

    @Nullable
    private final String activity_img;

    public /* synthetic */ BookDetailSeriesActivity(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ BookDetailSeriesActivity copy$default(BookDetailSeriesActivity bookDetailSeriesActivity, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bookDetailSeriesActivity.activity_id;
        }
        if ((i2 & 2) != 0) {
            str2 = bookDetailSeriesActivity.activity_img;
        }
        return bookDetailSeriesActivity.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActivity_img() {
        return this.activity_img;
    }

    @NotNull
    public final BookDetailSeriesActivity copy(@Nullable String activity_id, @Nullable String activity_img) {
        return new BookDetailSeriesActivity(activity_id, activity_img);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailSeriesActivity)) {
            return false;
        }
        BookDetailSeriesActivity bookDetailSeriesActivity = (BookDetailSeriesActivity) other;
        return Intrinsics.b(this.activity_id, bookDetailSeriesActivity.activity_id) && Intrinsics.b(this.activity_img, bookDetailSeriesActivity.activity_img);
    }

    @Nullable
    public final String getActivity_id() {
        return this.activity_id;
    }

    @Nullable
    public final String getActivity_img() {
        return this.activity_img;
    }

    public int hashCode() {
        String str = this.activity_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.activity_img;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return jl5.i("BookDetailSeriesActivity(activity_id=", this.activity_id, ", activity_img=", this.activity_img, ")");
    }

    public BookDetailSeriesActivity(@Nullable String str, @Nullable String str2) {
        this.activity_id = str;
        this.activity_img = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BookDetailSeriesActivity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
