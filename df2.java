package defpackage;

import androidx.work.impl.WorkDatabase_Impl;
import com.moloco.sdk.acm.db.MetricsDb_Impl;
import com.moloco.sdk.acm.db.a;
import com.moloco.sdk.acm.db.c;
import com.moloco.sdk.acm.db.f;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class df2 extends aa3 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df2(WorkDatabase_Impl workDatabase_Impl, int i2) {
        super(workDatabase_Impl);
        this.d = i2;
    }

    @Override // defpackage.ak9
    public final String b() {
        switch (this.d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 2:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            case 3:
                return "INSERT OR REPLACE INTO `events` (`id`,`name`,`timestamp`,`eventType`,`data`,`tags`) VALUES (nullif(?, 0),?,?,?,?,?)";
            default:
                return "INSERT OR ABORT INTO `events` (`id`,`name`,`timestamp`,`eventType`,`data`,`tags`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }
    }

    @Override // defpackage.aa3
    public final void d(c3a c3aVar, Object obj) {
        switch (this.d) {
            case 0:
                ze2 ze2Var = (ze2) obj;
                c3aVar.t(1, ze2Var.a);
                c3aVar.t(2, ze2Var.b);
                break;
            case 1:
                wub wubVar = (wub) obj;
                c3aVar.t(1, wubVar.a);
                c3aVar.t(2, wubVar.b);
                break;
            case 2:
                kvb kvbVar = (kvb) obj;
                c3aVar.t(1, kvbVar.a);
                c3aVar.t(2, kvbVar.b);
                break;
            case 3:
                a aVar = (a) obj;
                c3aVar.e(1, aVar.a);
                String str = aVar.b;
                if (str == null) {
                    c3aVar.g(2);
                } else {
                    c3aVar.t(2, str);
                }
                c3aVar.e(3, aVar.c);
                c cVar = aVar.d;
                cVar.getClass();
                String strName = cVar.name();
                if (strName == null) {
                    c3aVar.g(4);
                } else {
                    c3aVar.t(4, strName);
                }
                Long l = aVar.e;
                if (l == null) {
                    c3aVar.g(5);
                } else {
                    c3aVar.e(5, l.longValue());
                }
                List list = aVar.f;
                list.getClass();
                c3aVar.t(6, CollectionsKt.U(list, ",", null, null, null, 62));
                break;
            default:
                a aVar2 = (a) obj;
                c3aVar.e(1, aVar2.a);
                String str2 = aVar2.b;
                if (str2 == null) {
                    c3aVar.g(2);
                } else {
                    c3aVar.t(2, str2);
                }
                c3aVar.e(3, aVar2.c);
                c cVar2 = aVar2.d;
                cVar2.getClass();
                String strName2 = cVar2.name();
                if (strName2 == null) {
                    c3aVar.g(4);
                } else {
                    c3aVar.t(4, strName2);
                }
                Long l2 = aVar2.e;
                if (l2 == null) {
                    c3aVar.g(5);
                } else {
                    c3aVar.e(5, l2.longValue());
                }
                List list2 = aVar2.f;
                list2.getClass();
                c3aVar.t(6, CollectionsKt.U(list2, ",", null, null, null, 62));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ df2(f fVar, MetricsDb_Impl metricsDb_Impl, int i2) {
        super(metricsDb_Impl);
        this.d = i2;
    }
}
