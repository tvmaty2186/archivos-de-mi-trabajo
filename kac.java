package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.ul;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzlu;
import com.google.android.gms.measurement.internal.zzog;
import com.google.android.gms.measurement.internal.zzop;
import com.google.android.gms.measurement.internal.zzpm;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class kac extends ugc {
    public static final String[] g = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f3468h = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f3469i = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] j = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"};
    public static final String[] k = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] l = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] m = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] n = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] o = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] p = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] q = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    public final wac e;
    public final e61 f;

    public kac(b bVar) {
        super(bVar);
        this.f = new e61(((oec) this.b).n);
        this.e = new wac(this, ((oec) this.b).a);
    }

    public static void e0(ContentValues contentValues, Object obj) {
        Preconditions.checkNotEmpty("value");
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            zg0.p("Invalid value type");
        }
    }

    public static String z0(List list) {
        return list.isEmpty() ? "" : yz0.h(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    public final List A0(String str, String str2, String str3) {
        kac kacVar;
        String string;
        Preconditions.checkNotEmpty(str);
        I();
        M();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str4 = str;
                arrayList2.add(str4);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    string = str2;
                } else {
                    string = str2;
                    try {
                        arrayList2.add(string);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e) {
                        e = e;
                        kacVar = this;
                        kacVar.zzj().g.d("(2)Error querying user properties", odc.O(str), string, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + Marker.ANY_MARKER);
                    sb.append(" and name glob ?");
                }
                cursorQuery = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string2 = cursorQuery.getString(0);
                    long j2 = cursorQuery.getLong(1);
                    kacVar = this;
                    try {
                        Object objV = kacVar.V(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objV == null) {
                            kacVar.zzj().g.d("(2)Read invalid user property value, ignoring it", odc.O(str4), string, str3);
                        } else {
                            arrayList.add(new ihc(str4, string, string2, j2, objV));
                        }
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str4 = str;
                    } catch (SQLiteException e2) {
                        e = e2;
                        kacVar.zzj().g.d("(2)Error querying user properties", odc.O(str), string, e);
                        List list2 = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list2;
                    }
                }
                zzj().g.b("Read more than the max allowed user properties, ignoring excess", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e3) {
                e = e3;
                kacVar = this;
                string = str2;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void B0(Long l2) {
        I();
        M();
        Preconditions.checkNotNull(l2);
        if (((oec) this.b).g.R(null, vbc.H0) && u0()) {
            if (x0("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l2 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                zzj().j.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                P().execSQL("UPDATE upload_queue SET retry_count = retry_count + 1 WHERE rowid = " + l2 + " AND retry_count < 2147483647");
            } catch (SQLiteException e) {
                zzj().g.b("Error incrementing retry count. error", e);
            }
        }
    }

    public final void C0(String str, ArrayList arrayList) {
        Preconditions.checkNotEmpty(str);
        M();
        I();
        SQLiteDatabase sQLiteDatabaseP = P();
        try {
            long jX0 = x0("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, ((oec) this.b).g.M(str, vbc.P)));
            if (jX0 <= iMax) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Integer num = (Integer) arrayList.get(i2);
                if (num == null) {
                    return;
                }
                arrayList2.add(Integer.toString(num.intValue()));
            }
            sQLiteDatabaseP.delete("audience_filter_values", yz0.h("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", yz0.h("(", TextUtils.join(",", arrayList2), ")"), " order by rowid desc limit -1 offset ?)"), new String[]{str, Integer.toString(iMax)});
        } catch (SQLiteException e) {
            zzj().g.c("Database error querying filters. appId", odc.O(str), e);
        }
    }

    public final void D0(String str, xec xecVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(xecVar);
        I();
        M();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("consent_state", xecVar.l());
        contentValues.put("consent_source", Integer.valueOf(xecVar.b));
        d0(contentValues);
    }

    public final long E0(String str) {
        Preconditions.checkNotEmpty(str);
        return R(0L, "select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str});
    }

    /* JADX WARN: Code duplicated, block: B:40:0x011b  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0059: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:90), block:B:14:0x0059 */
    public final zzag F0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        Cursor cursor;
        oec oecVar = (oec) this.b;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        I();
        M();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = P().query("conditional_properties", new String[]{"origin", "value", AppStateModule.APP_STATE_ACTIVE, "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objV = V(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    ghc ghcVarJ = J();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzbl> creator = zzbl.CREATOR;
                    str3 = str2;
                    try {
                        zzag zzagVar = new zzag(str, str4, new zzpm(cursorQuery.getLong(8), objV, str3, str4), cursorQuery.getLong(6), z, string2, (zzbl) ghcVarJ.T(blob, creator), j2, (zzbl) J().T(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (zzbl) J().T(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            zzj().g.c("Got multiple records for conditional property, expected one", odc.O(str), oecVar.m.g(str3));
                        }
                        cursorQuery.close();
                        return zzagVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str2;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        zzj().g.d("Error querying conditional property", odc.O(str), oecVar.m.g(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final qbc G0(String str, String str2, String str3) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        I();
        M();
        ul.zb zbVar = 0;
        try {
            try {
                cursorQuery = P().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    qbc qbcVar = new qbc(str2, str3, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        zzj().g.b("Got multiple records for event aggregates, expected one. appId", odc.O(str2));
                    }
                    cursorQuery.close();
                    return qbcVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().g.d("Error querying events. appId", odc.O(str2), ((oec) this.b).m.c(str3), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                zbVar = "current_bundle_count";
                if (zbVar != 0) {
                    zbVar.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (zbVar != 0) {
                zbVar.close();
            }
            throw th;
        }
    }

    public final vdc H0(String str) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        oec oecVar = (oec) this.b;
        b bVar = this.c;
        Preconditions.checkNotEmpty(str);
        I();
        M();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    vdc vdcVar = new vdc(bVar.l, str);
                    oec oecVar2 = vdcVar.a;
                    xec xecVarI = bVar.I(str);
                    zzjj$zza zzjj_zza = zzjj$zza.ANALYTICS_STORAGE;
                    if (xecVarI.i(zzjj_zza)) {
                        vdcVar.q(cursorQuery.getString(0));
                    }
                    boolean z = true;
                    vdcVar.C(cursorQuery.getString(1));
                    if (bVar.I(str).i(zzjj$zza.AD_STORAGE)) {
                        vdcVar.G(cursorQuery.getString(2));
                    }
                    vdcVar.Q(cursorQuery.getLong(3));
                    vdcVar.R(cursorQuery.getLong(4));
                    vdcVar.P(cursorQuery.getLong(5));
                    vdcVar.x(cursorQuery.getString(6));
                    vdcVar.u(cursorQuery.getString(7));
                    vdcVar.M(cursorQuery.getLong(8));
                    vdcVar.J(cursorQuery.getLong(9));
                    vdcVar.r(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    vdcVar.I(cursorQuery.getLong(11));
                    vdcVar.F(cursorQuery.getLong(12));
                    vdcVar.D(cursorQuery.getLong(13));
                    vdcVar.z(cursorQuery.getLong(14));
                    vdcVar.w(cursorQuery.getLong(15));
                    vdcVar.L(cursorQuery.getLong(16));
                    vdcVar.p(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    vdcVar.A(cursorQuery.getString(18));
                    vdcVar.B(cursorQuery.getLong(19));
                    vdcVar.H(cursorQuery.getLong(20));
                    vdcVar.E(cursorQuery.getString(21));
                    boolean z2 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    gec gecVar = oecVar2.j;
                    oec.e(gecVar);
                    gecVar.I();
                    vdcVar.R |= vdcVar.p != z2;
                    vdcVar.p = z2;
                    vdcVar.b(cursorQuery.getString(24));
                    vdcVar.K(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        vdcVar.c(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    if (bVar.I(str).i(zzjj_zza)) {
                        String string = cursorQuery.getString(28);
                        gec gecVar2 = oecVar2.j;
                        oec.e(gecVar2);
                        gecVar2.I();
                        vdcVar.R |= !Objects.equals(vdcVar.u, string);
                        vdcVar.u = string;
                    }
                    boolean z3 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                    gec gecVar3 = oecVar2.j;
                    oec.e(gecVar3);
                    gecVar3.I();
                    vdcVar.R |= vdcVar.v != z3;
                    vdcVar.v = z3;
                    vdcVar.O(cursorQuery.getLong(39));
                    String string2 = cursorQuery.getString(36);
                    gec gecVar4 = oecVar2.j;
                    oec.e(gecVar4);
                    gecVar4.I();
                    vdcVar.R |= vdcVar.D != string2;
                    vdcVar.D = string2;
                    vdcVar.T(cursorQuery.getLong(30));
                    vdcVar.S(cursorQuery.getLong(31));
                    if (zzoy.zza() && oecVar.g.R(str, vbc.P0)) {
                        int i2 = cursorQuery.getInt(32);
                        gec gecVar5 = oecVar2.j;
                        oec.e(gecVar5);
                        gecVar5.I();
                        vdcVar.R |= vdcVar.y != i2;
                        vdcVar.y = i2;
                        vdcVar.t(cursorQuery.getLong(35));
                    }
                    boolean z4 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                    gec gecVar6 = oecVar2.j;
                    oec.e(gecVar6);
                    gecVar6.I();
                    vdcVar.R |= vdcVar.z != z4;
                    vdcVar.z = z4;
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    gec gecVar7 = oecVar2.j;
                    oec.e(gecVar7);
                    gecVar7.I();
                    vdcVar.R |= !Objects.equals(vdcVar.r, boolValueOf);
                    vdcVar.r = boolValueOf;
                    vdcVar.v(cursorQuery.getInt(37));
                    vdcVar.s(cursorQuery.getInt(38));
                    String str2 = cursorQuery.isNull(40) ? "" : (String) Preconditions.checkNotNull(cursorQuery.getString(40));
                    gec gecVar8 = oecVar2.j;
                    oec.e(gecVar8);
                    gecVar8.I();
                    vdcVar.R |= vdcVar.H != str2;
                    vdcVar.H = str2;
                    if (!cursorQuery.isNull(41)) {
                        Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                        gec gecVar9 = oecVar2.j;
                        oec.e(gecVar9);
                        gecVar9.I();
                        vdcVar.R |= !Objects.equals(vdcVar.A, lValueOf);
                        vdcVar.A = lValueOf;
                    }
                    if (!cursorQuery.isNull(42)) {
                        Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                        gec gecVar10 = oecVar2.j;
                        oec.e(gecVar10);
                        gecVar10.I();
                        vdcVar.R |= !Objects.equals(vdcVar.B, lValueOf2);
                        vdcVar.B = lValueOf2;
                    }
                    byte[] blob = cursorQuery.getBlob(43);
                    gec gecVar11 = oecVar2.j;
                    oec.e(gecVar11);
                    gecVar11.I();
                    vdcVar.R |= vdcVar.I != blob;
                    vdcVar.I = blob;
                    if (oecVar.g.R(str, vbc.J0) && !cursorQuery.isNull(44)) {
                        int i3 = cursorQuery.getInt(44);
                        gec gecVar12 = oecVar2.j;
                        oec.e(gecVar12);
                        gecVar12.I();
                        boolean z5 = vdcVar.R;
                        if (vdcVar.J == i3) {
                            z = false;
                        }
                        vdcVar.R = z5 | z;
                        vdcVar.J = i3;
                    }
                    gec gecVar13 = oecVar2.j;
                    oec.e(gecVar13);
                    gecVar13.I();
                    vdcVar.R = false;
                    if (cursorQuery.moveToNext()) {
                        zzj().g.b("Got multiple records for app, expected one. appId", odc.O(str));
                    }
                    cursorQuery.close();
                    return vdcVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().g.c("Error querying app. appId", odc.O(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        th = th;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:? A[SYNTHETIC] */
    public final ihc I0(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        I();
        M();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objV = V(cursorQuery, 1);
                    if (objV == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        ihc ihcVar = new ihc(str3, cursorQuery.getString(2), str4, j2, objV);
                        if (cursorQuery.moveToNext()) {
                            zzj().g.b("Got multiple records for user property, expected one. appId", odc.O(str3));
                        }
                        cursorQuery.close();
                        return ihcVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str;
                str4 = str2;
            }
            sQLiteException = e;
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        zzj().g.d("Error querying user property. appId", odc.O(str3), ((oec) this.b).m.g(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final Map J0(String str, String str2) {
        M();
        I();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        uy uyVar = new uy(0);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = P().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        zzfw.zzb zzbVar = (zzfw.zzb) ((zzkg) ((zzfw.zzb.zza) ghc.W(zzfw.zzb.zzc(), cursorQuery.getBlob(1))).zzaj());
                        int i2 = cursorQuery.getInt(0);
                        List arrayList = (List) uyVar.get(Integer.valueOf(i2));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            uyVar.put(Integer.valueOf(i2), arrayList);
                        }
                        arrayList.add(zzbVar);
                    } catch (IOException e) {
                        zzj().g.c("Failed to merge filter. appId", odc.O(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return uyVar;
            } catch (SQLiteException e2) {
                zzj().g.c("Database error querying filters. appId", odc.O(str), e2);
                Map map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    public final Map K0(String str, String str2) {
        M();
        I();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        uy uyVar = new uy(0);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = P().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                do {
                    try {
                        zzfw.zze zzeVar = (zzfw.zze) ((zzkg) ((zzfw.zze.zza) ghc.W(zzfw.zze.zzc(), cursorQuery.getBlob(1))).zzaj());
                        int i2 = cursorQuery.getInt(0);
                        List arrayList = (List) uyVar.get(Integer.valueOf(i2));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            uyVar.put(Integer.valueOf(i2), arrayList);
                        }
                        arrayList.add(zzeVar);
                    } catch (IOException e) {
                        zzj().g.c("Failed to merge filter", odc.O(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return uyVar;
            } catch (SQLiteException e2) {
                zzj().g.c("Database error querying filters. appId", odc.O(str), e2);
                Map map2 = Collections.EMPTY_MAP;
                if (0 != 0) {
                    cursor.close();
                }
                return map2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    public final xec L0(String str) {
        Preconditions.checkNotNull(str);
        I();
        M();
        return xec.f(100, W("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final xec M0(String str) {
        Cursor cursorRawQuery;
        Preconditions.checkNotNull(str);
        I();
        M();
        Cursor cursor = null;
        xecVarF = null;
        xecVarF = null;
        xec xecVarF = null;
        try {
            cursorRawQuery = P().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str});
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        xecVarF = xec.f(cursorRawQuery.getInt(1), cursorRawQuery.getString(0));
                        cursorRawQuery.close();
                    } else {
                        zzj().o.a("No data found");
                        cursorRawQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzj().g.b("Error querying database.", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorRawQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return xecVarF == null ? xec.c : xecVarF;
    }

    public final void N0(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        I();
        M();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzj().g.d("Error deleting user property. appId", odc.O(str), ((oec) this.b).m.g(str2), e);
        }
    }

    @Override // defpackage.ugc
    public final boolean O() {
        return false;
    }

    public final fhc O0(String str) throws Throwable {
        Cursor cursorQuery;
        Preconditions.checkNotEmpty(str);
        I();
        M();
        oec oecVar = (oec) this.b;
        Cursor cursor = null;
        if (oecVar.g.R(null, vbc.H0)) {
            if (!oecVar.g.R(null, vbc.J0)) {
                try {
                    cursorQuery = P().query("upload_queue", new String[]{"rowId", MBridgeConstans.APP_ID, "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id"}, "app_id=? AND NOT ".concat(v0()), new String[]{str}, null, null, "creation_timestamp ASC", "1");
                    try {
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                cursorQuery.close();
                                return null;
                            }
                            long j2 = cursorQuery.getLong(0);
                            byte[] blob = cursorQuery.getBlob(2);
                            String string = cursorQuery.getString(3);
                            String string2 = cursorQuery.getString(4);
                            int i2 = cursorQuery.getInt(5);
                            int i3 = cursorQuery.getInt(6);
                            cursorQuery.getLong(7);
                            fhc fhcVarC0 = c0(str, j2, blob, string, string2, i2, i3, cursorQuery.getLong(8));
                            cursorQuery.close();
                            return fhcVarC0;
                        } catch (SQLiteException e) {
                            e = e;
                            zzj().g.c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            List listX = X(str, zzop.zza(zzlu.GOOGLE_SIGNAL), 1);
            if (!listX.isEmpty()) {
                return (fhc) listX.get(0);
            }
        }
        return null;
    }

    public final SQLiteDatabase P() {
        I();
        try {
            return this.e.getWritableDatabase();
        } catch (SQLiteException e) {
            zzj().j.b("Error opening database", e);
            throw e;
        }
    }

    public final boolean P0(String str, String str2) {
        return x0("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final String Q() throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseP = P();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().g.b("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r1 = sQLiteDatabaseP;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    public final void Q0(String str, String str2) {
        Preconditions.checkNotEmpty(str2);
        I();
        M();
        try {
            P().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            zzj().g.c("Error deleting snapshot. appId", odc.O(str2), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public final long R(long j2, String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e) {
                zzj().g.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final List R0(String str) {
        String str2;
        Preconditions.checkNotEmpty(str);
        I();
        M();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str3 = string2;
                    long j2 = cursorQuery.getLong(2);
                    Object objV = V(cursorQuery, 3);
                    if (objV == null) {
                        zzj().g.b("Read invalid user property value, ignoring it. appId", odc.O(str));
                        str2 = str;
                    } else {
                        str2 = str;
                        arrayList.add(new ihc(str2, str3, string, j2, objV));
                    }
                    try {
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str = str2;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            str2 = str;
        }
        zzj().g.c("Error querying user properties. appId", odc.O(str2), e);
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    public final long S(zzgf.zzk zzkVar) {
        I();
        M();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzab());
        byte[] bArrZzce = zzkVar.zzce();
        long jQ = J().Q(bArrZzce);
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, zzkVar.zzab());
        contentValues.put("metadata_fingerprint", Long.valueOf(jQ));
        contentValues.put(TtmlNode.TAG_METADATA, bArrZzce);
        try {
            P().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jQ;
        } catch (SQLiteException e) {
            zzj().g.c("Error storing raw event metadata. appId", odc.O(zzkVar.zzab()), e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:? A[SYNTHETIC] */
    public final void S0(String str) {
        qbc qbcVarG0;
        Q0("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = P().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (qbcVarG0 = G0("events", str, string)) != null) {
                        l0("events_snapshot", qbcVarG0);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return;
            } catch (SQLiteException e) {
                zzj().g.c("Error creating snapshot. appId", odc.O(str), e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        if (cursorQuery != null) {
            throw th;
        }
        cursorQuery.close();
        throw th;
    }

    public final long T(String str) {
        Preconditions.checkNotEmpty(str);
        I();
        M();
        try {
            return P().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, ((oec) this.b).g.M(str, vbc.q))))});
        } catch (SQLiteException e) {
            zzj().g.c("Error deleting over the limit events. appId", odc.O(str), e);
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec A[ADDED_TO_REGION] */
    public final void T0(String str) throws Throwable {
        boolean z;
        qbc qbcVarG0;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        qbc qbcVarG1 = G0("events", str, "_f");
        qbc qbcVarG2 = G0("events", str, "_v");
        Q0("events", str);
        boolean z2 = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = P().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                if (qbcVarG1 != null) {
                    l0("events", qbcVarG1);
                } else if (qbcVarG2 != null) {
                    l0("events", qbcVarG2);
                }
                Q0("events_snapshot", str);
                return;
            }
            boolean z3 = false;
            z = false;
            do {
                try {
                    String string = cursorQuery.getString(0);
                    if (cursorQuery.getLong(1) >= 1) {
                        if ("_f".equals(string)) {
                            z3 = true;
                        } else if ("_v".equals(string)) {
                            z = true;
                        }
                    }
                    if (string != null && (qbcVarG0 = G0("events_snapshot", str, string)) != null) {
                        l0("events", qbcVarG0);
                    }
                } catch (SQLiteException e) {
                    e = e;
                    z2 = z3;
                    try {
                        zzj().g.c("Error querying snapshot. appId", odc.O(str), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (!z2 && qbcVarG1 != null) {
                            l0("events", qbcVarG1);
                        } else if (!z && qbcVarG2 != null) {
                            l0("events", qbcVarG2);
                        }
                        Q0("events_snapshot", str);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z2 && qbcVarG1 != null) {
                            l0("events", qbcVarG1);
                        } else if (!z && qbcVarG2 != null) {
                            l0("events", qbcVarG2);
                        }
                        Q0("events_snapshot", str);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = z3;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (z2) {
                        if (!z) {
                            l0("events", qbcVarG2);
                        }
                    } else if (!z) {
                        l0("events", qbcVarG2);
                    }
                    Q0("events_snapshot", str);
                    throw th;
                }
            } while (cursorQuery.moveToNext());
            cursorQuery.close();
            if (!z3 && qbcVarG1 != null) {
                l0("events", qbcVarG1);
            } else if (!z && qbcVarG2 != null) {
                l0("events", qbcVarG2);
            }
            Q0("events_snapshot", str);
        } catch (SQLiteException e2) {
            e = e2;
            z = false;
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    public final long U(String str, zzgf.zzj zzjVar, String str2, Map map, zzlu zzluVar, Long l2) {
        int iDelete;
        I();
        M();
        Preconditions.checkNotNull(zzjVar);
        Preconditions.checkNotEmpty(str);
        oec oecVar = (oec) this.b;
        fac facVar = oecVar.g;
        fac facVar2 = oecVar.g;
        Clock clock = oecVar.n;
        if (!facVar.R(null, vbc.H0)) {
            return -1L;
        }
        I();
        M();
        if (u0()) {
            b bVar = this.c;
            long jF = bVar.f997i.g.f();
            long jElapsedRealtime = clock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jF) > ((Long) vbc.H.a(null)).longValue()) {
                bVar.f997i.g.g(jElapsedRealtime);
                I();
                M();
                if (u0() && (iDelete = P().delete("upload_queue", v0(), new String[0])) > 0) {
                    zzj().o.b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                }
                if (facVar2.R(null, vbc.J0)) {
                    Preconditions.checkNotEmpty(str);
                    I();
                    M();
                    try {
                        int iM = facVar2.M(str, vbc.w);
                        if (iM > 0) {
                            P().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iM)});
                        }
                    } catch (SQLiteException e) {
                        zzj().g.c("Error deleting over the limit queued batches. appId", odc.O(str), e);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        byte[] bArrZzce = zzjVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("measurement_batch", bArrZzce);
        contentValues.put("upload_uri", str2);
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        if (size > 0) {
            sb.append((CharSequence) arrayList.get(0));
            int i2 = 1;
            while (i2 < size) {
                sb.append((CharSequence) "\r\n");
                Object obj = arrayList.get(i2);
                i2++;
                sb.append((CharSequence) obj);
            }
        }
        contentValues.put("upload_headers", sb.toString());
        contentValues.put("upload_type", Integer.valueOf(zzluVar.zza()));
        contentValues.put("creation_timestamp", Long.valueOf(clock.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l2 != null) {
            contentValues.put("associated_row_id", l2);
        }
        try {
            long jInsert = P().insert("upload_queue", null, contentValues);
            if (jInsert == -1) {
                zzj().g.b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            }
            return jInsert;
        } catch (SQLiteException e2) {
            zzj().g.c("Error storing MeasurementBatch to upload_queue. appId", str, e2);
            return -1L;
        }
    }

    public final void U0() {
        M();
        P().beginTransaction();
    }

    public final Object V(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            zzj().g.a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            zzj().g.b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        zzj().g.a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final boolean V0(String str) {
        oec oecVar = (oec) this.b;
        if (!oecVar.g.R(null, vbc.H0)) {
            return false;
        }
        if (!oecVar.g.R(null, vbc.J0)) {
            return x0("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ".concat(v0()), new String[]{str}) != 0;
        }
        zzlu[] zzluVarArr = {zzlu.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        for (int i2 = 0; i2 <= 0; i2++) {
            arrayList.add(Integer.valueOf(zzluVarArr[0].zza()));
        }
        return x0(do3.j("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", z0(arrayList), " AND NOT ", v0()), new String[]{str}) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    public final String W(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                zzj().g.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final void W0() {
        M();
        P().endTransaction();
    }

    public final List X(String str, zzop zzopVar, int i2) {
        Cursor cursorQuery = null;
        if (!((oec) this.b).g.R(null, vbc.J0)) {
            return Collections.EMPTY_LIST;
        }
        Preconditions.checkNotEmpty(str);
        I();
        M();
        try {
            try {
                cursorQuery = P().query("upload_queue", new String[]{"rowId", MBridgeConstans.APP_ID, "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id"}, "app_id=?" + z0(zzopVar.zza) + " AND NOT " + v0(), new String[]{str}, null, null, "creation_timestamp ASC", i2 > 0 ? String.valueOf(i2) : null);
                ArrayList arrayList = new ArrayList();
                while (cursorQuery.moveToNext()) {
                    long j2 = cursorQuery.getLong(0);
                    byte[] blob = cursorQuery.getBlob(2);
                    String string = cursorQuery.getString(3);
                    String string2 = cursorQuery.getString(4);
                    int i3 = cursorQuery.getInt(5);
                    int i4 = cursorQuery.getInt(6);
                    cursorQuery.getLong(7);
                    fhc fhcVarC0 = c0(str, j2, blob, string, string2, i3, i4, cursorQuery.getLong(8));
                    if (fhcVarC0 != null) {
                        arrayList.add(fhcVarC0);
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                zzj().g.c("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    public final void X0() {
        int iDelete;
        oec oecVar = (oec) this.b;
        I();
        M();
        if (u0()) {
            b bVar = this.c;
            long jF = bVar.f997i.f.f();
            long jElapsedRealtime = oecVar.n.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jF) > ((Long) vbc.H.a(null)).longValue()) {
                bVar.f997i.f.g(jElapsedRealtime);
                I();
                M();
                if (!u0() || (iDelete = P().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(oecVar.n.currentTimeMillis()), String.valueOf(((Long) vbc.M.a(null)).longValue())})) <= 0) {
                    return;
                }
                zzj().o.b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
            }
        }
    }

    public final List Y(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        I();
        M();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + Marker.ANY_MARKER);
            sb.append(" and name glob ?");
        }
        return Z(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void Y0() {
        M();
        P().setTransactionSuccessful();
    }

    public final List Z(String str, String[] strArr) {
        I();
        M();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = P().query("conditional_properties", new String[]{MBridgeConstans.APP_ID, "origin", "name", "value", AppStateModule.APP_STATE_ACTIVE, "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objV = V(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    ghc ghcVarJ = J();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzbl> creator = zzbl.CREATOR;
                    zzbl zzblVar = (zzbl) ghcVarJ.T(blob, creator);
                    arrayList.add(new zzag(string, string2, new zzpm(cursorQuery.getLong(10), objV, string3, string2), cursorQuery.getLong(8), z, string4, zzblVar, j2, (zzbl) J().T(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzbl) J().T(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                zzj().g.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                zzj().g.b("Error querying conditional user property value", e);
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final mac a0(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Preconditions.checkNotEmpty(str);
        I();
        M();
        String[] strArr = {str};
        mac macVar = new mac();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    zzj().j.b("Not updating daily counts, app is not known. appId", odc.O(str));
                    cursorQuery.close();
                    return macVar;
                }
                if (cursorQuery.getLong(0) == j2) {
                    macVar.b = cursorQuery.getLong(1);
                    macVar.a = cursorQuery.getLong(2);
                    macVar.c = cursorQuery.getLong(3);
                    macVar.d = cursorQuery.getLong(4);
                    macVar.e = cursorQuery.getLong(5);
                    macVar.f = cursorQuery.getLong(6);
                    macVar.g = cursorQuery.getLong(7);
                }
                if (z) {
                    macVar.b += j3;
                }
                if (z2) {
                    macVar.a += j3;
                }
                if (z3) {
                    macVar.c += j3;
                }
                if (z4) {
                    macVar.d += j3;
                }
                if (z5) {
                    macVar.e += j3;
                }
                if (z6) {
                    macVar.f += j3;
                }
                if (z7) {
                    macVar.g += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(macVar.a));
                contentValues.put("daily_events_count", Long.valueOf(macVar.b));
                contentValues.put("daily_conversions_count", Long.valueOf(macVar.c));
                contentValues.put("daily_error_events_count", Long.valueOf(macVar.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(macVar.e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(macVar.f));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(macVar.g));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return macVar;
            } catch (SQLiteException e) {
                zzj().g.c("Error updating daily counts. appId", odc.O(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return macVar;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    public final mac b0(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        return a0(j2, str, 1L, false, false, z, false, z2, z3, z4);
    }

    public final fhc c0(String str, long j2, byte[] bArr, String str2, String str3, int i2, int i3, long j3) {
        zzlu zzluVar;
        if (TextUtils.isEmpty(str2)) {
            zzj().n.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            zzgf.zzj.zzb zzbVar = (zzgf.zzj.zzb) ghc.W(zzgf.zzj.zzb(), bArr);
            zzlu[] zzluVarArrValues = zzlu.values();
            int length = zzluVarArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    zzluVar = zzlu.UNKNOWN;
                    break;
                }
                zzluVar = zzluVarArrValues[i4];
                if (zzluVar.zza() == i2) {
                    break;
                }
                i4++;
            }
            if (zzluVar != zzlu.GOOGLE_SIGNAL && zzluVar != zzlu.GOOGLE_SIGNAL_PENDING && i3 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<zzgf.zzk> it = zzbVar.zzd().iterator();
                while (it.hasNext()) {
                    zzgf.zzk.zza zzaVarZzch = it.next().zzch();
                    zzaVarZzch.zzi(i3);
                    arrayList.add((zzgf.zzk) ((zzkg) zzaVarZzch.zzaj()));
                }
                zzbVar.zzb();
                zzbVar.zza(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        zzj().g.b("Invalid upload header: ", str4);
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            zzgf.zzj zzjVar = (zzgf.zzj) ((zzkg) zzbVar.zzaj());
            fhc fhcVar = new fhc();
            fhcVar.a = j2;
            fhcVar.b = zzjVar;
            fhcVar.c = str2;
            fhcVar.d = map;
            fhcVar.e = zzluVar;
            fhcVar.f = j3;
            return fhcVar;
        } catch (IOException e) {
            zzj().g.c("Failed to queued MeasurementBatch from upload_queue. appId", str, e);
            return null;
        }
    }

    public final void d0(ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            String asString = contentValues.getAsString(MBridgeConstans.APP_ID);
            if (asString == null) {
                zzj().f3793i.b("Value of the primary key is not set.", odc.O(MBridgeConstans.APP_ID));
            } else if (sQLiteDatabaseP.update("consent_settings", contentValues, "app_id = ?", new String[]{asString}) == 0 && sQLiteDatabaseP.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                zzj().g.c("Failed to insert/update table (got -1). key", odc.O("consent_settings"), odc.O(MBridgeConstans.APP_ID));
            }
        } catch (SQLiteException e) {
            zzj().g.d("Error storing into table. key", odc.O("consent_settings"), odc.O(MBridgeConstans.APP_ID), e);
        }
    }

    public final void f0(zzgf.zzk zzkVar, boolean z) {
        I();
        M();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzab());
        Preconditions.checkState(zzkVar.zzbm());
        X0();
        long jCurrentTimeMillis = ((oec) this.b).n.currentTimeMillis();
        long jZzn = zzkVar.zzn();
        zcc zccVar = vbc.M;
        if (jZzn < jCurrentTimeMillis - ((Long) zccVar.a(null)).longValue() || zzkVar.zzn() > ((Long) zccVar.a(null)).longValue() + jCurrentTimeMillis) {
            zzj().j.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", odc.O(zzkVar.zzab()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzkVar.zzn()));
        }
        try {
            byte[] bArrT0 = J().t0(zzkVar.zzce());
            zzj().o.b("Saving bundle, size", Integer.valueOf(bArrT0.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put(MBridgeConstans.APP_ID, zzkVar.zzab());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzkVar.zzn()));
            contentValues.put("data", bArrT0);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzkVar.zzbt()) {
                contentValues.put("retry_count", Integer.valueOf(zzkVar.zzg()));
            }
            try {
                if (P().insert("queue", null, contentValues) == -1) {
                    zzj().g.b("Failed to insert bundle (got -1). appId", odc.O(zzkVar.zzab()));
                }
            } catch (SQLiteException e) {
                zzj().g.c("Error storing bundle. appId", odc.O(zzkVar.zzab()), e);
            }
        } catch (IOException e2) {
            zzj().g.c("Data loss. Failed to serialize bundle. appId", odc.O(zzkVar.zzab()), e2);
        }
    }

    public final void g0(Long l2) {
        I();
        M();
        Preconditions.checkNotNull(l2);
        if (((oec) this.b).g.R(null, vbc.H0)) {
            try {
                if (P().delete("upload_queue", "rowid=?", new String[]{String.valueOf(l2)}) != 1) {
                    zzj().j.a("Deleted fewer rows from upload_queue than expected");
                }
            } catch (SQLiteException e) {
                zzj().g.b("Failed to delete a MeasurementBatch in a upload_queue table", e);
                throw e;
            }
        }
    }

    public final void h0(String str, zzog zzogVar) {
        I();
        M();
        Preconditions.checkNotNull(zzogVar);
        Preconditions.checkNotEmpty(str);
        long jCurrentTimeMillis = ((oec) this.b).n.currentTimeMillis();
        long j2 = zzogVar.zzb;
        zcc zccVar = vbc.p0;
        if (j2 < jCurrentTimeMillis - ((Long) zccVar.a(null)).longValue() || zzogVar.zzb > ((Long) zccVar.a(null)).longValue() + jCurrentTimeMillis) {
            zzj().j.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", odc.O(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzogVar.zzb));
        }
        zzj().o.a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("trigger_uri", zzogVar.zza);
        contentValues.put("source", Integer.valueOf(zzogVar.zzc));
        contentValues.put("timestamp_millis", Long.valueOf(zzogVar.zzb));
        try {
            if (P().insert("trigger_uris", null, contentValues) == -1) {
                zzj().g.b("Failed to insert trigger URI (got -1). appId", odc.O(str));
            }
        } catch (SQLiteException e) {
            zzj().g.c("Error storing trigger URI. appId", odc.O(str), e);
        }
    }

    public final void i0(String str, Long l2, long j2, zzgf.zzf zzfVar) {
        I();
        M();
        Preconditions.checkNotNull(zzfVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l2);
        byte[] bArrZzce = zzfVar.zzce();
        zzj().o.c("Saving complex main event, appId, data size", ((oec) this.b).m.c(str), Integer.valueOf(bArrZzce.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrZzce);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                zzj().g.b("Failed to insert complex main event (got -1). appId", odc.O(str));
            }
        } catch (SQLiteException e) {
            zzj().g.c("Error storing complex main event. appId", odc.O(str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[LOOP:2: B:49:0x0104->B:107:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    public final void j0(String str, Long l2, String str2, Bundle bundle) {
        String str3;
        long j2;
        ContentValues contentValues;
        Cursor cursorQuery;
        zzgf.zzk zzkVar;
        Iterator<zzgf.zzp> it;
        String str4 = str;
        Preconditions.checkNotNull(bundle);
        I();
        M();
        Cursor cursor = null;
        rac racVar = (!((oec) this.b).g.R(null, vbc.Z0) || l2 == null) ? new rac(this, str4) : new rac(this, str4, l2.longValue());
        List<nac> listA = racVar.a();
        while (!listA.isEmpty()) {
            for (nac nacVar : listA) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            cursorQuery = P().query("raw_events_metadata", new String[]{TtmlNode.TAG_METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(nacVar.b)}, null, null, "rowid", "2");
                            try {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        try {
                                            zzkVar = (zzgf.zzk) ((zzkg) ((zzgf.zzk.zza) ghc.W(zzgf.zzk.zzx(), cursorQuery.getBlob(0))).zzaj());
                                            try {
                                                if (cursorQuery.moveToNext()) {
                                                    zzj().j.b("Get multiple raw event metadata records, expected one. appId", odc.O(str4));
                                                }
                                                cursorQuery.close();
                                                cursorQuery.close();
                                            } catch (SQLiteException e) {
                                                e = e;
                                                zzj().g.c("Data loss. Error selecting raw event. appId", odc.O(str4), e);
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                            }
                                        } catch (IOException e2) {
                                            zzj().g.c("Data loss. Failed to merge raw event metadata. appId", odc.O(str4), e2);
                                            cursorQuery.close();
                                            zzkVar = null;
                                        }
                                        if (zzkVar != null) {
                                            it = zzkVar.zzau().iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (it.next().zzg().equals(str2)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        zzj().g.b("Raw event metadata record is missing. appId", odc.O(str4));
                                        cursorQuery.close();
                                    }
                                    zzkVar = null;
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    zzkVar = null;
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            cursorQuery = null;
                            zzkVar = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (zzkVar != null) {
                            it = zzkVar.zzau().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (it.next().zzg().equals(str2)) {
                                    }
                                }
                            }
                        }
                    }
                    long jUpdate = P().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j2)});
                    if (jUpdate != 1) {
                        zzj().g.c("Failed to update raw event. appId, updatedRows", odc.O(str3), Long.valueOf(jUpdate));
                    }
                } catch (SQLiteException e5) {
                    zzj().g.c("Error updating raw event. appId", odc.O(str3), e5);
                }
                ghc ghcVarJ = J();
                zzgf.zzf zzfVar = nacVar.d;
                Bundle bundle2 = new Bundle();
                for (zzgf.zzh zzhVar : zzfVar.zzh()) {
                    if (zzhVar.zzj()) {
                        bundle2.putDouble(zzhVar.zzg(), zzhVar.zza());
                    } else if (zzhVar.zzk()) {
                        bundle2.putFloat(zzhVar.zzg(), zzhVar.zzb());
                    } else if (zzhVar.zzl()) {
                        bundle2.putLong(zzhVar.zzg(), zzhVar.zzd());
                    } else if (zzhVar.zzn()) {
                        bundle2.putString(zzhVar.zzg(), zzhVar.zzh());
                    } else if (zzhVar.zzi().isEmpty()) {
                        ghcVarJ.zzj().g.b("Unexpected parameter type for parameter", zzhVar);
                    } else {
                        bundle2.putParcelableArray(zzhVar.zzg(), ghc.u0(zzhVar.zzi()));
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                zzfVar.zzg();
                if (string == null) {
                    string = "";
                }
                zzfVar.zzd();
                H().b0(bundle2, bundle);
                y62 y62Var = new y62((oec) this.b, string, str4, zzfVar.zzg(), zzfVar.zzd(), zzfVar.zzc(), bundle2);
                str3 = (String) y62Var.d;
                j2 = nacVar.a;
                long j3 = nacVar.b;
                boolean z = nacVar.c;
                I();
                M();
                Preconditions.checkNotNull(y62Var);
                Preconditions.checkNotEmpty(str3);
                byte[] bArrZzce = J().U(y62Var).zzce();
                contentValues = new ContentValues();
                contentValues.put(MBridgeConstans.APP_ID, str3);
                contentValues.put("name", (String) y62Var.e);
                contentValues.put("timestamp", Long.valueOf(y62Var.b));
                contentValues.put("metadata_fingerprint", Long.valueOf(j3));
                contentValues.put("data", bArrZzce);
                contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
                str4 = str;
            }
            listA = racVar.a();
            str4 = str;
        }
    }

    public final void k0(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        I();
        M();
        try {
            P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzj().g.d("Error deleting conditional property", odc.O(str), ((oec) this.b).m.g(str2), e);
        }
    }

    public final void l0(String str, qbc qbcVar) {
        Preconditions.checkNotNull(qbcVar);
        I();
        M();
        ContentValues contentValues = new ContentValues();
        String str2 = qbcVar.a;
        contentValues.put(MBridgeConstans.APP_ID, str2);
        contentValues.put("name", qbcVar.b);
        contentValues.put("lifetime_count", Long.valueOf(qbcVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(qbcVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(qbcVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(qbcVar.g));
        contentValues.put("last_bundled_day", qbcVar.f3950h);
        contentValues.put("last_sampled_complex_event_id", qbcVar.f3951i);
        contentValues.put("last_sampling_rate", qbcVar.j);
        contentValues.put("current_session_count", Long.valueOf(qbcVar.e));
        Boolean bool = qbcVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (P().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().g.b("Failed to insert/update event aggregates (got -1). appId", odc.O(str2));
            }
        } catch (SQLiteException e) {
            zzj().g.c("Error storing event aggregates. appId", odc.O(str2), e);
        }
    }

    public final void m0(String str, xec xecVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(xecVar);
        I();
        M();
        D0(str, M0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("storage_consent_at_bundling", xecVar.l());
        d0(contentValues);
    }

    public final void n0(List list) {
        I();
        M();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (u0()) {
            String strH = yz0.h("(", TextUtils.join(",", list), ")");
            if (x0("SELECT COUNT(1) FROM queue WHERE rowid IN " + strH + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                zzj().j.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strH + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                zzj().g.b("Error incrementing retry count. error", e);
            }
        }
    }

    public final void o0(vdc vdcVar, boolean z) {
        oec oecVar = (oec) this.b;
        Preconditions.checkNotNull(vdcVar);
        I();
        M();
        String strF = vdcVar.f();
        oec oecVar2 = vdcVar.a;
        Preconditions.checkNotNull(strF);
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, strF);
        b bVar = this.c;
        if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (bVar.I(strF).i(zzjj$zza.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", vdcVar.g());
        }
        contentValues.put("gmp_app_id", vdcVar.j());
        if (bVar.I(strF).i(zzjj$zza.AD_STORAGE)) {
            gec gecVar = oecVar2.j;
            oec.e(gecVar);
            gecVar.I();
            contentValues.put("resettable_device_id_hash", vdcVar.e);
        }
        gec gecVar2 = oecVar2.j;
        oec.e(gecVar2);
        gecVar2.I();
        contentValues.put("last_bundle_index", Long.valueOf(vdcVar.g));
        gec gecVar3 = oecVar2.j;
        oec.e(gecVar3);
        gecVar3.I();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(vdcVar.f4379h));
        gec gecVar4 = oecVar2.j;
        oec.e(gecVar4);
        gecVar4.I();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(vdcVar.f4380i));
        contentValues.put("app_version", vdcVar.h());
        gec gecVar5 = oecVar2.j;
        oec.e(gecVar5);
        gecVar5.I();
        contentValues.put("app_store", vdcVar.l);
        gec gecVar6 = oecVar2.j;
        oec.e(gecVar6);
        gecVar6.I();
        contentValues.put("gmp_version", Long.valueOf(vdcVar.m));
        gec gecVar7 = oecVar2.j;
        oec.e(gecVar7);
        gecVar7.I();
        contentValues.put("dev_cert_hash", Long.valueOf(vdcVar.n));
        gec gecVar8 = oecVar2.j;
        oec.e(gecVar8);
        gecVar8.I();
        contentValues.put("measurement_enabled", Boolean.valueOf(vdcVar.o));
        gec gecVar9 = oecVar2.j;
        gec gecVar10 = oecVar2.j;
        oec.e(gecVar9);
        gecVar9.I();
        contentValues.put("day", Long.valueOf(vdcVar.K));
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("daily_public_events_count", Long.valueOf(vdcVar.L));
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("daily_events_count", Long.valueOf(vdcVar.M));
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("daily_conversions_count", Long.valueOf(vdcVar.N));
        gec gecVar11 = oecVar2.j;
        oec.e(gecVar11);
        gecVar11.I();
        contentValues.put("config_fetched_time", Long.valueOf(vdcVar.S));
        gec gecVar12 = oecVar2.j;
        oec.e(gecVar12);
        gecVar12.I();
        contentValues.put("failed_config_fetch_time", Long.valueOf(vdcVar.T));
        contentValues.put("app_version_int", Long.valueOf(vdcVar.y()));
        contentValues.put("firebase_instance_id", vdcVar.i());
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("daily_error_events_count", Long.valueOf(vdcVar.O));
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("daily_realtime_events_count", Long.valueOf(vdcVar.P));
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("health_monitor_sample", vdcVar.Q);
        contentValues.put("android_id", (Long) 0L);
        gec gecVar13 = oecVar2.j;
        oec.e(gecVar13);
        gecVar13.I();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(vdcVar.p));
        contentValues.put("admob_app_id", vdcVar.d());
        contentValues.put("dynamite_version", Long.valueOf(vdcVar.N()));
        if (bVar.I(strF).i(zzjj$zza.ANALYTICS_STORAGE)) {
            gec gecVar14 = oecVar2.j;
            oec.e(gecVar14);
            gecVar14.I();
            contentValues.put("session_stitching_token", vdcVar.u);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(vdcVar.n()));
        gec gecVar15 = oecVar2.j;
        oec.e(gecVar15);
        gecVar15.I();
        contentValues.put("target_os_version", Long.valueOf(vdcVar.w));
        gec gecVar16 = oecVar2.j;
        oec.e(gecVar16);
        gecVar16.I();
        contentValues.put("session_stitching_token_hash", Long.valueOf(vdcVar.x));
        if (zzoy.zza() && oecVar.g.R(strF, vbc.P0)) {
            gec gecVar17 = oecVar2.j;
            oec.e(gecVar17);
            gecVar17.I();
            contentValues.put("ad_services_version", Integer.valueOf(vdcVar.y));
            gec gecVar18 = oecVar2.j;
            oec.e(gecVar18);
            gecVar18.I();
            contentValues.put("attribution_eligibility_status", Long.valueOf(vdcVar.C));
        }
        gec gecVar19 = oecVar2.j;
        oec.e(gecVar19);
        gecVar19.I();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(vdcVar.z));
        contentValues.put("npa_metadata_value", vdcVar.U());
        gec gecVar20 = oecVar2.j;
        oec.e(gecVar20);
        gecVar20.I();
        contentValues.put("bundle_delivery_index", Long.valueOf(vdcVar.G));
        contentValues.put("sgtm_preview_key", vdcVar.l());
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("dma_consent_state", Integer.valueOf(vdcVar.E));
        oec.e(gecVar10);
        gecVar10.I();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(vdcVar.F));
        contentValues.put("serialized_npa_metadata", vdcVar.k());
        if (oecVar.g.R(strF, vbc.J0)) {
            contentValues.put("client_upload_eligibility", Integer.valueOf(vdcVar.o()));
        }
        gec gecVar21 = oecVar2.j;
        oec.e(gecVar21);
        gecVar21.I();
        ArrayList arrayList = vdcVar.t;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                zzj().j.b("Safelisted events should not be an empty list. appId", strF);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (com.google.android.gms.internal.measurement.zzog.zza() && oecVar.g.R(null, vbc.E0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        gec gecVar22 = oecVar2.j;
        oec.e(gecVar22);
        gecVar22.I();
        contentValues.put("unmatched_pfo", vdcVar.A);
        gec gecVar23 = oecVar2.j;
        oec.e(gecVar23);
        gecVar23.I();
        contentValues.put("unmatched_uwa", vdcVar.B);
        gec gecVar24 = oecVar2.j;
        oec.e(gecVar24);
        gecVar24.I();
        contentValues.put("ad_campaign_info", vdcVar.I);
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strF}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzj().g.b("Failed to insert/update app (got -1). appId", odc.O(strF));
            }
        } catch (SQLiteException e) {
            zzj().g.c("Error storing app. appId", odc.O(strF), e);
        }
    }

    public final boolean p0(y62 y62Var, long j2, boolean z) {
        I();
        M();
        Preconditions.checkNotNull(y62Var);
        String str = (String) y62Var.d;
        Preconditions.checkNotEmpty(str);
        byte[] bArrZzce = J().U(y62Var).zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("name", (String) y62Var.e);
        contentValues.put("timestamp", Long.valueOf(y62Var.b));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", bArrZzce);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (P().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            zzj().g.b("Failed to insert raw event (got -1). appId", odc.O(str));
            return false;
        } catch (SQLiteException e) {
            zzj().g.c("Error storing raw event. appId", odc.O(str), e);
            return false;
        }
    }

    public final boolean q0(zzag zzagVar) {
        Preconditions.checkNotNull(zzagVar);
        I();
        M();
        String str = zzagVar.zza;
        Preconditions.checkNotNull(str);
        if (I0(str, zzagVar.zzc.zza) == null && x0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("origin", zzagVar.zzb);
        contentValues.put("name", zzagVar.zzc.zza);
        e0(contentValues, Preconditions.checkNotNull(zzagVar.zzc.zza()));
        contentValues.put(AppStateModule.APP_STATE_ACTIVE, Boolean.valueOf(zzagVar.zze));
        contentValues.put("trigger_event_name", zzagVar.zzf);
        contentValues.put("trigger_timeout", Long.valueOf(zzagVar.zzh));
        H();
        contentValues.put("timed_out_event", hhc.y0(zzagVar.zzg));
        contentValues.put("creation_timestamp", Long.valueOf(zzagVar.zzd));
        H();
        contentValues.put("triggered_event", hhc.y0(zzagVar.zzi));
        contentValues.put("triggered_timestamp", Long.valueOf(zzagVar.zzc.zzb));
        contentValues.put("time_to_live", Long.valueOf(zzagVar.zzj));
        H();
        contentValues.put("expired_event", hhc.y0(zzagVar.zzk));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().g.b("Failed to insert/update conditional user property (got -1)", odc.O(str));
            return true;
        } catch (SQLiteException e) {
            zzj().g.c("Error storing conditional user property", odc.O(str), e);
            return true;
        }
    }

    public final boolean r0(String str, int i2, zzfw.zzb zzbVar) {
        M();
        I();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbVar);
        if (zzbVar.zzf().isEmpty()) {
            zzj().j.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", odc.O(str), Integer.valueOf(i2), String.valueOf(zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null));
            return false;
        }
        byte[] bArrZzce = zzbVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null);
        contentValues.put("event_name", zzbVar.zzf());
        contentValues.put("session_scoped", zzbVar.zzm() ? Boolean.valueOf(zzbVar.zzj()) : null);
        contentValues.put("data", bArrZzce);
        try {
            if (P().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().g.b("Failed to insert event filter (got -1). appId", odc.O(str));
            return true;
        } catch (SQLiteException e) {
            zzj().g.c("Error storing event filter. appId", odc.O(str), e);
            return false;
        }
    }

    public final boolean s0(String str, int i2, zzfw.zze zzeVar) {
        M();
        I();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzeVar);
        if (zzeVar.zze().isEmpty()) {
            zzj().j.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", odc.O(str), Integer.valueOf(i2), String.valueOf(zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null));
            return false;
        }
        byte[] bArrZzce = zzeVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null);
        contentValues.put("property_name", zzeVar.zze());
        contentValues.put("session_scoped", zzeVar.zzj() ? Boolean.valueOf(zzeVar.zzh()) : null);
        contentValues.put("data", bArrZzce);
        try {
            if (P().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().g.b("Failed to insert property filter (got -1). appId", odc.O(str));
            return false;
        } catch (SQLiteException e) {
            zzj().g.c("Error storing property filter. appId", odc.O(str), e);
            return false;
        }
    }

    public final boolean t0(ihc ihcVar) {
        Preconditions.checkNotNull(ihcVar);
        I();
        M();
        String str = ihcVar.a;
        String str2 = ihcVar.b;
        String str3 = ihcVar.c;
        if (I0(str, str3) == null) {
            if (hhc.O0(str3)) {
                if (x0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(((oec) this.b).g.M(str, vbc.Q), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3) && x0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str2}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(MBridgeConstans.APP_ID, str);
        contentValues.put("origin", str2);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(ihcVar.d));
        e0(contentValues, ihcVar.e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().g.b("Failed to insert/update user property (got -1). appId", odc.O(str));
            return true;
        } catch (SQLiteException e) {
            zzj().g.c("Error storing user property. appId", odc.O(str), e);
            return true;
        }
    }

    public final boolean u0() {
        return ((oec) this.b).a.getDatabasePath("google_app_measurement.db").exists();
    }

    public final String v0() {
        long jCurrentTimeMillis = ((oec) this.b).n.currentTimeMillis();
        Locale locale = Locale.US;
        zzlu zzluVar = zzlu.GOOGLE_SIGNAL;
        int iZza = zzluVar.zza();
        Long l2 = (Long) vbc.N.a(null);
        l2.getClass();
        String str = "(upload_type = " + iZza + " AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + l2 + ")";
        int iZza2 = zzluVar.zza();
        long jLongValue = ((Long) vbc.M.a(null)).longValue();
        StringBuilder sb = new StringBuilder("(upload_type != ");
        sb.append(iZza2);
        sb.append(" AND ABS(creation_timestamp - ");
        sb.append(jCurrentTimeMillis);
        return jl5.i("(", str, " OR ", do3.l(sb, jLongValue, ") > ", ")"), ")");
    }

    public final long w0(String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty("first_open_count");
        I();
        M();
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jR = R(-1L, "select first_open_count from app2 where app_id=?", new String[]{str});
                if (jR == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(MBridgeConstans.APP_ID, str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        zzj().g.c("Failed to insert column (got -1). appId", odc.O(str), "first_open_count");
                        return -1L;
                    }
                    jR = 0;
                    zzj().g.d("Error inserting column. appId", odc.O(str), "first_open_count", e);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(MBridgeConstans.APP_ID, str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jR));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        zzj().g.c("Failed to update column (got 0). appId", odc.O(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jR;
                } catch (SQLiteException e) {
                    e = e;
                    j2 = jR;
                }
            } catch (SQLiteException e2) {
                e = e2;
            }
        } finally {
            sQLiteDatabaseP.endTransaction();
        }
    }

    public final long x0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                zzj().g.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    public final String y0(long j2) throws Throwable {
        Cursor cursorRawQuery;
        I();
        M();
        ?? r0 = 0;
        try {
            try {
                cursorRawQuery = P().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf((long) j2)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    zzj().o.a("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().g.b("Error selecting expired configs", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r0 = j2;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }
}
