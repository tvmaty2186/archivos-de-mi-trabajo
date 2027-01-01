package com.newleaf.app.android.victor.base.mvvm;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.d;
import com.newleaf.app.android.victor.util.f;
import defpackage.abc;
import defpackage.d7b;
import defpackage.ji1;
import defpackage.ltb;
import defpackage.mr6;
import defpackage.mtb;
import defpackage.ntb;
import defpackage.qh1;
import defpackage.qp9;
import defpackage.r32;
import defpackage.r6b;
import defpackage.rv;
import defpackage.st;
import defpackage.u8b;
import defpackage.uq1;
import defpackage.wn5;
import defpackage.yz0;
import defpackage.z69;
import defpackage.zy5;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/base/mvvm/CommonActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CommonActivity extends AppCompatActivity {
    public static final /* synthetic */ int z = 0;
    public boolean x;
    public boolean y;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (context != null) {
            super.attachBaseContext(new wn5(r32.I(context, r32.s())));
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final st getDelegate() {
        st delegate = super.getDelegate();
        delegate.getClass();
        return delegate;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = super.getResources();
        r(resources);
        resources.getClass();
        return resources;
    }

    @Override // android.app.Activity
    public final boolean isInPictureInPictureMode() {
        return super.isInPictureInPictureMode() || this.y;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Boolean boolValueOf;
        int i2;
        configuration.getClass();
        x();
        int i3 = configuration.screenWidthDp;
        if (i3 <= 0 || (i2 = configuration.screenHeightDp) <= 0) {
            boolValueOf = Boolean.valueOf(configuration.orientation == 2);
        } else {
            boolValueOf = Boolean.valueOf(i3 > i2);
        }
        r32.m = boolValueOf;
        super.onConfigurationChanged(configuration);
        getResources().getConfiguration().orientation = configuration.orientation;
        createConfigurationContext(getResources().getConfiguration());
        getResources().updateConfiguration(getResources().getConfiguration(), getResources().getDisplayMetrics());
        if (isInPictureInPictureMode()) {
            return;
        }
        mr6 mr6Var = f.a;
        f.c(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Boolean boolValueOf;
        int i2;
        androidx.activity.a.a(this);
        x();
        if (Build.VERSION.SDK_INT == 26 && z()) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                obj.getClass();
                ((ActivityInfo) obj).screenOrientation = -1;
                declaredField.setAccessible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        super.onCreate(bundle);
        d.b(this);
        Configuration configuration = getResources().getConfiguration();
        configuration.getClass();
        int i3 = configuration.screenWidthDp;
        if (i3 <= 0 || (i2 = configuration.screenHeightDp) <= 0) {
            boolValueOf = Boolean.valueOf(configuration.orientation == 2);
        } else {
            boolValueOf = Boolean.valueOf(i3 > i2);
        }
        r32.m = boolValueOf;
        mr6 mr6Var = f.a;
        Configuration configuration2 = getResources().getConfiguration();
        configuration2.getClass();
        if (!f.b) {
            f.b = true;
            f.c(configuration2);
        }
        try {
            getWindow().getDecorView().setLayoutDirection(ji1.x() ? 1 : 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        w();
        y(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        uq1 uq1Var = d.c;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        d.c = null;
        d.d = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        zy5.a.f(getClass().getSimpleName(), "===== onPause =====");
        this.x = false;
        super.onPause();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        configuration.getClass();
        super.onPictureInPictureModeChanged(z2, configuration);
        this.y = z2;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        zy5.a.f(getClass().getSimpleName(), "===== onResume =====");
        this.x = true;
        if (u8b.e(this) != getResources().getConfiguration().orientation) {
            getResources().getConfiguration().orientation = u8b.e(this);
            createConfigurationContext(getResources().getConfiguration());
            getResources().updateConfiguration(getResources().getConfiguration(), getResources().getDisplayMetrics());
            z69.p();
        }
        super.onResume();
    }

    public void r(Resources resources) {
        if (resources != null) {
            try {
                AppConfig appConfig = AppConfig.INSTANCE;
                if (appConfig.getDensity() != 0.0f && appConfig.getDensityDpi() != 0 && resources.getDisplayMetrics() != null && resources.getDisplayMetrics().density != appConfig.getDensity()) {
                    abc.I(this);
                }
            } catch (Exception e) {
                zy5 zy5Var = zy5.a;
                yz0.D("activity getResources(),check density exception-->", e);
            }
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i2) {
        if (Build.VERSION.SDK_INT == 26 && z()) {
            return;
        }
        super.setRequestedOrientation(i2);
    }

    public void w() {
        rv mtbVar;
        rv mtbVar2;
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
            int i3 = 0;
            mtbVar.k0(false);
            Window window2 = getWindow();
            qp9 qp9Var2 = new qp9(getWindow().getDecorView());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                mtbVar2 = new ntb(window2, qp9Var2);
            } else {
                mtbVar2 = i4 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2);
            }
            mtbVar2.j0(false);
            getWindow().getDecorView().setBackgroundColor(ji1.g(R.color.color_black));
            qh1 qh1Var = new qh1(i3);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(decorView, qh1Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void x() {
        z69.p();
        abc.I(this);
        z69.c = z69.m(this);
    }

    public abstract void y(Bundle bundle);

    public final boolean z() {
        Exception e;
        boolean zBooleanValue;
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
                return zBooleanValue;
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                return zBooleanValue;
            }
        } catch (Exception e3) {
            e = e3;
            zBooleanValue = false;
        }
    }
}
