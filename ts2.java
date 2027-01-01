package defpackage;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.v;
import com.crazymaple.apm.runtime.incident.a;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.library.bean.CouponBean;
import com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsFragment;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.adjoe.core.net.c1;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.internal.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ts2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ts2(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, String str, String str2, String str3, AdObject adObject) {
        this.a = 2;
        this.b = handleInvocationsFromAdViewer;
        this.d = str;
        this.c = str2;
        this.e = str3;
        this.f = adObject;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x028d  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        en5 en5Var;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.b;
                RankTag rankTag = (RankTag) this.c;
                String str2 = (String) this.d;
                h85 h85Var = (h85) this.e;
                us2 us2Var = (us2) this.f;
                c cVar = lt8.a;
                int i2 = eVar.a + 1;
                String book_id = eVar.b.getBook_id();
                if (book_id == null) {
                    book_id = "";
                }
                c.Q0(cVar, "popular_post", i2, book_id, rankTag != null ? rankTag.getRankingPeriod() : -1, str2, 96);
                int i3 = FilterRankingBookActivity.G;
                Context context = h85Var.d.getContext();
                context.getClass();
                p57.k(context, null, eVar.c, eVar.f3481i, eVar.d, 1, us2Var.a.n, rankTag != null ? rankTag.getRankingPeriod() : -1, 0, null, null, 1794);
                return Unit.a;
            case 1:
                mt2 mt2Var = (mt2) this.b;
                n85 n85Var = (n85) this.c;
                lt2 lt2Var = (lt2) this.d;
                kt2 kt2Var = (kt2) this.e;
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) this.f;
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar2 = mt2Var.a;
                int i4 = cVar2.n;
                int i5 = FilterTagBookActivity.H;
                Context context2 = n85Var.d.getContext();
                context2.getClass();
                int i6 = lt2Var.c;
                TagBean tagBean = lt2Var.a;
                String tagName = tagBean.getTagName();
                String str3 = tagName == null ? "" : tagName;
                int position = kt2Var.getPosition(holder) + 1;
                String tagId = tagBean.getTagId();
                String str4 = tagId == null ? "" : tagId;
                int i7 = lt2Var.d + 1;
                int i8 = lt2Var.b;
                Integer numQ = cVar2.q();
                q57.g(context2, null, str3, i6, 2, i4, "popular_tag", null, str4, Integer.valueOf(i7), Integer.valueOf(position), Integer.valueOf(numQ != null ? numQ.intValue() : 0), Integer.valueOf(i8), cVar2.s(), null, tagBean.getGenreListText(), 16514);
                return Unit.a;
            case 2:
                return HandleInvocationsFromAdViewer.invoke$lambda$0((HandleInvocationsFromAdViewer) this.b, (String) this.d, (String) this.c, (String) this.e, (AdObject) this.f);
            case 3:
                cn5 cn5Var = (cn5) this.b;
                en5 en5Var2 = (en5) this.c;
                String str5 = (String) this.d;
                fr frVar = (fr) this.e;
                String str6 = (String) this.f;
                vq vqVar = cn5Var.a;
                ts tsVar = vqVar.c;
                en5Var2.getClass();
                String str7 = en5Var2.a;
                boolean z = en5Var2.f;
                in5 in5Var = en5Var2.d;
                long j = en5Var2.c;
                str5.getClass();
                str6.getClass();
                if (((Boolean) cn5Var.b.invoke()).booleanValue()) {
                    cn5Var.e().put("hang_ms", j).put("freeze_ms", in5Var.d);
                    if (z) {
                        cn5Var.e().remove("hang_ms");
                        if (tsVar.e.f) {
                            JSONObject jSONObjectE = cn5Var.e();
                            jSONObjectE.getClass();
                            if (z) {
                                en5Var = en5Var2;
                                str = str5;
                                if (j >= in5Var.c && !Intrinsics.b(jSONObjectE.optString("last_recovered_lag_id"), str7)) {
                                    jSONObjectE.put("last_recovered_lag_id", str7);
                                    if (j < in5Var.d) {
                                        jSONObjectE.put("lag_report_count", jSONObjectE.optLong("lag_report_count") + 1).put("lag_report_total_ms", jSONObjectE.optLong("lag_report_total_ms") + j);
                                    } else {
                                        jSONObjectE.put("freeze_recovered_count", jSONObjectE.optLong("freeze_recovered_count") + 1);
                                    }
                                }
                            } else {
                                en5Var = en5Var2;
                                str = str5;
                            }
                        } else {
                            en5Var = en5Var2;
                            str = str5;
                        }
                    } else {
                        en5Var = en5Var2;
                        str = str5;
                    }
                    vqVar.j.b();
                    if (tsVar.e.f) {
                        ((a) cn5Var.r.getValue()).b(en5Var, str, frVar, str6);
                    }
                }
                return Unit.a;
            case 4:
                CouponBean couponBean = (CouponBean) this.b;
                MyCouponsFragment myCouponsFragment = (MyCouponsFragment) this.c;
                QuickMultiTypeViewHolder.Holder holder2 = (QuickMultiTypeViewHolder.Holder) this.d;
                js6 js6Var = (js6) this.e;
                FragmentActivity fragmentActivity = (FragmentActivity) this.f;
                String str8 = couponBean.getStartAt() > 0 ? "unavailable" : "available";
                String strValueOf = String.valueOf(couponBean.getStartAt() > 0 ? (int) couponBean.getStartAt() : couponBean.getExpiredAt());
                v layoutManager = ((v04) myCouponsFragment.k()).r.getLayoutManager();
                lt8.a.t0("click", couponBean.getBook_id(), (layoutManager != null ? layoutManager.getPosition(holder2.getDataBinding().d) : 0) + 1, couponBean.getRemain(), str8, strValueOf, couponBean.getHave_trailer(), couponBean.getBookRange() == 3 ? "universal_movie_ticket" : "movie_ticket", couponBean.getBookRange() == 3 ? "discover" : "player");
                if (couponBean.getBookRange() == 3) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_COUPONS_ACTIVITY_CLICK_UNIVERSAL_COUPON).post("");
                    FragmentActivity activity = myCouponsFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                    return Unit.a;
                }
                if (couponBean.getStartAt() <= 0 || couponBean.getHave_trailer()) {
                    com.newleaf.app.android.victor.common.a.f(fragmentActivity, couponBean.getBook_id(), couponBean.getBook_type(), null, null, "props_management", false, 97001, ji1.j(1, 97001, js6Var.getPosition(holder2) + 1), couponBean.getStart_play(), null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536869212);
                    return Unit.a;
                }
                rea.j(myCouponsFragment.getString(R.string.trailer_not_video_play_tips));
                return Unit.a;
            case 5:
                cr crVar = (cr) this.b;
                zb7 zb7Var = (zb7) this.c;
                zb7 zb7Var2 = (zb7) this.d;
                VictorApplication victorApplication = (VictorApplication) this.e;
                yb7 yb7Var = (yb7) this.f;
                fi4 fi4Var = fi4.f;
                if (crVar.a) {
                    try {
                        xz8.G("install.control");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        break;
                    } catch (Throwable unused) {
                    }
                }
                if (zb7Var != null) {
                    try {
                        com.crazymaple.apm.runtime.internal.a aVar = zb7Var.a;
                        if (aVar != null) {
                            aVar.c();
                        }
                    } catch (Throwable th) {
                        synchronized (fi4Var) {
                            if (fi4.g == zb7Var2) {
                                fi4.g = null;
                                break;
                            }
                            com.crazymaple.apm.runtime.internal.a aVar2 = zb7Var2.a;
                            if (aVar2 != null) {
                                aVar2.c();
                            }
                            throw th;
                        }
                    }
                }
                if (fi4.g != zb7Var2) {
                    return Unit.a;
                }
                com.crazymaple.apm.runtime.internal.a aVar3 = new com.crazymaple.apm.runtime.internal.a(victorApplication, yb7Var);
                zb7Var2.a = aVar3;
                String str9 = (String) aVar3.f741i.getValue();
                String str10 = victorApplication.getApplicationInfo().processName;
                str10.getClass();
                str9.getClass();
                if (StringsKt.V(str9) || !str9.equals(str10)) {
                    synchronized (fi4Var) {
                        if (fi4.g == zb7Var2) {
                            fi4.g = null;
                        }
                        break;
                    }
                    aVar3.c();
                    return Unit.a;
                }
                if (fi4.g != zb7Var2) {
                    return Unit.a;
                }
                aVar3.d(new t97(4, zb7Var2, aVar3));
                if (crVar.a) {
                    try {
                        xz8.G("install.complete");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                return Unit.a;
            case 6:
                ((g) this.b).a((c1) this.c, (Context) this.d, (FrameLayout) this.e, (PlaytimePartnerApp.ClickListener) this.f);
                return null;
            default:
                ((g) this.b).a((PlaytimeParams) this.c, (Context) this.d, (FrameLayout) this.e, (PlaytimePartnerApp.ViewListener) this.f);
                return null;
        }
    }

    public /* synthetic */ ts2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
