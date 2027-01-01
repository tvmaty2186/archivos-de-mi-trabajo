package com.cms.ad.sdk.strategy.metas2s;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
import com.cms.ad.sdk.api.nativeAd.NativeAdCallback;
import com.cms.ad.sdk.request.AdUnitState;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdBase;
import defpackage.j2b;
import defpackage.m55;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJD\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ)\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010 J'\u0010!\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\fH\u0016J\u0006\u0010&\u001a\u00020\u0010J\n\u0010'\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010)\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010*\u001a\u0004\u0018\u00010+H\u0016J\n\u0010,\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010-\u001a\u00020.H\u0016J\n\u0010/\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u00100\u001a\u0004\u0018\u00010\u0018H\u0016J\u000e\u00101\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u00102J\b\u00103\u001a\u00020\u0010H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sNative;", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sBaseAd;", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "creative", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "metaAd", "Lcom/facebook/ads/NativeAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;Lcom/facebook/ads/NativeAd;)V", "callback", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdCallback;", "isShow", "", "registerView", "", "activity", "Landroid/app/Activity;", "container", "Landroid/view/ViewGroup;", "nativeAdBinder", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "bookId", "", "mapForPoint", "", "(Landroid/app/Activity;Landroid/view/ViewGroup;Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bindText", "id", "", "value", "(Landroid/view/ViewGroup;Ljava/lang/Integer;Ljava/lang/String;)V", "bindMedia", "Lcom/facebook/ads/MediaView;", "(Landroid/app/Activity;Landroid/view/ViewGroup;Ljava/lang/Integer;)Lcom/facebook/ads/MediaView;", "setNativeAdCallback", "nativeAdCallback", "onClicked", "getTitle", "getBody", "callToAction", "getIcon", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd$Image;", "getStore", "getStarRating", "", "getAdvertiser", "getPrice", "isReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetaS2sNative extends MetaS2sBaseAd implements NativeAd {

    @Nullable
    private NativeAdCallback callback;
    private boolean isShow;

    @Nullable
    private com.facebook.ads.NativeAd metaAd;

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sNative$registerView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sNative", f = "MetaS2sNative.kt", i = {0, 0, 0, 0, 0, 0}, l = {27}, m = "registerView", n = {"activity", "container", "nativeAdBinder", "bookId", "mapForPoint", "ad"}, nl = {29}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    public static final class C06081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C06081(Continuation<? super C06081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetaS2sNative.this.registerView(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaS2sNative(@NotNull AdUnitState adUnitState, @NotNull MetaS2sCreative metaS2sCreative, @Nullable com.facebook.ads.NativeAd nativeAd) {
        super(adUnitState, metaS2sCreative);
        adUnitState.getClass();
        metaS2sCreative.getClass();
        this.metaAd = nativeAd;
    }

    private final MediaView bindMedia(Activity activity, ViewGroup container, Integer id) {
        MediaView mediaView = new MediaView(activity);
        if (id != null) {
            View viewFindViewById = container.findViewById(id.intValue());
            ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            if (viewGroup != null) {
                viewGroup.addView(mediaView, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        return mediaView;
    }

    private final void bindText(ViewGroup container, Integer id, String value) {
        if (id == null || value == null || value.length() == 0) {
            return;
        }
        View viewFindViewById = container.findViewById(id.intValue());
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setText(value);
        }
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String callToAction() {
        com.facebook.ads.NativeAd nativeAd = this.metaAd;
        if (nativeAd != null) {
            return nativeAd.getAdCallToAction();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        com.facebook.ads.NativeAd nativeAd = this.metaAd;
        if (nativeAd != null) {
            nativeAd.unregisterView();
        }
        com.facebook.ads.NativeAd nativeAd2 = this.metaAd;
        if (nativeAd2 != null) {
            nativeAd2.destroy();
        }
        this.metaAd = null;
        this.callback = null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getAdvertiser() {
        com.facebook.ads.NativeAd nativeAd = this.metaAd;
        if (nativeAd != null) {
            return nativeAd.getAdvertiserName();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getBody() {
        com.facebook.ads.NativeAd nativeAd = this.metaAd;
        if (nativeAd != null) {
            return nativeAd.getAdBodyText();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public NativeAd.Image getIcon() {
        final NativeAdBase.Image adIcon;
        com.facebook.ads.NativeAd nativeAd = this.metaAd;
        if (nativeAd == null || (adIcon = nativeAd.getAdIcon()) == null) {
            return null;
        }
        return new NativeAd.Image() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sNative.getIcon.1
            @Override // com.cms.ad.sdk.api.nativeAd.NativeAd.Image
            public Drawable getDrawable() {
                return null;
            }

            @Override // com.cms.ad.sdk.api.nativeAd.NativeAd.Image
            public String getUrl() {
                return adIcon.getUrl();
            }
        };
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getPrice() {
        return null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public double getStarRating() {
        NativeAdBase.Rating adStarRating;
        com.facebook.ads.NativeAd nativeAd = this.metaAd;
        if (nativeAd == null || (adStarRating = nativeAd.getAdStarRating()) == null) {
            return 0.0d;
        }
        return adStarRating.getValue();
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getStore() {
        return null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getTitle() {
        com.facebook.ads.NativeAd nativeAd = this.metaAd;
        if (nativeAd != null) {
            return nativeAd.getAdHeadline();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.strategy.metas2s.MetaS2sBaseAd, com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        com.facebook.ads.NativeAd nativeAd;
        com.facebook.ads.NativeAd nativeAd2;
        return (this.isShow || (nativeAd = this.metaAd) == null || !nativeAd.isAdLoaded() || (nativeAd2 = this.metaAd) == null || nativeAd2.isAdInvalidated()) ? Boxing.boxBoolean(false) : super.isReady(continuation);
    }

    public final void onClicked() {
        NativeAdCallback nativeAdCallback = this.callback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onClick();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public Object registerView(@NotNull Activity activity, @NotNull ViewGroup viewGroup, @NotNull NativeAdBinder nativeAdBinder, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        C06081 c06081;
        Activity activity2;
        com.facebook.ads.NativeAd nativeAd;
        View viewFindViewById;
        if (continuation instanceof C06081) {
            c06081 = (C06081) continuation;
            int i2 = c06081.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c06081.label = i2 - Integer.MIN_VALUE;
            } else {
                c06081 = new C06081(continuation);
            }
        } else {
            c06081 = new C06081(continuation);
        }
        Object obj = c06081.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c06081.label;
        ImageView imageView = null;
        if (i3 == 0) {
            b.b(obj);
            initPointInfo(getAdUnitState());
            com.facebook.ads.NativeAd nativeAd2 = this.metaAd;
            if (nativeAd2 == null) {
                return Unit.a;
            }
            c06081.L$0 = activity;
            c06081.L$1 = viewGroup;
            c06081.L$2 = nativeAdBinder;
            c06081.L$3 = SpillingKt.nullOutSpilledVariable(str);
            c06081.L$4 = SpillingKt.nullOutSpilledVariable(map);
            c06081.L$5 = nativeAd2;
            c06081.label = 1;
            Object objIsReady = isReady(c06081);
            if (objIsReady == coroutine_suspended) {
                return coroutine_suspended;
            }
            activity2 = activity;
            nativeAd = nativeAd2;
            obj = objIsReady;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nativeAd = (com.facebook.ads.NativeAd) c06081.L$5;
            nativeAdBinder = (NativeAdBinder) c06081.L$2;
            viewGroup = (ViewGroup) c06081.L$1;
            activity2 = (Activity) c06081.L$0;
            b.b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.a;
        }
        nativeAd.unregisterView();
        bindText(viewGroup, nativeAdBinder.getTitleTextViewId(), getTitle());
        bindText(viewGroup, nativeAdBinder.getBodyTextViewId(), getBody());
        bindText(viewGroup, nativeAdBinder.getAdvertiserTextViewId(), getAdvertiser());
        bindText(viewGroup, nativeAdBinder.getCallToActionButtonId(), callToAction());
        MediaView mediaViewBindMedia = bindMedia(activity2, viewGroup, nativeAdBinder.getMediaContainerViewGroupId());
        Integer iconImageViewId = nativeAdBinder.getIconImageViewId();
        if (iconImageViewId != null) {
            View viewFindViewById2 = viewGroup.findViewById(iconImageViewId.intValue());
            if (viewFindViewById2 instanceof ImageView) {
                imageView = (ImageView) viewFindViewById2;
            }
        }
        ArrayList arrayList = new ArrayList();
        Integer callToActionButtonId = nativeAdBinder.getCallToActionButtonId();
        if (callToActionButtonId != null && (viewFindViewById = viewGroup.findViewById(callToActionButtonId.intValue())) != null) {
            Boxing.boxBoolean(arrayList.add(viewFindViewById));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(viewGroup);
        }
        if (imageView != null) {
            nativeAd.registerViewForInteraction(viewGroup, mediaViewBindMedia, imageView, arrayList);
        } else {
            nativeAd.registerViewForInteraction(viewGroup, mediaViewBindMedia, arrayList);
        }
        if (!this.isShow) {
            this.isShow = true;
            notifyPaidOnce();
            NativeAdCallback nativeAdCallback = this.callback;
            if (nativeAdCallback != null) {
                nativeAdCallback.onShowSuccess();
            }
        }
        return Unit.a;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public void setNativeAdCallback(@NotNull NativeAdCallback nativeAdCallback) {
        nativeAdCallback.getClass();
        this.callback = nativeAdCallback;
    }
}
