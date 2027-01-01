package defpackage;

import android.R;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mwb {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f3677h = new Handler(Looper.getMainLooper());
    public Activity a;
    public View b;
    public WindowManager c;
    public final WindowManager.LayoutParams d;
    public boolean e;
    public int f;
    public final kea g;

    public mwb(Activity activity) {
        this.a = activity;
        this.c = (WindowManager) activity.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation.Toast;
        layoutParams.packageName = activity.getPackageName();
        layoutParams.flags = 168;
        if ((activity.getWindow().getAttributes().flags & 1024) != 0) {
            layoutParams.flags |= 1024;
            if (this.e) {
                d();
            }
        }
        kea keaVar = new kea();
        keaVar.b = activity;
        keaVar.c = this;
        this.g = keaVar;
    }

    public final void a() {
        if (this.e) {
            try {
                kea keaVar = this.g;
                if (keaVar != null) {
                    keaVar.b.getApplication().unregisterActivityLifecycleCallbacks(keaVar);
                }
                this.c.removeView(this.b);
            } catch (IllegalArgumentException | IllegalStateException | NullPointerException e) {
                e.printStackTrace();
            }
            this.e = false;
        }
    }

    public final void b(int i2) {
        this.d.gravity = i2;
        if (this.e) {
            d();
        }
    }

    public final void c(int i2) {
        View viewInflate = LayoutInflater.from(this.a).inflate(i2, (ViewGroup) new FrameLayout(this.a), false);
        this.b = viewInflate;
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = this.d;
        if (layoutParams != null && layoutParams2.width == -2 && layoutParams2.height == -2) {
            layoutParams2.width = layoutParams.width;
            if (this.e) {
                d();
            }
            layoutParams2.height = layoutParams.height;
            if (this.e) {
                d();
            }
        }
        if (layoutParams2.gravity == 0) {
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                b(((FrameLayout.LayoutParams) layoutParams).gravity);
            } else if (layoutParams instanceof LinearLayout.LayoutParams) {
                b(((LinearLayout.LayoutParams) layoutParams).gravity);
            } else {
                b(17);
            }
        }
        if (this.e) {
            d();
        }
    }

    public final void d() {
        this.c.updateViewLayout(this.b, this.d);
    }
}
