package defpackage;

import android.os.Bundle;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzpm;
import com.mbridge.msdk.MBridgeConstans;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class hfc implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ Bundle b;
    public /* synthetic */ bfc c;

    public /* synthetic */ hfc(bfc bfcVar, Bundle bundle, int i2) {
        this.a = i2;
        this.b = bundle;
        this.c = bfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        switch (this.a) {
            case 0:
                bfc bfcVar = this.c;
                Bundle bundle2 = this.b;
                if (bundle2.isEmpty()) {
                    bundle = bundle2;
                } else {
                    ydc ydcVarG = bfcVar.G();
                    oec oecVar = (oec) bfcVar.b;
                    y0c y0cVar = bfcVar.x;
                    Bundle bundle3 = new Bundle(ydcVarG.A.b());
                    for (String str : bundle2.keySet()) {
                        Object obj = bundle2.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            bfcVar.H();
                            if (hhc.r0(obj)) {
                                bfcVar.H();
                                hhc.m0(y0cVar, null, 27, null, null, 0);
                            }
                            bfcVar.zzj().l.c("Invalid default event parameter type. Name, value", str, obj);
                        } else if (hhc.M0(str)) {
                            bfcVar.zzj().l.b("Invalid default event parameter name. Name", str);
                        } else if (obj == null) {
                            bundle3.remove(str);
                        } else {
                            hhc hhcVarH = bfcVar.H();
                            oecVar.g.getClass();
                            if (hhcVarH.t0("param", 500, str, obj)) {
                                bfcVar.H().j0(str, obj, bundle3);
                            }
                        }
                    }
                    bfcVar.H();
                    int i2 = oecVar.g.H().z0(201500000) ? 100 : 25;
                    if (bundle3.size() > i2) {
                        int i3 = 0;
                        for (String str2 : new TreeSet(bundle3.keySet())) {
                            i3++;
                            if (i3 > i2) {
                                bundle3.remove(str2);
                            }
                        }
                        bfcVar.H();
                        hhc.m0(y0cVar, null, 26, null, null, 0);
                        bfcVar.zzj().l.a("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    bundle = bundle3;
                }
                ydc ydcVarG2 = bfcVar.G();
                oec oecVar2 = (oec) bfcVar.b;
                ydcVarG2.A.c(bundle);
                if (!bundle2.isEmpty() || oecVar2.g.R(null, vbc.Y0)) {
                    xfc xfcVarN = oecVar2.n();
                    xfcVarN.I();
                    xfcVarN.N();
                    xfcVarN.S(new ky0(xfcVarN, xfcVarN.a0(false), bundle, false, 27));
                }
                break;
            case 1:
                bfc bfcVar2 = this.c;
                Bundle bundle4 = this.b;
                bfcVar2.I();
                bfcVar2.N();
                Preconditions.checkNotNull(bundle4);
                String string = bundle4.getString("name");
                String string2 = bundle4.getString("origin");
                Preconditions.checkNotEmpty(string);
                Preconditions.checkNotEmpty(string2);
                Preconditions.checkNotNull(bundle4.get("value"));
                oec oecVar3 = (oec) bfcVar2.b;
                if (!oecVar3.f()) {
                    bfcVar2.zzj().o.a("Conditional property not set since app measurement is disabled");
                } else {
                    zzpm zzpmVar = new zzpm(bundle4.getLong("triggered_timestamp"), bundle4.get("value"), string, string2);
                    try {
                        hhc hhcVarH2 = bfcVar2.H();
                        bundle4.getString(MBridgeConstans.APP_ID);
                        zzbl zzblVarV = hhcVarH2.V(bundle4.getString("triggered_event_name"), bundle4.getBundle("triggered_event_params"), string2, 0L, true);
                        hhc hhcVarH3 = bfcVar2.H();
                        bundle4.getString(MBridgeConstans.APP_ID);
                        zzbl zzblVarV2 = hhcVarH3.V(bundle4.getString("timed_out_event_name"), bundle4.getBundle("timed_out_event_params"), string2, 0L, true);
                        hhc hhcVarH4 = bfcVar2.H();
                        bundle4.getString(MBridgeConstans.APP_ID);
                        oecVar3.n().P(new zzag(bundle4.getString(MBridgeConstans.APP_ID), string2, zzpmVar, bundle4.getLong("creation_timestamp"), false, bundle4.getString("trigger_event_name"), zzblVarV2, bundle4.getLong("trigger_timeout"), zzblVarV, bundle4.getLong("time_to_live"), hhcVarH4.V(bundle4.getString("expired_event_name"), bundle4.getBundle("expired_event_params"), string2, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            default:
                bfc bfcVar3 = this.c;
                Bundle bundle5 = this.b;
                bfcVar3.I();
                bfcVar3.N();
                Preconditions.checkNotNull(bundle5);
                String strCheckNotEmpty = Preconditions.checkNotEmpty(bundle5.getString("name"));
                oec oecVar4 = (oec) bfcVar3.b;
                if (!oecVar4.f()) {
                    bfcVar3.zzj().o.a("Conditional property not cleared since app measurement is disabled");
                } else {
                    zzpm zzpmVar2 = new zzpm(0L, null, strCheckNotEmpty, "");
                    try {
                        hhc hhcVarH5 = bfcVar3.H();
                        bundle5.getString(MBridgeConstans.APP_ID);
                        oecVar4.n().P(new zzag(bundle5.getString(MBridgeConstans.APP_ID), "", zzpmVar2, bundle5.getLong("creation_timestamp"), bundle5.getBoolean(AppStateModule.APP_STATE_ACTIVE), bundle5.getString("trigger_event_name"), null, bundle5.getLong("trigger_timeout"), null, bundle5.getLong("time_to_live"), hhcVarH5.V(bundle5.getString("expired_event_name"), bundle5.getBundle("expired_event_params"), "", bundle5.getLong("creation_timestamp"), true)));
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hfc() {
        this.a = 0;
    }
}
