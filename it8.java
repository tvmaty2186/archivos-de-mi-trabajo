package defpackage;

import com.cms.ad.sdk.cache.SubSlotCacheManager;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.room.Room19ColumnSpec;
import com.newleaf.app.android.victor.database.room.Room19CopySqlBuilder;
import com.newleaf.app.android.victor.database.room.Room19TableSpec;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.hall.discover.floating.RewardFloatingView;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.report.kissreport.b;
import com.newleaf.app.android.victor.view.TagMarqueeRowsView;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.di.ServicesRegistry;
import io.bidmachine.analytics.internal.p009h.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class it8 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ it8(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                Exception exc = (Exception) obj;
                exc.getClass();
                ji1.C("  batchReportHistoryHeightLevel  Exception=" + exc);
                return Unit.a;
            case 1:
                Exception exc2 = (Exception) obj;
                exc2.getClass();
                ji1.C("  addEvent , Exception: " + exc2);
                return Unit.a;
            case 2:
                Exception exc3 = (Exception) obj;
                exc3.getClass();
                ji1.C("reportFailNow=" + exc3);
                return Unit.a;
            case 3:
                Exception exc4 = (Exception) obj;
                exc4.getClass();
                b.e = false;
                ji1.C("report fail:" + exc4);
                return Unit.a;
            case 4:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 5:
                String str = (String) obj;
                int i2 = RewardFloatingView.F;
                str.getClass();
                int iHashCode = str.hashCode();
                if (iHashCode != -1126242307) {
                    return iHashCode != -605221700 ? "discover" : "discover";
                }
                if (str.equals("_scene_name")) {
                    return "main_scene";
                }
                return "";
            case 6:
                int i3 = RewardFloatingView.F;
                ((WebProtocol) obj).getClass();
                return Boolean.FALSE;
            case 7:
                return Room19CopySqlBuilder.build$lambda$0((Room19ColumnSpec) obj);
            case 8:
                return Room19TableSpec._get_createSql_$lambda$0((Room19ColumnSpec) obj);
            case 9:
                u23 u23Var = (u23) obj;
                u23Var.getClass();
                u23Var.a(ji1.g(R.color.color_e52e2e));
                return Unit.a;
            case 10:
                u23 u23Var2 = (u23) obj;
                u23Var2.getClass();
                u23Var2.a(ji1.g(R.color.texticon_secondary));
                return Unit.a;
            case 11:
                Sequence sequence = (Sequence) obj;
                sequence.getClass();
                return sequence.iterator();
            case 12:
                return obj;
            case 13:
                return Boolean.valueOf(a.class.isInstance(obj));
            case 14:
                return Boolean.valueOf(obj == null);
            case 15:
                return obj;
            case 16:
                KClass kClass = (KClass) obj;
                kClass.getClass();
                KSerializer kSerializerI = f94.I(kClass);
                if (kSerializerI != null) {
                    return kSerializerI;
                }
                if (rv.H(kClass).isInterface()) {
                    return new r28(kClass);
                }
                return null;
            case 17:
                KClass kClass2 = (KClass) obj;
                kClass2.getClass();
                KSerializer kSerializerI2 = f94.I(kClass2);
                if (kSerializerI2 == null) {
                    kSerializerI2 = rv.H(kClass2).isInterface() ? new r28(kClass2) : null;
                }
                if (kSerializerI2 != null) {
                    return mq5.E(kSerializerI2);
                }
                return null;
            case 18:
                return ServiceProvider.initialize$lambda$246((ServicesRegistry) obj);
            case 19:
                Throwable th = (Throwable) obj;
                th.getClass();
                Throwable cause = th.getCause();
                if (cause == null || cause == th) {
                    return null;
                }
                return cause;
            case 20:
                return SubSlotCacheManager.clearCanNotShowSubSlot$lambda$0((UnitConfig) obj);
            case 21:
                List list = (List) obj;
                int i4 = TagMarqueeRowsView.I;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!StringsKt.V((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            case 22:
                List list2 = (List) obj;
                int i5 = TagMarqueeRowsView.I;
                list2.getClass();
                return Boolean.valueOf(!list2.isEmpty());
            case 23:
                ((Boolean) obj).booleanValue();
                int i6 = TestDialogActivity.O;
                return Unit.a;
            case 24:
                ((Boolean) obj).booleanValue();
                int i7 = TestDialogActivity.O;
                return Unit.a;
            case 25:
                ((Boolean) obj).booleanValue();
                int i8 = TestDialogActivity.O;
                return Unit.a;
            case 26:
                ((Integer) obj).intValue();
                int i9 = TestDialogActivity.O;
                return Unit.a;
            case 27:
                ((Integer) obj).intValue();
                int i10 = TestDialogActivity.O;
                return Unit.a;
            case 28:
                ((Float) obj).floatValue();
                int i11 = TestDialogActivity.O;
                return Unit.a;
            default:
                ((Float) obj).floatValue();
                int i12 = TestDialogActivity.O;
                return Unit.a;
        }
    }
}
