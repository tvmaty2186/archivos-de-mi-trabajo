package defpackage;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.hall.foryou.manage.c;
import com.newleaf.app.android.victor.splash.a;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sa8 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ x44 e;

    public /* synthetic */ sa8(Object obj, Object obj2, Object obj3, x44 x44Var, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = x44Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) throws JSONException {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                a.c((Ref$BooleanRef) this.b, (View) this.c, (ds5) this.d, (vr9) this.e);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws JSONException {
        int i2 = this.a;
        x44 x44Var = this.e;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                gdb gdbVar = (gdb) obj2;
                if (abc.C(((c) obj3).e)) {
                    gdbVar.A.setMaxLines(2);
                    gdbVar.A.setEllipsize(TextUtils.TruncateAt.END);
                    gdbVar.z.setMaxLine(3);
                    Set set = x94.a;
                    String ad_image = ((AdvertPopBean) obj).getAd_image();
                    RoundImageView roundImageView = gdbVar.u;
                    roundImageView.getClass();
                    x94.m(ad_image, roundImageView, z69.a(5.0f), Integer.valueOf(R.drawable.promotion_big_img_default_place), null, null, null, new Pair(Integer.valueOf(z69.a(44.0f)), Integer.valueOf(z69.a(44.0f))), false, false, false, null, 16240);
                    Function1 function1 = (Function1) x44Var;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                }
                break;
            default:
                animator.getClass();
                a.c((Ref$BooleanRef) obj3, (View) obj2, (ds5) obj, (vr9) x44Var);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                break;
            default:
                animator.getClass();
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
