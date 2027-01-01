package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class mqa implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ UgcPlaylistEditFragment b;

    public /* synthetic */ mqa(UgcPlaylistEditFragment ugcPlaylistEditFragment, int i2) {
        this.a = i2;
        this.b = ugcPlaylistEditFragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        String str;
        EditText editText;
        TextView textView;
        int i2 = this.a;
        UgcPlaylistEditFragment ugcPlaylistEditFragment = this.b;
        switch (i2) {
            case 0:
                string = editable != null ? editable.toString() : null;
                str = string != null ? string : "";
                if (!str.equals(ugcPlaylistEditFragment.w().n)) {
                    ugcPlaylistEditFragment.w().n = str;
                    ugcPlaylistEditFragment.K();
                    bf5 bf5Var = ugcPlaylistEditFragment.k;
                    if (bf5Var != null && (editText = bf5Var.u) != null) {
                        editText.post(new gqa(ugcPlaylistEditFragment, 1));
                        break;
                    }
                }
                break;
            default:
                string = editable != null ? editable.toString() : null;
                str = string != null ? string : "";
                if (!str.equals(ugcPlaylistEditFragment.w().m)) {
                    ugcPlaylistEditFragment.w().m = str;
                    bf5 bf5Var2 = ugcPlaylistEditFragment.k;
                    if (bf5Var2 != null && (textView = bf5Var2.y) != null) {
                        textView.setText(String.valueOf(48 - str.length()));
                    }
                    ugcPlaylistEditFragment.K();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.a;
    }

    private final void a(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void b(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void c(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void d(int i2, int i3, int i4, CharSequence charSequence) {
    }
}
