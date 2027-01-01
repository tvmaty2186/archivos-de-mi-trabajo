package com.newleaf.app.android.victor.util;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/util/ImageProcessOptions;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "widthPx", "", "quality", "format", "Lcom/newleaf/app/android/victor/util/ImageProcessFormat;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/util/ImageProcessFormat;)V", "getWidthPx", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQuality", "getFormat", "()Lcom/newleaf/app/android/victor/util/ImageProcessFormat;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/util/ImageProcessFormat;)Lcom/newleaf/app/android/victor/util/ImageProcessOptions;", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImageProcessOptions extends BaseBean {

    @Nullable
    private final ImageProcessFormat format;

    @Nullable
    private final Integer quality;

    @Nullable
    private final Integer widthPx;

    public /* synthetic */ ImageProcessOptions(Integer num, Integer num2, ImageProcessFormat imageProcessFormat, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? 80 : num2, (i2 & 4) != 0 ? ImageProcessFormat.WEBP : imageProcessFormat);
    }

    public static /* synthetic */ ImageProcessOptions copy$default(ImageProcessOptions imageProcessOptions, Integer num, Integer num2, ImageProcessFormat imageProcessFormat, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = imageProcessOptions.widthPx;
        }
        if ((i2 & 2) != 0) {
            num2 = imageProcessOptions.quality;
        }
        if ((i2 & 4) != 0) {
            imageProcessFormat = imageProcessOptions.format;
        }
        return imageProcessOptions.copy(num, num2, imageProcessFormat);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getWidthPx() {
        return this.widthPx;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getQuality() {
        return this.quality;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageProcessFormat getFormat() {
        return this.format;
    }

    @NotNull
    public final ImageProcessOptions copy(@Nullable Integer widthPx, @Nullable Integer quality, @Nullable ImageProcessFormat format) {
        return new ImageProcessOptions(widthPx, quality, format);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageProcessOptions)) {
            return false;
        }
        ImageProcessOptions imageProcessOptions = (ImageProcessOptions) other;
        return Intrinsics.b(this.widthPx, imageProcessOptions.widthPx) && Intrinsics.b(this.quality, imageProcessOptions.quality) && this.format == imageProcessOptions.format;
    }

    @Nullable
    public final ImageProcessFormat getFormat() {
        return this.format;
    }

    @Nullable
    public final Integer getQuality() {
        return this.quality;
    }

    @Nullable
    public final Integer getWidthPx() {
        return this.widthPx;
    }

    public int hashCode() {
        Integer num = this.widthPx;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.quality;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        ImageProcessFormat imageProcessFormat = this.format;
        return iHashCode2 + (imageProcessFormat != null ? imageProcessFormat.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageProcessOptions(widthPx=" + this.widthPx + ", quality=" + this.quality + ", format=" + this.format + ")";
    }

    public ImageProcessOptions(@Nullable Integer num, @Nullable Integer num2, @Nullable ImageProcessFormat imageProcessFormat) {
        this.widthPx = num;
        this.quality = num2;
        this.format = imageProcessFormat;
    }

    public ImageProcessOptions() {
        this(null, null, null, 7, null);
    }
}
