package com.cms.ad.sdk.api.nativeAd;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.cms.ad.sdk.api.CmsAd;
import defpackage.zg0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u001cJF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\rH¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\n\u0010\u0017\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u0018\u001a\u00020\u0019H&J\n\u0010\u001a\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\u001b\u001a\u0004\u0018\u00010\u000bH&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "Lcom/cms/ad/sdk/api/CmsAd;", "registerView", "", "activity", "Landroid/app/Activity;", "container", "Landroid/view/ViewGroup;", "nativeAdBinder", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "bookId", "", "mapForPoint", "", "(Landroid/app/Activity;Landroid/view/ViewGroup;Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setNativeAdCallback", "nativeAdCallback", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdCallback;", "getTitle", "getBody", "callToAction", "getIcon", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd$Image;", "getStore", "getStarRating", "", "getAdvertiser", "getPrice", "Image", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NativeAd extends CmsAd {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static double getComparablePrice(@NotNull NativeAd nativeAd) {
            return NativeAd.super.getComparablePrice();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/api/nativeAd/NativeAd$Image;", "", "getDrawable", "Landroid/graphics/drawable/Drawable;", "getUrl", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Image {
        @Nullable
        Drawable getDrawable();

        @Nullable
        String getUrl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object registerView$default(NativeAd nativeAd, Activity activity, ViewGroup viewGroup, NativeAdBinder nativeAdBinder, String str, Map map, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: registerView");
            return null;
        }
        if ((i2 & 16) != 0) {
            map = b.d();
        }
        return nativeAd.registerView(activity, viewGroup, nativeAdBinder, str, map, continuation);
    }

    @Nullable
    String callToAction();

    @Nullable
    String getAdvertiser();

    @Nullable
    String getBody();

    @Nullable
    Image getIcon();

    @Nullable
    String getPrice();

    double getStarRating();

    @Nullable
    String getStore();

    @Nullable
    String getTitle();

    @Nullable
    Object registerView(@NotNull Activity activity, @NotNull ViewGroup viewGroup, @NotNull NativeAdBinder nativeAdBinder, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation);

    void setNativeAdCallback(@NotNull NativeAdCallback nativeAdCallback);
}
