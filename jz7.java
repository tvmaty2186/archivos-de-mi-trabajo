package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jz7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;

    public /* synthetic */ jz7(h hVar, int i2) {
        this.a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                mr6 mr6Var = h.h2;
                ((ErrException) obj).getClass();
                hVar.b.setValue(0);
                break;
            case 1:
                mr6 mr6Var2 = h.h2;
                ((ErrException) obj).getClass();
                hVar.b.setValue(0);
                rea.g(R.string.network_exception_des);
                break;
            case 2:
                mr6 mr6Var3 = h.h2;
                ((ErrException) obj).getClass();
                hVar.b.setValue(0);
                break;
            default:
                Function0 function0 = (Function0) obj;
                int i3 = UnlockControlHelpView.q;
                h hVar2 = this.b;
                PlayletEntity playletEntity = hVar2.E;
                if (playletEntity != null) {
                    h.V(hVar2, playletEntity.getBook_id(), false, new ih1(12, function0), new nr(10, function0), 0, 38);
                }
                break;
        }
        return Unit.a;
    }
}
