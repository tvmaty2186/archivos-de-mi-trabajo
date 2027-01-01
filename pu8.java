package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.permissionx.guolindev.request.InvisibleFragment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pu8 extends ch0 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu8(so7 so7Var, int i2) {
        super(so7Var);
        this.e = i2;
    }

    @Override // defpackage.q31
    public final void a(List list) {
        int i2 = this.e;
        so7 so7Var = this.a;
        list.getClass();
        switch (i2) {
            case 0:
                InvisibleFragment invisibleFragmentC = so7Var.c();
                invisibleFragmentC.b = so7Var;
                invisibleFragmentC.c = this;
                invisibleFragmentC.e.b("android.permission.ACCESS_BACKGROUND_LOCATION");
                break;
            case 1:
                InvisibleFragment invisibleFragmentC2 = so7Var.c();
                invisibleFragmentC2.b = so7Var;
                invisibleFragmentC2.c = this;
                invisibleFragmentC2.k.b("android.permission.BODY_SENSORS_BACKGROUND");
                break;
            case 2:
                HashSet hashSet = new HashSet(so7Var.f4137h);
                hashSet.addAll(list);
                if (!hashSet.isEmpty()) {
                    so7Var.g(hashSet, this);
                } else {
                    b();
                }
                break;
            case 3:
                InvisibleFragment invisibleFragmentC3 = so7Var.c();
                invisibleFragmentC3.b = so7Var;
                invisibleFragmentC3.c = this;
                if (Build.VERSION.SDK_INT >= 26) {
                    Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", invisibleFragmentC3.requireActivity().getPackageName());
                    invisibleFragmentC3.j.b(intent);
                } else if (invisibleFragmentC3.k()) {
                    invisibleFragmentC3.m(new q55(invisibleFragmentC3, 3));
                }
                break;
            case 4:
                InvisibleFragment invisibleFragmentC4 = so7Var.c();
                invisibleFragmentC4.b = so7Var;
                invisibleFragmentC4.c = this;
                if (!Settings.canDrawOverlays(invisibleFragmentC4.requireContext())) {
                    Intent intent2 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                    intent2.setData(Uri.parse("package:" + invisibleFragmentC4.requireActivity().getPackageName()));
                    invisibleFragmentC4.f.b(intent2);
                } else {
                    invisibleFragmentC4.l();
                }
                break;
            default:
                InvisibleFragment invisibleFragmentC5 = so7Var.c();
                invisibleFragmentC5.b = so7Var;
                invisibleFragmentC5.c = this;
                if (!Settings.System.canWrite(invisibleFragmentC5.requireContext())) {
                    Intent intent3 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                    intent3.setData(Uri.parse("package:" + invisibleFragmentC5.requireActivity().getPackageName()));
                    invisibleFragmentC5.g.b(intent3);
                } else if (invisibleFragmentC5.k()) {
                    invisibleFragmentC5.m(new q55(invisibleFragmentC5, 5));
                }
                break;
        }
    }

    @Override // defpackage.q31
    public final void request() {
        int i2 = this.e;
        ug3 ug3Var = this.c;
        so7 so7Var = this.a;
        switch (i2) {
            case 0:
                LinkedHashSet linkedHashSet = so7Var.e;
                if (linkedHashSet.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    if (Build.VERSION.SDK_INT < 29) {
                        linkedHashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                        so7Var.g.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                        b();
                    } else if (tv.J(so7Var.a(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                        b();
                    } else {
                        boolean zJ = tv.J(so7Var.a(), "android.permission.ACCESS_FINE_LOCATION");
                        boolean zJ2 = tv.J(so7Var.a(), "android.permission.ACCESS_COARSE_LOCATION");
                        if (zJ || zJ2) {
                            if (so7Var.o == null) {
                                a(EmptyList.INSTANCE);
                            } else {
                                ArrayList arrayListK = cd1.k("android.permission.ACCESS_BACKGROUND_LOCATION");
                                tg3 tg3Var = so7Var.o;
                                tg3Var.getClass();
                                tg3Var.a(ug3Var, arrayListK);
                            }
                        }
                    }
                }
                b();
                break;
            case 1:
                LinkedHashSet linkedHashSet2 = so7Var.e;
                if (linkedHashSet2.contains("android.permission.BODY_SENSORS_BACKGROUND")) {
                    if (Build.VERSION.SDK_INT < 33) {
                        linkedHashSet2.remove("android.permission.BODY_SENSORS_BACKGROUND");
                        so7Var.g.add("android.permission.BODY_SENSORS_BACKGROUND");
                        b();
                    } else if (tv.J(so7Var.a(), "android.permission.BODY_SENSORS_BACKGROUND")) {
                        b();
                    } else if (tv.J(so7Var.a(), "android.permission.BODY_SENSORS")) {
                        if (so7Var.o == null) {
                            a(EmptyList.INSTANCE);
                        } else {
                            ArrayList arrayListK2 = cd1.k("android.permission.BODY_SENSORS_BACKGROUND");
                            tg3 tg3Var2 = so7Var.o;
                            tg3Var2.getClass();
                            tg3Var2.a(ug3Var, arrayListK2);
                        }
                    }
                }
                b();
                break;
            case 2:
                ArrayList arrayList = new ArrayList();
                LinkedHashSet<String> linkedHashSet3 = so7Var.d;
                for (String str : linkedHashSet3) {
                    if (tv.J(so7Var.a(), str)) {
                        so7Var.f4137h.add(str);
                    } else {
                        arrayList.add(str);
                    }
                }
                if (arrayList.isEmpty()) {
                    b();
                } else {
                    so7Var.g(linkedHashSet3, this);
                }
                break;
            case 3:
                if (so7Var.e.contains("android.permission.POST_NOTIFICATIONS")) {
                    if (tv.f(so7Var.a())) {
                        b();
                    } else if (so7Var.o != null) {
                        ArrayList arrayListK3 = cd1.k("android.permission.POST_NOTIFICATIONS");
                        tg3 tg3Var3 = so7Var.o;
                        tg3Var3.getClass();
                        tg3Var3.a(ug3Var, arrayListK3);
                    }
                }
                b();
                break;
            case 4:
                LinkedHashSet linkedHashSet4 = so7Var.e;
                if (!linkedHashSet4.contains("android.permission.SYSTEM_ALERT_WINDOW")) {
                    b();
                } else if (so7Var.d() < 23) {
                    so7Var.f4137h.add("android.permission.SYSTEM_ALERT_WINDOW");
                    linkedHashSet4.remove("android.permission.SYSTEM_ALERT_WINDOW");
                    b();
                } else if (Settings.canDrawOverlays(so7Var.a())) {
                    b();
                } else if (so7Var.o == null) {
                    b();
                } else {
                    ArrayList arrayListK4 = cd1.k("android.permission.SYSTEM_ALERT_WINDOW");
                    tg3 tg3Var4 = so7Var.o;
                    tg3Var4.getClass();
                    tg3Var4.a(ug3Var, arrayListK4);
                }
                break;
            default:
                LinkedHashSet linkedHashSet5 = so7Var.e;
                if (!linkedHashSet5.contains("android.permission.WRITE_SETTINGS")) {
                    b();
                } else if (so7Var.d() < 23) {
                    so7Var.f4137h.add("android.permission.WRITE_SETTINGS");
                    linkedHashSet5.remove("android.permission.WRITE_SETTINGS");
                    b();
                } else if (Settings.System.canWrite(so7Var.a())) {
                    b();
                } else if (so7Var.o == null) {
                    b();
                } else {
                    ArrayList arrayListK5 = cd1.k("android.permission.WRITE_SETTINGS");
                    tg3 tg3Var5 = so7Var.o;
                    tg3Var5.getClass();
                    tg3Var5.a(ug3Var, arrayListK5);
                }
                break;
        }
    }
}
