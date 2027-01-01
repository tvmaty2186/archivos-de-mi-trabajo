package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.net.exception.ErrException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hh1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hh1(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                c cVar = (c) obj4;
                String str = (String) obj3;
                Function0 function0 = (Function0) obj2;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                List listQ = cVar.Q();
                mr6 mr6Var = cVar.b;
                if (listQ.isEmpty()) {
                    mr6Var.setValue(11);
                } else if (z) {
                    mr6Var.setValue(0);
                }
                xla.a(cVar.h0).remove(str);
                rv.C("RS_COMIC", "getChapterContentNet error :" + errException);
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                a aVar = (a) obj4;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(aVar.m.d.getContext(), R.anim.baner_text_anim_click_out);
                animationLoadAnimation.setDuration(120L);
                animationLoadAnimation.setAnimationListener(new hr1(new ve1(z, (e5b) obj3, aVar, (HallBookBean) obj2), 2));
                rf5 rf5Var = aVar.m;
                if (z) {
                    rf5Var.q.q.startAnimation(animationLoadAnimation);
                } else {
                    rf5Var.q.r.startAnimation(animationLoadAnimation);
                }
                break;
        }
        return Unit.a;
    }
}
