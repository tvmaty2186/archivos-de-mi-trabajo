package com.cms.ad.sdk.api.nativeAd;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "", "<init>", "()V", "titleTextViewId", "", "getTitleTextViewId", "()Ljava/lang/Integer;", "setTitleTextViewId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "bodyTextViewId", "getBodyTextViewId", "setBodyTextViewId", "advertiserTextViewId", "getAdvertiserTextViewId", "setAdvertiserTextViewId", "iconImageViewId", "getIconImageViewId", "setIconImageViewId", "callToActionButtonId", "getCallToActionButtonId", "setCallToActionButtonId", "mediaContainerViewGroupId", "getMediaContainerViewGroupId", "setMediaContainerViewGroupId", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeAdBinder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private Integer advertiserTextViewId;

    @Nullable
    private Integer bodyTextViewId;

    @Nullable
    private Integer callToActionButtonId;

    @Nullable
    private Integer iconImageViewId;

    @Nullable
    private Integer mediaContainerViewGroupId;

    @Nullable
    private Integer titleTextViewId;

    @Nullable
    public final Integer getAdvertiserTextViewId() {
        return this.advertiserTextViewId;
    }

    @Nullable
    public final Integer getBodyTextViewId() {
        return this.bodyTextViewId;
    }

    @Nullable
    public final Integer getCallToActionButtonId() {
        return this.callToActionButtonId;
    }

    @Nullable
    public final Integer getIconImageViewId() {
        return this.iconImageViewId;
    }

    @Nullable
    public final Integer getMediaContainerViewGroupId() {
        return this.mediaContainerViewGroupId;
    }

    @Nullable
    public final Integer getTitleTextViewId() {
        return this.titleTextViewId;
    }

    public final void setAdvertiserTextViewId(@Nullable Integer num) {
        this.advertiserTextViewId = num;
    }

    public final void setBodyTextViewId(@Nullable Integer num) {
        this.bodyTextViewId = num;
    }

    public final void setCallToActionButtonId(@Nullable Integer num) {
        this.callToActionButtonId = num;
    }

    public final void setIconImageViewId(@Nullable Integer num) {
        this.iconImageViewId = num;
    }

    public final void setMediaContainerViewGroupId(@Nullable Integer num) {
        this.mediaContainerViewGroupId = num;
    }

    public final void setTitleTextViewId(@Nullable Integer num) {
        this.titleTextViewId = num;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "", "block", "build", "(Lkotlin/jvm/functions/Function1;)Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NativeAdBinder build(@NotNull Function1<? super NativeAdBinder, Unit> block) {
            block.getClass();
            NativeAdBinder nativeAdBinder = new NativeAdBinder();
            block.invoke(nativeAdBinder);
            return nativeAdBinder;
        }

        private Companion() {
        }
    }
}
