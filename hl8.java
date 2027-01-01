package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.textinput.ReactEditText;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hl8 implements yp1, n79, ra9 {
    public final ReactEditText a;
    public final EventDispatcher b;
    public final int c;
    public int d;
    public int e;

    public hl8(ReactEditText reactEditText, int i2) {
        reactEditText.getClass();
        switch (i2) {
            case 1:
                this.a = reactEditText;
                ReactContext reactContextW = jr0.w(reactEditText);
                this.b = jr0.s(reactContextW, reactEditText.getId());
                this.c = jr0.x(reactContextW);
                break;
            case 2:
                this.a = reactEditText;
                ReactContext reactContextW2 = jr0.w(reactEditText);
                this.b = jr0.s(reactContextW2, reactEditText.getId());
                this.c = jr0.x(reactContextW2);
                break;
            default:
                this.a = reactEditText;
                ReactContext reactContextW3 = jr0.w(reactEditText);
                this.b = jr0.s(reactContextW3, reactEditText.getId());
                this.c = jr0.x(reactContextW3);
                break;
        }
    }

    public void a(int i2, int i3) {
        double d = i2;
        double d2 = i3;
        int iMin = (int) Math.min(d, d2);
        int iMax = (int) Math.max(d, d2);
        if (this.d == iMin && this.e == iMax) {
            return;
        }
        EventDispatcher eventDispatcher = this.b;
        if (eventDispatcher != null) {
            eventDispatcher.d(new ml8(this.c, this.a.getId(), iMin, iMax));
        }
        this.d = iMin;
        this.e = iMax;
    }
}
