package defpackage;

import android.view.View;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t36 implements e92 {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ Ref$ObjectRef c;
    public final /* synthetic */ View d;
    public final /* synthetic */ ds5 e;

    public t36(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, View view, ds5 ds5Var) {
        this.a = ref$ObjectRef;
        this.b = ref$ObjectRef2;
        this.c = ref$ObjectRef3;
        this.d = view;
        this.e = ds5Var;
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        ds5Var.getClass();
        u36.e(this.a, this.b, this.c, this.d, this.e);
    }
}
