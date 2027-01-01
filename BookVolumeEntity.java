package com.crazymaple.reelshort.common.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/BookVolumeEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "volumeId", "", "volumeName", "totalPages", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getVolumeId", "()Ljava/lang/String;", "getVolumeName", "getTotalPages", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookVolumeEntity extends BaseBean {

    @SerializedName("total_pages")
    private final int totalPages;

    @SerializedName("volume_id")
    @Nullable
    private final String volumeId;

    @SerializedName("volume_name")
    @Nullable
    private final String volumeName;

    public BookVolumeEntity(@Nullable String str, @Nullable String str2, int i2) {
        this.volumeId = str;
        this.volumeName = str2;
        this.totalPages = i2;
    }

    public static /* synthetic */ BookVolumeEntity copy$default(BookVolumeEntity bookVolumeEntity, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = bookVolumeEntity.volumeId;
        }
        if ((i3 & 2) != 0) {
            str2 = bookVolumeEntity.volumeName;
        }
        if ((i3 & 4) != 0) {
            i2 = bookVolumeEntity.totalPages;
        }
        return bookVolumeEntity.copy(str, str2, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVolumeId() {
        return this.volumeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVolumeName() {
        return this.volumeName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalPages() {
        return this.totalPages;
    }

    @NotNull
    public final BookVolumeEntity copy(@Nullable String volumeId, @Nullable String volumeName, int totalPages) {
        return new BookVolumeEntity(volumeId, volumeName, totalPages);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookVolumeEntity)) {
            return false;
        }
        BookVolumeEntity bookVolumeEntity = (BookVolumeEntity) other;
        return Intrinsics.b(this.volumeId, bookVolumeEntity.volumeId) && Intrinsics.b(this.volumeName, bookVolumeEntity.volumeName) && this.totalPages == bookVolumeEntity.totalPages;
    }

    public final int getTotalPages() {
        return this.totalPages;
    }

    @Nullable
    public final String getVolumeId() {
        return this.volumeId;
    }

    @Nullable
    public final String getVolumeName() {
        return this.volumeName;
    }

    public int hashCode() {
        String str = this.volumeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.volumeName;
        return Integer.hashCode(this.totalPages) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.volumeId;
        String str2 = this.volumeName;
        return js1.k(dv9.o("BookVolumeEntity(volumeId=", str, ", volumeName=", str2, ", totalPages="), ")", this.totalPages);
    }

    public /* synthetic */ BookVolumeEntity(String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? 0 : i2);
    }
}
