package defpackage;

import android.graphics.Typeface;
import com.crazymaple.common.base.AppConfig;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class xw0 {
    public static final /* synthetic */ int a = 0;

    static {
        ci8 ci8Var = ci8.e;
        AppConfig appConfig = AppConfig.INSTANCE;
        Typeface mBoldTypeface = appConfig.getMBoldTypeface();
        if (mBoldTypeface != null) {
            ci8Var.b.put("NotoSans-Bold", mBoldTypeface);
        } else {
            ci8Var.getClass();
        }
        LinkedHashMap linkedHashMap = ci8Var.b;
        Typeface mMediumTypeface = appConfig.getMMediumTypeface();
        if (mMediumTypeface != null) {
            linkedHashMap.put("NotoSans-Medium", mMediumTypeface);
        }
        Typeface mRegularTypeface = appConfig.getMRegularTypeface();
        if (mRegularTypeface != null) {
            linkedHashMap.put("NotoSans-Regular", mRegularTypeface);
        }
    }
}
