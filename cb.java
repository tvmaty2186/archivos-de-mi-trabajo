package defpackage;

import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.store.AdPointDao_Impl;
import com.cms.ad.sdk.strategy.admob.AdMobStrategy;
import com.crazymaple.apm.crash.internal.engine.AnrPlugin;
import com.crazymaple.apm.transport.c;
import com.crazymaple.reelshort.common.bean.AuthorInfoEntity;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.backup.AdBackupBean;
import com.newleaf.app.android.victor.ad.backup.AdBackupPlayActivity;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.UrlTypeInfo;
import com.newleaf.app.android.victor.login.phone.BindPhoneActivity;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategy;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class cb implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ cb(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 1:
                String ad_id = ((AdBackupBean) obj).getAd_id();
                return ad_id != null ? ad_id : "";
            case 2:
                int i2 = AdBackupPlayActivity.J;
                ((vd7) obj).getClass();
                return Unit.a;
            case 3:
                return AdMobStrategy.logLoadFailure$lambda$0((AdapterResponseInfo) obj);
            case 4:
                return AdPointDao_Impl.getAll$lambda$0("SELECT * FROM ad_point", (g29) obj);
            case 5:
                return Boolean.valueOf(AdServiceConfig.Companion.fromJson$lambda$3((SubSlot) obj));
            case 6:
                AdjoeActivity.a((Exception) obj);
                return null;
            case 7:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 8:
                InsertAdStrategy insertAdStrategy = (InsertAdStrategy) obj;
                insertAdStrategy.getClass();
                String strategy_id = insertAdStrategy.getStrategy_id();
                if (strategy_id == null || StringsKt.V(strategy_id)) {
                    return null;
                }
                return strategy_id;
            case 9:
                ((HttpsURLConnection) obj).getClass();
                return Unit.a;
            case 10:
                ((HttpURLConnection) obj).getClass();
                return Unit.a;
            case 11:
                return AnrPlugin._init_$lambda$3((JSONObject) obj);
            case 12:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 13:
                ((qq) obj).getClass();
                return Unit.a;
            case 14:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 15:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Regex regex = c.n;
                Object value = entry.getValue();
                value.getClass();
                return Boolean.valueOf(!xj6.m((JSONObject) value));
            case 17:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return Long.valueOf(((JSONObject) entry2.getValue()).optLong("created_at_ms"));
            case 18:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 19:
                Map.Entry entry3 = (Map.Entry) obj;
                entry3.getClass();
                return ((String) entry3.getKey()) + ':' + ((String) entry3.getValue());
            case 20:
                Runnable runnable = (Runnable) obj;
                runnable.getClass();
                Thread thread = new Thread(runnable, "AppStartup-bootstrap");
                thread.setDaemon(true);
                thread.start();
                return Unit.a;
            case 21:
                Class cls = (Class) obj;
                cls.getClass();
                return cls.getSimpleName();
            case 22:
                Class cls2 = (Class) obj;
                cls2.getClass();
                return cls2.getSimpleName();
            case 23:
                CharSequence charSequence = (CharSequence) obj;
                charSequence.getClass();
                return Integer.valueOf(charSequence.length());
            case 24:
                return BackupInfo.getReportUrlType$lambda$0((UrlTypeInfo) obj);
            case 25:
                AuthorInfoEntity authorInfoEntity = (AuthorInfoEntity) obj;
                authorInfoEntity.getClass();
                return authorInfoEntity.getAuthorName();
            case 26:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(str.length() > 0);
            case 27:
                ErrException errException = (ErrException) obj;
                errException.getClass();
                rv.B("BaseBookViewModel getRecommendHallByType  error  " + errException);
                return Unit.a;
            case 28:
                u23 u23Var = (u23) obj;
                u23Var.getClass();
                u23Var.b(1.4f);
                u23Var.a(ji1.g(R.color.color_ff3d5d));
                return Unit.a;
            default:
                pm0 pm0Var = (pm0) obj;
                int i3 = BindPhoneActivity.I;
                pm0Var.getClass();
                pm0Var.dismiss();
                return Unit.a;
        }
    }
}
