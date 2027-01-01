package androidx.compose.ui.node;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.fp5;
import defpackage.gp5;
import defpackage.lj4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\b\b\u0002\u0010\u0004*\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lfp5;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "C", "Lbm6;", "M", "", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class LayoutNodeWrapper$hit$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ lj4 $hitTestResult;
    final /* synthetic */ gp5 $hitTestSource;
    final /* synthetic */ boolean $isInLayer;
    final /* synthetic */ boolean $isTouchEvent;
    final /* synthetic */ long $pointerPosition;
    final /* synthetic */ fp5 $this_hit;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutNodeWrapper$hit$1(f fVar, fp5 fp5Var, gp5 gp5Var, long j, lj4 lj4Var, boolean z, boolean z2) {
        super(0);
        this.this$0 = fVar;
        this.$this_hit = fp5Var;
        this.$hitTestSource = gp5Var;
        this.$pointerPosition = j;
        this.$hitTestResult = lj4Var;
        this.$isTouchEvent = z;
        this.$isInLayer = z2;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m85invoke() {
        f fVar = this.this$0;
        fp5 fp5Var = this.$this_hit.c;
        gp5 gp5Var = this.$hitTestSource;
        long j = this.$pointerPosition;
        lj4 lj4Var = this.$hitTestResult;
        boolean z = this.$isTouchEvent;
        boolean z2 = this.$isInLayer;
        Function1 function1 = f.w;
        if (fp5Var == null) {
            fVar.X(gp5Var, j, lj4Var, z, z2);
            return;
        }
        fVar.getClass();
        Object objL = gp5Var.l(fp5Var);
        LayoutNodeWrapper$hit$1 layoutNodeWrapper$hit$1 = new LayoutNodeWrapper$hit$1(fVar, fp5Var, gp5Var, j, lj4Var, z, z2);
        lj4Var.getClass();
        lj4Var.c(objL, -1.0f, z2, layoutNodeWrapper$hit$1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m85invoke();
        return Unit.a;
    }
}
