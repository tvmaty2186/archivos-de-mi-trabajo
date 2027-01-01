package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.store.StoreBottomTip;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class he5 extends w7b {
    public final TextView q;
    public StoreBottomTip r;
    public long s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he5(View view) {
        super(view, 0, null);
        TextView textView = (TextView) w7b.m(view, 1, null, null)[0];
        this.q = textView;
        this.s = -1L;
        textView.setTag(null);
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
        StoreBottomTip storeBottomTip = this.r;
        long j2 = j & 3;
        String tip = (j2 == 0 || storeBottomTip == null) ? null : storeBottomTip.getTip();
        if (j2 != 0) {
            sa2.O(this.q, tip);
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
        this.r = (StoreBottomTip) obj;
        synchronized (this) {
            this.s |= 1;
        }
        notifyPropertyChanged(4);
        q();
        return true;
    }
}
