package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tr4 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tr4(Object obj, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.a;
        int i3 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) ((fo4) obj).a;
                int iE = yk7.e(workDatabase, "next_job_scheduler_id");
                if (iE < 0 || iE > i3) {
                    ((py5) workDatabase.preferenceDao()).C(new p48("next_job_scheduler_id", 1L));
                    iE = 0;
                }
                return Integer.valueOf(iE);
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                if (!lottieAnimationView.j) {
                    return a26.g(lottieAnimationView.getContext(), i3, null);
                }
                Context context = lottieAnimationView.getContext();
                return a26.g(context, i3, a26.l(i3, context));
        }
    }
}
