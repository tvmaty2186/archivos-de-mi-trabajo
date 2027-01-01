package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class be5 extends w7b {
    public final AppCompatTextView q;
    public j89 r;
    public long s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be5(View view) {
        super(view, 0, null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) w7b.m(view, 1, null, null)[0];
        this.q = appCompatTextView;
        this.s = -1L;
        appCompatTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        long j;
        synchronized (this) {
            j = this.s;
            this.s = 0L;
        }
        j89 j89Var = this.r;
        long j2 = j & 3;
        String str = (j2 == 0 || j89Var == null) ? null : j89Var.a;
        if (j2 != 0) {
            sa2.O(this.q, str);
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.s = 2L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        if (4 != i2) {
            return false;
        }
        this.r = (j89) obj;
        synchronized (this) {
            this.s |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
