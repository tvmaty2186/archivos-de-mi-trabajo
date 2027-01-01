package defpackage;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class kh extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, d5 d5Var) {
        holder.getClass();
        d5Var.getClass();
        try {
            TextView textView = ((v75) holder.getDataBinding()).s;
            textView.setText(d5Var.a);
            textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, textView.getPaint().getTextSize(), new int[]{Color.parseColor("#FFF5DA"), Color.parseColor("#F0BB86")}, new float[]{0.6f, 0.9f}, Shader.TileMode.CLAMP));
            textView.invalidate();
            ((v75) holder.getDataBinding()).q.getClass();
            ((v75) holder.getDataBinding()).r.setText(d5Var.b);
            ((v75) holder.getDataBinding()).r.getClass();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (d5) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (d5) obj);
    }
}
