package defpackage;

import android.media.MediaPlayer;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.hall.b;
import com.newleaf.app.android.victor.util.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ud4 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ ud4(Object obj, Object obj2, Function1 function1, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = function1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, w69] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ds5 ds5VarD;
        switch (this.a) {
            case 0:
                break;
            default:
                view.getClass();
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                if (ref$ObjectRef.element == 0 && (ds5VarD = xz8.D(frameLayout)) != null) {
                    ref$ObjectRef.element = new w69(ds5VarD, this.d);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((View) obj2).removeOnAttachStateChangeListener(this);
                b bVar = (b) obj;
                if (Intrinsics.b(bVar.c, view)) {
                    MediaPlayer mediaPlayer = bVar.b;
                    if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                        pq2 pq2Var = (pq2) this.d;
                        MediaPlayer mediaPlayer2 = bVar.b;
                        pq2Var.invoke(mediaPlayer2 != null ? Long.valueOf(mediaPlayer2.getCurrentPosition()) : null);
                    }
                    bVar.a(false);
                }
                goa.i(view);
                break;
            default:
                view.getClass();
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                w69 w69Var = (w69) ref$ObjectRef.element;
                if (w69Var != null) {
                    f.a.removeObserver(w69Var.d);
                    w69Var.a.getLifecycle().c(w69Var);
                }
                ref$ObjectRef.element = null;
                ((FrameLayout) obj).removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }
}
