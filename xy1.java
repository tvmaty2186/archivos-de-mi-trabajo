package defpackage;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xy1 {
    public final Intent a;
    public final t57 b;
    public ActivityOptions c;
    public SparseArray d;
    public Bundle e;
    public int f;
    public boolean g;

    public xy1(dz1 dz1Var) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.a = intent;
        this.b = new t57(6);
        this.f = 0;
        this.g = true;
        if (dz1Var != null) {
            intent.setPackage(dz1Var.d.getPackageName());
            IBinder iBinderAsBinder = dz1Var.c.asBinder();
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinderAsBinder);
            intent.putExtras(bundle);
        }
    }

    public final yy1 a() {
        Intent intent = this.a;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.g);
        this.b.getClass();
        intent.putExtras(new Bundle());
        Bundle bundle2 = this.e;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        if (this.d != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.d);
            intent.putExtras(bundle3);
        }
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            if (this.c == null) {
                this.c = ActivityOptions.makeBasic();
            }
            lp.j(this.c);
        }
        if (i2 >= 36) {
            if (this.c == null) {
                this.c = ActivityOptions.makeBasic();
            }
            wy1.a(this.c, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = this.c;
        return new yy1(intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public final void b(int i2) {
        if (i2 < 0 || i2 > 2) {
            zg0.p("Invalid value for the shareState argument");
            return;
        }
        this.f = i2;
        Intent intent = this.a;
        if (i2 == 1) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
        } else if (i2 == 2) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
        } else {
            intent.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        }
    }

    public xy1() {
        this.a = new Intent("android.intent.action.VIEW");
        this.b = new t57(6);
        this.f = 0;
        this.g = true;
    }
}
