package com.newleaf.app.android.victor.cmsrn;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import com.facebook.react.ReactActivity;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.abc;
import defpackage.d7b;
import defpackage.d94;
import defpackage.dub;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.ntb;
import defpackage.px8;
import defpackage.qp9;
import defpackage.r32;
import defpackage.r6b;
import defpackage.rv;
import defpackage.u8b;
import defpackage.y02;
import defpackage.yy5;
import defpackage.z69;
import defpackage.zg0;
import defpackage.zy5;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/CmsBaseReactActivity;", "Lcom/facebook/react/ReactActivity;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CmsBaseReactActivity extends ReactActivity {
    public static final /* synthetic */ int A = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (context != null) {
            super.attachBaseContext(r32.I(context, r32.s()));
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // com.facebook.react.ReactActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        w();
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        rv mtbVar;
        rv mtbVar2;
        w();
        dub.c = true;
        super.onCreate(bundle);
        try {
            getWindow().getDecorView().setLayoutDirection(ji1.x() ? 1 : 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            View decorView = getWindow().getDecorView();
            decorView.getClass();
            Window window = getWindow();
            qp9 qp9Var = new qp9(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                mtbVar = new ntb(window, qp9Var);
            } else {
                mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
            }
            mtbVar.k0(false);
            Window window2 = getWindow();
            qp9 qp9Var2 = new qp9(getWindow().getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                mtbVar2 = new ntb(window2, qp9Var2);
            } else {
                mtbVar2 = i3 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2);
            }
            mtbVar2.j0(false);
            zg0 zg0Var = new zg0(24);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(decorView, zg0Var);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        String simpleName = getClass().getSimpleName();
        if ((4 & 1) != 0) {
            simpleName = "reelshort";
        }
        ((4 & 4) != 0 ? yy5.class : null).getClass();
        zy5.a.f(simpleName, "===== onPause =====");
        super.onPause();
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        String simpleName = getClass().getSimpleName();
        if ((4 & 1) != 0) {
            simpleName = "reelshort";
        }
        ((4 & 4) != 0 ? yy5.class : null).getClass();
        zy5.a.f(simpleName, "===== onResume =====");
        if (u8b.e(this) != getResources().getConfiguration().orientation) {
            getResources().getConfiguration().orientation = u8b.e(this);
            createConfigurationContext(getResources().getConfiguration());
            getResources().updateConfiguration(getResources().getConfiguration(), getResources().getDisplayMetrics());
            w();
        }
        super.onResume();
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i2) {
        boolean zBooleanValue;
        Exception e;
        if (Build.VERSION.SDK_INT == 26) {
            try {
                Object obj = Class.forName("com.android.internal.R$styleable").getField("Window").get(null);
                obj.getClass();
                TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes((int[]) obj);
                typedArrayObtainStyledAttributes.getClass();
                Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", TypedArray.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(null, typedArrayObtainStyledAttributes);
                objInvoke.getClass();
                zBooleanValue = ((Boolean) objInvoke).booleanValue();
                try {
                    method.setAccessible(false);
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Exception e3) {
                zBooleanValue = false;
                e = e3;
            }
            if (zBooleanValue) {
                return;
            }
        }
        super.setRequestedOrientation(i2);
    }

    public final void w() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            z69.p();
            abc.I(this);
            z69.c = z69.m(this);
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            d94.f2603h = Float.valueOf(displayMetrics.density);
            d94.x(this);
            zy5.a.f("CMSReactDensity", "synced density=" + displayMetrics.density + " scaledDensity=" + displayMetrics.scaledDensity);
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.h("CMSReactDensity", jl5.h("density sync failed: ", thM809exceptionOrNullimpl.getMessage()));
        }
    }
}
