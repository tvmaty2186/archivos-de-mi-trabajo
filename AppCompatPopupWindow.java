package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ef8;
import defpackage.jw;
import defpackage.x38;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class AppCompatPopupWindow extends PopupWindow {
    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet, i2);
    }

    public final void a(Context context, AttributeSet attributeSet, int i2) {
        jw jwVarQ = jw.q(context, attributeSet, ef8.u, i2);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        if (typedArray.hasValue(2)) {
            x38.c(this, typedArray.getBoolean(2, false));
        }
        setBackgroundDrawable(jwVarQ.h(0));
        jwVarQ.r();
    }
}
