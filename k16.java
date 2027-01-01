package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.lottery.a;
import io.bidmachine.rendering.internal.event.b;
import io.bidmachine.rendering.model.EventType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k16 implements Function1 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final /* synthetic */ Object d;
    public final Object e;

    public k16(b bVar, EventType eventType, List list, List list2) {
        this.a = 2;
        eventType.getClass();
        list.getClass();
        this.d = bVar;
        this.b = eventType;
        this.c = list;
        this.e = list2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        cy7 cy7Var;
        int i2 = this.a;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj4;
                if (a.k == ((LotteryWebDialog) obj3)) {
                    a.k = null;
                }
                if (!appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed() && appCompatActivity.getLifecycle().b() != Lifecycle$State.DESTROYED) {
                    if (zBooleanValue && (cy7Var = (cy7) obj2) != null) {
                        cy7Var.f2580i.invoke();
                    }
                    ((Function1) obj5).invoke(bool);
                }
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) obj4;
                if (a.k == ((LotteryWebDialog) obj3)) {
                    a.k = null;
                }
                if (!appCompatActivity2.isFinishing() && !appCompatActivity2.isDestroyed() && appCompatActivity2.getLifecycle().b() != Lifecycle$State.DESTROYED) {
                    if (zBooleanValue2) {
                        ((Function0) obj2).invoke();
                    }
                    ((Function1) obj5).invoke(bool2);
                }
                break;
            default:
                List list = (List) obj;
                b bVar = (b) obj5;
                if (list == null) {
                    list = (List) obj4;
                }
                b.a(bVar, (EventType) obj3, list, (List) obj2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ k16(LotteryWebDialog lotteryWebDialog, AppCompatActivity appCompatActivity, Object obj, Function1 function1, int i2, String str, int i3) {
        this.a = i3;
        this.b = lotteryWebDialog;
        this.c = appCompatActivity;
        this.e = obj;
        this.d = function1;
    }
}
