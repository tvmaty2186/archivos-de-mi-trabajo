package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.legacy.widget.Space;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gua(ds5 ds5Var, String str, String str2, String str3, String str4, Function0 function0) {
        super(ds5Var, 4, R.layout.item_layout_balance_v2);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ac0 ac0Var) {
        holder.getClass();
        ac0Var.getClass();
        B dataBinding = holder.getDataBinding();
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        ba5 ba5Var = (ba5) dataBinding;
        try {
            AppCompatTextView appCompatTextView = ba5Var.z;
            TextView textView = ba5Var.w;
            Space space = ba5Var.t;
            Space space2 = ba5Var.u;
            TextView textView2 = ba5Var.B;
            ImageView imageView = ba5Var.q;
            TextView textView3 = ba5Var.C;
            ImageView imageView2 = ba5Var.r;
            ImageView imageView3 = ba5Var.s;
            ObliqueLineTextView obliqueLineTextView = ba5Var.E;
            TextView textView4 = ba5Var.v;
            TextView textView5 = ba5Var.A;
            TextView textView6 = ba5Var.D;
            int i2 = ac0Var.a;
            appCompatTextView.setText(String.valueOf(i2));
            Integer num = ac0Var.b;
            int iIntValue = num != null ? num.intValue() : 0;
            String str4 = this.a;
            if (str4 == null || str4.length() <= 0 || iIntValue <= 0 || iIntValue <= i2) {
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(8);
            } else {
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(0);
                obliqueLineTextView.setText(String.valueOf(iIntValue));
            }
            if (str.length() > 0) {
                ba5Var.y.setText(str);
            }
            if (str2.length() > 0) {
                ba5Var.x.setText(str2);
            }
            if (ac0Var.c == 3) {
                textView.setText(String.valueOf(xxa.a.j()));
                imageView3.getClass();
                imageView3.setVisibility(8);
                imageView2.getClass();
                imageView2.setVisibility(8);
                textView3.getClass();
                textView3.setVisibility(8);
                textView5.getClass();
                textView5.setVisibility(8);
                imageView.getClass();
                imageView.setVisibility(8);
                textView4.getClass();
                textView4.setVisibility(8);
                String strO = ji1.o(R.string.comics_only_unlocked_with_coins);
                strO.getClass();
                textView2.setText(qy9.a(str3, strO));
                space2.getClass();
                u8b.a(space2, -1, Integer.valueOf(z69.a(10.0f)));
                space.getClass();
                u8b.a(space, -1, Integer.valueOf(z69.a(10.0f)));
                Function0 function0 = this.e;
                String str5 = function0 != null ? (String) function0.invoke() : null;
                if (str4 != null && str4.length() > 0 && iIntValue > i2) {
                    textView6.getClass();
                    textView6.setVisibility(0);
                    textView6.setText(str4);
                    textView6.setTextColor(pq1.getColor(textView6.getContext(), R.color.texticon_yellow_normal));
                    return;
                }
                if (str5 == null || str5.length() <= 0) {
                    textView6.getClass();
                    textView6.setVisibility(8);
                    return;
                } else {
                    textView6.getClass();
                    textView6.setVisibility(0);
                    textView6.setText(str5);
                    textView6.setTextColor(pq1.getColor(textView6.getContext(), R.color.texticon_tertiary));
                    return;
                }
            }
            if (str4 == null || str4.length() <= 0 || iIntValue <= i2) {
                textView6.getClass();
                textView6.setVisibility(8);
            } else {
                textView6.getClass();
                textView6.setVisibility(0);
                textView6.setText(str4);
                textView6.setTextColor(pq1.getColor(textView6.getContext(), R.color.texticon_yellow_normal));
            }
            l lVar = xxa.a;
            if (!lVar.n0()) {
                textView.setText(String.valueOf(lVar.y()));
                imageView3.getClass();
                imageView3.setVisibility(8);
                imageView2.getClass();
                imageView2.setVisibility(8);
                textView3.getClass();
                textView3.setVisibility(8);
                textView5.getClass();
                textView5.setVisibility(8);
                imageView.getClass();
                imageView.setVisibility(8);
                textView4.getClass();
                textView4.setVisibility(8);
                textView2.getClass();
                textView2.setVisibility(8);
                space2.getClass();
                u8b.a(space2, -1, Integer.valueOf(z69.a(14.5f)));
                space.getClass();
                u8b.a(space, -1, Integer.valueOf(z69.a(14.5f)));
                return;
            }
            textView.setText(String.valueOf(lVar.j()));
            imageView3.getClass();
            imageView3.setVisibility(0);
            imageView2.getClass();
            imageView2.setVisibility(0);
            textView3.getClass();
            textView3.setVisibility(0);
            textView5.getClass();
            textView5.setVisibility(0);
            imageView.getClass();
            imageView.setVisibility(0);
            textView4.getClass();
            textView4.setVisibility(0);
            textView2.setText(ji1.p(R.string.d_coin, Integer.valueOf(lVar.k())));
            textView5.setText(ji1.p(R.string.d_bonus_v2, Integer.valueOf(lVar.h())));
            textView4.setText(String.valueOf(lVar.g()));
            space2.getClass();
            u8b.a(space2, -1, Integer.valueOf(z69.a(10.0f)));
            space.getClass();
            u8b.a(space, -1, Integer.valueOf(z69.a(10.0f)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
