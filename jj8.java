package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jj8 extends ClickableSpan implements al8 {
    public final int a;

    public jj8(int i2) {
        this.a = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        PreparedLayout preparedLayout;
        int i2;
        EventDispatcher eventDispatcherS;
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        PreparedLayoutTextView preparedLayoutTextView = view instanceof PreparedLayoutTextView ? (PreparedLayoutTextView) view : null;
        if (preparedLayoutTextView == null || (preparedLayout = preparedLayoutTextView.getPreparedLayout()) == null || (eventDispatcherS = jr0.s(reactContext, (i2 = preparedLayout.d[this.a]))) == null) {
            return;
        }
        eventDispatcherS.d(new h13(jr0.x(reactContext), i2, 7));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
    }
}
