package com.unity3d.ads.core.domain;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.services.core.properties.ClientProperties;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.px8;
import defpackage.ws1;
import defpackage.xz0;
import defpackage.zz0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0087B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidViewCapturer;", "", "Lns1;", "mainDispatcher", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "currentActivityDataSource", "", "sdkInt", "<init>", "(Lns1;Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;I)V", "Landroid/view/View;", "Landroid/app/Activity;", "activity", "(Landroid/view/View;)Landroid/app/Activity;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/graphics/Bitmap;", "invoke", "(Landroid/view/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lns1;", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "I", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidViewCapturer {

    @Nullable
    private final CurrentActivityDataSource currentActivityDataSource;

    @NotNull
    private final ns1 mainDispatcher;
    private final int sdkInt;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lws1;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2", f = "AndroidViewCapturer.kt", i = {0, 0, 0}, l = {90}, m = "invokeSuspend", n = {"window", "srcRect", "bitmap"}, s = {"L$0", "L$1", "L$2"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ View $view;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidViewCapturer.this.new AnonymousClass2(this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Window window;
            Activity currentActivity;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                return obj;
            }
            kotlin.b.b(obj);
            if (AndroidViewCapturer.this.sdkInt < 26) {
                throw new IllegalStateException(("Screen capture requires API 26+ (got " + AndroidViewCapturer.this.sdkInt + ')').toString());
            }
            int width = this.$view.getWidth();
            int height = this.$view.getHeight();
            if (width <= 0 || height <= 0) {
                throw new IllegalStateException(("Target view not laid out yet (" + width + 'x' + height + ')').toString());
            }
            CurrentActivityDataSource currentActivityDataSource = AndroidViewCapturer.this.currentActivityDataSource;
            if (currentActivityDataSource == null || (currentActivity = currentActivityDataSource.getCurrentActivity()) == null || (window = currentActivity.getWindow()) == null) {
                Activity activity = AndroidViewCapturer.this.activity(this.$view);
                window = activity != null ? activity.getWindow() : null;
                if (window == null) {
                    AndroidViewCapturer androidViewCapturer = AndroidViewCapturer.this;
                    View rootView = this.$view.getRootView();
                    rootView.getClass();
                    Activity activity2 = androidViewCapturer.activity(rootView);
                    window = activity2 != null ? activity2.getWindow() : null;
                    if (window == null) {
                        Activity activity3 = ClientProperties.getActivity();
                        window = activity3 != null ? activity3.getWindow() : null;
                        if (window == null) {
                            j2b.h("No window available to capture the ad view");
                            return null;
                        }
                    }
                }
            }
            int[] iArr = new int[2];
            this.$view.getLocationInWindow(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            Rect rect = new Rect(i3, i4, i3 + width, i4 + height);
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            this.L$0 = window;
            this.L$1 = rect;
            this.L$2 = bitmapCreateBitmap;
            this.label = 1;
            final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            zz0Var.v();
            PixelCopy.request(window, rect, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2$2$1
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i5) {
                    xz0 xz0Var = zz0Var;
                    if (i5 == 0) {
                        px8 px8Var = Result.Companion;
                        xz0Var.resumeWith(Result.m806constructorimpl(bitmapCreateBitmap));
                    } else {
                        px8 px8Var2 = Result.Companion;
                        xz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(new IllegalStateException(dv9.h("PixelCopy failed with result ", i5)))));
                    }
                }
            }, new Handler(Looper.getMainLooper()));
            Object objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return objS == coroutine_suspended ? coroutine_suspended : objS;
        }
    }

    public /* synthetic */ AndroidViewCapturer(ns1 ns1Var, CurrentActivityDataSource currentActivityDataSource, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(ns1Var, (i3 & 2) != 0 ? null : currentActivityDataSource, (i3 & 4) != 0 ? Build.VERSION.SDK_INT : i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity activity(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    @TargetApi(26)
    @Nullable
    public final Object invoke(@NotNull View view, @NotNull Continuation<? super Bitmap> continuation) {
        return ki1.S(this.mainDispatcher, new AnonymousClass2(view, null), continuation);
    }

    public AndroidViewCapturer(@NotNull ns1 ns1Var, @Nullable CurrentActivityDataSource currentActivityDataSource, int i2) {
        ns1Var.getClass();
        this.mainDispatcher = ns1Var;
        this.currentActivityDataSource = currentActivityDataSource;
        this.sdkInt = i2;
    }
}
