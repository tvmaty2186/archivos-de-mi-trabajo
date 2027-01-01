package defpackage;

import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.hall.foryou.manage.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pa8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ pa8(Function1 function1, c cVar) {
        this.a = 2;
        this.c = function1;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ConstraintLayout constraintLayout;
        MotionLayout motionLayout;
        ConstraintLayout constraintLayout2;
        MotionLayout motionLayout2;
        ImageView imageView;
        int i2 = this.a;
        c cVar = this.b;
        Function1 function1 = this.c;
        switch (i2) {
            case 0:
                gdb gdbVar = cVar.b;
                if (gdbVar != null && (motionLayout = gdbVar.t) != null) {
                    motionLayout.setVisibility(8);
                }
                gdb gdbVar2 = cVar.b;
                if (gdbVar2 != null && (constraintLayout = gdbVar2.s) != null) {
                    constraintLayout.setVisibility(8);
                }
                function1.invoke(Boolean.TRUE);
                break;
            case 1:
                gdb gdbVar3 = cVar.b;
                if (gdbVar3 != null && (motionLayout2 = gdbVar3.t) != null) {
                    motionLayout2.setVisibility(8);
                }
                gdb gdbVar4 = cVar.b;
                if (gdbVar4 != null && (constraintLayout2 = gdbVar4.s) != null) {
                    constraintLayout2.setVisibility(8);
                }
                function1.invoke(Boolean.TRUE);
                break;
            default:
                gdb gdbVar5 = cVar.b;
                boolean z = false;
                if (gdbVar5 != null && (imageView = gdbVar5.x) != null && imageView.getVisibility() == 0) {
                    z = true;
                }
                function1.invoke(Boolean.valueOf(z));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pa8(c cVar, Function1 function1, int i2) {
        this.a = i2;
        this.b = cVar;
        this.c = function1;
    }
}
