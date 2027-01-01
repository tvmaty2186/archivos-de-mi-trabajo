package defpackage;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.R;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fc9 extends td0 implements e92 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AppCompatActivity f2756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final lp0 f2757i;
    public final Lazy j;
    public boolean k;
    public boolean l;
    public ca m;
    public ca n;

    public fc9(AppCompatActivity appCompatActivity, lp0 lp0Var) {
        super(appCompatActivity, R.style.commonDialog);
        this.f2756h = appCompatActivity;
        this.f2757i = lp0Var;
        this.j = a.b(new nw7(this, 12));
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.f2756h.getLifecycle().c(this);
        ca caVar = this.m;
        if (caVar != null) {
            caVar.c();
        }
        ca caVar2 = this.n;
        if (caVar2 != null) {
            caVar2.c();
        }
        this.m = null;
        this.n = null;
        this.k = false;
        super.dismiss();
    }

    @Override // defpackage.td0
    public final void h() {
        q();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.j;
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: dc9
            public final /* synthetic */ fc9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                fc9 fc9Var = this.b;
                switch (i3) {
                    case 0:
                        fc9Var.dismiss();
                        lt8.a.G("chap_play_scene", "player", "close", "set_notification", false);
                        break;
                    default:
                        AppCompatActivity appCompatActivity = fc9Var.f2756h;
                        lt8.a.G("chap_play_scene", "player", "set_notification", "set_notification", false);
                        if (fc9Var.isShowing() && !fc9Var.k && !fc9Var.p()) {
                            if (Build.VERSION.SDK_INT < 33 || pq1.checkSelfPermission(appCompatActivity, "android.permission.POST_NOTIFICATIONS") == 0) {
                                ca caVar = fc9Var.n;
                                if (caVar != null) {
                                    fc9Var.k = true;
                                    caVar.b(c94.p(appCompatActivity));
                                }
                            } else {
                                ca caVar2 = fc9Var.m;
                                if (caVar2 != null) {
                                    fc9Var.k = true;
                                    caVar2.b("android.permission.POST_NOTIFICATIONS");
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((lm2) lazy.getValue()).r);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: dc9
            public final /* synthetic */ fc9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                fc9 fc9Var = this.b;
                switch (i4) {
                    case 0:
                        fc9Var.dismiss();
                        lt8.a.G("chap_play_scene", "player", "close", "set_notification", false);
                        break;
                    default:
                        AppCompatActivity appCompatActivity = fc9Var.f2756h;
                        lt8.a.G("chap_play_scene", "player", "set_notification", "set_notification", false);
                        if (fc9Var.isShowing() && !fc9Var.k && !fc9Var.p()) {
                            if (Build.VERSION.SDK_INT < 33 || pq1.checkSelfPermission(appCompatActivity, "android.permission.POST_NOTIFICATIONS") == 0) {
                                ca caVar = fc9Var.n;
                                if (caVar != null) {
                                    fc9Var.k = true;
                                    caVar.b(c94.p(appCompatActivity));
                                }
                            } else {
                                ca caVar2 = fc9Var.m;
                                if (caVar2 != null) {
                                    fc9Var.k = true;
                                    caVar2.b("android.permission.POST_NOTIFICATIONS");
                                }
                            }
                        }
                        break;
                }
                return Unit.a;
            }
        }, ((lm2) lazy.getValue()).q);
        q();
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        ds5Var.getClass();
        dismiss();
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        ds5Var.getClass();
        p();
    }

    public final boolean p() {
        if (!isShowing() || this.l) {
            return false;
        }
        AppCompatActivity appCompatActivity = this.f2756h;
        if (!r87.a(new y87(appCompatActivity).b)) {
            return false;
        }
        if (!appCompatActivity.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
            return true;
        }
        appCompatActivity.getWindow().getDecorView().post(new yz7(this, 17));
        return true;
    }

    public final void q() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(z69.c ? goa.e(375.0f) : -1, -2);
            window.addFlags(2);
            window.setDimAmount(Color.alpha(pq1.getColor(this.f2756h, R.color.rs_mask_page)) / 255.0f);
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        if (isShowing()) {
            lt8.a.G("chap_play_scene", "player", "show", "set_notification", false);
            ca caVar = this.m;
            AppCompatActivity appCompatActivity = this.f2756h;
            if (caVar == null) {
                String str = "serial_reminder_" + UUID.randomUUID();
                final int i2 = 0;
                this.n = appCompatActivity.getActivityResultRegistry().c(str.concat("_settings"), new aa(2), new y9(this) { // from class: ec9
                    public final /* synthetic */ fc9 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.y9
                    public final void onActivityResult(Object obj) {
                        ca caVar2;
                        int i3 = i2;
                        fc9 fc9Var = this.b;
                        switch (i3) {
                            case 0:
                                ((ActivityResult) obj).getClass();
                                fc9Var.k = false;
                                fc9Var.p();
                                break;
                            default:
                                AppCompatActivity appCompatActivity2 = fc9Var.f2756h;
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                fc9Var.k = false;
                                if (fc9Var.isShowing() && !fc9Var.p() && !zBooleanValue && !i7.h(appCompatActivity2, "android.permission.POST_NOTIFICATIONS") && (caVar2 = fc9Var.n) != null) {
                                    fc9Var.k = true;
                                    caVar2.b(c94.p(appCompatActivity2));
                                    break;
                                }
                                break;
                        }
                    }
                });
                final int i3 = 1;
                this.m = appCompatActivity.getActivityResultRegistry().c(str.concat("_permission"), new aa(i3), new y9(this) { // from class: ec9
                    public final /* synthetic */ fc9 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.y9
                    public final void onActivityResult(Object obj) {
                        ca caVar2;
                        int i4 = i3;
                        fc9 fc9Var = this.b;
                        switch (i4) {
                            case 0:
                                ((ActivityResult) obj).getClass();
                                fc9Var.k = false;
                                fc9Var.p();
                                break;
                            default:
                                AppCompatActivity appCompatActivity2 = fc9Var.f2756h;
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                fc9Var.k = false;
                                if (fc9Var.isShowing() && !fc9Var.p() && !zBooleanValue && !i7.h(appCompatActivity2, "android.permission.POST_NOTIFICATIONS") && (caVar2 = fc9Var.n) != null) {
                                    fc9Var.k = true;
                                    caVar2.b(c94.p(appCompatActivity2));
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            appCompatActivity.getLifecycle().a(this);
        }
    }
}
