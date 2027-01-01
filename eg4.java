package defpackage;

import com.crazymaple.reelshort.novel.read.activity.c;
import com.facebook.react.bridge.Callback;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.f;
import com.newleaf.app.android.victor.hall.discover.viewmodel.g;
import com.newleaf.app.android.victor.net.exception.ErrException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class eg4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;

    public /* synthetic */ eg4(int i2, c cVar, String str, String str2, String str3) {
        this.a = 2;
        this.d = i2;
        this.f = cVar;
        this.b = str;
        this.e = str2;
        this.c = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String book_pic;
        BookMarkInfo book_mark;
        BookMarkInfo book_mark2;
        int type = 0;
        switch (this.a) {
            case 0:
                f fVar = (f) this.f;
                String str = this.b;
                HallBookBean hallBookBean = (HallBookBean) this.c;
                int i2 = this.d;
                String str2 = this.e;
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = Integer.valueOf(fVar.a + 1);
                pd8Var.b = str;
                if (hallBookBean != null && (book_mark = hallBookBean.getBook_mark()) != null) {
                    type = book_mark.getType();
                }
                pd8Var.c = Integer.valueOf(type);
                pd8Var.d = Integer.valueOf(fVar.c);
                pd8Var.e = Integer.valueOf(fVar.d + 1);
                pd8Var.g = Integer.valueOf(fVar.l);
                pd8Var.f = Integer.valueOf(i2);
                pd8Var.f3873h = str2;
                pd8Var.l = hallBookBean != null ? hallBookBean.getReport() : null;
                book_pic = hallBookBean != null ? hallBookBean.getBook_pic() : null;
                pd8Var.n = book_pic != null ? book_pic : "";
                pd8Var.m = y02.i(hallBookBean != null ? hallBookBean.getScore() : 0L, "1:");
                pd8Var.t = 1;
                return Unit.a;
            case 1:
                g gVar = (g) this.f;
                String str3 = this.b;
                HallBookBean hallBookBean2 = (HallBookBean) this.c;
                int i3 = this.d;
                String str4 = this.e;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = Integer.valueOf(gVar.a + 1);
                pd8Var2.b = str3;
                if (hallBookBean2 != null && (book_mark2 = hallBookBean2.getBook_mark()) != null) {
                    type = book_mark2.getType();
                }
                pd8Var2.c = Integer.valueOf(type);
                pd8Var2.d = Integer.valueOf(gVar.c);
                pd8Var2.e = Integer.valueOf(gVar.d + 1);
                pd8Var2.g = Integer.valueOf(gVar.l);
                pd8Var2.f = Integer.valueOf(i3);
                pd8Var2.f3873h = str4;
                pd8Var2.l = hallBookBean2 != null ? hallBookBean2.getReport() : null;
                book_pic = hallBookBean2 != null ? hallBookBean2.getBook_pic() : null;
                pd8Var2.n = book_pic != null ? book_pic : "";
                pd8Var2.m = xxa.a.m0() ? y02.i(hallBookBean2 != null ? hallBookBean2.getScore() : 0L, "1:") : y02.i(hallBookBean2 != null ? hallBookBean2.getRead_count() : 0L, "2:");
                pd8Var2.t = 1;
                return Unit.a;
            case 2:
                int i4 = this.d;
                c cVar = (c) this.f;
                String str5 = this.b;
                String str6 = this.e;
                String str7 = (String) this.c;
                ((ErrException) obj).getClass();
                if (i4 == cVar.m0 && Intrinsics.b(str5, xxa.a.A())) {
                    c.R(cVar, str6, str7, false, false, false, null, null, null, new ta7(cVar, 3), null, 1788);
                }
                return Unit.a;
            default:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.f;
                String str8 = this.b;
                int i5 = this.d;
                String str9 = this.e;
                Callback callback = (Callback) this.c;
                ReactInstance reactInstance = (ReactInstance) obj;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                reactInstance.getClass();
                reactHostImpl.n.e(str8, "Execute");
                reactInstance.f(i5, str9);
                if (callback != null) {
                    callback.invoke(new Object[0]);
                    return Unit.a;
                }
                j2b.h("Required value was null.");
                return null;
        }
    }

    public /* synthetic */ eg4(cg4 cg4Var, String str, HallBookBean hallBookBean, int i2, String str2, int i3) {
        this.a = i3;
        this.f = cg4Var;
        this.b = str;
        this.c = hallBookBean;
        this.d = i2;
        this.e = str2;
    }

    public /* synthetic */ eg4(ReactHostImpl reactHostImpl, String str, int i2, String str2, Callback callback) {
        this.a = 3;
        this.f = reactHostImpl;
        this.b = str;
        this.d = i2;
        this.e = str2;
        this.c = callback;
    }
}
