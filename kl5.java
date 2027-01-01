package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kl5 {
    public int a = -1;
    public int b = -1;
    public String c = null;
    public HashMap d;

    public static float e(Number number) {
        return number instanceof Float ? ((Float) number).floatValue() : Float.parseFloat(number.toString());
    }

    public abstract kl5 a();

    public abstract void b(HashSet hashSet);

    public abstract void c(Context context, AttributeSet attributeSet);

    public void d(HashMap map) {
    }
}
