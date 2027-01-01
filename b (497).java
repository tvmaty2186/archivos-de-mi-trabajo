package com.mbridge.msdk.mbbid.common.middle;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    private String a;
    private String b;
    private String c;
    private BidListennning e;
    private BidResponsedEx f;
    private int g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f1399i;
    private long j;
    private boolean k;
    private int l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1398h = false;
    private Context d = com.mbridge.msdk.foundation.controller.c.n().d();

    public b(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public void a(boolean z) {
        try {
            if (this.f1398h) {
                a("current unit is biding");
                return;
            }
            this.f1398h = true;
            if (this.d == null) {
                a("context is null");
            }
            com.mbridge.msdk.mbbid.common.net.a aVar = new com.mbridge.msdk.mbbid.common.net.a(this.d);
            e eVar = new e();
            String strB = com.mbridge.msdk.foundation.controller.c.n().b();
            eVar.a(MBridgeConstans.APP_ID, strB);
            eVar.a("sign", SameMD5.getMD5(strB + com.mbridge.msdk.foundation.controller.c.n().c()));
            eVar.a("unit_id", this.b);
            if (TextUtils.isEmpty(this.a)) {
                this.a = "";
            }
            eVar.a("placement_id", this.a);
            if (com.mbridge.msdk.util.b.a()) {
                eVar.a("install_ids", c.a());
            }
            eVar.a("bid_floor", this.c);
            eVar.a(e.f1365h, v0.a(this.d, this.b));
            eVar.a(e.g, com.mbridge.msdk.foundation.same.buffer.b.a(this.b, ""));
            String str = "1";
            eVar.a("req_type", this.k ? "1" : "2");
            eVar.a(TJAdUnitConstants.String.ORIENTATION, m0.G(this.d) + "");
            int i2 = this.g;
            if (i2 == 296) {
                if (this.f1399i <= 0 || this.j <= 0) {
                    a("bid required param is missing or error");
                    return;
                }
                eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + "x" + this.f1399i);
                try {
                    Method method = BannerUtils.class.getMethod("getCloseIds", String.class);
                    if (method.invoke(null, this.b) instanceof String) {
                        eVar.a("close_id", method.invoke(null, this.b).toString());
                    }
                } catch (Exception unused) {
                    a("banner module is miss");
                    return;
                }
            } else if (i2 == 297) {
                if (this.f1399i <= 0 || this.j <= 0) {
                    a("ad display area is too small");
                    return;
                }
                eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + "x" + this.f1399i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.l);
                sb.append("");
                eVar.a(TJAdUnitConstants.String.ORIENTATION, sb.toString());
            } else if (i2 != 298) {
                if (!z) {
                    str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                }
                eVar.a("rw_plus", str);
            } else {
                if (this.f1399i <= 0 || this.j <= 0) {
                    a("bid required param is missing or error");
                    return;
                }
                eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + "x" + this.f1399i);
            }
            String md5 = SameMD5.getMD5(v0.d());
            eVar.a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
            a aVar2 = new a(this.a, this.b, md5);
            aVar2.setUnitId(this.b);
            aVar2.setPlacementId(this.a);
            aVar.get(1, d.h().a(false, ""), eVar, aVar2, "bid_request", 30000L);
        } catch (Throwable th) {
            a(th.getMessage());
        }
    }

    public void b(boolean z) {
        this.k = z;
    }

    public void b(int i2) {
        this.l = i2;
    }

    public void b(long j) {
        this.j = j;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends com.mbridge.msdk.mbbid.common.middle.a {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(str, str2);
            this.b = str3;
        }

        @Override // com.mbridge.msdk.mbbid.common.net.c
        public void a(BidResponsedEx bidResponsedEx) {
            b.this.f1398h = false;
            b.this.f = bidResponsedEx;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.d, b.this.b, bidResponsedEx.getBidId(), this.b, bidResponsedEx.getBidToken());
            b.this.a(bidResponsedEx);
        }

        @Override // com.mbridge.msdk.mbbid.common.net.c
        public void a(int i2, String str) {
            b.this.f1398h = false;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.d, b.this.b, str, this.b);
            b.this.a(str);
        }
    }

    public void a(int i2) {
        this.g = i2;
    }

    public void a(long j) {
        this.f1399i = j;
    }

    public void a(BidListennning bidListennning) {
        this.e = bidListennning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        BidListennning bidListennning = this.e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BidResponsed bidResponsed) {
        BidListennning bidListennning = this.e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }
}
