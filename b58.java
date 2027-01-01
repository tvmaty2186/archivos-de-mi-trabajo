package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.profile.preference.PreferencesActivity;
import com.newleaf.app.android.victor.profile.preference.a;
import com.newleaf.app.android.victor.profile.preference.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b58 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PreferencesActivity b;

    public /* synthetic */ b58(PreferencesActivity preferencesActivity, int i2) {
        this.a = i2;
        this.b = preferencesActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strA;
        int i2 = this.a;
        PreferencesActivity preferencesActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = PreferencesActivity.H;
                return new xw5(preferencesActivity);
            case 1:
                int i4 = PreferencesActivity.H;
                ((c) preferencesActivity.D()).k();
                return Unit.a;
            case 2:
                int i5 = PreferencesActivity.H;
                return new ObservableListMultiTypeAdapter(((c) preferencesActivity.D()).g);
            case 3:
                int i6 = PreferencesActivity.H;
                return new f58(preferencesActivity);
            case 4:
                int i7 = PreferencesActivity.H;
                preferencesActivity.finish();
                return Unit.a;
            default:
                int i8 = PreferencesActivity.H;
                c cVar = (c) preferencesActivity.D();
                if (!cVar.m && !cVar.n && (strA = a.a(cVar.g)) != null) {
                    a.e("save_click", "choose_favorite_style", null, strA, 4);
                    cVar.m = true;
                    Boolean bool = Boolean.TRUE;
                    a.f(strA, bool, bool, hya.L(cVar), new u58(cVar, 0), new t58(cVar, 1), new t58(cVar, 2));
                }
                return Unit.a;
        }
    }
}
