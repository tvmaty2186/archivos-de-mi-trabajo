package defpackage;

import android.os.Bundle;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.hall.series.SeriesBookDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class sc9 implements Function0 {
    public final /* synthetic */ w a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;

    public /* synthetic */ sc9(w wVar, String str, int i2, int i3, int i4, String str2, String str3) {
        this.a = wVar;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = str2;
        this.g = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SeriesBookDialog seriesBookDialog;
        w wVar = this.a;
        wVar.getClass();
        String str = this.b;
        str.getClass();
        String str2 = this.f;
        str2.getClass();
        boolean z = wVar.J;
        String str3 = this.g;
        if (z || wVar.N()) {
            seriesBookDialog = null;
        } else {
            seriesBookDialog = new SeriesBookDialog();
            Bundle bundle = new Bundle();
            bundle.putString("_pre_page_name", str);
            bundle.putInt("shelf_id", this.c);
            bundle.putInt("shelf_id_position", this.d);
            bundle.putInt("channel_id", this.e);
            bundle.putString("second_channel_id", str2);
            bundle.putString("series_id", str3);
            seriesBookDialog.setArguments(bundle);
            seriesBookDialog.show(wVar, "SeriesBookDialog");
        }
        if (seriesBookDialog == null) {
            qc9.a.a(str3);
        }
        return Unit.a;
    }
}
