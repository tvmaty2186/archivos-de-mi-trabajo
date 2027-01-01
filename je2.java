package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class je2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public /* synthetic */ je2(b bVar, int i2) {
        this.a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                ((ErrException) obj).getClass();
                bVar.o();
                break;
            case 1:
                ((ErrException) obj).getClass();
                bVar.C = false;
                b.p("delete_fail", "delete_double_check", "final_confirm_popup", null, null);
                bVar.q.postValue(UIStatus.STATE_REQUEST_ERROR);
                break;
            case 2:
                ((ErrException) obj).getClass();
                boolean z = bVar.C;
                bVar.B = false;
                bVar.C = false;
                if (z) {
                    b.p("delete_fail", "delete_double_check", "main_page", null, null);
                }
                bVar.q.postValue(UIStatus.STATE_REQUEST_ERROR);
                break;
            default:
                ((Boolean) obj).booleanValue();
                bVar.q.postValue(UIStatus.STATE_HIDE_LOADING);
                bVar.f2284h.postValue(1);
                LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_ACCOUNT_SUCCESS).post(Boolean.TRUE);
                break;
        }
        return Unit.a;
    }
}
