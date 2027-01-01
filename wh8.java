package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnectionWrapper;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.textinput.ReactEditText;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wh8 extends InputConnectionWrapper {
    public final ReactEditText a;
    public final EventDispatcher b;
    public boolean c;
    public String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh8(t73 t73Var, ReactContext reactContext, ReactEditText reactEditText, EventDispatcher eventDispatcher) {
        super(t73Var, false);
        eventDispatcher.getClass();
        this.a = reactEditText;
        this.b = eventDispatcher;
    }

    public final void a(String str) {
        if (Intrinsics.b(str, "\n")) {
            str = "Enter";
        }
        ReactEditText reactEditText = this.a;
        this.b.d(new il8(jr0.y(reactEditText), reactEditText.getId(), str));
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.c = true;
        return super.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i2) {
        charSequence.getClass();
        String string = charSequence.toString();
        if (string.length() <= 2) {
            if (string.length() == 0) {
                string = "Backspace";
            }
            if (this.c) {
                this.d = string;
            } else {
                a(string);
            }
        }
        return super.commitText(charSequence, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        a("Backspace");
        return super.deleteSurroundingText(i2, i3);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        this.c = false;
        String str = this.d;
        if (str != null) {
            a(str);
            this.d = null;
        }
        return super.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        if (keyEvent.getAction() == 0) {
            int unicodeChar = keyEvent.getUnicodeChar();
            boolean z = false;
            if (48 <= unicodeChar && unicodeChar < 58) {
                z = true;
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 66) {
                a("Enter");
            } else if (keyCode == 67) {
                a("Backspace");
            } else if (z) {
                a(String.valueOf(keyEvent.getNumber()));
            }
        }
        return super.sendKeyEvent(keyEvent);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i2) {
        String strValueOf;
        charSequence.getClass();
        ReactEditText reactEditText = this.a;
        int selectionStart = reactEditText.getSelectionStart();
        int selectionEnd = reactEditText.getSelectionEnd();
        boolean composingText = super.setComposingText(charSequence, i2);
        int selectionStart2 = reactEditText.getSelectionStart();
        boolean z = selectionStart == selectionEnd;
        boolean z2 = selectionStart2 == selectionStart;
        if (selectionStart2 < selectionStart || selectionStart2 <= 0 || (!z && z2)) {
            strValueOf = "Backspace";
        } else {
            Editable text = reactEditText.getText();
            strValueOf = String.valueOf(text != null ? Character.valueOf(text.charAt(selectionStart2 - 1)) : null);
        }
        if (this.c) {
            this.d = strValueOf;
            return composingText;
        }
        a(strValueOf);
        return composingText;
    }
}
