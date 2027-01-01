package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sb extends QuickMultiTypeViewHolder2 {
    public final String a;
    public final Function1 b;

    public sb(BaseVMFragment baseVMFragment, String str, Function1 function1) {
        super(baseVMFragment, 0, R.layout.item_actor_ranking);
        this.a = str;
        this.b = function1;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0135  */
    /* JADX WARN: Code duplicated, block: B:36:0x0139  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145  */
    /* JADX WARN: Code duplicated, block: B:40:0x0149  */
    /* JADX WARN: Code duplicated, block: B:43:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x015e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0162  */
    /* JADX WARN: Code duplicated, block: B:47:0x0166  */
    /* JADX WARN: Code duplicated, block: B:48:0x016a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0173  */
    /* JADX WARN: Code duplicated, block: B:57:0x018d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallActorRankBean hallActorRankBean) {
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        holder.getClass();
        hallActorRankBean.getClass();
        super.onBindViewHolder(holder, hallActorRankBean);
        this.b.invoke(hallActorRankBean.getActor_id());
        y55 y55Var = (y55) holder.getDataBinding();
        Context context = y55Var.d.getContext();
        int rank = hallActorRankBean.getRank();
        Integer numValueOf = Integer.valueOf(rank);
        if (rank <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : getPosition(holder) + 1;
        TextView textView = y55Var.t;
        String actor_name = hallActorRankBean.getActor_name();
        if (actor_name == null) {
            actor_name = "";
        }
        textView.setText(actor_name);
        y55Var.x.setText(context.getString(R.string.d_series, String.valueOf(hallActorRankBean.getBook_num())));
        y55Var.u.setText(mq5.R(hallActorRankBean.getFans_num()) + " " + context.getString(R.string.actor_profile_header_followers_count));
        y55Var.v.setText(mq5.R(hallActorRankBean.getHeat_value()));
        AppCompatTextView appCompatTextView = y55Var.w;
        appCompatTextView.getClass();
        String strValueOf = String.valueOf(iIntValue);
        float dimension = appCompatTextView.getResources().getDimension(strValueOf.length() == 1 ? R.dimen.rs_number_title1_bold_text_size : R.dimen.rs_number_title3_bold_text_size);
        if (strValueOf.length() > 2) {
            int iApplyDimension = (int) TypedValue.applyDimension(2, 8.0f, appCompatTextView.getResources().getDisplayMetrics());
            if (iApplyDimension < 1) {
                iApplyDimension = 1;
            }
            r34.H(appCompatTextView, iApplyDimension, (int) dimension);
        } else {
            r34.I(appCompatTextView, 0);
            appCompatTextView.setTextSize(0, dimension);
        }
        if (iIntValue == 1) {
            iArr = new int[]{Color.parseColor("#FFE1B8"), Color.parseColor("#DBA254")};
        } else {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    iArr2 = null;
                } else {
                    iArr = new int[]{Color.parseColor("#FFC6B8"), Color.parseColor("#DB6D54")};
                }
                appCompatTextView.setText(strValueOf);
                appCompatTextView.getPaint().setShader(null);
                appCompatTextView.getPaint().setAlpha(255);
                Context context2 = appCompatTextView.getContext();
                if (iArr2 == null) {
                    i2 = R.color.rs_texticon_default_quaternary;
                } else {
                    i2 = R.color.rs_texticon_default_emphasis;
                }
                appCompatTextView.setTextColor(pq1.getColor(context2, i2));
                if (iArr2 == null) {
                    appCompatTextView.invalidate();
                } else {
                    appCompatTextView.post(new rb(appCompatTextView, strValueOf, iIntValue, iArr2, 0));
                }
                ImageView imageView = y55Var.s;
                imageView.getClass();
                if (iIntValue != 1) {
                    i3 = R.drawable.icon_ranking_fire_gold_12;
                } else if (iIntValue != 2) {
                    i3 = R.drawable.icon_ranking_fire_silver_12;
                } else if (iIntValue != 3) {
                    i3 = R.drawable.ic_rs_texticon_emphasis_default_fire_16;
                } else {
                    i3 = R.drawable.icon_ranking_fire_bronze_12;
                }
                nu4.c(imageView, (1 <= iIntValue || iIntValue >= 4) ? pq1.getColorStateList(imageView.getContext(), R.color.rs_texticon_default_primary) : null);
                imageView.setImageResource(i3);
                ImageView imageView2 = y55Var.r;
                String actor_name2 = hallActorRankBean.getActor_name();
                imageView2.setContentDescription(actor_name2 != null ? actor_name2 : "");
                f6c.A(y55Var.r, hallActorRankBean.getActor_pic(), Integer.valueOf(R.drawable.icon_default_head), null, null, new Pair(Integer.valueOf(goa.e(64.0f)), Integer.valueOf(goa.e(64.0f))), false, Integer.valueOf(goa.e(64.0f)), 6040);
                goa.n(new qb(hallActorRankBean, this, iIntValue, context, 0), y55Var.d);
            }
            iArr = new int[]{Color.parseColor("#D9D9D9"), Color.parseColor("#A4A4A4")};
        }
        iArr2 = iArr;
        appCompatTextView.setText(strValueOf);
        appCompatTextView.getPaint().setShader(null);
        appCompatTextView.getPaint().setAlpha(255);
        Context context3 = appCompatTextView.getContext();
        if (iArr2 == null) {
            i2 = R.color.rs_texticon_default_quaternary;
        } else {
            i2 = R.color.rs_texticon_default_emphasis;
        }
        appCompatTextView.setTextColor(pq1.getColor(context3, i2));
        if (iArr2 == null) {
            appCompatTextView.invalidate();
        } else {
            appCompatTextView.post(new rb(appCompatTextView, strValueOf, iIntValue, iArr2, 0));
        }
        ImageView imageView3 = y55Var.s;
        imageView3.getClass();
        if (iIntValue != 1) {
            i3 = R.drawable.icon_ranking_fire_gold_12;
        } else if (iIntValue != 2) {
            i3 = R.drawable.icon_ranking_fire_silver_12;
        } else if (iIntValue != 3) {
            i3 = R.drawable.ic_rs_texticon_emphasis_default_fire_16;
        } else {
            i3 = R.drawable.icon_ranking_fire_bronze_12;
        }
        nu4.c(imageView3, (1 <= iIntValue || iIntValue >= 4) ? pq1.getColorStateList(imageView3.getContext(), R.color.rs_texticon_default_primary) : null);
        imageView3.setImageResource(i3);
        ImageView imageView4 = y55Var.r;
        String actor_name3 = hallActorRankBean.getActor_name();
        imageView4.setContentDescription(actor_name3 != null ? actor_name3 : "");
        f6c.A(y55Var.r, hallActorRankBean.getActor_pic(), Integer.valueOf(R.drawable.icon_default_head), null, null, new Pair(Integer.valueOf(goa.e(64.0f)), Integer.valueOf(goa.e(64.0f))), false, Integer.valueOf(goa.e(64.0f)), 6040);
        goa.n(new qb(hallActorRankBean, this, iIntValue, context, 0), y55Var.d);
    }
}
