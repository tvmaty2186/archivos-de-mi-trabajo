package io.bidmachine;

import android.util.Size;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0000J\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lio/bidmachine/BannerAdSize;", "", TJAdUnitConstants.String.WIDTH, "", TJAdUnitConstants.String.HEIGHT, "isAdaptive", "", "(IIZ)V", "getHeight", "()I", "()Z", "getWidth", "equals", "other", "hashCode", "isSuitable", "otherWidth", "otherHeight", "toSize", "Landroid/util/Size;", "toString", "", "Companion", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BannerAdSize {

    @NotNull
    public static final BannerAdSize Banner;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final BannerAdSize[] FIXED_BANNER_AD_SIZES;

    @NotNull
    public static final BannerAdSize Leaderboard;

    @NotNull
    public static final BannerAdSize MediumRectangle;

    @NotNull
    public static final BannerAdSize Undefined;
    private final int height;
    private final boolean isAdaptive;
    private final int width;

    static {
        BannerAdSize bannerAdSize = new BannerAdSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50, false, 4, null);
        Banner = bannerAdSize;
        BannerAdSize bannerAdSize2 = new BannerAdSize(728, 90, false, 4, null);
        Leaderboard = bannerAdSize2;
        BannerAdSize bannerAdSize3 = new BannerAdSize(300, 250, false, 4, null);
        MediumRectangle = bannerAdSize3;
        Undefined = new BannerAdSize(-1, -1, false, 4, null);
        FIXED_BANNER_AD_SIZES = new BannerAdSize[]{bannerAdSize, bannerAdSize2, bannerAdSize3};
    }

    private BannerAdSize(int i2, int i3, boolean z) {
        this.width = i2;
        this.height = i3;
        this.isAdaptive = z;
    }

    @NotNull
    public static final BannerAdSize adaptive(int i2, int i3) {
        return INSTANCE.adaptive(i2, i3);
    }

    @Nullable
    public static final BannerAdSize firstFixedOrNull(int i2, int i3) {
        return INSTANCE.firstFixedOrNull(i2, i3);
    }

    public static final int getMaxAdaptiveHeight(int i2) {
        return INSTANCE.getMaxAdaptiveHeight(i2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!BannerAdSize.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        other.getClass();
        BannerAdSize bannerAdSize = (BannerAdSize) other;
        return this.width == bannerAdSize.width && this.height == bannerAdSize.height && this.isAdaptive == bannerAdSize.isAdaptive;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isAdaptive) + (((this.width * 31) + this.height) * 31);
    }

    /* JADX INFO: renamed from: isAdaptive, reason: from getter */
    public final boolean getIsAdaptive() {
        return this.isAdaptive;
    }

    public final boolean isSuitable(int otherWidth, int otherHeight) {
        boolean z = this.isAdaptive;
        int i2 = this.width;
        if (!z) {
            return i2 == otherWidth && this.height == otherHeight;
        }
        if (i2 < otherWidth) {
            return false;
        }
        int i3 = this.height;
        return i3 == 0 || i3 >= otherHeight;
    }

    @NotNull
    public final Size toSize() {
        return new Size(this.width, this.height);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("BannerAdSize(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", isAdaptive=");
        return v10.k(sb, this.isAdaptive, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lio/bidmachine/BannerAdSize$Companion;", "", "()V", "Banner", "Lio/bidmachine/BannerAdSize;", "FIXED_BANNER_AD_SIZES", "", "[Lio/bidmachine/BannerAdSize;", "Leaderboard", "MediumRectangle", "Undefined", "adaptive", TJAdUnitConstants.String.WIDTH, "", "maxHeight", "firstFixedOrNull", TJAdUnitConstants.String.HEIGHT, "getMaxAdaptiveHeight", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BannerAdSize adaptive(int width, int maxHeight) {
            return new BannerAdSize(width, maxHeight, true, null);
        }

        @Nullable
        public final BannerAdSize firstFixedOrNull(int width, int height) {
            for (BannerAdSize bannerAdSize : BannerAdSize.FIXED_BANNER_AD_SIZES) {
                if (bannerAdSize.isSuitable(width, height)) {
                    return bannerAdSize;
                }
            }
            return null;
        }

        public final int getMaxAdaptiveHeight(int width) {
            BannerAdSize bannerAdSize = BannerAdSize.Leaderboard;
            return width >= bannerAdSize.getWidth() ? bannerAdSize.getHeight() : BannerAdSize.Banner.getHeight();
        }

        private Companion() {
        }
    }

    public /* synthetic */ BannerAdSize(int i2, int i3, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, z);
    }

    public /* synthetic */ BannerAdSize(int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i4 & 4) != 0 ? false : z);
    }

    public final boolean isSuitable(@NotNull BannerAdSize other) {
        other.getClass();
        return isSuitable(other.width, other.height);
    }
}
