package defpackage;

import android.content.Context;
import android.widget.ImageView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.w;
import com.newleaf.app.android.victor.R;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class og1 implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ og1(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.a;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                ImageView imageView = (ImageView) obj6;
                ed0 ed0Var = (ed0) obj5;
                rn4 rn4Var = (rn4) obj4;
                String str = (String) obj;
                ((Integer) obj2).getClass();
                ((Integer) obj3).getClass();
                str.getClass();
                ConcurrentHashMap concurrentHashMap = sg1.a;
                if (Intrinsics.b(imageView.getTag(R.id.comic_key_tag_load_id), ed0Var.e())) {
                    rn4Var.a();
                    sg1.e(imageView, str, new mg1(rn4Var, 1), new hb(19, ed0Var, rn4Var));
                }
                return Unit.a;
            default:
                Integer num = (Integer) obj6;
                Integer num2 = (Integer) obj5;
                Integer num3 = (Integer) obj4;
                Context context = (Context) obj;
                gr3 gr3Var = (gr3) obj2;
                gr3 gr3Var2 = (gr3) obj3;
                context.getClass();
                gr3Var.getClass();
                gr3Var2.getClass();
                num.getClass();
                int iIntValue = num.intValue();
                num2.getClass();
                return new w(context, gr3Var, gr3Var2, iIntValue, num2.intValue(), (int) ((num3 != null ? num3.intValue() : 0) * context.getResources().getDisplayMetrics().density));
        }
    }
}
