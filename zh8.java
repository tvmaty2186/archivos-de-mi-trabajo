package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zh8 {
    public static final ArrayList a = new ArrayList();
    public static final HashMap b = new HashMap();

    public static final View a(View view, String str) {
        view.getClass();
        Object tag = view.getTag(R.id.view_tag_native_id);
        if (Intrinsics.b(tag instanceof String ? (String) tag : null, str)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                View viewA = a(childAt, str);
                if (viewA != null) {
                    return viewA;
                }
            }
        }
        return null;
    }
}
