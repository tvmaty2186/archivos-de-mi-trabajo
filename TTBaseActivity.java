package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.window.OnBackInvokedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.component.reward.ycx.uh;
import com.bytedance.sdk.openadsdk.utils.bhi;
import com.bytedance.sdk.openadsdk.utils.oty;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTBaseActivity extends Activity {
    protected String kgy;
    private OnBackInvokedCallback sya;
    private View ycx;
    protected boolean rmy = false;
    private int zb = 0;
    private Boolean dj = null;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements OnBackInvokedCallback {
        private final WeakReference<TTBaseActivity> ycx;

        public ycx(TTBaseActivity tTBaseActivity) {
            this.ycx = new WeakReference<>(tTBaseActivity);
        }

        public void onBackInvoked() {
            TTBaseActivity tTBaseActivity = this.ycx.get();
            if (tTBaseActivity != null) {
                tTBaseActivity.h_();
            }
        }
    }

    private void ycx(Resources resources) {
        if (resources == null) {
            return;
        }
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = resources.getDisplayMetrics();
        if (ycx(displayMetrics2, displayMetrics)) {
            displayMetrics2.density = displayMetrics.density;
            displayMetrics2.scaledDensity = displayMetrics.scaledDensity;
            displayMetrics2.densityDpi = displayMetrics.densityDpi;
            Configuration configuration = resources.getConfiguration();
            configuration.densityDpi = displayMetrics.densityDpi;
            resources.updateConfiguration(configuration, displayMetrics2);
        }
    }

    private boolean zb() {
        if (this.dj == null) {
            this.dj = Boolean.valueOf(com.bytedance.sdk.openadsdk.dv.lud.ycx("auto_size_opt_enable", 0) == 1);
        }
        return this.dj.booleanValue();
    }

    public boolean a_() {
        return false;
    }

    public boolean dj() {
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "XecjnBC0", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        try {
            if (!zb()) {
                return super.getResources();
            }
            Resources resources = super.getResources();
            if (resources != null) {
                ycx(resources);
            }
            return resources;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "XOs5pwavZtKSSdJO", 178);
            return super.getResources();
        }
    }

    public void h_() {
        onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ycx(true, configuration);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (dj() && oty.ycx()) {
            this.sya = new ycx(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.sya);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!oty.ycx() || this.sya == null) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.sya);
        this.sya = null;
    }

    @Override // android.app.Activity
    public void onPause() {
        if (Build.VERSION.SDK_INT < 33) {
            super.onPause();
            return;
        }
        try {
            super.onPause();
        } catch (IllegalArgumentException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAdlBavbA==", 151);
            try {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAdlBavbA==", 158);
            }
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT > 28) {
            super.onResume();
            return;
        }
        try {
            super.onResume();
        } catch (IllegalArgumentException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAfkBCpZMI=", 129);
            htf.ycx("TTBaseActivity", "super.onResume() run fail", e);
            try {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAfkBCpZMI=", 136);
                htf.ycx("TTBaseActivity", "onResume set mCalled fail", e2);
            }
        }
    }

    public void pmi() {
        try {
            if (!bhi.zb() || Build.VERSION.SDK_INT < 29) {
                return;
            }
            getWindow().getDecorView().setForceDarkAllowed(false);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "Xec1uCqJQJbSbtZPhzyvLF7i", 245);
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        if (a_()) {
            this.ycx = view;
            ycx(false, (Configuration) null);
        }
    }

    public void sya(boolean z) {
        this.rmy = z;
    }

    private void ycx(boolean z, @Nullable Configuration configuration) {
        if (a_()) {
            this.zb = uh.ycx(this, this.ycx, configuration, this.zb, z);
        }
    }

    private boolean ycx(DisplayMetrics displayMetrics, DisplayMetrics displayMetrics2) {
        if (displayMetrics == null || displayMetrics2 == null) {
            return false;
        }
        return (displayMetrics.density == displayMetrics2.density && displayMetrics.scaledDensity == displayMetrics2.scaledDensity && displayMetrics.densityDpi == displayMetrics2.densityDpi) ? false : true;
    }
}
