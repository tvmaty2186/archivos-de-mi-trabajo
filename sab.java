package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sab extends vab {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4112i;
    public final int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sab(dk8 dk8Var, Method method, int i2, int i3) {
        super(dk8Var, "mixed", method);
        this.f4112i = i3;
        switch (i3) {
            case 1:
                super(dk8Var, "number", method);
                this.j = i2;
                break;
            default:
                this.j = i2;
                break;
        }
    }

    @Override // defpackage.vab
    public final Object a(Context context, Object obj) {
        int i2 = this.f4112i;
        int iIntValue = this.j;
        switch (i2) {
            case 0:
                return obj == null ? Integer.valueOf(iIntValue) : ColorPropConverter.getColor(obj, context);
            default:
                if (obj != null) {
                    iIntValue = ((Double) obj).intValue();
                }
                return Integer.valueOf(iIntValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sab(ek8 ek8Var, Method method, int i2, int i3, int i4) {
        super(ek8Var, "mixed", method, i2);
        this.f4112i = i4;
        switch (i4) {
            case 1:
                super(ek8Var, "number", method, i2);
                this.j = i3;
                break;
            default:
                this.j = i3;
                break;
        }
    }
}
