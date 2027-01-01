package defpackage;

import android.text.TextUtils;
import android.view.View;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n6b extends q6a {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6b(int i2) {
        super(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28);
        this.e = i2;
        switch (i2) {
            case 1:
                super(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
                break;
            case 2:
                super(R.id.tag_state_description, CharSequence.class, 64, 30);
                break;
            case 3:
                super(R.id.tag_accessibility_heading, Boolean.class, 0, 28);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.q6a
    public final Object b(View view) {
        switch (this.e) {
            case 0:
                return Boolean.valueOf(w6b.d(view));
            case 1:
                return w6b.b(view);
            case 2:
                return y6b.b(view);
            default:
                return Boolean.valueOf(w6b.c(view));
        }
    }

    @Override // defpackage.q6a
    public final void c(View view, Object obj) {
        switch (this.e) {
            case 0:
                w6b.j(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                w6b.h(view, (CharSequence) obj);
                break;
            case 2:
                y6b.f(view, (CharSequence) obj);
                break;
            default:
                w6b.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // defpackage.q6a
    public final boolean f(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !zEquals;
    }
}
