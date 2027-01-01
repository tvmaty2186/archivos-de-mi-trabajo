package defpackage;

import com.facebook.react.a;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.FileReaderModule;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.clipboard.ClipboardModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.facebook.react.modules.devtoolsruntimesettings.ReactDevToolsRuntimeSettingsModule;
import com.facebook.react.modules.dialog.DialogModule;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nManagerModule;
import com.facebook.react.modules.image.ImageLoaderModule;
import com.facebook.react.modules.intent.IntentModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.modules.reactdevtoolssettings.ReactDevToolsSettingsManagerModule;
import com.facebook.react.modules.share.ShareModule;
import com.facebook.react.modules.sound.SoundManagerModule;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.facebook.react.modules.toast.ToastModule;
import com.facebook.react.modules.vibration.VibrationModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.o;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r46 extends a implements o {
    public final Map a;

    public r46() {
        ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
        this.a = b.h(new Pair(ReactDrawerLayoutManager.REACT_CLASS, companion.viewManagerSpec(new my5(12))), new Pair(ReactHorizontalScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(18))), new Pair(ReactHorizontalScrollContainerViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(19))), new Pair(ReactProgressBarViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(20))), new Pair(ReactSafeAreaViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(6))), new Pair(ReactScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(7))), new Pair(ReactSwitchManager.REACT_CLASS, companion.viewManagerSpec(new my5(8))), new Pair(SwipeRefreshLayoutManager.REACT_CLASS, companion.viewManagerSpec(new my5(9))), new Pair(FrescoBasedReactTextInlineImageViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(10))), new Pair(ReactImageManager.REACT_CLASS, companion.viewManagerSpec(new my5(11))), new Pair(ReactModalHostManager.REACT_CLASS, companion.viewManagerSpec(new my5(13))), new Pair(ReactTextInputManager.REACT_CLASS, companion.viewManagerSpec(new my5(14))), new Pair("RCTText", companion.viewManagerSpec(new my5(15))), new Pair(ReactViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(16))), new Pair(ReactUnimplementedViewManager.REACT_CLASS, companion.viewManagerSpec(new my5(17))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.a, com.facebook.react.h
    public final List a(ReactApplicationContext reactApplicationContext) {
        int i2 = 1;
        return cd1.i(new ReactDrawerLayoutManager(), new ReactHorizontalScrollViewManager(null, i2, 0 == true ? 1 : 0), new ReactHorizontalScrollContainerViewManager(), new ReactProgressBarViewManager(), new ReactScrollViewManager(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new ReactSwitchManager(), new ReactSafeAreaViewManager(), new SwipeRefreshLayoutManager(), new FrescoBasedReactTextInlineImageViewManager(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), new ReactImageManager(null, null, null, 7, null), new ReactModalHostManager(), new ReactTextInputManager(), d12.c.enablePreparedTextLayout() ? new PreparedLayoutTextViewManager(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0) : new ReactTextViewManager(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0), new ReactViewManager(), new ReactUnimplementedViewManager());
    }

    @Override // com.facebook.react.o
    public final Collection c(ReactApplicationContext reactApplicationContext) {
        return this.a.keySet();
    }

    @Override // com.facebook.react.o
    public final ViewManager d(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        str.getClass();
        ModuleSpec moduleSpec = (ModuleSpec) this.a.get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.a
    public final NativeModule e(ReactApplicationContext reactApplicationContext, String str) {
        str.getClass();
        reactApplicationContext.getClass();
        if (str.equals("AccessibilityInfo")) {
            return new AccessibilityInfoModule(reactApplicationContext);
        }
        ix ixVar = null;
        Object[] objArr = 0;
        if (str.equals("Appearance")) {
            return new AppearanceModule(reactApplicationContext, ixVar, 2, objArr == true ? 1 : 0);
        }
        if (str.equals("AppState")) {
            return new AppStateModule(reactApplicationContext);
        }
        if (str.equals("BlobModule")) {
            return new BlobModule(reactApplicationContext);
        }
        if (str.equals("DevLoadingView")) {
            return new DevLoadingModule(reactApplicationContext);
        }
        FileReaderModule.Companion.getClass();
        if (str.equals(FileReaderModule.NAME)) {
            return new FileReaderModule(reactApplicationContext);
        }
        if (str.equals("Clipboard")) {
            return new ClipboardModule(reactApplicationContext);
        }
        if (str.equals("DialogManagerAndroid")) {
            return new DialogModule(reactApplicationContext);
        }
        if (str.equals(FrescoModule.NAME)) {
            return new FrescoModule(reactApplicationContext, true, (jt4) null);
        }
        if (str.equals("I18nManager")) {
            return new I18nManagerModule(reactApplicationContext);
        }
        if (str.equals("ImageLoader")) {
            return new ImageLoaderModule(reactApplicationContext);
        }
        if (str.equals("ImageStoreManager")) {
            return new ImageStoreManager(reactApplicationContext);
        }
        if (str.equals("IntentAndroid")) {
            return new IntentModule(reactApplicationContext);
        }
        if (str.equals("NativeAnimatedModule")) {
            if (!d12.c.cxxNativeAnimatedEnabled()) {
                return new NativeAnimatedModule(reactApplicationContext);
            }
        } else {
            if (str.equals("Networking")) {
                return new NetworkingModule(reactApplicationContext);
            }
            if (str.equals("PermissionsAndroid")) {
                return new PermissionsModule(reactApplicationContext);
            }
            if (str.equals("ShareModule")) {
                return new ShareModule(reactApplicationContext);
            }
            if (str.equals("StatusBarManager")) {
                return new StatusBarModule(reactApplicationContext);
            }
            if (str.equals("SoundManager")) {
                return new SoundManagerModule(reactApplicationContext);
            }
            if (str.equals("ToastAndroid")) {
                return new ToastModule(reactApplicationContext);
            }
            if (str.equals("Vibration")) {
                return new VibrationModule(reactApplicationContext);
            }
            if (str.equals("WebSocketModule")) {
                return new WebSocketModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsSettingsManager")) {
                return new ReactDevToolsSettingsManagerModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsRuntimeSettingsModule")) {
                return new ReactDevToolsRuntimeSettingsModule(reactApplicationContext);
            }
        }
        return null;
    }

    @Override // com.facebook.react.a
    public final qj8 f() {
        int i2 = 0;
        Class[] clsArr = (Class[]) oz.v(new Class[]{AccessibilityInfoModule.class, AppearanceModule.class, AppStateModule.class, BlobModule.class, DevLoadingModule.class, FileReaderModule.class, ClipboardModule.class, DialogModule.class, FrescoModule.class, I18nManagerModule.class, ImageLoaderModule.class, ImageStoreManager.class, IntentModule.class, d12.c.cxxNativeAnimatedEnabled() ? null : NativeAnimatedModule.class, NetworkingModule.class, PermissionsModule.class, ReactDevToolsSettingsManagerModule.class, ReactDevToolsRuntimeSettingsModule.class, ShareModule.class, StatusBarModule.class, SoundManagerModule.class, ToastModule.class, VibrationModule.class, WebSocketModule.class}).toArray(new Class[0]);
        ArrayList arrayList = new ArrayList();
        for (Class cls : clsArr) {
            if (cls.isAnnotationPresent(pj8.class)) {
                arrayList.add(cls);
            }
        }
        int i3 = 10;
        int iB = t76.b(dd1.o(arrayList, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Class cls2 = (Class) obj;
            Annotation annotation = cls2.getAnnotation(pj8.class);
            if (annotation == null) {
                j2b.h("Required value was null.");
                return null;
            }
            pj8 pj8Var = (pj8) annotation;
            Pair pair = new Pair(pj8Var.name(), new ReactModuleInfo(pj8Var.name(), cls2.getName(), pj8Var.canOverrideExistingModule(), pj8Var.needsEagerInit(), pj8Var.isCxxModule(), TurboModule.class.isAssignableFrom(cls2)));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return new kw3(linkedHashMap, i3);
    }

    @Override // com.facebook.react.a
    public final List g(ReactApplicationContext reactApplicationContext) {
        return CollectionsKt.q0(this.a.values());
    }
}
