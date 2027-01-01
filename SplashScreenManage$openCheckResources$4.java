package com.newleaf.app.android.victor.splash;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import com.bumptech.glide.load.DecodeFormat;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SplashConfigBean;
import com.newleaf.app.android.victor.splash.SplashScreenManage$SplashAdAction;
import com.newleaf.app.android.victor.splash.a;
import com.opensource.svgaplayer.SVGACache$Type;
import com.opensource.svgaplayer.SVGAImageView;
import defpackage.b46;
import defpackage.bs9;
import defpackage.cy0;
import defpackage.ds5;
import defpackage.ds9;
import defpackage.fs9;
import defpackage.goa;
import defpackage.j2b;
import defpackage.jj0;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.ko4;
import defpackage.l2c;
import defpackage.m55;
import defpackage.mv8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pv2;
import defpackage.q29;
import defpackage.r32;
import defpackage.sa8;
import defpackage.t97;
import defpackage.vr9;
import defpackage.ws1;
import defpackage.wu8;
import defpackage.x94;
import defpackage.yg4;
import defpackage.yr9;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.splash.SplashScreenManage$openCheckResources$4", f = "SplashScreenManage.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, nl = {280}, s = {}, v = 2)
final class SplashScreenManage$openCheckResources$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AtomicBoolean $hasLifecycleDestroyed;
    final /* synthetic */ boolean $isFirstLaunch;
    final /* synthetic */ CountDownLatch $latch;
    final /* synthetic */ FrameLayout $layout;
    final /* synthetic */ ds5 $lifecycle;
    final /* synthetic */ ds9 $observer;
    final /* synthetic */ Function0<Unit> $onCompletion;
    final /* synthetic */ Ref$BooleanRef $shouldPlaySplashExitAnimator;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.splash.SplashScreenManage$openCheckResources$4$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.splash.SplashScreenManage$openCheckResources$4$1", f = "SplashScreenManage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtomicBoolean $hasLifecycleDestroyed;
        final /* synthetic */ boolean $isFirstLaunch;
        final /* synthetic */ FrameLayout $layout;
        final /* synthetic */ ds5 $lifecycle;
        final /* synthetic */ ds9 $observer;
        final /* synthetic */ Function0<Unit> $onCompletion;
        final /* synthetic */ Ref$BooleanRef $shouldPlaySplashExitAnimator;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ds5 ds5Var, ds9 ds9Var, AtomicBoolean atomicBoolean, a aVar, FrameLayout frameLayout, Function0<Unit> function0, boolean z, Ref$BooleanRef ref$BooleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$lifecycle = ds5Var;
            this.$observer = ds9Var;
            this.$hasLifecycleDestroyed = atomicBoolean;
            this.this$0 = aVar;
            this.$layout = frameLayout;
            this.$onCompletion = function0;
            this.$isFirstLaunch = z;
            this.$shouldPlaySplashExitAnimator = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$lifecycle, this.$observer, this.$hasLifecycleDestroyed, this.this$0, this.$layout, this.$onCompletion, this.$isFirstLaunch, this.$shouldPlaySplashExitAnimator, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v8, types: [T, androidx.lifecycle.LifecycleObserver, as9] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            SVGAImageView sVGAImageView;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.$lifecycle.getLifecycle().c(this.$observer);
            if (this.$hasLifecycleDestroyed.get() || this.$lifecycle.getLifecycle().b() == Lifecycle$State.DESTROYED) {
                return Unit.a;
            }
            a aVar = this.this$0;
            final int i2 = 1;
            if (!aVar.e || aVar.f == null) {
                boolean z = this.$isFirstLaunch;
                boolean z2 = this.$shouldPlaySplashExitAnimator.element;
                ds5 ds5Var = this.$lifecycle;
                FrameLayout frameLayout = this.$layout;
                Function0<Unit> function0 = this.$onCompletion;
                if (!aVar.c) {
                    if (z || r32.z().booleanValue()) {
                        if (!aVar.c) {
                            aVar.c = true;
                            function0.invoke();
                        }
                    } else if (z2) {
                        vr9 vr9Var = new vr9(i2, aVar, function0);
                        ViewParent parent = frameLayout.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        View view2 = view == null ? frameLayout : view;
                        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                        view2.animate().cancel();
                        view2.animate().alpha(0.0f).setDuration(500L).setInterpolator(new LinearInterpolator()).setListener(new sa8(ref$BooleanRef, view2, ds5Var, vr9Var, 1)).start();
                    } else if (!aVar.c) {
                        aVar.c = true;
                        function0.invoke();
                    }
                }
            } else {
                View view3 = this.$layout;
                ViewParent parent2 = view3.getParent();
                View view4 = parent2 instanceof View ? (View) parent2 : null;
                if (view4 != null) {
                    view3 = view4;
                }
                view3.animate().cancel();
                view3.setAlpha(1.0f);
                final a aVar2 = this.this$0;
                final ds5 ds5Var2 = this.$lifecycle;
                final FrameLayout frameLayout2 = this.$layout;
                Function0<Unit> function1 = this.$onCompletion;
                if (aVar2.e) {
                    aVar2.d = SystemClock.elapsedRealtime();
                    aVar2.l(SplashScreenManage$SplashAdAction.SHOW, null);
                    final t97 t97Var = new t97(20, aVar2, function1);
                    ImageView imageViewF = a.f(frameLayout2);
                    if (imageViewF instanceof SplashLogoFrameImageView) {
                        ((SplashLogoFrameImageView) imageViewF).f(true);
                    }
                    imageViewF.clearAnimation();
                    imageViewF.setVisibility(8);
                    SplashConfigBean splashConfigBean = aVar2.b;
                    if (splashConfigBean == null) {
                        t97Var.invoke(null);
                    } else {
                        SplashConfigBean.ResourcesType resourcesType = splashConfigBean.getResourcesType();
                        int i3 = resourcesType == null ? -1 : bs9.$EnumSwitchMapping$0[resourcesType.ordinal()];
                        if (i3 != -1) {
                            final int i4 = 2;
                            if (i3 == 1) {
                                int putInDuration = splashConfigBean.getPutInDuration();
                                if (aVar2.f != null) {
                                    ImageView appCompatImageView = (ImageView) frameLayout2.findViewById(R.id.splash_image);
                                    if (appCompatImageView == null) {
                                        appCompatImageView = new AppCompatImageView(frameLayout2.getContext());
                                        appCompatImageView.setId(R.id.splash_image);
                                        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        frameLayout2.addView(appCompatImageView, new FrameLayout.LayoutParams(-1, -1));
                                    }
                                    mv8 mv8VarD = com.bumptech.glide.a.d(appCompatImageView.getContext());
                                    File file = aVar2.f;
                                    ((wu8) ((wu8) ((wu8) ((wu8) ((wu8) mv8VarD.o(file != null ? file.getAbsoluteFile() : null).h(pv2.b)).i()).g()).z(true)).m(DecodeFormat.PREFER_RGB_565)).M(appCompatImageView);
                                    a.m(ds5Var2, frameLayout2, putInDuration, t97Var);
                                    goa.n(new Function0() { // from class: tr9
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i5 = i4;
                                            t97 t97Var2 = t97Var;
                                            switch (i5) {
                                                case 0:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                                case 1:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                                default:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    }, appCompatImageView);
                                } else {
                                    t97Var.invoke(null);
                                }
                            } else if (i3 == 2) {
                                int putInDuration2 = splashConfigBean.getPutInDuration();
                                if (aVar2.f != null) {
                                    SVGAImageView sVGAImageView2 = (SVGAImageView) frameLayout2.findViewById(R.id.splash_svga);
                                    if (sVGAImageView2 == null) {
                                        Context context = frameLayout2.getContext();
                                        context.getClass();
                                        SVGAImageView sVGAImageView3 = new SVGAImageView(context, null, 0, 6, null);
                                        sVGAImageView3.setId(R.id.splash_svga);
                                        sVGAImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                        layoutParams.gravity = 17;
                                        frameLayout2.addView(sVGAImageView3, layoutParams);
                                        sVGAImageView = sVGAImageView3;
                                    } else {
                                        sVGAImageView = sVGAImageView2;
                                    }
                                    cy0 cy0Var = new cy0(sVGAImageView, aVar2, ds5Var2, frameLayout2, putInDuration2, t97Var);
                                    Set set = x94.a;
                                    Context applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
                                    applicationContext.getClass();
                                    FileInputStream fileInputStream = new FileInputStream(aVar2.f);
                                    SVGACache$Type sVGACache$Type = q29.a;
                                    File file2 = aVar2.f;
                                    file2.getClass();
                                    String absolutePath = file2.getAbsolutePath();
                                    absolutePath.getClass();
                                    x94.e(applicationContext, fileInputStream, q29.b(absolutePath), cy0Var, null);
                                    goa.n(new Function0() { // from class: tr9
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i5 = i2;
                                            t97 t97Var2 = t97Var;
                                            switch (i5) {
                                                case 0:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                                case 1:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                                default:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    }, sVGAImageView);
                                } else {
                                    t97Var.invoke(null);
                                }
                            } else {
                                if (i3 != 3) {
                                    l2c.g();
                                    return null;
                                }
                                final int putInDuration3 = splashConfigBean.getPutInDuration();
                                final File file3 = aVar2.f;
                                if (file3 != null) {
                                    TextureView textureView = (TextureView) frameLayout2.findViewById(R.id.splash_video);
                                    if (textureView == null) {
                                        textureView = new TextureView(frameLayout2.getContext());
                                        textureView.setId(R.id.splash_video);
                                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                                        layoutParams2.gravity = 17;
                                        frameLayout2.addView(textureView, layoutParams2);
                                    }
                                    final TextureView textureView2 = textureView;
                                    final MediaPlayer mediaPlayer = new MediaPlayer();
                                    final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                                    final Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                                    final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                    mediaPlayer.setDataSource(file3.getAbsolutePath());
                                    mediaPlayer.setLooping(true);
                                    textureView2.setSurfaceTextureListener(new fs9(mediaPlayer));
                                    mediaPlayer.setVideoScalingMode(2);
                                    mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: xr9
                                        @Override // android.media.MediaPlayer.OnErrorListener
                                        public final boolean onError(MediaPlayer mediaPlayer2, int i5, int i6) {
                                            Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef2;
                                            boolean z3 = ref$BooleanRef4.element;
                                            Ref$BooleanRef ref$BooleanRef5 = ref$BooleanRef3;
                                            boolean z4 = ref$BooleanRef5.element;
                                            boolean zIsAvailable = textureView2.isAvailable();
                                            long length = file3.length();
                                            ds5 ds5Var3 = ds5Var2;
                                            Lifecycle$State lifecycle$StateB = ds5Var3.getLifecycle().b();
                                            StringBuilder sbM = jl5.m(i5, i6, "MediaPlayer error what=", ", extra=", ", prepared=");
                                            sbM.append(z3);
                                            sbM.append(", released=");
                                            sbM.append(z4);
                                            sbM.append(", textureAvailable=");
                                            sbM.append(zIsAvailable);
                                            sbM.append(", fileLength=");
                                            sbM.append(length);
                                            sbM.append(", lifecycle=");
                                            sbM.append(lifecycle$StateB);
                                            rv.C("SplashScreenManage", sbM.toString());
                                            a.j(ds5Var3, mediaPlayer, ref$BooleanRef5, ref$BooleanRef4, ref$ObjectRef);
                                            t97Var.invoke(null);
                                            return true;
                                        }
                                    });
                                    mediaPlayer.setOnInfoListener(new jj0());
                                    mediaPlayer.setOnVideoSizeChangedListener(new yr9());
                                    mediaPlayer.setOnCompletionListener(new ko4(t97Var, i4));
                                    mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: zr9
                                        @Override // android.media.MediaPlayer.OnPreparedListener
                                        public final void onPrepared(MediaPlayer mediaPlayer2) {
                                            Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef3;
                                            if (ref$BooleanRef4.element) {
                                                return;
                                            }
                                            Ref$BooleanRef ref$BooleanRef5 = ref$BooleanRef2;
                                            ref$BooleanRef5.element = true;
                                            aVar2.getClass();
                                            MediaPlayer mediaPlayer3 = mediaPlayer;
                                            u8b.a(textureView2, Integer.valueOf((int) ((mediaPlayer3.getVideoWidth() / mediaPlayer3.getVideoHeight()) * z69.f())), Integer.valueOf(z69.f()));
                                            mediaPlayer3.start();
                                            t97 t97Var2 = t97Var;
                                            Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                            ds5 ds5Var3 = ds5Var2;
                                            a.m(ds5Var3, frameLayout2, putInDuration3, new ur9(t97Var2, ref$BooleanRef4, ref$BooleanRef5, ref$ObjectRef2, mediaPlayer3, ds5Var3, 0));
                                        }
                                    });
                                    mediaPlayer.prepareAsync();
                                    ?? r8 = new LifecycleEventObserver() { // from class: as9
                                        @Override // androidx.lifecycle.LifecycleEventObserver
                                        public final void onStateChanged(ds5 ds5Var3, Lifecycle$Event lifecycle$Event) {
                                            ds5Var3.getClass();
                                            lifecycle$Event.getClass();
                                            Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_DESTROY;
                                            Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef3;
                                            Ref$BooleanRef ref$BooleanRef5 = ref$BooleanRef2;
                                            MediaPlayer mediaPlayer2 = mediaPlayer;
                                            if (lifecycle$Event == lifecycle$Event2) {
                                                a.j(ds5Var2, mediaPlayer2, ref$BooleanRef4, ref$BooleanRef5, ref$ObjectRef);
                                                return;
                                            }
                                            if (ref$BooleanRef4.element || !ref$BooleanRef5.element) {
                                                return;
                                            }
                                            try {
                                                if (lifecycle$Event != Lifecycle$Event.ON_PAUSE && lifecycle$Event != Lifecycle$Event.ON_STOP) {
                                                    if (lifecycle$Event != Lifecycle$Event.ON_RESUME || mediaPlayer2.isPlaying()) {
                                                        return;
                                                    }
                                                    mediaPlayer2.start();
                                                    return;
                                                }
                                                if (mediaPlayer2.isPlaying()) {
                                                    mediaPlayer2.pause();
                                                }
                                            } catch (IllegalStateException e) {
                                                rv.C("SplashScreenManage", "change player state error " + e);
                                            }
                                        }
                                    };
                                    ref$ObjectRef.element = r8;
                                    ds5Var2.getLifecycle().a(r8);
                                    final int i5 = 0;
                                    goa.n(new Function0() { // from class: tr9
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i6 = i5;
                                            t97 t97Var2 = t97Var;
                                            switch (i6) {
                                                case 0:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                                case 1:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                                default:
                                                    t97Var2.invoke(SplashScreenManage$SplashAdAction.CLICK);
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    }, textureView2);
                                } else {
                                    t97Var.invoke(null);
                                }
                            }
                        } else {
                            t97Var.invoke(null);
                        }
                    }
                } else if (!aVar2.c) {
                    aVar2.c = true;
                    function1.invoke();
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashScreenManage$openCheckResources$4(CountDownLatch countDownLatch, ds5 ds5Var, ds9 ds9Var, AtomicBoolean atomicBoolean, a aVar, FrameLayout frameLayout, Function0<Unit> function0, boolean z, Ref$BooleanRef ref$BooleanRef, Continuation<? super SplashScreenManage$openCheckResources$4> continuation) {
        super(2, continuation);
        this.$latch = countDownLatch;
        this.$lifecycle = ds5Var;
        this.$observer = ds9Var;
        this.$hasLifecycleDestroyed = atomicBoolean;
        this.this$0 = aVar;
        this.$layout = frameLayout;
        this.$onCompletion = function0;
        this.$isFirstLaunch = z;
        this.$shouldPlaySplashExitAnimator = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplashScreenManage$openCheckResources$4(this.$latch, this.$lifecycle, this.$observer, this.$hasLifecycleDestroyed, this.this$0, this.$layout, this.$onCompletion, this.$isFirstLaunch, this.$shouldPlaySplashExitAnimator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SplashScreenManage$openCheckResources$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            try {
                this.$latch.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                jl5.t("wait splash resource interrupted: ", e.getMessage(), "SplashScreenManage");
            }
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lifecycle, this.$observer, this.$hasLifecycleDestroyed, this.this$0, this.$layout, this.$onCompletion, this.$isFirstLaunch, this.$shouldPlaySplashExitAnimator, null);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
