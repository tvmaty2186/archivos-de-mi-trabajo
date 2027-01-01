package defpackage;

import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.newleaf.app.android.victor.player.ad.c;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yu6 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;

    public /* synthetic */ yu6(c cVar, String str, int i2) {
        this.a = i2;
        this.b = cVar;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = "skip_jump";
        switch (this.a) {
            case 0:
                c cVar = this.b;
                uv7 uv7Var = cVar.f;
                if (uv7Var != null) {
                    uv7Var.invoke(Boolean.valueOf(cVar.f2166i != null));
                }
                if (cVar.f2166i != null) {
                    str = "skip_pull";
                } else {
                    cVar.c = true;
                }
                LinkedHashMap linkedHashMapD = cVar.d();
                String str2 = this.c;
                zu6 zu6Var = (zu6) linkedHashMapD.get(str2);
                Object obj = zu6Var != null ? zu6Var.a : null;
                NativeAd nativeAd = obj instanceof NativeAd ? (NativeAd) obj : null;
                ResponseInfo responseInfo = nativeAd != null ? nativeAd.getResponseInfo() : null;
                c.i(cVar, str, str2, cVar.a.K(), responseInfo != null ? responseInfo.getResponseId() : null, null, null, null, null, null, responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, 496);
                break;
            case 1:
                c cVar2 = this.b;
                tv7 tv7Var = cVar2.g;
                if (tv7Var != null) {
                    tv7Var.invoke();
                }
                LinkedHashMap linkedHashMapD2 = cVar2.d();
                String str3 = this.c;
                zu6 zu6Var2 = (zu6) linkedHashMapD2.get(str3);
                Object obj2 = zu6Var2 != null ? zu6Var2.a : null;
                NativeAd nativeAd2 = obj2 instanceof NativeAd ? (NativeAd) obj2 : null;
                ResponseInfo responseInfo2 = nativeAd2 != null ? nativeAd2.getResponseInfo() : null;
                c.i(cVar2, "skip_pull", str3, cVar2.a.K(), responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, responseInfo2 != null ? responseInfo2.getMediationAdapterClassName() : null, 496);
                break;
            case 2:
                c cVar3 = this.b;
                uv7 uv7Var2 = cVar3.f;
                if (uv7Var2 != null) {
                    uv7Var2.invoke(Boolean.valueOf(cVar3.f2166i != null));
                }
                if (cVar3.f2166i != null) {
                    str = "skip_pull";
                } else {
                    cVar3.c = true;
                }
                LinkedHashMap linkedHashMapD3 = cVar3.d();
                String str4 = this.c;
                zu6 zu6Var3 = (zu6) linkedHashMapD3.get(str4);
                Object obj3 = zu6Var3 != null ? zu6Var3.a : null;
                NativeAd nativeAd3 = obj3 instanceof NativeAd ? (NativeAd) obj3 : null;
                ResponseInfo responseInfo3 = nativeAd3 != null ? nativeAd3.getResponseInfo() : null;
                c.i(cVar3, str, str4, cVar3.a.K(), responseInfo3 != null ? responseInfo3.getResponseId() : null, null, null, null, null, null, responseInfo3 != null ? responseInfo3.getMediationAdapterClassName() : null, 496);
                break;
            default:
                c cVar4 = this.b;
                tv7 tv7Var2 = cVar4.g;
                if (tv7Var2 != null) {
                    tv7Var2.invoke();
                }
                LinkedHashMap linkedHashMapD4 = cVar4.d();
                String str5 = this.c;
                zu6 zu6Var4 = (zu6) linkedHashMapD4.get(str5);
                Object obj4 = zu6Var4 != null ? zu6Var4.a : null;
                NativeAd nativeAd4 = obj4 instanceof NativeAd ? (NativeAd) obj4 : null;
                ResponseInfo responseInfo4 = nativeAd4 != null ? nativeAd4.getResponseInfo() : null;
                c.i(cVar4, "skip_pull", str5, cVar4.a.K(), responseInfo4 != null ? responseInfo4.getResponseId() : null, null, null, null, null, null, responseInfo4 != null ? responseInfo4.getMediationAdapterClassName() : null, 496);
                break;
        }
        return Unit.a;
    }
}
