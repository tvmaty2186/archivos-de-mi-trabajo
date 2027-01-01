package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.textinput.ReactEditText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ol8 implements TextWatcher {
    public final ReactEditText a;
    public final EventDispatcher b;
    public final int c;
    public String d;

    public ol8(qba qbaVar, ReactEditText reactEditText) {
        qbaVar.getClass();
        this.a = reactEditText;
        this.b = jr0.s(qbaVar, reactEditText.getId());
        this.c = jr0.x(qbaVar);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        editable.getClass();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        charSequence.getClass();
        this.d = charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        charSequence.getClass();
        ReactEditText reactEditText = this.a;
        if (reactEditText.getDisableTextDiffing()) {
            return;
        }
        if (i4 == 0 && i3 == 0) {
            return;
        }
        String strSubstring = charSequence.toString().substring(i2, i2 + i4);
        String str = this.d;
        if (str == null) {
            j2b.h("Required value was null.");
            return;
        }
        String strSubstring2 = str.substring(i2, i2 + i3);
        if (i4 == i3 && strSubstring.equals(strSubstring2)) {
            return;
        }
        pv9 stateWrapper = reactEditText.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            int i5 = reactEditText.nativeEventCount + 1;
            reactEditText.nativeEventCount = i5;
            writableNativeMap.putInt("mostRecentEventCount", i5);
            writableNativeMap.putInt("opaqueCacheId", reactEditText.getId());
            stateWrapper.updateState(writableNativeMap);
        }
        EventDispatcher eventDispatcher = this.b;
        if (eventDispatcher != null) {
            int id = reactEditText.getId();
            String string = charSequence.toString();
            int i6 = reactEditText.nativeEventCount + 1;
            reactEditText.nativeEventCount = i6;
            eventDispatcher.d(new gl8(this.c, id, string, i6));
        }
    }
}
