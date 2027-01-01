package h;

import com.newleaf.app.android.victor.launch.StartupState;
import defpackage.tu9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j extends FunctionReferenceImpl implements Function1 {
    public j(Object obj) {
        super(1, obj, tu9.class, "update", "update(Lcom/newleaf/app/android/victor/launch/StartupState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StartupState startupState = (StartupState) obj;
        startupState.getClass();
        ((tu9) this.receiver).a(startupState);
        return Unit.a;
    }
}
