package defpackage;

import androidx.room.RoomDatabase;
import androidx.work.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class r48 extends aa3 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r48(RoomDatabase roomDatabase, int i2) {
        super(roomDatabase);
        this.d = i2;
    }

    @Override // defpackage.ak9
    public final String b() {
        switch (this.d) {
            case 0:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Override // defpackage.aa3
    public final void d(c3a c3aVar, Object obj) {
        switch (this.d) {
            case 0:
                p48 p48Var = (p48) obj;
                c3aVar.t(1, p48Var.a);
                c3aVar.e(2, p48Var.b.longValue());
                break;
            case 1:
                o5a o5aVar = (o5a) obj;
                c3aVar.t(1, o5aVar.a);
                c3aVar.e(2, o5aVar.a());
                c3aVar.e(3, o5aVar.c);
                break;
            case 2:
                yub yubVar = (yub) obj;
                c3aVar.t(1, yubVar.b());
                c3aVar.f(2, a.d(yubVar.a()));
                break;
            default:
                evb evbVar = (evb) obj;
                c3aVar.t(1, evbVar.a);
                c3aVar.e(2, lu0.y0(evbVar.b));
                c3aVar.t(3, evbVar.c);
                c3aVar.t(4, evbVar.d);
                c3aVar.f(5, a.d(evbVar.e));
                c3aVar.f(6, a.d(evbVar.f));
                c3aVar.e(7, evbVar.g);
                c3aVar.e(8, evbVar.f2720h);
                c3aVar.e(9, evbVar.f2721i);
                c3aVar.e(10, evbVar.k);
                c3aVar.e(11, lu0.h(evbVar.l));
                c3aVar.e(12, evbVar.m);
                c3aVar.e(13, evbVar.n);
                c3aVar.e(14, evbVar.o);
                c3aVar.e(15, evbVar.p);
                c3aVar.e(16, evbVar.q ? 1L : 0L);
                c3aVar.e(17, lu0.i0(evbVar.r));
                c3aVar.e(18, evbVar.f());
                c3aVar.e(19, evbVar.c());
                c3aVar.e(20, evbVar.d());
                c3aVar.e(21, evbVar.e());
                c3aVar.e(22, evbVar.g());
                if (evbVar.h() == null) {
                    c3aVar.g(23);
                } else {
                    c3aVar.t(23, evbVar.h());
                }
                oo1 oo1Var = evbVar.j;
                c3aVar.e(24, lu0.b0(oo1Var.f()));
                c3aVar.f(25, lu0.B(oo1Var.e()));
                c3aVar.e(26, oo1Var.i() ? 1L : 0L);
                c3aVar.e(27, oo1Var.j() ? 1L : 0L);
                c3aVar.e(28, oo1Var.h() ? 1L : 0L);
                c3aVar.e(29, oo1Var.k() ? 1L : 0L);
                c3aVar.e(30, oo1Var.b());
                c3aVar.e(31, oo1Var.a());
                c3aVar.f(32, lu0.v0(oo1Var.c()));
                break;
        }
    }
}
