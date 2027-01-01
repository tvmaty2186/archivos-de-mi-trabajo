package defpackage;

import android.content.Context;
import com.crazymaple.apm.crash.internal.engine.NdkPlugin;
import com.crazymaple.apm.crash.internal.engine.ndk.NativeBridge;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.f;
import java.io.File;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dv2 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dv2(ev2 ev2Var, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, int i2, HallBookBean hallBookBean, f fVar) {
        this.c = ev2Var;
        this.d = baseRecyclerViewRootViewHolder;
        this.b = i2;
        this.e = hallBookBean;
        this.f = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = this.b;
        Object obj = this.f;
        Serializable serializable = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i2) {
            case 0:
                ev2 ev2Var = (ev2) obj3;
                HallBookBean hallBookBean = (HallBookBean) serializable;
                f fVar = (f) obj;
                try {
                    Context context = ((BaseRecyclerViewRootViewHolder) obj2).itemView.getContext();
                    context.getClass();
                    MultiTypeAdapter adapter = fVar.getAdapter();
                    ev2.a(ev2Var, context, i3, hallBookBean, adapter instanceof ho2 ? (ho2) adapter : null);
                    break;
                } catch (Exception e) {
                    yz0.p("DiscoverWatchHistoryViewHolderV2  itemClickAction Exception=", e);
                }
                return Unit.a;
            default:
                return NdkPlugin.start$lambda$0((NativeBridge) obj3, (File) obj2, (File) serializable, (String) obj, i3);
        }
    }

    public /* synthetic */ dv2(NativeBridge nativeBridge, File file, File file2, String str, int i2) {
        this.c = nativeBridge;
        this.d = file;
        this.e = file2;
        this.f = str;
        this.b = i2;
    }
}
