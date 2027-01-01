package defpackage;

import com.newleaf.app.android.victor.profile.about.AboutUsActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AboutUsActivity b;

    public /* synthetic */ a0(AboutUsActivity aboutUsActivity, int i2) {
        this.a = i2;
        this.b = aboutUsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        AboutUsActivity aboutUsActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = AboutUsActivity.I;
                aboutUsActivity.finish();
                return Unit.a;
            default:
                int i4 = AboutUsActivity.I;
                return new xw5(aboutUsActivity);
        }
    }
}
