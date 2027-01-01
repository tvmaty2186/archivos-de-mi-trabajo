package defpackage;

import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.backup.AdBackupBean;
import com.newleaf.app.android.victor.base.mvvm.a;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fc extends a {
    public AdReportInfo g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AdBackupBean f2754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2755i = kotlin.a.b(new db(this, 2));
    public int j;
    public boolean k;

    public final AdBackupBean j() {
        return (AdBackupBean) this.f2755i.getValue();
    }
}
