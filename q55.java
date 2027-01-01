package defpackage;

import android.os.Build;
import android.provider.Settings;
import com.permissionx.guolindev.request.InvisibleFragment;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q55 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InvisibleFragment b;

    public /* synthetic */ q55(InvisibleFragment invisibleFragment, int i2) {
        this.a = i2;
        this.b = invisibleFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InvisibleFragment invisibleFragment = this.b;
        switch (i2) {
            case 0:
                invisibleFragment.l();
                return Unit.a;
            case 1:
                if (invisibleFragment.k()) {
                    invisibleFragment.m(new q55(invisibleFragment, 5));
                }
                return Unit.a;
            case 2:
                if (invisibleFragment.k()) {
                    invisibleFragment.m(new q55(invisibleFragment, 8));
                }
                return Unit.a;
            case 3:
                return InvisibleFragment.h(invisibleFragment);
            case 4:
                if (invisibleFragment.k()) {
                    invisibleFragment.m(new q55(invisibleFragment, 3));
                }
                return Unit.a;
            case 5:
                if (Settings.System.canWrite(invisibleFragment.requireContext())) {
                    q31 q31Var = invisibleFragment.c;
                    if (q31Var == null) {
                        Intrinsics.h("task");
                        throw null;
                    }
                    ((ch0) q31Var).b();
                } else {
                    so7 so7Var = invisibleFragment.b;
                    if (so7Var == null) {
                        Intrinsics.h("pb");
                        throw null;
                    }
                    tg3 tg3Var = so7Var.o;
                    if (tg3Var != null) {
                        q31 q31Var2 = invisibleFragment.c;
                        if (q31Var2 == null) {
                            Intrinsics.h("task");
                            throw null;
                        }
                        tg3Var.a(((ch0) q31Var2).c, a.b("android.permission.WRITE_SETTINGS"));
                    }
                }
                return Unit.a;
            case 6:
                return InvisibleFragment.j(invisibleFragment);
            case 7:
                if (invisibleFragment.k()) {
                    invisibleFragment.m(new q55(invisibleFragment, 6));
                }
                return Unit.a;
            default:
                if (Build.VERSION.SDK_INT < 26) {
                    q31 q31Var3 = invisibleFragment.c;
                    if (q31Var3 == null) {
                        Intrinsics.h("task");
                        throw null;
                    }
                    ((ch0) q31Var3).b();
                } else if (tv.f(invisibleFragment.requireContext())) {
                    q31 q31Var4 = invisibleFragment.c;
                    if (q31Var4 == null) {
                        Intrinsics.h("task");
                        throw null;
                    }
                    ((ch0) q31Var4).b();
                } else {
                    so7 so7Var2 = invisibleFragment.b;
                    if (so7Var2 == null) {
                        Intrinsics.h("pb");
                        throw null;
                    }
                    tg3 tg3Var2 = so7Var2.o;
                    if (tg3Var2 != null) {
                        q31 q31Var5 = invisibleFragment.c;
                        if (q31Var5 == null) {
                            Intrinsics.h("task");
                            throw null;
                        }
                        tg3Var2.a(((ch0) q31Var5).c, a.b("android.permission.POST_NOTIFICATIONS"));
                    }
                }
                return Unit.a;
        }
    }
}
