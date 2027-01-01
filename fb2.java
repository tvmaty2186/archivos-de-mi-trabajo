package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import com.applovin.impl.m5;
import com.applovin.impl.sdk.ad.b;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fb2 implements xb2, Continuation, d54 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fb2(Object obj, Object obj2, boolean z) {
        this.b = obj;
        this.c = obj2;
        this.a = z;
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        return ((b) this.b).a((MotionEvent) this.c, this.a, (m5) obj);
    }

    @Override // defpackage.xb2
    public ImmutableList b(int i2, vga vgaVar, int[] iArr) {
        dc2 dc2Var = (dc2) this.b;
        qb2 qb2Var = (qb2) this.c;
        dc2Var.getClass();
        gb2 gb2Var = new gb2(dc2Var);
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (int i3 = 0; i3 < vgaVar.a; i3++) {
            ev4VarBuilder.d(new jb2(i2, vgaVar, i3, qb2Var, iArr[i3], this.a, gb2Var));
        }
        return ev4VarBuilder.b();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) ? pz.M((Context) this.b, (Intent) this.c, this.a).continueWith(new sx(1), new m53(21)) : task;
    }
}
