package com.newleaf.app.android.victor;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.common.d;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.dialog.g;
import com.newleaf.app.android.victor.fcm.FcmPushParam;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import defpackage.bq7;
import defpackage.dd8;
import defpackage.iw6;
import defpackage.ji1;
import defpackage.jna;
import defpackage.oi5;
import defpackage.os6;
import defpackage.ps6;
import defpackage.qy9;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/SplashActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SplashActivity extends AppCompatActivity {
    /* JADX WARN: Code duplicated, block: B:124:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x02f2  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        int i2;
        String string;
        Uri data;
        String string2;
        super.onCreate(bundle);
        Intent intent = getIntent();
        intent.getClass();
        Uri data2 = intent.getData();
        boolean z2 = false;
        if (Intrinsics.b(data2 != null ? data2.getScheme() : null, "cmsvictor") && Intrinsics.b(data2.getHost(), CustomTabLoginMethodHandler.OAUTH_DIALOG) && Intrinsics.b(data2.getPath(), "/rstv/authorize")) {
            iw6.k = null;
            WeakReference weakReference = g.q;
            if (!jna.I()) {
                String strValueOf = String.valueOf(intent.getData());
                ps6 ps6Var = os6.a;
                Activity activityE = ps6Var.e();
                FragmentActivity fragmentActivity = activityE instanceof FragmentActivity ? (FragmentActivity) activityE : null;
                if (Build.VERSION.SDK_INT >= 31) {
                    CopyOnWriteArrayList copyOnWriteArrayList = ps6Var.b;
                    copyOnWriteArrayList.getClass();
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((Activity) it.next()).isInPictureInPictureMode()) {
                            bq7.b = true;
                            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                            if (Build.VERSION.SDK_INT >= 31) {
                                CopyOnWriteArrayList<Activity> copyOnWriteArrayList2 = os6.a.b;
                                copyOnWriteArrayList2.getClass();
                                for (Activity activity : copyOnWriteArrayList2) {
                                    if (activity.isInPictureInPictureMode()) {
                                        activity.runOnUiThread(new oi5(28, ref$BooleanRef, activity));
                                    }
                                }
                            }
                            if (!ref$BooleanRef.element) {
                                break;
                            }
                            z2 = true;
                            break;
                        }
                    }
                }
                if (fragmentActivity == null) {
                    iw6.k = strValueOf;
                    boolean z3 = MainActivity.P;
                    Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
                    intent2.addFlags(67108864);
                    intent2.putExtra("is_from_splash_activity", true);
                    startActivity(intent2);
                } else {
                    if (!com.newleaf.app.android.victor.deeplink.b.I.A) {
                        List listF = fragmentActivity.getSupportFragmentManager().c.f();
                        listF.getClass();
                        List list = listF;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((Fragment) it2.next()) instanceof SplashFragment) {
                                        iw6.k = strValueOf;
                                        boolean z4 = MainActivity.P;
                                        Intent intent3 = new Intent(this, (Class<?>) MainActivity.class);
                                        intent3.addFlags(67108864);
                                        intent3.putExtra("is_from_splash_activity", true);
                                        startActivity(intent3);
                                    }
                                }
                            }
                        }
                    }
                    if (!z2) {
                        fragmentActivity = this;
                    }
                    Intent intent4 = new Intent(fragmentActivity, (Class<?>) RstvAuthActivity.class);
                    intent4.addFlags(537001984);
                    intent4.putExtra("rstv_authorization_request", strValueOf);
                    fragmentActivity.startActivity(intent4);
                }
            }
            d.a = true;
            finish();
            return;
        }
        Intent intent5 = getIntent();
        if (intent5 != null && (data = intent5.getData()) != null && (string2 = data.toString()) != null && kotlin.text.d.y(string2, "cmsvictor://?orderId", false)) {
            finish();
            return;
        }
        d.a = true;
        ps6 ps6Var2 = os6.a;
        boolean zI = ps6Var2.i();
        h hVar = h.a;
        Intent intent6 = getIntent();
        h.b("SplashActivity onCreate isMainRun=" + zI + ", data=" + (intent6 != null ? intent6.getData() : null));
        if (!zI) {
            boolean z5 = MainActivity.P;
            Intent intent7 = new Intent(this, (Class<?>) MainActivity.class);
            intent7.addFlags(67108864);
            intent7.putExtra("is_from_splash_activity", true);
            startActivity(intent7);
        }
        finish();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 34) {
            bq7.b = true;
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            if (i3 >= 31) {
                CopyOnWriteArrayList<Activity> copyOnWriteArrayList3 = ps6Var2.b;
                copyOnWriteArrayList3.getClass();
                for (Activity activity2 : copyOnWriteArrayList3) {
                    if (activity2.isInPictureInPictureMode()) {
                        activity2.runOnUiThread(new oi5(28, ref$BooleanRef2, activity2));
                    }
                }
            }
            z = ref$BooleanRef2.element;
        } else {
            z = false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList4 = dd8.a;
        Intent intent8 = getIntent();
        dd8.b(intent8 != null ? intent8.getExtras() : null);
        Intent intent9 = getIntent();
        Bundle extras = intent9 != null ? intent9.getExtras() : null;
        if (extras == null || (i2 = extras.getInt("cms.v.local.foreground_service_manager_tag", -1)) == -1 || (string = extras.getString("config_id")) == null) {
            Intent intent10 = getIntent();
            if (com.newleaf.app.android.victor.fcm.b.d(intent10 != null ? intent10.getExtras() : null, false)) {
            }
        } else {
            if (i2 == 2) {
                String string3 = extras.getString("book_id");
                if (string3 != null) {
                    String string4 = extras.getString("t_book_id");
                    String string5 = extras.getString("chapter_id");
                    int i4 = extras.getInt("_chap_order_id", 0);
                    String string6 = extras.getString("play_trace_id");
                    int i5 = extras.getInt("book_type");
                    Lazy lazy = qy9.a;
                    if (string4 == null) {
                        string4 = "";
                    }
                    com.newleaf.app.android.victor.notification.a.j(string, string3, string4, string5 == null ? "" : string5, i2, i4, string6 == null ? "" : string6);
                    if (ps6Var2.i()) {
                        Activity activityD = ps6Var2.d();
                        activityD.getClass();
                        com.newleaf.app.android.victor.common.a.f(activityD, string3, i5, null, 0L, "push", false, 90011, ji1.j(1, 90011, 1), null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536804356);
                    } else {
                        com.newleaf.app.android.victor.fcm.b.b = new FcmPushParam(null, 0, "1", string3, i5, null, null, 90011, null, null, 0, 0, null, 0, 0, null, 0, 0, null, null, null, 0, null, null, null, null, 67108707, null);
                    }
                }
            } else {
                com.newleaf.app.android.victor.notification.a.j(string, "", "", "", i2, 0, "");
            }
            Intent intent11 = getIntent();
            z2 = !com.newleaf.app.android.victor.fcm.b.d(intent11 != null ? intent11.getExtras() : null, false) || com.newleaf.app.android.victor.deeplink.b.I.b(getIntent().getData());
        }
        if (!z2 && !z) {
            bq7.b = true;
            Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
            if (Build.VERSION.SDK_INT >= 31) {
                CopyOnWriteArrayList<Activity> copyOnWriteArrayList5 = os6.a.b;
                copyOnWriteArrayList5.getClass();
                for (Activity activity3 : copyOnWriteArrayList5) {
                    if (activity3.isInPictureInPictureMode()) {
                        activity3.runOnUiThread(new oi5(28, ref$BooleanRef3, activity3));
                    }
                }
            }
            z = ref$BooleanRef3.element;
        }
        if (!z2 && z) {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage == null) {
                return;
            }
            launchIntentForPackage.addFlags(67108864);
            startActivity(launchIntentForPackage);
        }
        h.b("SplashActivity onCreate end");
    }
}
