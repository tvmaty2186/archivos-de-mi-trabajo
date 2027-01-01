package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.engine.GlideException;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.common.d;
import com.newleaf.app.android.victor.dialog.g;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rg1 implements iv8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public rg1(qy6 qy6Var, py6 py6Var, int i2) {
        this.a = 2;
        this.b = qy6Var;
        this.c = py6Var;
    }

    @Override // defpackage.iv8
    public final boolean c(Object obj, Object obj2) {
        int i2 = this.a;
        Object obj3 = this.b;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                ((Function0) obj4).invoke();
                return false;
            case 1:
                FragmentActivity fragmentActivity = (FragmentActivity) obj3;
                if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                    WeakReference weakReference = g.q;
                    jna.c0(fragmentActivity, (NoticeDetail) obj4);
                }
                boolean z = d.a;
                return true;
            default:
                ((py6) obj4).j.invoke(Integer.valueOf(((qy6) obj3).o.incrementAndGet()));
                return false;
        }
    }

    @Override // defpackage.iv8
    public final boolean h(GlideException glideException, Object obj) {
        int i2 = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((Function1) obj3).invoke(glideException);
                return false;
            case 1:
                FragmentActivity fragmentActivity = (FragmentActivity) obj3;
                if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                    WeakReference weakReference = g.q;
                    jna.c0(fragmentActivity, (NoticeDetail) obj2);
                }
                boolean z = d.a;
                return true;
            default:
                ((py6) obj2).j.invoke(Integer.valueOf(((qy6) obj3).o.incrementAndGet()));
                return false;
        }
    }

    public /* synthetic */ rg1(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
