package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import com.facebook.react.views.textinput.ReactEditText;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class th8 implements TextWatcher {
    public final /* synthetic */ ReactEditText a;

    public th8(ReactEditText reactEditText) {
        this.a = reactEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        editable.getClass();
        ReactEditText reactEditText = this.a;
        if (reactEditText.isSettingTextFromJS || (copyOnWriteArrayList = reactEditText.m) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        charSequence.getClass();
        ReactEditText reactEditText = this.a;
        if (reactEditText.isSettingTextFromJS || (copyOnWriteArrayList = reactEditText.m) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i2, i3, i4);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        charSequence.getClass();
        QwertyKeyListener qwertyKeyListener = ReactEditText.O;
        ReactEditText reactEditText = this.a;
        if (!reactEditText.isSettingTextFromJS && (copyOnWriteArrayList = reactEditText.m) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).onTextChanged(charSequence, i2, i3, i4);
            }
        }
        reactEditText.k();
        reactEditText.h();
    }
}
