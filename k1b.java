package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import com.newleaf.app.android.victor.view.CodeBoxView;
import com.newleaf.app.android.victor.view.VerifyCodeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k1b implements TextWatcher {
    public int a;
    public final /* synthetic */ VerifyCodeView b;

    public k1b(VerifyCodeView verifyCodeView) {
        this.b = verifyCodeView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Function1<String, Unit> inputCompleteCallback;
        VerifyCodeView verifyCodeView = this.b;
        CodeBoxView codeBoxView = verifyCodeView.b;
        String string = editable != null ? editable.toString() : null;
        if (string == null) {
            string = "";
        }
        if (verifyCodeView.f && string.length() != this.a) {
            verifyCodeView.f = false;
            codeBoxView.setError(false);
        }
        codeBoxView.getClass();
        codeBoxView.t = string;
        codeBoxView.invalidate();
        this.a = string.length();
        if (string.length() == verifyCodeView.c && (inputCompleteCallback = verifyCodeView.getInputCompleteCallback()) != null) {
            inputCompleteCallback.invoke(string);
        }
        Function1<String, Unit> onInputChanged = verifyCodeView.getOnInputChanged();
        if (onInputChanged != null) {
            onInputChanged.invoke(string);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
