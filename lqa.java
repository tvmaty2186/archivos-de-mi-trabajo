package defpackage;

import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lqa extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ UgcPlaylistEditFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqa(UgcPlaylistEditFragment ugcPlaylistEditFragment, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_ugc_edit_header);
        this.a = ugcPlaylistEditFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, iqa iqaVar) {
        String str;
        holder.getClass();
        iqaVar.getClass();
        super.onBindViewHolder(holder, iqaVar);
        bf5 bf5Var = (bf5) holder.getDataBinding();
        UgcPlaylistEditFragment ugcPlaylistEditFragment = this.a;
        ugcPlaylistEditFragment.k = bf5Var;
        bf5 bf5Var2 = (bf5) holder.getDataBinding();
        final int i2 = 0;
        if (!ugcPlaylistEditFragment.A() || (str = ugcPlaylistEditFragment.w().j) == null || StringsKt.V(str)) {
            TextView textView = bf5Var2.z;
            textView.getClass();
            textView.setVisibility(8);
        } else {
            TextView textView2 = bf5Var2.z;
            textView2.getClass();
            textView2.setVisibility(0);
            bf5Var2.z.setText(ugcPlaylistEditFragment.w().j);
        }
        EditText editText = bf5Var2.v;
        ImageView imageView = bf5Var2.w;
        TextView textView3 = bf5Var2.y;
        editText.getClass();
        editText.setHorizontallyScrolling(false);
        editText.setMaxLines(Integer.MAX_VALUE);
        final int i3 = 1;
        final int i4 = 2;
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: fqa
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i5, int i6, Spanned spanned, int i7, int i8) {
                switch (i2) {
                    case 0:
                        charSequence.getClass();
                        if (StringsKt.N(charSequence, '\n')) {
                            return d.u(charSequence.toString(), "\n", " ", false);
                        }
                        return null;
                    case 1:
                        int length = 48 - (spanned.length() - (i8 - i7));
                        if (length >= i6 - i5) {
                            return null;
                        }
                        if (length <= 0) {
                            rea.g(R.string.ugc_title_max_toast);
                            return "";
                        }
                        rea.g(R.string.ugc_title_max_toast);
                        return charSequence.subSequence(i5, length + i5);
                    default:
                        int length2 = 260 - (spanned.length() - (i8 - i7));
                        if (length2 >= i6 - i5) {
                            return null;
                        }
                        if (length2 <= 0) {
                            rea.g(R.string.ugc_desc_max_toast);
                            return "";
                        }
                        rea.g(R.string.ugc_desc_max_toast);
                        return charSequence.subSequence(i5, length2 + i5);
                }
            }
        }, new InputFilter() { // from class: fqa
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i5, int i6, Spanned spanned, int i7, int i8) {
                switch (i3) {
                    case 0:
                        charSequence.getClass();
                        if (StringsKt.N(charSequence, '\n')) {
                            return d.u(charSequence.toString(), "\n", " ", false);
                        }
                        return null;
                    case 1:
                        int length = 48 - (spanned.length() - (i8 - i7));
                        if (length >= i6 - i5) {
                            return null;
                        }
                        if (length <= 0) {
                            rea.g(R.string.ugc_title_max_toast);
                            return "";
                        }
                        rea.g(R.string.ugc_title_max_toast);
                        return charSequence.subSequence(i5, length + i5);
                    default:
                        int length2 = 260 - (spanned.length() - (i8 - i7));
                        if (length2 >= i6 - i5) {
                            return null;
                        }
                        if (length2 <= 0) {
                            rea.g(R.string.ugc_desc_max_toast);
                            return "";
                        }
                        rea.g(R.string.ugc_desc_max_toast);
                        return charSequence.subSequence(i5, length2 + i5);
                }
            }
        }});
        mqa mqaVar = ugcPlaylistEditFragment.r;
        editText.removeTextChangedListener(mqaVar);
        Editable text = editText.getText();
        if (!Intrinsics.b(text != null ? text.toString() : null, ugcPlaylistEditFragment.w().m)) {
            editText.setText(ugcPlaylistEditFragment.w().m);
        }
        textView3.setText(String.valueOf(48 - ugcPlaylistEditFragment.w().m.length()));
        editText.addTextChangedListener(mqaVar);
        editText.setOnFocusChangeListener(new s63(i4, bf5Var2, ugcPlaylistEditFragment));
        textView3.setVisibility(8);
        imageView.getClass();
        imageView.setVisibility(8);
        int i5 = 6;
        goa.n(new pr9(editText, 6), imageView);
        EditText editText2 = bf5Var2.u;
        editText2.getClass();
        editText2.setFilters(new InputFilter[]{new InputFilter() { // from class: fqa
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
                switch (i4) {
                    case 0:
                        charSequence.getClass();
                        if (StringsKt.N(charSequence, '\n')) {
                            return d.u(charSequence.toString(), "\n", " ", false);
                        }
                        return null;
                    case 1:
                        int length = 48 - (spanned.length() - (i9 - i8));
                        if (length >= i7 - i6) {
                            return null;
                        }
                        if (length <= 0) {
                            rea.g(R.string.ugc_title_max_toast);
                            return "";
                        }
                        rea.g(R.string.ugc_title_max_toast);
                        return charSequence.subSequence(i6, length + i6);
                    default:
                        int length2 = 260 - (spanned.length() - (i9 - i8));
                        if (length2 >= i7 - i6) {
                            return null;
                        }
                        if (length2 <= 0) {
                            rea.g(R.string.ugc_desc_max_toast);
                            return "";
                        }
                        rea.g(R.string.ugc_desc_max_toast);
                        return charSequence.subSequence(i6, length2 + i6);
                }
            }
        }});
        mqa mqaVar2 = ugcPlaylistEditFragment.s;
        editText2.removeTextChangedListener(mqaVar2);
        Editable text2 = editText2.getText();
        if (!Intrinsics.b(text2 != null ? text2.toString() : null, ugcPlaylistEditFragment.w().n)) {
            editText2.setText(ugcPlaylistEditFragment.w().n);
        }
        editText2.addTextChangedListener(mqaVar2);
        editText2.setOnFocusChangeListener(new s63(3, editText2, ugcPlaylistEditFragment));
        goa.n(new dqa(ugcPlaylistEditFragment, 5), bf5Var2.q);
        goa.n(new dqa(ugcPlaylistEditFragment, i5), bf5Var2.r);
        ugcPlaylistEditFragment.H(bf5Var2);
        ugcPlaylistEditFragment.I(bf5Var2);
        ugcPlaylistEditFragment.J(bf5Var2);
        if (ugcPlaylistEditFragment.A() || ugcPlaylistEditFragment.w().m.length() != 0 || ugcPlaylistEditFragment.w().w) {
            return;
        }
        ugcPlaylistEditFragment.w().w = true;
        bf5Var2.v.post(new iw9(13, ugcPlaylistEditFragment, bf5Var2));
    }
}
