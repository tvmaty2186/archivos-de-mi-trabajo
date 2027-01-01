package defpackage;

import com.newleaf.app.android.victor.R;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mu2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ mu2(int i2, int i3, int i4) {
        this.a = i4;
        this.b = i2;
        this.c = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        int i3 = this.c;
        int i4 = this.b;
        v23 v23Var = (v23) obj;
        v23Var.getClass();
        switch (i2) {
            case 0:
                String strP = ji1.p(R.string.d_min, Integer.valueOf(i4));
                strP.getClass();
                v23Var.a(strP, new ls1(17));
                v23Var.a(" / " + ji1.p(R.string.d_min, Integer.valueOf(i3)), null);
                break;
            case 1:
                String strP2 = ji1.p(R.string.d_min, Integer.valueOf(i4));
                strP2.getClass();
                v23Var.a(strP2, new ls1(16));
                v23Var.a(" / " + ji1.p(R.string.d_min, Integer.valueOf(i3)), null);
                break;
            default:
                Locale locale = Locale.ENGLISH;
                String strO = ji1.o(R.string.ep_d);
                strO.getClass();
                v23Var.a(String.format(locale, strO, Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1)), null);
                String strO2 = ji1.o(R.string.ep_d);
                strO2.getClass();
                v23Var.a(" / ".concat(String.format(locale, strO2, Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1))), null);
                break;
        }
        return Unit.a;
    }
}
