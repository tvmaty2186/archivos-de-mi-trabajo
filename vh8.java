package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.text.method.QwertyKeyListener;
import android.view.View;
import com.facebook.react.views.textinput.ReactEditText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vh8 extends ah8 {
    public final /* synthetic */ ReactEditText x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh8(ReactEditText reactEditText, boolean z, int i2) {
        super(reactEditText, i2, z);
        this.x = reactEditText;
    }

    @Override // defpackage.ah8, defpackage.r3
    public final boolean h(View view, int i2, Bundle bundle) {
        view.getClass();
        if (i2 != 16) {
            return super.h(view, i2, bundle);
        }
        ReactEditText reactEditText = this.x;
        Editable text = reactEditText.getText();
        if (text == null) {
            j2b.h("Required value was null.");
            return false;
        }
        int length = text.length();
        if (length > 0) {
            reactEditText.setSelection(length);
        }
        QwertyKeyListener qwertyKeyListener = ReactEditText.O;
        return reactEditText.i();
    }
}
