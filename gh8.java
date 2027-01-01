package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gh8 extends ClickableSpan implements al8 {
    public final int a;
    public boolean b;
    public int c;

    public gh8(int i2) {
        this.a = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        int i2 = this.a;
        EventDispatcher eventDispatcherS = jr0.s(reactContext, i2);
        if (eventDispatcherS != null) {
            eventDispatcherS.d(new h13(jr0.x(reactContext), i2, 7));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        if (this.b) {
            textPaint.bgColor = this.c;
        }
    }
}
