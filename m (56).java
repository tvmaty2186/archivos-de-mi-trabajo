package com.facebook.react;

import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.tapjoy.TJAdUnitConstants;
import defpackage.d94;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.yzb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Rect a;
    public final int b;
    public boolean c = false;
    public int d = 0;
    public int e = 0;
    public final /* synthetic */ ReactRootView f;

    public m(ReactRootView reactRootView) {
        this.f = reactRootView;
        d94.y(reactRootView.getContext().getApplicationContext());
        this.a = new Rect();
        this.b = (int) jr0.U(60.0f);
    }

    public static WritableMap a(double d, double d2, double d3, double d4) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble(TJAdUnitConstants.String.HEIGHT, d4);
        writableMapCreateMap2.putDouble("screenX", d2);
        writableMapCreateMap2.putDouble(TJAdUnitConstants.String.WIDTH, d3);
        writableMapCreateMap2.putDouble("screenY", d);
        writableMapCreateMap.putMap("endCoordinates", writableMapCreateMap2);
        writableMapCreateMap.putString("easing", "keyboard");
        writableMapCreateMap.putDouble("duration", 0.0d);
        return writableMapCreateMap;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        DeviceInfoModule deviceInfoModule;
        String str;
        double d;
        boolean zIsVisible;
        ReactRootView reactRootView = this.f;
        if (reactRootView.g() && reactRootView.j()) {
            int i2 = Build.VERSION.SDK_INT;
            boolean z = true;
            Rect rect = this.a;
            if (i2 >= 30) {
                reactRootView.getRootView().getWindowVisibleDisplayFrame(rect);
                WindowInsets rootWindowInsets2 = reactRootView.getRootView().getRootWindowInsets();
                if (rootWindowInsets2 != null && (zIsVisible = rootWindowInsets2.isVisible(WindowInsets.Type.ime())) != this.c) {
                    this.c = zIsVisible;
                    if (zIsVisible) {
                        int i3 = rootWindowInsets2.getInsets(WindowInsets.Type.ime()).bottom - rootWindowInsets2.getInsets(WindowInsets.Type.systemBars()).bottom;
                        ViewGroup.LayoutParams layoutParams = reactRootView.getRootView().getLayoutParams();
                        yzb.d(layoutParams instanceof WindowManager.LayoutParams);
                        reactRootView.k("keyboardDidShow", a(jr0.S(((WindowManager.LayoutParams) layoutParams).softInputMode == 48 ? rect.bottom - i3 : rect.bottom), jr0.S(rect.left), jr0.S(rect.width()), jr0.S(i3)));
                    } else {
                        reactRootView.k("keyboardDidHide", a(jr0.S(rect.height()), 0.0d, jr0.S(rect.width()), 0.0d));
                    }
                }
            } else {
                reactRootView.getRootView().getWindowVisibleDisplayFrame(rect);
                int safeInsetTop = (i2 < 28 || (rootWindowInsets = reactRootView.getRootView().getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetTop();
                DisplayMetrics displayMetrics = d94.f;
                if (displayMetrics == null) {
                    j2b.h("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
                    return;
                }
                int i4 = displayMetrics.heightPixels;
                int i5 = rect.bottom;
                int i6 = (i4 - i5) + safeInsetTop;
                int i7 = this.d;
                int i8 = this.b;
                if (i7 != i6 && i6 > i8) {
                    this.d = i6;
                    this.c = true;
                    reactRootView.k("keyboardDidShow", a(jr0.S(i5), jr0.S(rect.left), jr0.S(rect.width()), jr0.S(this.d)));
                } else if (i7 != 0 && i6 <= i8) {
                    this.d = 0;
                    this.c = false;
                    reactRootView.k("keyboardDidHide", a(jr0.S(rect.height()), 0.0d, jr0.S(rect.width()), 0.0d));
                }
            }
            int rotation = ((WindowManager) reactRootView.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.e != rotation) {
                this.e = rotation;
                d94.x(reactRootView.getContext().getApplicationContext());
                if (rotation != 0) {
                    if (rotation == 1) {
                        str = "landscape-primary";
                        d = -90.0d;
                    } else if (rotation == 2) {
                        str = "portrait-secondary";
                        d = 180.0d;
                    } else if (rotation == 3) {
                        str = "landscape-secondary";
                        d = 90.0d;
                    }
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putString("name", str);
                    writableMapCreateMap.putDouble("rotationDegrees", d);
                    writableMapCreateMap.putBoolean("isLandscape", z);
                    reactRootView.k("namedOrientationDidChange", writableMapCreateMap);
                } else {
                    str = "portrait-primary";
                    d = 0.0d;
                }
                z = false;
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putString("name", str);
                writableMapCreateMap2.putDouble("rotationDegrees", d);
                writableMapCreateMap2.putBoolean("isLandscape", z);
                reactRootView.k("namedOrientationDidChange", writableMapCreateMap2);
            }
            ReactContext currentReactContext = reactRootView.getCurrentReactContext();
            if (currentReactContext == null || (deviceInfoModule = (DeviceInfoModule) currentReactContext.getNativeModule(DeviceInfoModule.class)) == null) {
                return;
            }
            deviceInfoModule.emitUpdateDimensionsEvent();
        }
    }
}
