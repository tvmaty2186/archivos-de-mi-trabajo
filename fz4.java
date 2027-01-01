package defpackage;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import io.bidmachine.InstallInfoProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class fz4 implements e6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fz4(int i2, Context context, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = context;
    }

    @Override // defpackage.e6c
    public final void p() {
        int i2 = this.a;
        Context context = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                InstallInfoProvider.initialize$lambda$0((InstallInfoProvider) obj, context);
                break;
            default:
                h93 h93Var = (h93) obj;
                h93Var.getClass();
                AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new iqb(h93Var, 3));
                break;
        }
    }
}
