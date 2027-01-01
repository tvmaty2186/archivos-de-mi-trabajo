package com.facebook.react;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.runtime.ReactSurfaceView;
import defpackage.cl8;
import defpackage.d12;
import defpackage.d94;
import defpackage.f82;
import defpackage.j2b;
import defpackage.jh2;
import defpackage.jr0;
import defpackage.pj8;
import defpackage.pm1;
import defpackage.qo2;
import defpackage.qo7;
import defpackage.qr8;
import defpackage.rj8;
import defpackage.rv;
import defpackage.sd0;
import defpackage.yh2;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ReactActivity extends AppCompatActivity implements f82, qo7 {
    public static final /* synthetic */ int z = 0;
    public final sd0 y = new sd0(this, 14);
    public final d x = r();

    @Override // defpackage.qo7
    public final void i(String[] strArr, int i2, PermissionsModule permissionsModule) {
        d dVar = this.x;
        dVar.c = permissionsModule;
        ((ReactActivity) dVar.a).requestPermissions(strArr, i2);
    }

    @Override // defpackage.f82
    public final void l() {
        this.y.f(false);
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        yh2Var.b(i2, i3, intent, true);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        f fVar;
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        if (!d12.c.enableBridgelessArchitecture() || (fVar = (f) yh2Var.f) == null) {
            super.onBackPressed();
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ReactInstance reactInstance = ((ReactHostImpl) fVar).j;
        if (reactInstance == null) {
            return;
        }
        pj8 pj8Var = (pj8) DeviceEventManagerModule.class.getAnnotation(pj8.class);
        DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) (pj8Var != null ? reactInstance.d(pj8Var.name()) : null);
        if (deviceEventManagerModule == null) {
            return;
        }
        deviceEventManagerModule.emitHardwareBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        f fVar;
        super.onConfigurationChanged(configuration);
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        rj8 rj8Var = d12.c;
        if (!rj8Var.enableBridgelessArchitecture() || (fVar = (f) yh2Var.f) == null) {
            return;
        }
        Activity activity = (Activity) yh2Var.b;
        if (activity == null) {
            j2b.h("Required value was null.");
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC != null) {
            if (rj8Var.enableFontScaleChangesUpdatingLayout()) {
                float fV = jr0.V(1.0d);
                d94.x(reactContextC);
                if (fV != jr0.V(1.0d)) {
                    synchronized (reactHostImpl.f936h) {
                        try {
                            Iterator it = reactHostImpl.f936h.iterator();
                            while (it.hasNext()) {
                                ReactSurfaceView reactSurfaceViewD = ((cl8) it.next()).d();
                                if (reactSurfaceViewD != null) {
                                    reactSurfaceViewD.requestLayout();
                                }
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            AppearanceModule appearanceModule = (AppearanceModule) reactContextC.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(activity);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d dVar = this.x;
        dVar.getClass();
        Trace.beginSection(rv.r0("ReactActivityDelegate.onCreate::init"));
        try {
            d.a(dVar);
            Trace.endSection();
            if (Build.VERSION.SDK_INT < 36 || getApplicationInfo().targetSdkVersion < 36) {
                return;
            }
            getOnBackPressedDispatcher().a(this, this.y);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        yh2Var.c();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        keyEvent.getClass();
        if (i2 == 90 && d12.c.enableBridgelessArchitecture()) {
            f fVar = (f) yh2Var.f;
            if ((fVar != null ? ((ReactHostImpl) fVar).f : null) != null) {
                keyEvent.startTracking();
                return true;
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i2, KeyEvent keyEvent) {
        f fVar;
        jh2 jh2Var;
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        if ((i2 != 4 && i2 != 90) || !d12.c.enableBridgelessArchitecture() || (fVar = (f) yh2Var.f) == null || (jh2Var = ((ReactHostImpl) fVar).f) == null || (jh2Var instanceof qr8)) {
            return super.onKeyLongPress(i2, keyEvent);
        }
        jh2Var.e();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086 A[RETURN] */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        jh2 jh2Var;
        boolean z2;
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        Boolean boolValueOf = null;
        if (d12.c.enableBridgelessArchitecture()) {
            f fVar = (f) yh2Var.f;
            if ((fVar != null ? ((ReactHostImpl) fVar).f : null) == null || fVar == null) {
                jh2Var = null;
            } else {
                jh2Var = ((ReactHostImpl) fVar).f;
            }
        } else {
            jh2Var = null;
        }
        if (jh2Var == null || !jh2Var.b() || (jh2Var instanceof qr8)) {
            if (super.onKeyUp(i2, keyEvent)) {
                return false;
            }
        } else if (i2 != 82) {
            pm1 pm1Var = (pm1) yh2Var.e;
            if (pm1Var != null) {
                View currentFocus = ((Activity) yh2Var.b).getCurrentFocus();
                if (i2 != 46 || (currentFocus instanceof EditText)) {
                    z2 = false;
                } else if (pm1Var.b) {
                    pm1Var.b = false;
                    z2 = true;
                } else {
                    pm1Var.b = true;
                    new Handler(Looper.getMainLooper()).postDelayed(new qo2(pm1Var, 6), 200L);
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            if (!Intrinsics.b(boolValueOf, Boolean.TRUE)) {
                if (super.onKeyUp(i2, keyEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        f fVar;
        DeviceEventManagerModule deviceEventManagerModule;
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        Objects.requireNonNull(intent);
        if (!d12.c.enableBridgelessArchitecture() || (fVar = (f) yh2Var.f) == null) {
            super.onNewIntent(intent);
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC == null) {
            reactHostImpl.i(null, "onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready");
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextC.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextC.onNewIntent(reactHostImpl.b(), intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        yh2Var.d();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        d dVar = this.x;
        dVar.getClass();
        c cVar = new c(dVar, i2, strArr, iArr);
        if (!dVar.e()) {
            ((ReactActivity) dVar.a).getApplication().getClass();
            j2b.c();
            return;
        }
        f fVarD = dVar.d();
        if ((fVarD != null ? (LifecycleState) ((ReactHostImpl) fVarD).o.c : LifecycleState.BEFORE_CREATE) == LifecycleState.RESUMED) {
            cVar.invoke(new Object[0]);
        } else {
            dVar.d = cVar;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        d dVar = this.x;
        yh2 yh2Var = (yh2) dVar.e;
        Objects.requireNonNull(yh2Var);
        yh2Var.e();
        c cVar = (c) dVar.d;
        if (cVar != null) {
            cVar.invoke(new Object[0]);
            dVar.d = null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onUserLeaveHint() {
        f fVar;
        super.onUserLeaveHint();
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        if (!d12.c.enableBridgelessArchitecture() || (fVar = (f) yh2Var.f) == null) {
            return;
        }
        Activity activity = (Activity) yh2Var.b;
        ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
        reactHostImpl.n.e("onUserLeaveHint(activity)", null);
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC != null) {
            reactContextC.onUserLeaveHint(activity);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        f fVar;
        super.onWindowFocusChanged(z2);
        yh2 yh2Var = (yh2) this.x.e;
        Objects.requireNonNull(yh2Var);
        if (!d12.c.enableBridgelessArchitecture() || (fVar = (f) yh2Var.f) == null) {
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) fVar;
        ReactContext reactContextC = reactHostImpl.c();
        if (reactContextC != null) {
            reactContextC.onWindowFocusChange(z2);
            return;
        }
        reactHostImpl.i(null, "onWindowFocusChange(hasFocus = \"" + z2 + "\")", "Tried to access onWindowFocusChange while context is not ready");
    }

    public d r() {
        return new d(this, null);
    }
}
