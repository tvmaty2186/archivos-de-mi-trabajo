package com.crazymaple.reelshort.common.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/AuthorInfoEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "authorId", "", "authorName", "authorPic", "workCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthorId", "()Ljava/lang/String;", "getAuthorName", "getAuthorPic", "getWorkCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AuthorInfoEntity extends BaseBean {

    @SerializedName("author_id")
    @Nullable
    private final String authorId;

    @SerializedName("author_name")
    @Nullable
    private final String authorName;

    @SerializedName("author_pic")
    @Nullable
    private final String authorPic;

    @SerializedName("work_count")
    @Nullable
    private final String workCount;

    public AuthorInfoEntity(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.authorId = str;
        this.authorName = str2;
        this.authorPic = str3;
        this.workCount = str4;
    }

    public static /* synthetic */ AuthorInfoEntity copy$default(AuthorInfoEntity authorInfoEntity, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = authorInfoEntity.authorId;
        }
        if ((i2 & 2) != 0) {
            str2 = authorInfoEntity.authorName;
        }
        if ((i2 & 4) != 0) {
            str3 = authorInfoEntity.authorPic;
        }
        if ((i2 & 8) != 0) {
            str4 = authorInfoEntity.workCount;
        }
        return authorInfoEntity.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthorId() {
        return this.authorId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthorName() {
        return this.authorName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthorPic() {
        return this.authorPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWorkCount() {
        return this.workCount;
    }

    @NotNull
    public final AuthorInfoEntity copy(@Nullable String authorId, @Nullable String authorName, @Nullable String authorPic, @Nullable String workCount) {
        return new AuthorInfoEntity(authorId, authorName, authorPic, workCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorInfoEntity)) {
            return false;
        }
        AuthorInfoEntity authorInfoEntity = (AuthorInfoEntity) other;
        return Intrinsics.b(this.authorId, authorInfoEntity.authorId) && Intrinsics.b(this.authorName, authorInfoEntity.authorName) && Intrinsics.b(this.authorPic, authorInfoEntity.authorPic) && Intrinsics.b(this.workCount, authorInfoEntity.workCount);
    }

    @Nullable
    public final String getAuthorId() {
        return this.authorId;
    }

    @Nullable
    public final String getAuthorName() {
        return this.authorName;
    }

    @Nullable
    public final String getAuthorPic() {
        return this.authorPic;
    }

    @Nullable
    public final String getWorkCount() {
        return this.workCount;
    }

    public int hashCode() {
        String str = this.authorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorPic;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.workCount;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.authorId;
        String str2 = this.authorName;
        return v10.j(dv9.o("AuthorInfoEntity(authorId=", str, ", authorName=", str2, ", authorPic="), this.authorPic, ", workCount=", this.workCount, ")");
    }
}
