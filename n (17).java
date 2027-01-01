package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.bub;
import defpackage.cv9;
import defpackage.r32;
import defpackage.x39;
import defpackage.xz8;
import defpackage.yl1;
import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final cv9 a(Context context) {
        cv9 cv9Var;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                Object objU = linkedHashMap.get(context);
                if (objU == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    kotlinx.coroutines.channels.a aVarA = r32.a(-1, 6, null);
                    objU = kotlinx.coroutines.flow.e.u(new x39(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new bub(aVarA, xz8.w(Looper.getMainLooper())), aVarA, context, null)), abc.c(), new e0(Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objU);
                }
                cv9Var = (cv9) objU;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cv9Var;
    }

    public static final yl1 b(View view) {
        view.getClass();
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof yl1) {
            return (yl1) tag;
        }
        return null;
    }
}
