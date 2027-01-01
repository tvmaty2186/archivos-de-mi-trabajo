package defpackage;

import android.text.TextUtils;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nu3 implements x73 {
    public static final nu3 c;
    public static final nu3 d;
    public final /* synthetic */ int a;
    public final String b;

    static {
        int i2 = 0;
        c = new nu3("FLAT", i2);
        d = new nu3("HALF_OPENED", i2);
    }

    public nu3() {
        this.a = 1;
        Logger logger = cq1.c;
        this.b = "opencensus-trace-span-key";
    }

    @Override // defpackage.x73
    public boolean a(CharSequence charSequence, int i2, int i3, bna bnaVar) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.b)) {
            return true;
        }
        bnaVar.c = (bnaVar.c & 3) | 4;
        return false;
    }

    public String toString() {
        int i2 = this.a;
        String str = this.b;
        switch (i2) {
            case 0:
            case 1:
                return str;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ nu3(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // defpackage.x73
    public Object getResult() {
        return this;
    }
}
