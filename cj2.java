package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.ExpandTextView;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.newleaf.app.android.victor.view.MaxHeightNestedScrollView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cj2 extends w7b {
    public static final SparseIntArray S;
    public final MaxHeightNestedScrollView A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final RecyclerView D;
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final ExpandTextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final KoLevelTagView P;
    public final FrameLayout Q;
    public long R;
    public final ConstraintLayout q;
    public final ConstraintLayout r;
    public final ImageView s;
    public final RoundImageView t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final ConstraintLayout x;
    public final LinearLayout y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.iv_coin_package_discount, 1);
        sparseIntArray.put(R.id.ll_main, 2);
        sparseIntArray.put(R.id.iv_close, 3);
        sparseIntArray.put(R.id.line1, 4);
        sparseIntArray.put(R.id.ll_scroll, 5);
        sparseIntArray.put(R.id.scroll_layout, 6);
        sparseIntArray.put(R.id.img_poster, 7);
        sparseIntArray.put(R.id.tv_book_name, 8);
        sparseIntArray.put(R.id.tv_tag, 9);
        sparseIntArray.put(R.id.tv_theme, 10);
        sparseIntArray.put(R.id.tv_book_status, 11);
        sparseIntArray.put(R.id.tv_chapter_num, 12);
        sparseIntArray.put(R.id.cl_trailer_online_state, 13);
        sparseIntArray.put(R.id.tv_trailer_coming_soon, 14);
        sparseIntArray.put(R.id.ll_play, 15);
        sparseIntArray.put(R.id.tv_play, 16);
        sparseIntArray.put(R.id.ll_trailer_reminder, 17);
        sparseIntArray.put(R.id.img_reminder, 18);
        sparseIntArray.put(R.id.tv_reminder_text, 19);
        sparseIntArray.put(R.id.ll_my_list, 20);
        sparseIntArray.put(R.id.img_collect, 21);
        sparseIntArray.put(R.id.ll_share, 22);
        sparseIntArray.put(R.id.img_share, 23);
        sparseIntArray.put(R.id.view_scroll, 24);
        sparseIntArray.put(R.id.tv_des, 25);
        sparseIntArray.put(R.id.tv_actor_text, 26);
        sparseIntArray.put(R.id.rv_actor_list, 27);
        sparseIntArray.put(R.id.view_ko_level_tag, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 29, null, S);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[13];
        ImageView imageView = (ImageView) objArrM[21];
        RoundImageView roundImageView = (RoundImageView) objArrM[7];
        ImageView imageView2 = (ImageView) objArrM[18];
        ImageView imageView3 = (ImageView) objArrM[3];
        ImageView imageView4 = (ImageView) objArrM[1];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[2];
        LinearLayout linearLayout = (LinearLayout) objArrM[20];
        LinearLayout linearLayout2 = (LinearLayout) objArrM[15];
        MaxHeightNestedScrollView maxHeightNestedScrollView = (MaxHeightNestedScrollView) objArrM[5];
        LinearLayout linearLayout3 = (LinearLayout) objArrM[22];
        LinearLayout linearLayout4 = (LinearLayout) objArrM[17];
        RecyclerView recyclerView = (RecyclerView) objArrM[27];
        LinearLayout linearLayout5 = (LinearLayout) objArrM[6];
        TextView textView = (TextView) objArrM[26];
        TextView textView2 = (TextView) objArrM[8];
        TextView textView3 = (TextView) objArrM[11];
        TextView textView4 = (TextView) objArrM[12];
        ExpandTextView expandTextView = (ExpandTextView) objArrM[25];
        TextView textView5 = (TextView) objArrM[16];
        TextView textView6 = (TextView) objArrM[19];
        TextView textView7 = (TextView) objArrM[9];
        TextView textView8 = (TextView) objArrM[10];
        TextView textView9 = (TextView) objArrM[14];
        KoLevelTagView koLevelTagView = (KoLevelTagView) objArrM[28];
        FrameLayout frameLayout = (FrameLayout) objArrM[24];
        this.q = constraintLayout;
        this.r = constraintLayout2;
        this.s = imageView;
        this.t = roundImageView;
        this.u = imageView2;
        this.v = imageView3;
        this.w = imageView4;
        this.x = constraintLayout3;
        this.y = linearLayout;
        this.z = linearLayout2;
        this.A = maxHeightNestedScrollView;
        this.B = linearLayout3;
        this.C = linearLayout4;
        this.D = recyclerView;
        this.E = linearLayout5;
        this.F = textView;
        this.G = textView2;
        this.H = textView3;
        this.I = textView4;
        this.J = expandTextView;
        this.K = textView5;
        this.L = textView6;
        this.M = textView7;
        this.N = textView8;
        this.O = textView9;
        this.P = koLevelTagView;
        this.Q = frameLayout;
        this.R = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.R = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.R != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.R = 2L;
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
        return true;
    }
}
