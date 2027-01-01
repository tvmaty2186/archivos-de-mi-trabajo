package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import defpackage.av8;
import defpackage.bm6;
import defpackage.j28;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final bm6 a(final AndroidViewHolder androidViewHolder) {
        j28 j28Var = new j28();
        j28Var.a = new Function1<MotionEvent, Boolean>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull MotionEvent motionEvent) {
                boolean zDispatchTouchEvent;
                motionEvent.getClass();
                int actionMasked = motionEvent.getActionMasked();
                AndroidViewHolder androidViewHolder2 = androidViewHolder;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = androidViewHolder2.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = androidViewHolder2.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
            }
        };
        av8 av8Var = new av8();
        av8 av8Var2 = j28Var.b;
        if (av8Var2 != null) {
            av8Var2.a = null;
        }
        j28Var.b = av8Var;
        av8Var.a = j28Var;
        androidViewHolder.setOnRequestDisallowInterceptTouchEvent$ui_release(av8Var);
        return j28Var;
    }
}
