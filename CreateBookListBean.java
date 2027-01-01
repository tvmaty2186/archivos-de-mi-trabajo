package com.newleaf.app.android.victor.upload;

import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u0083\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0007HÆ\u0001J\u0014\u0010/\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0019¨\u00064"}, d2 = {"Lcom/newleaf/app/android/victor/upload/CreateBookListBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", DynamicRoomEventStore.ID_COLUMN, "", "book_pic", "book_title", "chapter_all_count", "", "check_reason", "check_status", "created_at", "", "tag", "", "theme", "can_edit", "", "is_draft", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IJLjava/util/List;Ljava/util/List;ZI)V", "get_id", "()Ljava/lang/String;", "getBook_pic", "getBook_title", "getChapter_all_count", "()I", "getCheck_reason", "getCheck_status", "getCreated_at", "()J", "getTag", "()Ljava/util/List;", "getTheme", "getCan_edit", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateBookListBean extends BaseBean {

    @NotNull
    private final String _id;

    @NotNull
    private final String book_pic;

    @NotNull
    private final String book_title;
    private final boolean can_edit;
    private final int chapter_all_count;

    @NotNull
    private final String check_reason;
    private final int check_status;
    private final long created_at;
    private final int is_draft;

    @NotNull
    private final List<String> tag;

    @NotNull
    private final List<String> theme;

    public CreateBookListBean(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, int i3, long j, @NotNull List<String> list, @NotNull List<String> list2, boolean z, int i4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        list2.getClass();
        this._id = str;
        this.book_pic = str2;
        this.book_title = str3;
        this.chapter_all_count = i2;
        this.check_reason = str4;
        this.check_status = i3;
        this.created_at = j;
        this.tag = list;
        this.theme = list2;
        this.can_edit = z;
        this.is_draft = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateBookListBean copy$default(CreateBookListBean createBookListBean, String str, String str2, String str3, int i2, String str4, int i3, long j, List list, List list2, boolean z, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = createBookListBean._id;
        }
        if ((i5 & 2) != 0) {
            str2 = createBookListBean.book_pic;
        }
        if ((i5 & 4) != 0) {
            str3 = createBookListBean.book_title;
        }
        if ((i5 & 8) != 0) {
            i2 = createBookListBean.chapter_all_count;
        }
        if ((i5 & 16) != 0) {
            str4 = createBookListBean.check_reason;
        }
        if ((i5 & 32) != 0) {
            i3 = createBookListBean.check_status;
        }
        if ((i5 & 64) != 0) {
            j = createBookListBean.created_at;
        }
        if ((i5 & 128) != 0) {
            list = createBookListBean.tag;
        }
        if ((i5 & 256) != 0) {
            list2 = createBookListBean.theme;
        }
        if ((i5 & 512) != 0) {
            z = createBookListBean.can_edit;
        }
        if ((i5 & 1024) != 0) {
            i4 = createBookListBean.is_draft;
        }
        long j2 = j;
        String str5 = str4;
        int i6 = i3;
        String str6 = str3;
        int i7 = i2;
        return createBookListBean.copy(str, str2, str6, i7, str5, i6, j2, list, list2, z, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getCan_edit() {
        return this.can_edit;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getIs_draft() {
        return this.is_draft;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getChapter_all_count() {
        return this.chapter_all_count;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCheck_reason() {
        return this.check_reason;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCheck_status() {
        return this.check_status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getCreated_at() {
        return this.created_at;
    }

    @NotNull
    public final List<String> component8() {
        return this.tag;
    }

    @NotNull
    public final List<String> component9() {
        return this.theme;
    }

    @NotNull
    public final CreateBookListBean copy(@NotNull String _id, @NotNull String book_pic, @NotNull String book_title, int chapter_all_count, @NotNull String check_reason, int check_status, long created_at, @NotNull List<String> tag, @NotNull List<String> theme, boolean can_edit, int is_draft) {
        _id.getClass();
        book_pic.getClass();
        book_title.getClass();
        check_reason.getClass();
        tag.getClass();
        theme.getClass();
        return new CreateBookListBean(_id, book_pic, book_title, chapter_all_count, check_reason, check_status, created_at, tag, theme, can_edit, is_draft);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateBookListBean)) {
            return false;
        }
        CreateBookListBean createBookListBean = (CreateBookListBean) other;
        return Intrinsics.b(this._id, createBookListBean._id) && Intrinsics.b(this.book_pic, createBookListBean.book_pic) && Intrinsics.b(this.book_title, createBookListBean.book_title) && this.chapter_all_count == createBookListBean.chapter_all_count && Intrinsics.b(this.check_reason, createBookListBean.check_reason) && this.check_status == createBookListBean.check_status && this.created_at == createBookListBean.created_at && Intrinsics.b(this.tag, createBookListBean.tag) && Intrinsics.b(this.theme, createBookListBean.theme) && this.can_edit == createBookListBean.can_edit && this.is_draft == createBookListBean.is_draft;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    public final boolean getCan_edit() {
        return this.can_edit;
    }

    public final int getChapter_all_count() {
        return this.chapter_all_count;
    }

    @NotNull
    public final String getCheck_reason() {
        return this.check_reason;
    }

    public final int getCheck_status() {
        return this.check_status;
    }

    public final long getCreated_at() {
        return this.created_at;
    }

    @NotNull
    public final List<String> getTag() {
        return this.tag;
    }

    @NotNull
    public final List<String> getTheme() {
        return this.theme;
    }

    @NotNull
    public final String get_id() {
        return this._id;
    }

    public int hashCode() {
        return Integer.hashCode(this.is_draft) + qub.a(dv9.a(dv9.a(y02.c(ij6.d(this.check_status, y02.d(ij6.d(this.chapter_all_count, y02.d(y02.d(this._id.hashCode() * 31, 31, this.book_pic), 31, this.book_title), 31), 31, this.check_reason), 31), 31, this.created_at), 31, this.tag), 31, this.theme), 31, this.can_edit);
    }

    public final int is_draft() {
        return this.is_draft;
    }

    @NotNull
    public String toString() {
        String str = this._id;
        String str2 = this.book_pic;
        String str3 = this.book_title;
        int i2 = this.chapter_all_count;
        String str4 = this.check_reason;
        int i3 = this.check_status;
        long j = this.created_at;
        List<String> list = this.tag;
        List<String> list2 = this.theme;
        boolean z = this.can_edit;
        int i4 = this.is_draft;
        StringBuilder sbO = dv9.o("CreateBookListBean(_id=", str, ", book_pic=", str2, ", book_title=");
        yz0.l(i2, str3, ", chapter_all_count=", ", check_reason=", sbO);
        yz0.l(i3, str4, ", check_status=", ", created_at=", sbO);
        sbO.append(j);
        sbO.append(", tag=");
        sbO.append(list);
        sbO.append(", theme=");
        sbO.append(list2);
        sbO.append(", can_edit=");
        sbO.append(z);
        return v10.i(sbO, ", is_draft=", i4, ")");
    }
}
