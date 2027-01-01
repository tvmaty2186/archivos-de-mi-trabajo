package net;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.PlantGrassSeriesCollectSuccessDialog;
import defpackage.ds5;
import defpackage.ed9;
import defpackage.goa;
import defpackage.j2b;
import defpackage.l2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.rea;
import defpackage.rs7;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "net.VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1", f = "VictorApiUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ l2b $collectResult$inlined;
    final /* synthetic */ ds5 $lifecycle$inlined;
    final /* synthetic */ rs7 $params$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, rs7 rs7Var, ds5 ds5Var, l2b l2bVar) {
        super(2, continuation);
        this.$params$inlined = rs7Var;
        this.$lifecycle$inlined = ds5Var;
        this.$collectResult$inlined = l2bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1 victorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1 = new VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$params$inlined, this.$lifecycle$inlined, this.$collectResult$inlined);
        victorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return victorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VictorApiUtils$addPlayListCollect$job$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        if (this.$params$inlined.a) {
            ds5 ds5Var = this.$lifecycle$inlined;
            if (this.$collectResult$inlined.a) {
                Activity activityD = goa.d(ds5Var);
                FragmentActivity fragmentActivity = activityD instanceof FragmentActivity ? (FragmentActivity) activityD : null;
                if (fragmentActivity == null) {
                    Activity activityD2 = os6.a.d();
                    fragmentActivity = activityD2 instanceof FragmentActivity ? (FragmentActivity) activityD2 : null;
                }
                if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || !fragmentActivity.getLifecycle().b().isAtLeast(Lifecycle$State.STARTED) || fragmentActivity.getSupportFragmentManager().N()) {
                    rea.g(R.string.added_my_watchlist);
                } else {
                    w supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    if (!supportFragmentManager.J && !supportFragmentManager.N()) {
                        Fragment fragmentD = supportFragmentManager.D("PlantGrassSeriesCollectSuccessDialog");
                        if ((fragmentD instanceof PlantGrassSeriesCollectSuccessDialog ? (PlantGrassSeriesCollectSuccessDialog) fragmentD : null) == null) {
                            new PlantGrassSeriesCollectSuccessDialog().show(supportFragmentManager, "PlantGrassSeriesCollectSuccessDialog");
                        }
                    }
                }
            } else {
                rea.g(R.string.added_my_watchlist);
            }
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC).post(new ed9(false, this.$collectResult$inlined.b));
        this.$params$inlined.getClass();
        return Unit.a;
    }
}
