package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g12 extends ix5 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g12(Executor executor, ah6 ah6Var, int i2) {
        super(executor, ah6Var);
        this.c = i2;
    }

    @Override // defpackage.ix5
    public final o83 d(ut4 ut4Var) {
        boolean zEquals;
        byte[] bytes;
        switch (this.c) {
            case 0:
                String string = ut4Var.b.toString();
                gf8.h(Boolean.valueOf(string.substring(0, 5).equals("data:")));
                int iIndexOf = string.indexOf(44);
                String strSubstring = string.substring(iIndexOf + 1, string.length());
                String strSubstring2 = string.substring(0, iIndexOf);
                if (strSubstring2.contains(";")) {
                    String[] strArrSplit = strSubstring2.split(";");
                    zEquals = strArrSplit[strArrSplit.length - 1].equals("base64");
                } else {
                    zEquals = false;
                }
                if (zEquals) {
                    bytes = Base64.decode(strSubstring, 0);
                } else {
                    String strDecode = Uri.decode(strSubstring);
                    strDecode.getClass();
                    bytes = strDecode.getBytes();
                }
                return c(bytes.length, new ByteArrayInputStream(bytes));
            default:
                ut4Var.getClass();
                return c((int) ut4Var.b().length(), new FileInputStream(ut4Var.b().toString()));
        }
    }

    @Override // defpackage.ix5
    public final String e() {
        switch (this.c) {
            case 0:
                return "DataFetchProducer";
            default:
                return "LocalFileFetchProducer";
        }
    }
}
