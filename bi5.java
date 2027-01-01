package defpackage;

import android.content.Intent;
import androidx.core.app.JobIntentService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bi5 implements ci5 {
    public final Intent a;
    public final int b;
    public final /* synthetic */ JobIntentService c;

    public bi5(JobIntentService jobIntentService, Intent intent, int i2) {
        this.c = jobIntentService;
        this.a = intent;
        this.b = i2;
    }

    @Override // defpackage.ci5
    public final void a() {
        this.c.stopSelf(this.b);
    }

    @Override // defpackage.ci5
    public final Intent getIntent() {
        return this.a;
    }
}
