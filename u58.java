package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.database.PushConfigEntity;
import com.newleaf.app.android.victor.database.PushConfigRepository;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.hall.discover.floating.RewardFloatingView;
import com.newleaf.app.android.victor.hall.series.SeriesBookActivity;
import com.newleaf.app.android.victor.hall.series.SeriesBookDialog;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.hall.serieslist.b;
import com.newleaf.app.android.victor.login.email.ResetEmailPasswordActivity;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.player.widgetView.PreviewLayout;
import com.newleaf.app.android.victor.profile.preference.c;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.newleaf.app.android.victor.view.ShimmerView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class u58 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u58(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String book_id;
        Unit unit;
        FrameLayout frameLayout;
        Object obj;
        bt1 bt1Var;
        int i2 = this.a;
        int i3 = 0;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((c) obj2).f2279i.setValue(UIStatus.STATE_SHOW_DIALOG_LOADING);
                return Unit.a;
            case 1:
                qv7 qv7Var = ((PreviewLayout) obj2).c;
                if (qv7Var != null) {
                    qv7Var.invoke();
                }
                return Unit.a;
            case 2:
                int i4 = PrivacySettingsDetailActivity.F;
                ((PrivacySettingsDetailActivity) obj2).finish();
                return Unit.a;
            case 3:
                sc8 sc8Var = (sc8) obj2;
                sc8Var.dismiss();
                Function0 function0 = sc8Var.n;
                if (function0 != null) {
                    function0.invoke();
                }
                sc8Var.q("close");
                sc8Var.r("OK_click");
                return Unit.a;
            case 4:
                xc8 xc8Var = (xc8) obj2;
                PushConfigEntity pushConfigEntity = xc8Var.a;
                pushConfigEntity.content = xc8Var.b.toGzipData();
                PushConfigRepository.INSTANCE.update(pushConfigEntity);
                return Unit.a;
            case 5:
                Function0 function1 = ((fd8) obj2).b;
                if (function1 != null) {
                    function1.invoke();
                }
                lt8.a.N0("enable_now_click");
                return Unit.a;
            case 6:
                gd8.d((d0) obj2);
                return Unit.a;
            case 7:
                return new ld8((md8) obj2);
            case 8:
                ((ReadSettingDialog) obj2).dismissAllowingStateLoss();
                return Unit.a;
            case 9:
                RecommendView recommendView = (RecommendView) obj2;
                int i5 = RecommendView.l;
                recommendView.setVisibility(8);
                ArrayList arrayList = recommendView.c;
                BaseEpisodeEntity baseEpisodeEntity = recommendView.curEpisodeEntity;
                if (baseEpisodeEntity != null) {
                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                    RecommendBook recommendBook = (RecommendBook) CollectionsKt.R(recommendView.curPosition, arrayList);
                    if (recommendBook == null || (book_id = recommendBook.getBook_id()) == null) {
                        book_id = "";
                    }
                    String str = book_id;
                    String book_id2 = baseEpisodeEntity.getBook_id();
                    String chapter_id = baseEpisodeEntity.getChapter_id();
                    int serial_number = baseEpisodeEntity.getSerial_number();
                    int i6 = recommendView.curPosition;
                    int i7 = i6 + 1;
                    String str2 = recommendView.k;
                    RecommendBook recommendBook2 = (RecommendBook) CollectionsKt.R(i6, arrayList);
                    com.newleaf.app.android.victor.report.kissreport.c.X0(cVar, "close", str, book_id2, chapter_id, serial_number, 2, i7, null, null, null, str2, recommendBook2 != null ? recommendBook2.getReport() : null, null, 4992);
                }
                return Unit.a;
            case 10:
                w9 w9Var = (w9) obj2;
                int i8 = ResetEmailPasswordActivity.F;
                ImageView imageView = w9Var.u;
                imageView.setActivated(!imageView.isActivated());
                boolean zIsActivated = imageView.isActivated();
                AppCompatEditText appCompatEditText = w9Var.s;
                if (zIsActivated) {
                    appCompatEditText.setInputType(145);
                } else {
                    appCompatEditText.setInputType(129);
                }
                appCompatEditText.setSelection(appCompatEditText.getEditableText().length());
                return Unit.a;
            case 11:
                RewardFloatingView rewardFloatingView = (RewardFloatingView) obj2;
                if (rewardFloatingView.D != null) {
                    try {
                        px8 px8Var = Result.Companion;
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    try {
                        EarnRewardWebView earnRewardWebView = rewardFloatingView.D;
                        if (earnRewardWebView != null) {
                            earnRewardWebView.setOnReceiveJsMsg(null);
                        }
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th2) {
                        px8 px8Var3 = Result.Companion;
                        js1.u(th2);
                    }
                    try {
                        ndb ndbVar = rewardFloatingView.C;
                        if (ndbVar == null || (frameLayout = ndbVar.q) == null) {
                            unit = null;
                        } else {
                            frameLayout.removeView(rewardFloatingView.D);
                            unit = Unit.a;
                        }
                        Result.m806constructorimpl(unit);
                    } catch (Throwable th3) {
                        px8 px8Var4 = Result.Companion;
                        js1.u(th3);
                    }
                    try {
                        Stack stack = kqb.a;
                        EarnRewardWebView earnRewardWebView2 = rewardFloatingView.D;
                        earnRewardWebView2.getClass();
                        kqb.a(earnRewardWebView2);
                        break;
                    } catch (Throwable unused) {
                    }
                    rewardFloatingView.D = null;
                    break;
                }
                return Unit.a;
            case 12:
                ((Runnable) obj2).run();
                return Unit.a;
            case 13:
                return ((Callable) obj2).call();
            case 14:
                int i9 = RstvAuthActivity.I;
                ((RstvAuthViewModel) ((RstvAuthActivity) obj2).D()).l();
                return Unit.a;
            case 15:
                return i59.c((fbb) obj2);
            case 16:
                q59 q59Var = (q59) obj2;
                q59Var.getLifecycle().a(new zo8(q59Var, i3));
                return Unit.a;
            case 17:
                ((ScoringDialog) obj2).dismiss();
                return Unit.a;
            case 18:
                return obj2;
            case 19:
                yb9 yb9Var = (yb9) obj2;
                return Integer.valueOf(e94.A(yb9Var, yb9Var.k));
            case 20:
                int i10 = SeriesBookActivity.E;
                ((SeriesBookActivity) obj2).finish();
                return Unit.a;
            case 21:
                ((SeriesBookDialog) obj2).dismissAllowingStateLoss();
                return Unit.a;
            case 22:
                ((qv7) obj2).invoke();
                return Unit.a;
            case 23:
                ((com.newleaf.app.android.victor.hall.series.c) ((SeriesBookFragment) obj2).l()).k(true);
                return Unit.a;
            case 24:
                int i11 = SeriesSecondaryListActivity.F;
                ((SeriesSecondaryListActivity) obj2).finish();
                return Unit.a;
            case 25:
                ((b) ((SeriesSecondaryListFragment) obj2).l()).j(true);
                return Unit.a;
            case 26:
                Lazy lazy = ((we9) obj2).a;
                String string = ((SharedPreferences) lazy.getValue()).getString("_jserror_uid", null);
                if (string != null) {
                    return string;
                }
                StringBuilder sb = new StringBuilder(16);
                while (i3 < 16) {
                    sb.append("0123456789abcdefghijklmnopqrstuvwxyz".charAt(Random.Default.nextInt(36)));
                    i3++;
                }
                String strConcat = "uid_".concat(sb.toString());
                ((SharedPreferences) lazy.getValue()).edit().putString("_jserror_uid", strConcat).apply();
                return strConcat;
            case 27:
                ak9 ak9Var = (ak9) obj2;
                return ak9Var.a.compileStatement(ak9Var.b());
            case 28:
                int i12 = ShimmerView.q;
                return new yz7((ShimmerView) obj2, 21);
            default:
                SkuDetail skuDetail = (SkuDetail) obj2;
                ArrayList arrayList2 = tm9.b;
                if (skuDetail.getCount_down() <= 0) {
                    return Unit.a;
                }
                int size = arrayList2.size();
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i3);
                    i3++;
                    SkuDetail skuDetail2 = (SkuDetail) obj;
                    if (skuDetail2.getGid() == skuDetail.getGid() && skuDetail2.getType() == skuDetail.getType() && Intrinsics.b(skuDetail2.getProduct_id(), skuDetail.getProduct_id())) {
                        break;
                    }
                }
                SkuDetail skuDetail3 = (SkuDetail) obj;
                if (skuDetail3 == null) {
                    arrayList2.add(skuDetail);
                } else {
                    skuDetail3.setCount_down(skuDetail.getCount_down());
                }
                fr5 fr5Var = tm9.a;
                if (fr5Var == null && fr5Var == null) {
                    try {
                        Activity activityE = os6.a.e();
                        AppCompatActivity appCompatActivity = activityE instanceof AppCompatActivity ? (AppCompatActivity) activityE : null;
                        if (appCompatActivity != null) {
                            fr5 fr5Var2 = new fr5(15);
                            tm9.a = fr5Var2;
                            ab6 ab6Var = ct1.a;
                            if (ab6Var.B().containsKey(1000)) {
                                Object obj3 = ab6Var.B().get(1000);
                                obj3.getClass();
                                bt1Var = (bt1) obj3;
                            } else {
                                bt1Var = new bt1(1000);
                                ab6Var.B().put(1000, bt1Var);
                            }
                            bt1Var.b(appCompatActivity, 0L, fr5Var2);
                            break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return Unit.a;
        }
    }
}
