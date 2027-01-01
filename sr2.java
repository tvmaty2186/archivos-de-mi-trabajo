package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.c;
import com.newleaf.app.android.victor.dialog.e;
import com.newleaf.app.android.victor.hall.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sr2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sr2(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                w7b w7bVarC = z02.c(LayoutInflater.from((Context) obj2), R.layout.popup_discover_pull_down_filter_layout, null, false);
                ((c) obj).setContentView(w7bVarC.d);
                return w7bVarC;
            case 1:
                w7b w7bVarC2 = z02.c(LayoutInflater.from((FragmentActivity) obj2), R.layout.popup_discover_pull_down_sort_layout, null, false);
                ((e) obj).setContentView(w7bVarC2.d);
                return w7bVarC2;
            case 2:
                MediaPlayer mediaPlayer = ((b) obj2).b;
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                    ((oq2) obj).invoke();
                }
                return Unit.a;
            default:
                xw5 xw5Var = (xw5) obj2;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                ((Function1) obj).invoke(Boolean.FALSE);
                return Unit.a;
        }
    }
}
