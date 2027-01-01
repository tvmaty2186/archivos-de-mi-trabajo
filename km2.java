package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class km2 extends w7b {
    public static final SparseIntArray H;
    public final CheckBox A;
    public final CheckBox B;
    public final RadioGroup C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public long G;
    public final ConstraintLayout q;
    public final EditText r;
    public final TextView s;
    public final FrameLayout t;
    public final ImageView u;
    public final ImageView v;
    public final ProgressBar w;
    public final CheckBox x;
    public final CheckBox y;
    public final CheckBox z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.iv_close, 1);
        sparseIntArray.put(R.id.tv_scoring_title, 2);
        sparseIntArray.put(R.id.tv_scoring_desc, 3);
        sparseIntArray.put(R.id.rg_scoring_group, 4);
        sparseIntArray.put(R.id.rb_scoring_level1, 5);
        sparseIntArray.put(R.id.rb_scoring_level2, 6);
        sparseIntArray.put(R.id.rb_scoring_level3, 7);
        sparseIntArray.put(R.id.rb_scoring_level4, 8);
        sparseIntArray.put(R.id.rb_scoring_level5, 9);
        sparseIntArray.put(R.id.cl_edit, 10);
        sparseIntArray.put(R.id.et_scoring_input_content, 11);
        sparseIntArray.put(R.id.et_scoring_input_num, 12);
        sparseIntArray.put(R.id.cl_send, 13);
        sparseIntArray.put(R.id.tv_scoring_send, 14);
        sparseIntArray.put(R.id.pb_loading, 15);
        sparseIntArray.put(R.id.fm_icon, 16);
        sparseIntArray.put(R.id.iv_scoring_emoji, 17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km2(View view) {
        super(view, 0, null);
        Object[] objArrM = w7b.m(view, 18, null, H);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[10];
        EditText editText = (EditText) objArrM[11];
        TextView textView = (TextView) objArrM[12];
        FrameLayout frameLayout = (FrameLayout) objArrM[16];
        ImageView imageView = (ImageView) objArrM[1];
        ImageView imageView2 = (ImageView) objArrM[17];
        ProgressBar progressBar = (ProgressBar) objArrM[15];
        CheckBox checkBox = (CheckBox) objArrM[5];
        CheckBox checkBox2 = (CheckBox) objArrM[6];
        CheckBox checkBox3 = (CheckBox) objArrM[7];
        CheckBox checkBox4 = (CheckBox) objArrM[8];
        CheckBox checkBox5 = (CheckBox) objArrM[9];
        RadioGroup radioGroup = (RadioGroup) objArrM[4];
        TextView textView2 = (TextView) objArrM[3];
        TextView textView3 = (TextView) objArrM[14];
        TextView textView4 = (TextView) objArrM[2];
        this.q = constraintLayout;
        this.r = editText;
        this.s = textView;
        this.t = frameLayout;
        this.u = imageView;
        this.v = imageView2;
        this.w = progressBar;
        this.x = checkBox;
        this.y = checkBox2;
        this.z = checkBox3;
        this.A = checkBox4;
        this.B = checkBox5;
        this.C = radioGroup;
        this.D = textView2;
        this.E = textView3;
        this.F = textView4;
        this.G = -1L;
        ((ConstraintLayout) objArrM[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        k();
    }

    @Override // defpackage.w7b
    public final void d() {
        synchronized (this) {
            this.G = 0L;
        }
    }

    @Override // defpackage.w7b
    public final boolean j() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.w7b
    public final void k() {
        synchronized (this) {
            this.G = 1L;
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
