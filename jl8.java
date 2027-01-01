package defpackage;

import android.text.SpannableStringBuilder;
import com.facebook.react.views.textinput.ReactEditText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jl8 {
    public final SpannableStringBuilder a;
    public final float b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final CharSequence g;

    public jl8(ReactEditText reactEditText) {
        this.a = new SpannableStringBuilder(reactEditText.getText());
        this.b = reactEditText.getTextSize();
        this.c = reactEditText.getMinLines();
        this.d = reactEditText.getMaxLines();
        this.e = reactEditText.getInputType();
        this.f = reactEditText.getBreakStrategy();
        this.g = reactEditText.getHint();
    }
}
