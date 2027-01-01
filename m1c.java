package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.integrity.internal.af;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class m1c extends y6c {
    public final /* synthetic */ n1c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1c(n1c n1cVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.b = n1cVar;
    }

    @Override // defpackage.y6c
    public final void a(Exception exc) {
        if (!(exc instanceof af)) {
            super.a(exc);
        } else if (n1c.d(this.b)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}
