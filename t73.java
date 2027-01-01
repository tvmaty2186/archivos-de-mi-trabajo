package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t73 extends InputConnectionWrapper {
    public final TextView a;
    public final p57 b;

    public t73(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        p57 p57Var = new p57(9);
        super(inputConnection, false);
        this.a = textView;
        this.b = p57Var;
        if (m73.k != null) {
            m73 m73VarA = m73.a();
            if (m73VarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            xj xjVar = m73VarA.e;
            xjVar.getClass();
            Bundle bundle = editorInfo.extras;
            bk6 bk6Var = (bk6) ((ve9) xjVar.c).b;
            int iA = bk6Var.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bk6Var.d).getInt(iA + bk6Var.a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return mna.u(this, editableText, i2, i3, false) || super.deleteSurroundingText(i2, i3);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return mna.u(this, editableText, i2, i3, true) || super.deleteSurroundingTextInCodePoints(i2, i3);
    }
}
