package defpackage;

import android.app.Activity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.SaveBodyPluginConfig;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.util.AttributeKey;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ls1 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ ls1(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String msg;
        switch (this.a) {
            case 0:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof ns1) {
                    return (ns1) element;
                }
                return null;
            case 1:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 2:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 3:
                return Unit.a;
            case 4:
                return Unit.a;
            case 5:
                String str = (String) obj;
                str.getClass();
                int i2 = RewardWebActivity.H;
                Activity activityD = os6.a.d();
                activityD.getClass();
                w34.A(activityD, new d0(str, 4));
                return Unit.a;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                int i3 = RewardWebActivity.H;
                Activity activityD2 = os6.a.d();
                activityD2.getClass();
                w34.A(activityD2, new d0(str2, 5));
                return Unit.a;
            case 7:
                HallBookBean hallBookBean = (HallBookBean) obj;
                hallBookBean.getClass();
                String book_id = hallBookBean.getBook_id();
                return book_id == null ? "" : book_id;
            case 8:
                ((Boolean) obj).getClass();
                HashMap map = nk2.a;
                TabType tabType = TabType.HOME;
                nk2.a(tabType).o();
                nk2.a(tabType).s();
                return Unit.a;
            case 9:
                ErrException errException = (ErrException) obj;
                if (errException != null && (msg = errException.getMsg()) != null && msg.length() != 0) {
                    rea.j(errException.getMsg());
                }
                return Unit.a;
            case 10:
                SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) obj;
                seriesCombineBookInfo.getClass();
                HallBookBean bookInfo = seriesCombineBookInfo.getBookInfo();
                String book_pic = bookInfo != null ? bookInfo.getBook_pic() : null;
                return book_pic == null ? "" : book_pic;
            case 11:
                HallBookBean hallBookBean2 = (HallBookBean) obj;
                hallBookBean2.getClass();
                String book_id2 = hallBookBean2.getBook_id();
                return book_id2 == null ? "" : book_id2;
            case 12:
                HallBookBean hallBookBean3 = (HallBookBean) obj;
                hallBookBean3.getClass();
                String book_id3 = hallBookBean3.getBook_id();
                return book_id3 == null ? "" : book_id3;
            case 13:
                HallBookBean hallBookBean4 = (HallBookBean) obj;
                hallBookBean4.getClass();
                String book_id4 = hallBookBean4.getBook_id();
                return book_id4 == null ? "" : book_id4;
            case 14:
                HallBookBean hallBookBean5 = (HallBookBean) obj;
                hallBookBean5.getClass();
                String book_id5 = hallBookBean5.getBook_id();
                return book_id5 == null ? "" : book_id5;
            case 15:
                u23 u23Var = (u23) obj;
                u23Var.getClass();
                u23Var.a(ji1.g(R.color.texticon_primary));
                return Unit.a;
            case 16:
                u23 u23Var2 = (u23) obj;
                u23Var2.getClass();
                u23Var2.a(((Number) ou2.c.getValue()).intValue());
                return Unit.a;
            case 17:
                u23 u23Var3 = (u23) obj;
                u23Var3.getClass();
                u23Var3.a(ji1.g(R.color.texticon_primary));
                return Unit.a;
            case 18:
                u23 u23Var4 = (u23) obj;
                u23Var4.getClass();
                u23Var4.a(((Number) ou2.c.getValue()).intValue());
                return Unit.a;
            case 19:
                HallBookBean hallBookBean6 = (HallBookBean) obj;
                hallBookBean6.getClass();
                String book_id6 = hallBookBean6.getBook_id();
                Lazy lazy = qy9.a;
                return book_id6 == null ? "" : book_id6;
            case 20:
                HallBookBean hallBookBean7 = (HallBookBean) obj;
                hallBookBean7.getClass();
                String book_id7 = hallBookBean7.getBook_id();
                Lazy lazy2 = qy9.a;
                return book_id7 == null ? "" : book_id7;
            case 21:
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 22:
                ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
                AttributeKey attributeKey = DoubleReceivePluginKt.a;
                clientPluginBuilder.getClass();
                ((SaveBodyPluginConfig) clientPluginBuilder.b).getClass();
                DoubleReceivePluginKt.a().warn("The SaveBodyPlugin plugin is deprecated and can be safely removed. Request bodies are now saved in memory by default for all non-streaming responses.");
                return Unit.a;
            case 23:
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 24:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 25:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 26:
                ErrException errException2 = (ErrException) obj;
                String code = errException2.getCode();
                int iHashCode = code.hashCode();
                if (iHashCode != 1445) {
                    if (iHashCode != 1448) {
                        rea.g(R.string.net_request_failed_toast);
                    } else {
                        rea.g(R.string.net_request_failed_toast);
                    }
                } else if (!code.equals("-2")) {
                    String message = errException2.getMessage();
                    if (message != null) {
                        rea.j(message);
                    }
                } else if (ji1.v()) {
                    rea.g(R.string.net_request_timeout_toast);
                } else {
                    String message2 = errException2.getMessage();
                    if (message2 != null) {
                        rea.j(message2);
                    }
                }
                return Unit.a;
            case 27:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 28:
                bxb.E((ErrException) obj);
                return Unit.a;
            default:
                ErrException errException3 = (ErrException) obj;
                bxb.E(errException3);
                c cVar = lt8.a;
                String code2 = errException3.getCode();
                String str3 = code2 == null ? "" : code2;
                String message3 = errException3.getMessage();
                c.r(cVar, str3, message3 == null ? "" : message3, "binding", null, null, 120);
                return Unit.a;
        }
    }
}
