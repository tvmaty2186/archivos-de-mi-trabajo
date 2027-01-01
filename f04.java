package defpackage;

import android.os.Handler;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f04 extends gz3 {
    public final FragmentActivity a;
    public final FragmentActivity b;
    public final Handler c;
    public final s04 d;

    public f04(FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.a = fragmentActivity;
        this.b = fragmentActivity;
        this.c = handler;
        this.d = new s04();
    }
}
