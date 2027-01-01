package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.vip.VipTipsBeanV2;
import com.newleaf.app.android.victor.vip.VipTipsReplaceEntry;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fhb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ VipMainActivityV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fhb(VipMainActivityV2 vipMainActivityV2, VipMainActivityV2 vipMainActivityV3) {
        super(vipMainActivityV2, 0, R.layout.item_layout_vip_tips_rule);
        this.a = vipMainActivityV3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipTipsBeanV2 vipTipsBeanV2) {
        holder.getClass();
        vipTipsBeanV2.getClass();
        super.onBindViewHolder(holder, vipTipsBeanV2);
        if (vipTipsBeanV2.getReplaceList().isEmpty()) {
            ((ta5) holder.getDataBinding()).q.setText(vipTipsBeanV2.getTips());
            return;
        }
        CharSequence tips = vipTipsBeanV2.getTips();
        for (VipTipsReplaceEntry vipTipsReplaceEntry : vipTipsBeanV2.getReplaceList()) {
            String replaceKey = vipTipsReplaceEntry.getReplaceKey();
            if (replaceKey == null) {
                replaceKey = "";
            }
            String replaceValue = vipTipsReplaceEntry.getReplaceValue();
            String str = replaceValue != null ? replaceValue : "";
            if (replaceKey.length() > 0) {
                int iT = StringsKt.T(tips.toString(), replaceKey, 0, false, 6);
                while (iT >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tips);
                    spannableStringBuilder.replace(iT, replaceKey.length() + iT, (CharSequence) str);
                    int length = str.length() + iT;
                    boolean zB = Intrinsics.b(vipTipsReplaceEntry.getLinkUrl(), "RESTORE");
                    VipMainActivityV2 vipMainActivityV2 = this.a;
                    SpannableString spannableStringU = zB ? w34.U(spannableStringBuilder, new IntRange(iT, length, 1), vipMainActivityV2.getColor(R.color.white), true, new ehb(0)) : w34.U(spannableStringBuilder, new IntRange(iT, length, 1), vipMainActivityV2.getColor(R.color.texticon_link), false, new vr9(16, vipTipsReplaceEntry, vipMainActivityV2));
                    SpannableString spannableString = spannableStringU;
                    iT = StringsKt.T(spannableStringU.toString(), replaceKey, length, false, 4);
                    tips = spannableString;
                }
            }
        }
        TextView textView = ((ta5) holder.getDataBinding()).q;
        gy1 gy1Var = gy1.b;
        textView.setMovementMethod(bh7.t());
        ((ta5) holder.getDataBinding()).q.setText(tips);
    }
}
