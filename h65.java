package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import com.newleaf.app.android.victor.view.BookMarkView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h65 extends w7b {
    public static final SparseIntArray G;
    public final AppCompatTextView A;
    public final TextView B;
    public final TextView C;
    public final ExoTextureView D;
    public final FrameLayout E;
    public long F;
    public final BookMarkView q;
    public final FrameLayout r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final AppCompatTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.img_poster, 1);
        sparseIntArray.put(R.id.video, 2);
        sparseIntArray.put(R.id.img_fg_bottom, 3);
        sparseIntArray.put(R.id.img_fg_top, 4);
        sparseIntArray.put(R.id.ll_decorator, 5);
        sparseIntArray.put(R.id.img_title, 6);
        sparseIntArray.put(R.id.book_mark, 7);
        sparseIntArray.put(R.id.tv_tag1, 8);
        sparseIntArray.put(R.id.tv_tag2, 9);
        sparseIntArray.put(R.id.ll_banner_button, 10);
        sparseIntArray.put(R.id.fl_play_view, 11);
        sparseIntArray.put(R.id.tv_play_text, 12);
        sparseIntArray.put(R.id.ll_collect_view, 13);
        sparseIntArray.put(R.id.iv_collect_icon, 14);
        sparseIntArray.put(R.id.tv_collect_text, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h65(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 16, null, G);
        BookMarkView bookMarkView = (BookMarkView) objArrM[7];
        FrameLayout frameLayout = (FrameLayout) objArrM[11];
        ImageView imageView = (ImageView) objArrM[3];
        ImageView imageView2 = (ImageView) objArrM[4];
        ImageView imageView3 = (ImageView) objArrM[1];
        ImageView imageView4 = (ImageView) objArrM[6];
        ImageView imageView5 = (ImageView) objArrM[14];
        LinearLayout linearLayout = (LinearLayout) objArrM[10];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[13];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM[15];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM[12];
        TextView textView = (TextView) objArrM[8];
        TextView textView2 = (TextView) objArrM[9];
        ExoTextureView exoTextureView = (ExoTextureView) objArrM[2];
        this.q = bookMarkView;
        this.r = frameLayout;
        this.s = imageView;
        this.t = imageView2;
        this.u = imageView3;
        this.v = imageView4;
        this.w = imageView5;
        this.x = linearLayout;
        this.y = linearLayout2;
        this.z = appCompatTextView;
        this.A = appCompatTextView2;
        this.B = textView;
        this.C = textView2;
        this.D = exoTextureView;
        this.F = -1L;
        FrameLayout frameLayout2 = (FrameLayout) objArrM[0];
        this.E = frameLayout2;
        frameLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.F = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.F = 1L;
        }
        q();
    }

    @Override // defpackage.w7b
    public final boolean o(int i2, int i3, Object obj) {
        return false;
    }

    @Override // defpackage.w7b
    public final boolean u(int i2, Object obj) {
        return true;
    }
}
