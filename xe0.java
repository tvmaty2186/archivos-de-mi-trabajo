package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.util.d;
import com.newleaf.app.android.victor.util.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class xe0 extends td0 implements qk2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TabType f4557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k67 f4558i;
    public long j;
    public long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe0(Context context) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f4557h = TabType.HOME;
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: d */
    public final long getF1983i() {
        return this.j;
    }

    @Override // defpackage.qk2
    public final void e(TabType tabType) {
        tabType.getClass();
        this.f4557h = tabType;
        show();
    }

    @Override // defpackage.qk2
    /* JADX INFO: renamed from: getCloseTime */
    public final long getJ() {
        return this.k;
    }

    @Override // defpackage.td0
    public void k() {
        dismiss();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setOnDismissListener(new y4(this, 1));
    }

    public final int p() {
        try {
            mr6 mr6Var = f.a;
            Context context = getContext();
            context.getClass();
            f.a(context);
            Context context2 = this.d;
            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
            boolean z = false;
            boolean z2 = activity != null && u8b.n(activity);
            boolean z3 = d.a().a;
            boolean z4 = z3 && d.a().c;
            if (z3 && !d.a().c) {
                z = true;
            }
            boolean zM = z69.m(os6.a.d());
            int i2 = z69.i();
            int iH = z69.h();
            int iMin = Math.min(i2, iH);
            int iMax = Math.max(i2, iH);
            if ((z4 && iMax / iMin < 1.5f) || zM) {
                int iB = f.b();
                return iB > 0 ? (int) (iB * 0.8f) : (int) (iMin * 0.8f);
            }
            if (!z || !z2) {
                return !z2 ? z69.i() : iMin;
            }
            int iB2 = f.b();
            return iB2 > 0 ? (int) (iB2 * 0.8f) : (int) (iMin * 0.8f);
        } catch (Exception e) {
            e.printStackTrace();
            return Math.min(z69.i(), z69.h());
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public void show() {
        this.j = System.currentTimeMillis();
        super.show();
    }

    public void q() {
    }
}
