package defpackage;

import com.cms.ad.sdk.store.AdPointDao_Impl;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.about.AboutUsActivity;
import com.newleaf.app.android.victor.webReward.b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ d0(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException, IOException {
        boolean z;
        kx8 kx8Var;
        int i2 = this.a;
        String str = this.b;
        switch (i2) {
            case 0:
                WebPageConfig webPageConfig = (WebPageConfig) obj;
                int i3 = AboutUsActivity.I;
                webPageConfig.getClass();
                webPageConfig.setPageUrl(str);
                return Unit.a;
            case 1:
                return AdPointDao_Impl.deleteByPointId$lambda$0("DELETE FROM ad_point WHERE point_id = ?", str, (g29) obj);
            case 2:
                return AdPointDao_Impl.getPointFromTime$lambda$0("SELECT * FROM ad_point WHERE event_time == ?", str, (g29) obj);
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(Intrinsics.b(((oj9) entry.getValue()).b, str));
            case 4:
                WebPageParams webPageParams = (WebPageParams) obj;
                webPageParams.getClass();
                webPageParams.setPageUrl(str);
                webPageParams.setAppEntry("deeplink");
                return Unit.a;
            case 5:
                WebPageParams webPageParams2 = (WebPageParams) obj;
                webPageParams2.getClass();
                webPageParams2.setPageUrl(str);
                webPageParams2.setAppEntry("deeplink");
                return Unit.a;
            case 6:
                WebPageParams webPageParams3 = (WebPageParams) obj;
                LinkedHashSet linkedHashSet = MainFragment.L;
                webPageParams3.getClass();
                webPageParams3.setPageUrl(str);
                return Unit.a;
            case 7:
                fx8 fx8Var = (fx8) obj;
                fx8Var.getClass();
                if (!fx8Var.s() || (kx8Var = fx8Var.g) == null) {
                    z = false;
                } else {
                    File file = new File(str);
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    InputStream inputStreamByteStream = kx8Var.byteStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            bxb.q(inputStreamByteStream, fileOutputStream);
                            fileOutputStream.close();
                            inputStreamByteStream.close();
                            z = true;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                l8c.b(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            l8c.b(inputStreamByteStream, th3);
                            throw th4;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                WebPageParams webPageParams4 = (WebPageParams) obj;
                webPageParams4.getClass();
                Lazy lazy = b.d;
                webPageParams4.setPageUrl(b.l(v57.p(), str, "playerWidget", 16));
                webPageParams4.setAppEntry("playerWidget");
                return Unit.a;
            case 9:
                WebPageParams webPageParams5 = (WebPageParams) obj;
                int i4 = PlayerContainerView2.m0;
                webPageParams5.getClass();
                webPageParams5.setPageTitle(AppConfig.TAG);
                webPageParams5.setPageUrl(str);
                return Unit.a;
            case 10:
                ErrException errException = (ErrException) obj;
                mr6 mr6Var = h.h2;
                errException.getClass();
                yz0.q("stage=props_exception,bookId=", str, ",message=", errException.getMessage(), "PlayDate");
                return Unit.a;
            case 11:
                ErrException errException2 = (ErrException) obj;
                mr6 mr6Var2 = h.h2;
                errException2.getClass();
                yz0.q("duration card catalog refresh error,bookId=", str, ",message=", errException2.getMessage(), "PlayDate");
                return Unit.a;
            case 12:
                mr6 mr6Var3 = h.h2;
                ((ErrException) obj).getClass();
                rv.C("PlayDate", "[Chapter] refreshVipCache error bookId=" + str);
                return Unit.a;
            case 13:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                Lazy lazy2 = gd8.a;
                if (str.length() == 0) {
                    jSONObject.remove("app_current_language");
                } else {
                    jSONObject.put("app_current_language", str);
                }
                return Unit.a;
            case 14:
                JSONObject jSONObject2 = (JSONObject) obj;
                jSONObject2.getClass();
                Lazy lazy3 = gd8.a;
                if (str == null || str.length() == 0) {
                    jSONObject2.remove("app_current_language");
                } else {
                    jSONObject2.put("app_current_language", str);
                }
                return Unit.a;
            case 15:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return Boolean.valueOf(Intrinsics.b(entry2.getValue(), str));
            case 16:
                ((WebPageParams) obj).setPageUrl(str);
                return Unit.a;
            case 17:
                String str2 = (String) obj;
                str2.getClass();
                if (StringsKt.V(str2)) {
                    return str2.length() < str.length() ? str : str2;
                }
                return str.concat(str2);
            case 18:
                return VictorRoomDao_Impl.lambda$findComicBook$53(str, (g29) obj);
            case 19:
                return VictorRoomDao_Impl.lambda$getUnsyncedCollectBooks$51(str, (g29) obj);
            case 20:
                return VictorRoomDao_Impl.lambda$deleteNovelBook$92(str, (g29) obj);
            case 21:
                return VictorRoomDao_Impl.lambda$deleteCollectBook$83(str, (g29) obj);
            case 22:
                return VictorRoomDao_Impl.lambda$deleteComicBook$86(str, (g29) obj);
            case 23:
                return VictorRoomDao_Impl.lambda$getCollectBooks$50(str, (g29) obj);
            case 24:
                return VictorRoomDao_Impl.lambda$deleteNoticesForUser$90(str, (g29) obj);
            case 25:
                return VictorRoomDao_Impl.lambda$countNovelBook$68(str, (g29) obj);
            case 26:
                return VictorRoomDao_Impl.lambda$findNovelBook$69(str, (g29) obj);
            case 27:
                return VictorRoomDao_Impl.lambda$getCommonHistory$57(str, (g29) obj);
            case 28:
                return VictorRoomDao_Impl.lambda$findHistoryByBookId$61(str, (g29) obj);
            default:
                return VictorRoomDao_Impl.lambda$findVideoChapterAd$76(str, (g29) obj);
        }
    }
}
