package com.airbnb.android.react.lottie;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.b;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.dk8;
import defpackage.f6c;
import defpackage.h13;
import defpackage.iab;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.nl;
import defpackage.o26;
import defpackage.oab;
import defpackage.pj8;
import defpackage.q16;
import defpackage.qba;
import defpackage.qf1;
import defpackage.s94;
import defpackage.sd7;
import defpackage.u16;
import defpackage.v16;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010\u0018J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010\u0018J!\u0010(\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b+\u0010)J!\u0010-\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b-\u0010)J!\u0010.\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b.\u0010)J\u001f\u00101\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u00100\u001a\u00020/H\u0017¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b4\u0010)J!\u00106\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b6\u0010)J\u001f\u00109\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u00108\u001a\u000207H\u0017¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;H\u0017¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010?\u001a\u00020/H\u0017¢\u0006\u0004\b@\u00102J\u001f\u0010B\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010A\u001a\u00020/H\u0017¢\u0006\u0004\bB\u00102J!\u0010D\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010C\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\bD\u0010)J\u001f\u0010F\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010E\u001a\u00020/H\u0017¢\u0006\u0004\bF\u00102J\u001f\u0010H\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010G\u001a\u00020/H\u0017¢\u0006\u0004\bH\u00102J\u001f\u0010J\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010I\u001a\u00020/H\u0017¢\u0006\u0004\bJ\u00102J!\u0010L\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010K\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\bL\u0010MJ!\u0010O\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010N\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\bO\u0010MJ#\u0010Q\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010P\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bQ\u0010MJ!\u0010S\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020U2\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\bV\u0010WR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020U0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/airbnb/lottie/LottieAnimationView;", "<init>", "()V", "Liab;", "getDelegate", "()Liab;", "", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/airbnb/lottie/LottieAnimationView;", "", "getExportedCustomDirectEventTypeConstants", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onAfterUpdateTransaction", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "root", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "", "startFrame", "endFrame", "play", "(Lcom/airbnb/lottie/LottieAnimationView;II)V", "reset", CampaignEx.JSON_NATIVE_VIDEO_PAUSE, CampaignEx.JSON_NATIVE_VIDEO_RESUME, "name", "setSourceName", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;)V", "json", "setSourceJson", "urlString", "setSourceURL", "setSourceDotLottieURI", "", "cacheComposition", "setCacheComposition", "(Lcom/airbnb/lottie/LottieAnimationView;Z)V", "resizeMode", "setResizeMode", "renderMode", "setRenderMode", "", "progress", "setProgress", "(Lcom/airbnb/lottie/LottieAnimationView;F)V", "", "speed", "setSpeed", "(Lcom/airbnb/lottie/LottieAnimationView;D)V", "loop", "setLoop", "autoPlay", "setAutoPlay", "imageAssetsFolder", "setImageAssetsFolder", "enableMergePaths", "setEnableMergePathsAndroidForKitKatAndAbove", "enableSafeMode", "setEnableSafeModeAndroid", "hardwareAccelerationAndroid", "setHardwareAccelerationAndroid", "colorFilters", "setColorFilters", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/facebook/react/bridge/ReadableArray;)V", "textFilters", "setTextFiltersAndroid", "value", "setTextFiltersIOS", "Lcom/facebook/react/bridge/ReadableMap;", "setDummy", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/facebook/react/bridge/ReadableMap;)V", "Lu16;", "getOrCreatePropertyManager", "(Lcom/airbnb/lottie/LottieAnimationView;)Lu16;", "Ljava/util/WeakHashMap;", "propManagersMap", "Ljava/util/WeakHashMap;", "delegate", "Liab;", "lottie-react-native_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = "LottieAnimationView")
public final class LottieAnimationViewManager extends SimpleViewManager<LottieAnimationView> implements oab {

    @NotNull
    private final WeakHashMap<LottieAnimationView, u16> propManagersMap = new WeakHashMap<>();

    @NotNull
    private final iab delegate = new nl(this, 5);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(LottieAnimationView lottieAnimationView, Throwable th) {
        th.getClass();
        lottieAnimationView.getClass();
        Context context = lottieAnimationView.getContext();
        context.getClass();
        qba qbaVar = (qba) context;
        EventDispatcher eventDispatcherS = jr0.s(qbaVar, lottieAnimationView.getId());
        if (eventDispatcherS != null) {
            eventDispatcherS.d(new sd7(qbaVar.b, lottieAnimationView.getId(), th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$1(LottieAnimationView lottieAnimationView, v16 v16Var) {
        lottieAnimationView.getClass();
        Context context = lottieAnimationView.getContext();
        context.getClass();
        qba qbaVar = (qba) context;
        EventDispatcher eventDispatcherS = jr0.s(qbaVar, lottieAnimationView.getId());
        if (eventDispatcherS != null) {
            eventDispatcherS.d(new h13(qbaVar.b, lottieAnimationView.getId(), 3));
        }
    }

    private final u16 getOrCreatePropertyManager(LottieAnimationView view) {
        u16 u16Var = this.propManagersMap.get(view);
        if (u16Var != null) {
            return u16Var;
        }
        u16 u16Var2 = new u16(view);
        this.propManagersMap.put(view, u16Var2);
        return u16Var2;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public LottieAnimationView createViewInstance(@NotNull qba context) {
        context.getClass();
        final LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        lottieAnimationView.setFailureListener(new s94(lottieAnimationView));
        o26 o26Var = new o26() { // from class: p16
            @Override // defpackage.o26
            public final void a(v16 v16Var) {
                LottieAnimationViewManager.createViewInstance$lambda$1(lottieAnimationView, v16Var);
            }
        };
        v16 composition = lottieAnimationView.getComposition();
        if (composition != null) {
            o26Var.a(composition);
        }
        lottieAnimationView.l.add(o26Var);
        lottieAnimationView.c(new qf1(lottieAnimationView, 2));
        return lottieAnimationView;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public iab getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return f6c.D("topAnimationFinish", f6c.C("registrationName", "onAnimationFinish"), "topAnimationFailure", f6c.C("registrationName", "onAnimationFailure"), "topAnimationLoaded", f6c.C("registrationName", "onAnimationLoaded"));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Map<String, Object> getExportedViewConstants() {
        HashMap map = new HashMap();
        map.put("VERSION", 1);
        return map;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return "LottieAnimationView";
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@NotNull LottieAnimationView view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        getOrCreatePropertyManager(view).a();
    }

    public void pause(@NotNull LottieAnimationView view) {
        view.getClass();
        new Handler(Looper.getMainLooper()).post(new q16(view, 2));
    }

    public void play(@NotNull final LottieAnimationView view, final int startFrame, final int endFrame) {
        view.getClass();
        final boolean z = (startFrame == -1 || endFrame == -1) ? false : true;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: r16
            @Override // java.lang.Runnable
            public final void run() {
                LottieAnimationView lottieAnimationView = view;
                b bVar = lottieAnimationView.e;
                boolean z2 = z;
                if (z2) {
                    int i2 = startFrame;
                    int i3 = endFrame;
                    if (i2 > i3) {
                        bVar.r(i3, i2);
                        if (lottieAnimationView.getSpeed() > 0.0f) {
                            v26 v26Var = bVar.b;
                            v26Var.d = -v26Var.d;
                        }
                    } else {
                        bVar.r(i2, i3);
                        if (lottieAnimationView.getSpeed() < 0.0f) {
                            v26 v26Var2 = bVar.b;
                            v26Var2.d = -v26Var2.d;
                        }
                    }
                } else {
                    v16 composition = lottieAnimationView.getComposition();
                    Integer numValueOf = composition != null ? Integer.valueOf((int) composition.l) : null;
                    v16 composition2 = lottieAnimationView.getComposition();
                    Integer numValueOf2 = composition2 != null ? Integer.valueOf((int) composition2.m) : null;
                    int minFrame = (int) lottieAnimationView.getMinFrame();
                    int maxFrame = (int) lottieAnimationView.getMaxFrame();
                    if (numValueOf != null && numValueOf2 != null && (minFrame != numValueOf.intValue() || maxFrame != numValueOf2.intValue())) {
                        bVar.r(numValueOf.intValue(), numValueOf2.intValue());
                    }
                }
                WeakHashMap weakHashMap = d7b.a;
                if (!lottieAnimationView.isAttachedToWindow()) {
                    lottieAnimationView.addOnAttachStateChangeListener(new s16(lottieAnimationView, z2));
                } else if (z2) {
                    lottieAnimationView.i();
                } else {
                    lottieAnimationView.k();
                }
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(@NotNull LottieAnimationView root, @NotNull String commandId, @Nullable ReadableArray args) {
        root.getClass();
        commandId.getClass();
        iab iabVar = this.delegate;
        iabVar.getClass();
        if (args != null) {
            iabVar.r(root, commandId, args);
        } else {
            j2b.h("Required value was null.");
        }
    }

    public void reset(@NotNull LottieAnimationView view) {
        view.getClass();
        new Handler(Looper.getMainLooper()).post(new q16(view, 0));
    }

    public void resume(@NotNull LottieAnimationView view) {
        view.getClass();
        new Handler(Looper.getMainLooper()).post(new q16(view, 1));
    }

    @dk8(name = "autoPlay")
    public void setAutoPlay(@NotNull LottieAnimationView view, boolean autoPlay) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.q = Boolean.valueOf(autoPlay);
    }

    @dk8(name = "cacheComposition")
    public void setCacheComposition(@NotNull LottieAnimationView view, boolean cacheComposition) {
        view.getClass();
        view.getClass();
        view.setCacheComposition(cacheComposition);
    }

    @dk8(name = "colorFilters")
    public void setColorFilters(@NotNull LottieAnimationView view, @Nullable ReadableArray colorFilters) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.f4247h = colorFilters;
    }

    public /* bridge */ void setDummy(View view, ReadableMap readableMap) {
        setDummy((LottieAnimationView) view, readableMap);
    }

    @dk8(name = "enableMergePathsAndroidForKitKatAndAbove")
    public void setEnableMergePathsAndroidForKitKatAndAbove(@NotNull LottieAnimationView view, boolean enableMergePaths) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.f = Boolean.valueOf(enableMergePaths);
    }

    @dk8(name = "enableSafeModeAndroid")
    public void setEnableSafeModeAndroid(@NotNull LottieAnimationView view, boolean enableSafeMode) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.g = Boolean.valueOf(enableSafeMode);
    }

    @dk8(name = "hardwareAccelerationAndroid")
    public void setHardwareAccelerationAndroid(@NotNull LottieAnimationView view, boolean hardwareAccelerationAndroid) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.k = hardwareAccelerationAndroid ? 2 : 1;
    }

    @dk8(name = "imageAssetsFolder")
    public void setImageAssetsFolder(@NotNull LottieAnimationView view, @Nullable String imageAssetsFolder) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.e = imageAssetsFolder;
    }

    @dk8(name = "loop")
    public void setLoop(@NotNull LottieAnimationView view, boolean loop) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.p = Boolean.valueOf(loop);
    }

    @dk8(name = "progress")
    public void setProgress(@NotNull LottieAnimationView view, float progress) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.o = Float.valueOf(progress);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    @dk8(name = "renderMode")
    public void setRenderMode(@NotNull LottieAnimationView view, @Nullable String renderMode) {
        RenderMode renderMode2;
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        if (renderMode == null) {
            renderMode2 = null;
        } else {
            int iHashCode = renderMode.hashCode();
            if (iHashCode != 165298699) {
                if (iHashCode != 899536360) {
                    if (iHashCode == 2101957031 && renderMode.equals("SOFTWARE")) {
                        renderMode2 = RenderMode.SOFTWARE;
                    } else {
                        renderMode2 = null;
                    }
                } else if (renderMode.equals("HARDWARE")) {
                    renderMode2 = RenderMode.HARDWARE;
                } else {
                    renderMode2 = null;
                }
            } else if (renderMode.equals("AUTOMATIC")) {
                renderMode2 = RenderMode.AUTOMATIC;
            } else {
                renderMode2 = null;
            }
        }
        orCreatePropertyManager.j = renderMode2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    @dk8(name = "resizeMode")
    public void setResizeMode(@NotNull LottieAnimationView view, @Nullable String resizeMode) {
        ImageView.ScaleType scaleType;
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        if (resizeMode == null) {
            scaleType = null;
        } else {
            int iHashCode = resizeMode.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && resizeMode.equals("contain")) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else {
                        scaleType = null;
                    }
                } else if (resizeMode.equals("cover")) {
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                } else {
                    scaleType = null;
                }
            } else if (resizeMode.equals(TtmlNode.CENTER)) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = null;
            }
        }
        orCreatePropertyManager.d = scaleType;
    }

    @dk8(name = "sourceDotLottieURI")
    public void setSourceDotLottieURI(@NotNull LottieAnimationView view, @Nullable String urlString) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.n = urlString;
        orCreatePropertyManager.a();
    }

    @dk8(name = "sourceJson")
    public void setSourceJson(@NotNull LottieAnimationView view, @Nullable String json) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.l = json;
        orCreatePropertyManager.a();
    }

    @dk8(name = "sourceName")
    public void setSourceName(@NotNull LottieAnimationView view, @Nullable String name) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        if (name != null && !StringsKt.M(name, ".", false)) {
            name = name.concat(".json");
        }
        orCreatePropertyManager.c = name;
        orCreatePropertyManager.b = true;
        orCreatePropertyManager.a();
    }

    @dk8(name = "sourceURL")
    public void setSourceURL(@NotNull LottieAnimationView view, @Nullable String urlString) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.m = urlString;
        orCreatePropertyManager.a();
    }

    @dk8(name = "speed")
    public void setSpeed(@NotNull LottieAnimationView view, double speed) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.r = Float.valueOf((float) speed);
    }

    @dk8(name = "textFiltersAndroid")
    public void setTextFiltersAndroid(@NotNull LottieAnimationView view, @Nullable ReadableArray textFilters) {
        view.getClass();
        u16 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.f4248i = textFilters;
    }

    public /* bridge */ void setTextFiltersIOS(View view, ReadableArray readableArray) {
        setTextFiltersIOS((LottieAnimationView) view, readableArray);
    }

    public void setDummy(@NotNull LottieAnimationView view, @Nullable ReadableMap value) {
        view.getClass();
    }

    public void setTextFiltersIOS(@Nullable LottieAnimationView view, @Nullable ReadableArray value) {
    }

    public /* bridge */ void setCacheComposition(View view, boolean z) {
        setCacheComposition((LottieAnimationView) view, z);
    }

    public /* bridge */ void setColorFilters(View view, ReadableArray readableArray) {
        setColorFilters((LottieAnimationView) view, readableArray);
    }

    public /* bridge */ void setImageAssetsFolder(View view, String str) {
        setImageAssetsFolder((LottieAnimationView) view, str);
    }

    public /* bridge */ void setTextFiltersAndroid(View view, ReadableArray readableArray) {
        setTextFiltersAndroid((LottieAnimationView) view, readableArray);
    }

    public /* bridge */ void setSourceDotLottieURI(View view, String str) {
        setSourceDotLottieURI((LottieAnimationView) view, str);
    }

    public /* bridge */ void setSourceJson(View view, String str) {
        setSourceJson((LottieAnimationView) view, str);
    }

    public /* bridge */ void setSourceURL(View view, String str) {
        setSourceURL((LottieAnimationView) view, str);
    }

    public /* bridge */ void setAutoPlay(View view, boolean z) {
        setAutoPlay((LottieAnimationView) view, z);
    }

    public /* bridge */ void setEnableMergePathsAndroidForKitKatAndAbove(View view, boolean z) {
        setEnableMergePathsAndroidForKitKatAndAbove((LottieAnimationView) view, z);
    }

    public /* bridge */ void setEnableSafeModeAndroid(View view, boolean z) {
        setEnableSafeModeAndroid((LottieAnimationView) view, z);
    }

    public /* bridge */ void setLoop(View view, boolean z) {
        setLoop((LottieAnimationView) view, z);
    }

    public /* bridge */ void setProgress(View view, float f) {
        setProgress((LottieAnimationView) view, f);
    }

    public /* bridge */ void setSpeed(View view, double d) {
        setSpeed((LottieAnimationView) view, d);
    }

    public /* bridge */ void pause(View view) {
        pause((LottieAnimationView) view);
    }

    public /* bridge */ void reset(View view) {
        reset((LottieAnimationView) view);
    }

    public /* bridge */ void resume(View view) {
        resume((LottieAnimationView) view);
    }

    public /* bridge */ void setHardwareAccelerationAndroid(View view, boolean z) {
        setHardwareAccelerationAndroid((LottieAnimationView) view, z);
    }

    public /* bridge */ void play(View view, int i2, int i3) {
        play((LottieAnimationView) view, i2, i3);
    }

    public /* bridge */ void setSourceName(View view, String str) {
        setSourceName((LottieAnimationView) view, str);
    }

    public /* bridge */ void setRenderMode(View view, String str) {
        setRenderMode((LottieAnimationView) view, str);
    }

    public /* bridge */ void setResizeMode(View view, String str) {
        setResizeMode((LottieAnimationView) view, str);
    }
}
