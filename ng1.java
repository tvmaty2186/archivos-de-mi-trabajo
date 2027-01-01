package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ng1 implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ ed0 c;
    public final /* synthetic */ rn4 d;

    public /* synthetic */ ng1(ed0 ed0Var, ImageView imageView, rn4 rn4Var) {
        this.c = ed0Var;
        this.b = imageView;
        this.d = rn4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        rn4 rn4Var = this.d;
        ed0 ed0Var = this.c;
        ImageView imageView = this.b;
        Throwable th = (Throwable) obj;
        switch (i2) {
            case 0:
                ed0Var.a = null;
                ConcurrentHashMap concurrentHashMap = sg1.a;
                String strG = ed0Var.g();
                sg1.f(ed0Var, imageView, strG != null ? new r94(strG) : null, rn4Var);
                break;
            default:
                ConcurrentHashMap concurrentHashMap2 = sg1.a;
                if (Intrinsics.b(imageView.getTag(R.id.comic_key_tag_load_id), ed0Var.e())) {
                    rn4Var.onError(th);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ng1(ImageView imageView, ed0 ed0Var, rn4 rn4Var) {
        this.b = imageView;
        this.c = ed0Var;
        this.d = rn4Var;
    }
}
