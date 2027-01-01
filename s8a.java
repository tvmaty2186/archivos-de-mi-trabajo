package defpackage;

import androidx.datastore.core.CorruptionException;
import com.cms.ad.sdk.util.UniqueIdGenerator;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s8a implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ s8a(ema emaVar) {
        this.a = 20;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((Float) obj).floatValue();
                int i2 = TestDialogActivity.O;
                return Unit.a;
            case 1:
                ((Float) obj).floatValue();
                int i3 = TestDialogActivity.O;
                return Unit.a;
            case 2:
                int i4 = TestDialogActivity.O;
                ((String) obj).getClass();
                return Unit.a;
            case 3:
                int i5 = TestDialogActivity.O;
                ((String) obj).getClass();
                return Unit.a;
            case 4:
                ((Integer) obj).intValue();
                int i6 = TestDialogActivity.O;
                return Unit.a;
            case 5:
                ((Integer) obj).intValue();
                int i7 = TestDialogActivity.O;
                return Unit.a;
            case 6:
                ((Boolean) obj).booleanValue();
                int i8 = TestDialogActivity.O;
                return Unit.a;
            case 7:
                int i9 = TestDialogActivity.O;
                ((ShareReportParams) obj).getClass();
                return Unit.a;
            case 8:
                ((Boolean) obj).booleanValue();
                int i10 = TestDialogActivity.O;
                return Unit.a;
            case 9:
                ((Boolean) obj).booleanValue();
                int i11 = TestDialogActivity.O;
                return Unit.a;
            case 10:
                int i12 = TestDialogActivity.O;
                ((NegativeFeedBackPanelInfo) obj).getClass();
                return Unit.a;
            case 11:
                int i13 = TestDialogActivity.O;
                ((pm0) obj).getClass();
                return Unit.a;
            case 12:
                int i14 = TestDialogActivity.O;
                ((kt1) obj).getClass();
                return Unit.a;
            case 13:
                v17 v17Var = (v17) obj;
                int i15 = TestDialogActivity.O;
                v17Var.getClass();
                v17Var.a = "新样式通用弹框";
                v17Var.b = "这是新样式通用弹框的内容，用于二次确认操作。";
                v17Var.c = "取消";
                v17Var.d = "确认";
                v17Var.e = true;
                v17Var.g = new i7a(25);
                return Unit.a;
            case 14:
                ((Integer) obj).intValue();
                int i16 = TestDialogActivity.O;
                return Unit.a;
            case 15:
                ((Boolean) obj).booleanValue();
                int i17 = TestDialogActivity.O;
                return Unit.a;
            case 16:
                ((Boolean) obj).booleanValue();
                int i18 = TestDialogActivity.O;
                return Unit.a;
            case 17:
                ((Boolean) obj).booleanValue();
                int i19 = TestDialogActivity.O;
                return Unit.a;
            case 18:
                n29 n29Var = (n29) obj;
                n29Var.getClass();
                return Boolean.valueOf(n29Var.N());
            case 19:
                n29 n29Var2 = (n29) obj;
                n29Var2.getClass();
                SetBuilder setBuilder = new SetBuilder();
                while (n29Var2.N()) {
                    setBuilder.add(Integer.valueOf((int) n29Var2.getLong(0)));
                }
                return setBuilder.build();
            case 20:
                KTypeProjection kTypeProjection = (KTypeProjection) obj;
                kTypeProjection.getClass();
                if (kTypeProjection.getVariance() == null) {
                    return Marker.ANY_MARKER;
                }
                KType type = kTypeProjection.getType();
                ema emaVar = type instanceof ema ? (ema) type : null;
                String strA = emaVar != null ? emaVar.a(true) : String.valueOf(kTypeProjection.getType());
                int i20 = dma.$EnumSwitchMapping$0[kTypeProjection.getVariance().ordinal()];
                if (i20 == 1) {
                    return strA;
                }
                if (i20 == 2) {
                    return "in ".concat(strA);
                }
                if (i20 == 3) {
                    return "out ".concat(strA);
                }
                l2c.g();
                return null;
            case 21:
                Pair pair = (Pair) obj;
                pair.getClass();
                String str = (String) pair.getFirst();
                return pair.getSecond() == null ? str : yz0.f('=', str, String.valueOf(pair.getSecond()));
            case 22:
                return ((UgcDraftBook) obj).getBookId();
            case 23:
                return UniqueIdGenerator.md5$lambda$0(((Byte) obj).byteValue());
            case 24:
                return UniversalRequestDataStoreProvider.createDataStore$lambda$2((CorruptionException) obj);
            case 25:
                ((Boolean) obj).booleanValue();
                int i21 = UnlockControlHelpView.q;
                return Unit.a;
            case 26:
                u23 u23Var = (u23) obj;
                u23Var.getClass();
                u23Var.f4254i = true;
                return Unit.a;
            case 27:
                u23 u23Var2 = (u23) obj;
                u23Var2.getClass();
                u23Var2.f4254i = true;
                return Unit.a;
            case 28:
                u23 u23Var3 = (u23) obj;
                u23Var3.getClass();
                u23Var3.f4254i = true;
                return Unit.a;
            default:
                u23 u23Var4 = (u23) obj;
                u23Var4.getClass();
                u23Var4.f4254i = true;
                return Unit.a;
        }
    }

    public /* synthetic */ s8a(int i2) {
        this.a = i2;
    }
}
