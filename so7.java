package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.permissionx.guolindev.request.InvisibleFragment;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class so7 {
    public FragmentActivity a;
    public int b;
    public i72 c;
    public LinkedHashSet d;
    public LinkedHashSet e;
    public boolean f;
    public LinkedHashSet g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinkedHashSet f4137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinkedHashSet f4138i;
    public LinkedHashSet j;
    public LinkedHashSet k;
    public LinkedHashSet l;
    public LinkedHashSet m;
    public xu8 n;
    public tg3 o;
    public rx3 p;

    public final FragmentActivity a() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.h("activity");
        throw null;
    }

    public final w b() {
        w supportFragmentManager = a().getSupportFragmentManager();
        supportFragmentManager.getClass();
        return supportFragmentManager;
    }

    public final InvisibleFragment c() {
        Fragment fragmentD = b().D("InvisibleFragment");
        if (fragmentD != null) {
            return (InvisibleFragment) fragmentD;
        }
        InvisibleFragment invisibleFragment = new InvisibleFragment();
        a aVar = new a(b());
        aVar.c(0, invisibleFragment, "InvisibleFragment", 1);
        aVar.h();
        return invisibleFragment;
    }

    public final int d() {
        return a().getApplicationInfo().targetSdkVersion;
    }

    public final void e(xw6 xw6Var) {
        this.o = xw6Var;
    }

    public final void f(xu8 xu8Var) {
        this.n = xu8Var;
        int i2 = 2;
        int i3 = 1;
        if (Build.VERSION.SDK_INT != 26) {
            this.b = a().getRequestedOrientation();
            int i4 = a().getResources().getConfiguration().orientation;
            if (i4 == 1) {
                a().setRequestedOrientation(7);
            } else if (i4 == 2) {
                a().setRequestedOrientation(6);
            }
        }
        pu8 pu8Var = new pu8(this, i2);
        pu8 pu8Var2 = new pu8(this, 0);
        pu8Var.b = pu8Var2;
        pu8 pu8Var3 = new pu8(this, 4);
        pu8Var2.b = pu8Var3;
        pu8 pu8Var4 = new pu8(this, 5);
        pu8Var3.b = pu8Var4;
        jv8 jv8Var = new jv8(this);
        pu8Var4.b = jv8Var;
        ev8 ev8Var = new ev8(this);
        jv8Var.b = ev8Var;
        pu8 pu8Var5 = new pu8(this, 3);
        ev8Var.b = pu8Var5;
        pu8Var5.b = new pu8(this, i3);
        pu8Var.request();
    }

    public final void g(HashSet hashSet, pu8 pu8Var) {
        hashSet.getClass();
        InvisibleFragment invisibleFragmentC = c();
        invisibleFragmentC.b = this;
        invisibleFragmentC.c = pu8Var;
        invisibleFragmentC.d.b(hashSet.toArray(new String[0]));
    }

    public final void h(final ch0 ch0Var, final boolean z, List list, String str, String str2, String str3) {
        list.getClass();
        str.getClass();
        str2.getClass();
        final i72 i72Var = new i72(a(), list, str, str2, str3);
        this.f = true;
        final List list2 = i72Var.a;
        list2.getClass();
        if (list2.isEmpty()) {
            ch0Var.b();
            return;
        }
        this.c = i72Var;
        i72Var.show();
        x72 x72Var = i72Var.g;
        Button button = null;
        if (x72Var == null) {
            Intrinsics.h("binding");
            throw null;
        }
        if (((LinearLayout) x72Var.e).getChildCount() == 0) {
            i72Var.dismiss();
            ch0Var.b();
        }
        x72 x72Var2 = i72Var.g;
        if (x72Var2 == null) {
            Intrinsics.h("binding");
            throw null;
        }
        Button button2 = (Button) x72Var2.f;
        if (i72Var.d != null) {
            if (x72Var2 == null) {
                Intrinsics.h("binding");
                throw null;
            }
            button = (Button) x72Var2.c;
        }
        i72Var.setCancelable(false);
        i72Var.setCanceledOnTouchOutside(false);
        button2.setClickable(true);
        button2.setOnClickListener(new View.OnClickListener() { // from class: ro7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Intent intent;
                i72Var.dismiss();
                boolean z2 = z;
                List list3 = list2;
                if (z2) {
                    ch0Var.a(list3);
                    return;
                }
                so7 so7Var = this;
                LinkedHashSet linkedHashSet = so7Var.m;
                linkedHashSet.clear();
                linkedHashSet.addAll(list3);
                if (list3.size() != 1 || !Intrinsics.b(CollectionsKt.R(0, list3), "android.permission.POST_NOTIFICATIONS")) {
                    InvisibleFragment invisibleFragmentC = so7Var.c();
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.fromParts("package", invisibleFragmentC.requireActivity().getPackageName(), null));
                    invisibleFragmentC.l.b(intent2);
                    return;
                }
                InvisibleFragment invisibleFragmentC2 = so7Var.c();
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                        intent.putExtra("android.provider.extra.APP_PACKAGE", invisibleFragmentC2.requireActivity().getApplicationContext().getPackageName());
                        intent.putExtra("android.provider.extra.CHANNEL_ID", invisibleFragmentC2.requireActivity().getApplicationInfo().uid);
                    } else {
                        intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                        intent.putExtra("app_package", invisibleFragmentC2.requireActivity().getPackageName());
                        intent.putExtra("app_uid", invisibleFragmentC2.requireActivity().getApplicationInfo().uid);
                    }
                    invisibleFragmentC2.m.b(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.fromParts("package", invisibleFragmentC2.requireActivity().getPackageName(), null));
                    invisibleFragmentC2.l.b(intent3);
                }
            }
        });
        if (button != null) {
            button.setClickable(true);
            button.setOnClickListener(new zo0(7, i72Var, ch0Var));
        }
        i72 i72Var2 = this.c;
        if (i72Var2 != null) {
            i72Var2.setOnDismissListener(new y4(this, 9));
        }
    }
}
