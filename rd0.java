package defpackage;

import android.os.CountDownTimer;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rd0 extends CountDownTimer {
    public final /* synthetic */ b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd0(b bVar, long j, long j2) {
        super(j, j2);
        this.a = bVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.a.g.setValue(0);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        this.a.g.setValue(Integer.valueOf((int) (j / 1000)));
    }
}
