package defpackage;

import android.util.SparseIntArray;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lf5 extends kf5 {
    public static final rl7 H;
    public static final SparseIntArray I;
    public long G;

    static {
        rl7 rl7Var = new rl7(19);
        H = rl7Var;
        rl7Var.g0(0, new int[]{2}, new String[]{"include_title_transparent_background_bar"}, new int[]{R.layout.include_title_transparent_background_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.include_bottom, 1);
        sparseIntArray.put(R.id.fl_play, 3);
        sparseIntArray.put(R.id.img_bg, 4);
        sparseIntArray.put(R.id.ll_buttons, 5);
        sparseIntArray.put(R.id.ll_play, 6);
        sparseIntArray.put(R.id.ll_collect, 7);
        sparseIntArray.put(R.id.img_collect, 8);
        sparseIntArray.put(R.id.tv_collect_text, 9);
        sparseIntArray.put(R.id.tv_content_desc, 10);
        sparseIntArray.put(R.id.img_poster, 11);
        sparseIntArray.put(R.id.tv_title, 12);
        sparseIntArray.put(R.id.iv_title_arrow, 13);
        sparseIntArray.put(R.id.ll_tag, 14);
        sparseIntArray.put(R.id.tv_tag1, 15);
        sparseIntArray.put(R.id.tv_tag2, 16);
        sparseIntArray.put(R.id.load_layout, 17);
        sparseIntArray.put(R.id.load_view, 18);
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.G = 0L;
        }
        this.A.g();
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.A.j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 2L;
        }
        this.A.k();
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }

    @Override // defpackage.w7b
    public final void s(ds5 ds5Var) {
        super.s(ds5Var);
        this.A.s(ds5Var);
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
