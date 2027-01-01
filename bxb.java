package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.aliyun.player.AliPlayer;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.reelshort.comic.bookdetails.ComicBookDetailActivity;
import com.facebook.g0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzdx;
import com.google.android.gms.internal.play_billing.zzdy;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.out.MBConfiguration;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PayRetentionComment;
import com.newleaf.app.android.victor.bean.PayRetentionPopupConfig;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$PromotionKind;
import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$Variant;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bxb {
    public static final u03 a = new u03(5);
    public static final boolean[] b = new boolean[3];
    public static final aca c = new aca(0, new long[0], new Object[0]);
    public static ExecutorService d;
    public static WeakReference e;
    public static String f;
    public static int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static AliPlayer f389h;

    public static String A() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    public static String B(int i2, Context context) {
        if (i2 == -1) {
            return "UNKNOWN";
        }
        try {
            i2 = context.getResources().getResourceEntryName(i2);
            return i2;
        } catch (Exception unused) {
            return dv9.h("?", i2);
        }
    }

    public static String C(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static int D() {
        Integer intOrNull;
        Lazy lazy = s2b.a;
        try {
            String str = "pay_retention_popup_show_count_" + xxa.a.A();
            String strE = s2b.k().e(str);
            List listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            if (TextUtils.equals((CharSequence) CollectionsKt.R(0, listSplit$default), s2b.l())) {
                String str2 = (String) CollectionsKt.R(1, listSplit$default);
                if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
                    return intOrNull.intValue();
                }
            } else if (strE.length() > 0) {
                s2b.k().c().t(str);
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:78:0x0163  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0108, code lost:
    
        if (r0.equals("-6") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0111, code lost:
    
        if (r0.equals("-5") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0114, code lost:
    
        defpackage.rea.g(com.newleaf.app.android.victor.R.string.net_request_failed_toast);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void E(com.newleaf.app.android.victor.net.exception.ErrException r2) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxb.E(com.newleaf.app.android.victor.net.exception.ErrException):void");
    }

    public static boolean F(String str) {
        np npVar = pqb.a;
        Set<op> setUnmodifiableSet = Collections.unmodifiableSet(op.c);
        HashSet<op> hashSet = new HashSet();
        for (op opVar : setUnmodifiableSet) {
            if (opVar.a.equals(str)) {
                hashSet.add(opVar);
            }
        }
        if (hashSet.isEmpty()) {
            my5.h("Unknown feature ".concat(str));
            return false;
        }
        for (op opVar2 : hashSet) {
            if (opVar2.a() || opVar2.b()) {
                return true;
            }
        }
        return false;
    }

    public static void G(Context context, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, String str6, Boolean bool) {
        context.getClass();
        str.getClass();
        str2.getClass();
        Intent intent = new Intent(context, (Class<?>) ComicBookDetailActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("book_id", str2);
        intent.putExtra("shelf_id", num);
        intent.putExtra("play_trace_id", str3);
        intent.putExtra("report_info", str4);
        intent.putExtra(RequestParameters.POSITION, str5);
        intent.putExtra("hall_data_id", num2);
        intent.putExtra("first_channel_id", num3);
        intent.putExtra("second_channel_id", str6);
        intent.putExtra("is_from_deeplink", bool);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static void H(FragmentActivity fragmentActivity) {
        fragmentActivity.startActivity(new Intent(fragmentActivity, (Class<?>) PrivacySettingsDetailActivity.class).putExtra("_pre_page_name", "setting"));
    }

    public static l1b I(String str) {
        Collection collectionL0;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            List<String> listSplit = new Regex("\\.").split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        collectionL0 = EmptyList.INSTANCE;
                        break;
                    }
                    if (listIterator.previous().length() != 0) {
                        collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                collectionL0 = EmptyList.INSTANCE;
                break;
            }
            String[] strArr = (String[]) collectionL0.toArray(new String[0]);
            if (strArr.length == 0) {
                return null;
            }
            int length = strArr.length;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i2 < length) {
                if (i2 == 0) {
                    i3 = Integer.parseInt(strArr[0]);
                } else if (i2 != 1) {
                    i5 = i2 != 2 ? (i5 * 100) + Integer.parseInt(strArr[i2]) : Integer.parseInt(strArr[2]);
                } else {
                    i4 = Integer.parseInt(strArr[1]);
                }
                i2++;
            }
            return new l1b(i3, i4, i5);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final byte[] J(InputStream inputStream) throws IOException {
        inputStream.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        q(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static int K(int i2, gl7 gl7Var) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return gl7Var.t() + 1;
            case 7:
                return gl7Var.z() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    public static void L(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, int i2, ShowPayMethodBean showPayMethodBean, List list, Integer num2, Integer num3) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", str2);
        linkedHashMapN.put("_page_name", str3);
        linkedHashMapN.put("_order_src", str4);
        linkedHashMapN.put("_story_id", str5);
        linkedHashMapN.put("_chap_id", str6);
        linkedHashMapN.put("_chap_order_id", num);
        linkedHashMapN.put("t_book_id", str7);
        linkedHashMapN.put("play_trace_id", str10);
        linkedHashMapN.put("clip_id", str8);
        yz0.t(linkedHashMapN, "click_clip_id", str9, i2, "choose_pay_method");
        linkedHashMapN.put("show_pay_method_list", showPayMethodBean);
        linkedHashMapN.put("channel_discount_info", list);
        linkedHashMapN.put("ui_type", num2);
        linkedHashMapN.put("retain_ui_type", num3);
        lt8.a.I("m_custom_event", "pay_method_choose_stat_v2", linkedHashMapN);
    }

    public static ola M(ola olaVar, String[] strArr, Map map) {
        int i2 = 0;
        if (olaVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (ola) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                ola olaVar2 = new ola();
                int length = strArr.length;
                while (i2 < length) {
                    olaVar2.a((ola) map.get(strArr[i2]));
                    i2++;
                }
                return olaVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                olaVar.a((ola) map.get(strArr[0]));
                return olaVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i2 < length2) {
                    olaVar.a((ola) map.get(strArr[i2]));
                    i2++;
                }
            }
        }
        return olaVar;
    }

    public static final void N(LottieAnimationView lottieAnimationView, boolean z) {
        Context context = lottieAnimationView.getContext();
        context.getClass();
        qba qbaVar = (qba) context;
        EventDispatcher eventDispatcherS = jr0.s(qbaVar, lottieAnimationView.getId());
        if (eventDispatcherS != null) {
            eventDispatcherS.d(new td7(qbaVar.b, lottieAnimationView.getId(), 0, z));
        }
    }

    public static final long O(long j, long j2) {
        float fD = mm9.d(j);
        long j3 = w59.a;
        if (j2 == j3) {
            j2b.h("ScaleFactor is unspecified");
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * fD;
        float fB = mm9.b(j);
        if (j2 != j3) {
            return b(fIntBitsToFloat, Float.intBitsToFloat((int) (j2 & 4294967295L)) * fB);
        }
        j2b.h("ScaleFactor is unspecified");
        return 0L;
    }

    public static boolean P(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.FIXED;
        return (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour6)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour5));
    }

    public static final boolean Q(String str, Function0 function0) {
        try {
            boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
            if (!zBooleanValue) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static zzdy R(Context context, String str, String str2) {
        String strValueOf;
        zzdx zzdxVarZza = zzdy.zza();
        zzdxVarZza.zzd(str);
        zzdxVarZza.zze(24);
        zzdxVarZza.zzb(context.getPackageName());
        zzdxVarZza.zzc(str2);
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            zzc.zzo("DelegationApiParamsBuilder", "No version code is found!");
            strValueOf = null;
        }
        if (strValueOf != null) {
            zzdxVarZza.zza(strValueOf);
        }
        return (zzdy) zzdxVarZza.zzi();
    }

    public static final long a(float f2, float f3) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f3)) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
        int i2 = w59.b;
        return jFloatToIntBits;
    }

    public static final long b(float f2, float f3) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f3)) & 4294967295L) | (Float.floatToIntBits(f2) << 32);
        int i2 = mm9.d;
        return jFloatToIntBits;
    }

    public static void c() {
        Lazy lazy = s2b.a;
        int iD = D() + 1;
        try {
            String str = "pay_retention_popup_show_count_" + xxa.a.A();
            s2b.k().j(str, s2b.l() + SubSlotAdStatusManager.SPLIT_S + iD);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x018c  */
    /* JADX WARN: Code duplicated, block: B:134:0x018f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0194  */
    /* JADX WARN: Code duplicated, block: B:138:0x0197  */
    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static gn7 d(SkuDetail skuDetail, PayPromotionItem payPromotionItem, PayWays payWays) {
        PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind;
        String strValueOf;
        fn7 fn7Var;
        int i2;
        fn7 fn7Var2;
        PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind2;
        PayRetentionPopupHelper$Variant payRetentionPopupHelper$Variant;
        Object obj;
        Object obj2;
        List listV;
        PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind3;
        PayRetentionPopupConfig retention_popup_config;
        List<PayRetentionComment> comments = null;
        String type = payPromotionItem != null ? payPromotionItem.getType() : null;
        if (type == null) {
            type = "";
        }
        String lowerCase = type.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "points":
                payRetentionPopupHelper$PromotionKind = PayRetentionPopupHelper$PromotionKind.DIAMOND;
                break;
            case "first_discount":
                payRetentionPopupHelper$PromotionKind = PayRetentionPopupHelper$PromotionKind.DISCOUNT;
                break;
            case "bonus":
                payRetentionPopupHelper$PromotionKind = PayRetentionPopupHelper$PromotionKind.BONUS;
                break;
            case "discount":
                payRetentionPopupHelper$PromotionKind = PayRetentionPopupHelper$PromotionKind.DISCOUNT;
                break;
            default:
                payRetentionPopupHelper$PromotionKind = null;
                break;
        }
        int i3 = 0;
        if (payRetentionPopupHelper$PromotionKind != null) {
            if (skuDetail == null || payPromotionItem == null) {
                strValueOf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            } else {
                int i4 = hn7.$EnumSwitchMapping$1[payRetentionPopupHelper$PromotionKind.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            strValueOf = payPromotionItem.getDiscount_text();
                            if (strValueOf == null) {
                                strValueOf = "";
                            }
                            if (strValueOf.length() == 0) {
                            }
                        } else if (i4 != 4) {
                            l2c.g();
                            return null;
                        }
                        strValueOf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                    } else if (payPromotionItem.getDiscount_nums() <= 0) {
                        strValueOf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                    } else {
                        strValueOf = String.valueOf(payPromotionItem.getDiscount_nums());
                    }
                } else if (skuDetail.getCoins() == 0 && skuDetail.getBonus() == 0) {
                    strValueOf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                } else {
                    int bonus = skuDetail.getBonus();
                    float discount_rate = payPromotionItem.getDiscount_rate() * (skuDetail.getType() == 19 ? skuDetail.getCoins() : skuDetail.getCoins() + skuDetail.getBonus());
                    int i5 = bonus + (discount_rate < 1.0f ? 0 : (int) discount_rate);
                    if (i5 <= 0) {
                        strValueOf = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                    } else {
                        strValueOf = String.valueOf(i5);
                    }
                }
            }
            if (strValueOf.length() == 0 || strValueOf.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                fn7Var = null;
            } else {
                int i6 = hn7.$EnumSwitchMapping$1[payRetentionPopupHelper$PromotionKind.ordinal()];
                if (i6 == 1) {
                    i2 = xxa.a.n0() ? R.drawable.pay_retention_star : R.drawable.pay_retention_coins;
                } else if (i6 == 2) {
                    i2 = R.drawable.pay_retention_gems;
                } else if (i6 == 3) {
                    i2 = R.drawable.pay_retention_discount;
                } else if (i6 != 4) {
                    l2c.g();
                    return null;
                }
                fn7Var = new fn7(payRetentionPopupHelper$PromotionKind, i2, strValueOf);
            }
        } else {
            fn7Var = null;
        }
        PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind4 = fn7Var != null ? fn7Var.a : null;
        if (skuDetail != null) {
            PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind5 = PayRetentionPopupHelper$PromotionKind.BONUS;
            if (payRetentionPopupHelper$PromotionKind4 == payRetentionPopupHelper$PromotionKind5 || skuDetail.getBonus() <= 0) {
                int realRate = skuDetail.getRealRate();
                Integer numValueOf = Integer.valueOf(realRate);
                if (realRate <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : skuDetail.getDiscount_off();
                if (iIntValue > 0) {
                    fn7Var2 = new fn7(PayRetentionPopupHelper$PromotionKind.DISCOUNT, R.drawable.pay_retention_discount, dv9.f(iIntValue, "% OFF"));
                } else {
                    fn7Var2 = null;
                }
            } else {
                fn7Var2 = new fn7(payRetentionPopupHelper$PromotionKind5, R.drawable.pay_retention_coins, String.valueOf(skuDetail.getBonus()));
            }
        } else {
            fn7Var2 = null;
        }
        PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind6 = fn7Var != null ? fn7Var.a : null;
        PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind7 = PayRetentionPopupHelper$PromotionKind.BONUS;
        if (payRetentionPopupHelper$PromotionKind6 == payRetentionPopupHelper$PromotionKind7) {
            if (fn7Var != null) {
                payRetentionPopupHelper$PromotionKind2 = fn7Var.a;
            } else {
                payRetentionPopupHelper$PromotionKind2 = null;
            }
            if (payRetentionPopupHelper$PromotionKind2 == PayRetentionPopupHelper$PromotionKind.DISCOUNT) {
                payRetentionPopupHelper$Variant = PayRetentionPopupHelper$Variant.BONUS_DISCOUNT;
            } else {
                payRetentionPopupHelper$Variant = PayRetentionPopupHelper$Variant.BONUS;
            }
        } else if ((fn7Var2 != null ? fn7Var2.a : null) == payRetentionPopupHelper$PromotionKind7) {
            if (fn7Var != null) {
                payRetentionPopupHelper$PromotionKind2 = fn7Var.a;
            } else {
                payRetentionPopupHelper$PromotionKind2 = null;
            }
            if (payRetentionPopupHelper$PromotionKind2 == PayRetentionPopupHelper$PromotionKind.DISCOUNT) {
                payRetentionPopupHelper$Variant = PayRetentionPopupHelper$Variant.BONUS_DISCOUNT;
            } else {
                payRetentionPopupHelper$Variant = PayRetentionPopupHelper$Variant.BONUS;
            }
        } else {
            payRetentionPopupHelper$Variant = (fn7Var != null ? fn7Var.a : null) == PayRetentionPopupHelper$PromotionKind.DISCOUNT ? PayRetentionPopupHelper$Variant.DISCOUNT : (fn7Var != null ? fn7Var.a : null) == PayRetentionPopupHelper$PromotionKind.DIAMOND ? PayRetentionPopupHelper$Variant.DIAMOND : PayRetentionPopupHelper$Variant.FALLBACK;
        }
        ArrayList arrayListV = oz.v(new fn7[]{fn7Var, fn7Var2});
        int i7 = hn7.$EnumSwitchMapping$0[payRetentionPopupHelper$Variant.ordinal()];
        if (i7 == 1) {
            fn7[] fn7VarArr = new fn7[2];
            int size = arrayListV.size();
            int i8 = 0;
            do {
                if (i8 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayListV.get(i8);
                i8++;
            } while (((fn7) obj).a != PayRetentionPopupHelper$PromotionKind.BONUS);
            fn7VarArr[0] = obj;
            int size2 = arrayListV.size();
            do {
                if (i3 >= size2) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayListV.get(i3);
                i3++;
            } while (((fn7) obj2).a != PayRetentionPopupHelper$PromotionKind.DISCOUNT);
            fn7VarArr[1] = obj2;
            listV = oz.v(fn7VarArr);
        } else if (i7 == 2) {
            ArrayList arrayList = new ArrayList();
            int size3 = arrayListV.size();
            while (i3 < size3) {
                Object obj3 = arrayListV.get(i3);
                i3++;
                if (((fn7) obj3).a == PayRetentionPopupHelper$PromotionKind.BONUS) {
                    arrayList.add(obj3);
                }
            }
            listV = CollectionsKt.l0(arrayList, 1);
        } else if (i7 == 3) {
            ArrayList arrayList2 = new ArrayList();
            int size4 = arrayListV.size();
            while (i3 < size4) {
                Object obj4 = arrayListV.get(i3);
                i3++;
                if (((fn7) obj4).a == PayRetentionPopupHelper$PromotionKind.DISCOUNT) {
                    arrayList2.add(obj4);
                }
            }
            listV = CollectionsKt.l0(arrayList2, 1);
        } else if (i7 == 4) {
            ArrayList arrayList3 = new ArrayList();
            int size5 = arrayListV.size();
            while (i3 < size5) {
                Object obj5 = arrayListV.get(i3);
                i3++;
                if (((fn7) obj5).a == PayRetentionPopupHelper$PromotionKind.DIAMOND) {
                    arrayList3.add(obj5);
                }
            }
            listV = CollectionsKt.l0(arrayList3, 1);
        } else {
            if (i7 != 5) {
                l2c.g();
                return null;
            }
            listV = EmptyList.INSTANCE;
        }
        if (fn7Var == null || (payRetentionPopupHelper$PromotionKind3 = fn7Var.a) == null) {
            payRetentionPopupHelper$PromotionKind3 = PayRetentionPopupHelper$PromotionKind.NONE;
        }
        if (payWays != null && (retention_popup_config = payWays.getRetention_popup_config()) != null) {
            comments = retention_popup_config.getComments();
        }
        if (comments == null) {
            comments = EmptyList.INSTANCE;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj6 : comments) {
            String content = ((PayRetentionComment) obj6).getContent();
            if (content != null && content.length() != 0) {
                arrayList4.add(obj6);
            }
        }
        List<PayRetentionComment> listC = a.c(arrayList4);
        ArrayList arrayList5 = new ArrayList(dd1.o(listC, 10));
        for (PayRetentionComment payRetentionComment : listC) {
            String avatar = payRetentionComment.getAvatar();
            String content2 = payRetentionComment.getContent();
            if (content2 == null) {
                content2 = "";
            }
            arrayList5.add(new en7(avatar, content2));
        }
        return new gn7(payRetentionPopupHelper$Variant, payRetentionPopupHelper$PromotionKind3, listV, arrayList5);
    }

    public static boolean e(PayWays payWays, PurchaseItem purchaseItem, gn7 gn7Var) {
        PayRetentionPopupConfig retention_popup_config;
        if (purchaseItem.getReport_channel() == 1000001) {
            return false;
        }
        if ((gn7Var.a == PayRetentionPopupHelper$Variant.FALLBACK && gn7Var.d.isEmpty()) || payWays == null || (retention_popup_config = payWays.getRetention_popup_config()) == null) {
            return false;
        }
        int daily_limit = retention_popup_config.getDaily_limit();
        return daily_limit < 0 || D() < daily_limit;
    }

    public static boolean f(gl7 gl7Var, wp3 wp3Var, int i2, sp3 sp3Var) {
        long jV = gl7Var.v();
        long j = jV >>> 16;
        if (j != i2) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i3 = (int) ((jV >> 12) & 15);
        int i4 = (int) ((jV >> 8) & 15);
        int i5 = (int) ((jV >> 4) & 15);
        int i6 = (int) ((jV >> 1) & 7);
        boolean z2 = (jV & 1) == 1;
        if (i5 <= 7) {
            if (i5 != wp3Var.f4508h - 1) {
                return false;
            }
        } else if (i5 > 10 || wp3Var.f4508h != 2) {
            return false;
        }
        if (!(i6 == 0 || i6 == wp3Var.j) || z2) {
            return false;
        }
        try {
            long jA = gl7Var.A();
            if (!z) {
                jA *= (long) wp3Var.c;
            }
            sp3Var.b = jA;
            int iK = K(i3, gl7Var);
            if (iK == -1 || iK > wp3Var.c) {
                return false;
            }
            int i7 = wp3Var.f;
            if (i4 != 0) {
                if (i4 <= 11) {
                    if (i4 != wp3Var.g) {
                        return false;
                    }
                } else if (i4 != 12) {
                    if (i4 > 14) {
                        return false;
                    }
                    int iZ = gl7Var.z();
                    if (i4 == 14) {
                        iZ *= 10;
                    }
                    if (iZ != i7) {
                        return false;
                    }
                } else if (gl7Var.t() * 1000 != i7) {
                    return false;
                }
            }
            int iT = gl7Var.t();
            int i8 = gl7Var.b;
            byte[] bArr = gl7Var.a;
            int i9 = i8 - 1;
            int i10 = 0;
            for (int i11 = gl7Var.b; i11 < i9; i11++) {
                i10 = jya.m[i10 ^ (bArr[i11] & 255)];
            }
            int i12 = jya.a;
            return iT == i10;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void g(String str, boolean z) {
        if (z) {
            return;
        }
        zg0.p(str);
    }

    public static void h(boolean z) {
        if (z) {
            return;
        }
        gx8.c();
    }

    public static void i(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            kd4.l();
        }
    }

    public static void j(mo1 mo1Var, et5 et5Var, lo1 lo1Var) {
        lo1Var.o = -1;
        tn1 tn1Var = lo1Var.N;
        tn1 tn1Var2 = lo1Var.M;
        tn1 tn1Var3 = lo1Var.K;
        tn1 tn1Var4 = lo1Var.L;
        tn1 tn1Var5 = lo1Var.J;
        lo1Var.p = -1;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = mo1Var.U[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 && lo1Var.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
            int i2 = tn1Var5.g;
            int iU = mo1Var.u() - tn1Var4.g;
            tn1Var5.f4215i = et5Var.k(tn1Var5);
            tn1Var4.f4215i = et5Var.k(tn1Var4);
            et5Var.d(tn1Var5.f4215i, i2);
            et5Var.d(tn1Var4.f4215i, iU);
            lo1Var.o = 2;
            lo1Var.a0 = i2;
            int i3 = iU - i2;
            lo1Var.W = i3;
            int i4 = lo1Var.d0;
            if (i3 < i4) {
                lo1Var.W = i4;
            }
        }
        if (mo1Var.U[1] == constraintWidget$DimensionBehaviour2 || lo1Var.U[1] != ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i5 = tn1Var3.g;
        int iO = mo1Var.o() - tn1Var2.g;
        tn1Var3.f4215i = et5Var.k(tn1Var3);
        tn1Var2.f4215i = et5Var.k(tn1Var2);
        et5Var.d(tn1Var3.f4215i, i5);
        et5Var.d(tn1Var2.f4215i, iO);
        if (lo1Var.c0 > 0 || lo1Var.i0 == 8) {
            tp9 tp9VarK = et5Var.k(tn1Var);
            tn1Var.f4215i = tp9VarK;
            et5Var.d(tp9VarK, lo1Var.c0 + i5);
        }
        lo1Var.p = 2;
        lo1Var.b0 = i5;
        int i6 = iO - i5;
        lo1Var.X = i6;
        int i7 = lo1Var.e0;
        if (i6 < i7) {
            lo1Var.X = i7;
        }
    }

    public static void k(le6 le6Var) {
        le6Var.getClass();
    }

    public static void l(String str, boolean z) {
        if (z) {
            return;
        }
        j2b.h(str);
    }

    public static void m(boolean z) {
        if (z) {
            return;
        }
        g0.e();
    }

    public static void n(Object obj) {
        if (obj != null) {
            return;
        }
        g0.e();
    }

    public static void o(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.h(str);
    }

    public static nn0 p(mn0 mn0Var, Drawable drawable, int i2, int i3) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i2 != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i3 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i2 = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i3 = current.getIntrinsicHeight();
                    }
                    Lock lock = xia.d;
                    lock.lock();
                    Bitmap bitmapG = mn0Var.g(i2, i3, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(bitmapG);
                        current.setBounds(0, 0, i2, i3);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = bitmapG;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    current.toString();
                }
                z = true;
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                current.toString();
            }
            bitmap = null;
            z = true;
        }
        if (!z) {
            mn0Var = a;
        }
        return nn0.b(mn0Var, bitmap);
    }

    public static final long q(InputStream inputStream, OutputStream outputStream) throws IOException {
        inputStream.getClass();
        byte[] bArr = new byte[8192];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static AdError s(int i2, String str) {
        return new AdError(i2, str, "com.google.ads.mediation.mintegral");
    }

    public static AdError t(int i2, String str) {
        return new AdError(i2, str, MBConfiguration.LOG_TAG);
    }

    public static xab u(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                my5.h(ij6.m(cls, "Cannot create an instance of "));
                return null;
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (xab) objNewInstance;
            } catch (IllegalAccessException e2) {
                x7c.o(ij6.m(cls, "Cannot create an instance of "), e2);
                return null;
            } catch (InstantiationException e3) {
                x7c.o(ij6.m(cls, "Cannot create an instance of "), e3);
                return null;
            }
        } catch (NoSuchMethodException e4) {
            x7c.o(ij6.m(cls, "Cannot create an instance of "), e4);
            return null;
        }
    }

    public static final boolean v(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static String w(List list) {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) ",");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static asb x(lo1 lo1Var, int i2, ArrayList arrayList, asb asbVar) {
        int i3;
        int i4 = i2 == 0 ? lo1Var.s0 : lo1Var.t0;
        if (i4 != -1 && (asbVar == null || i4 != asbVar.b)) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                asb asbVar2 = (asb) arrayList.get(i5);
                if (asbVar2.b == i4) {
                    if (asbVar != null) {
                        asbVar.c(i2, asbVar2);
                        arrayList.remove(asbVar);
                    }
                    asbVar = asbVar2;
                    break;
                }
            }
        } else if (i4 != -1) {
            return asbVar;
        }
        if (asbVar == null) {
            if (lo1Var instanceof si4) {
                si4 si4Var = (si4) lo1Var;
                int i6 = 0;
                while (true) {
                    if (i6 >= si4Var.v0) {
                        i3 = -1;
                        break;
                    }
                    lo1 lo1Var2 = si4Var.u0[i6];
                    if ((i2 == 0 && (i3 = lo1Var2.s0) != -1) || (i2 == 1 && (i3 = lo1Var2.t0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        asb asbVar3 = (asb) arrayList.get(i7);
                        if (asbVar3.b == i3) {
                            asbVar = asbVar3;
                            break;
                        }
                    }
                }
            }
            if (asbVar == null) {
                asbVar = new asb();
                asbVar.a = new ArrayList();
                asbVar.d = null;
                asbVar.e = -1;
                int i8 = asb.f;
                asb.f = i8 + 1;
                asbVar.b = i8;
                asbVar.c = i2;
            }
            arrayList.add(asbVar);
        }
        ArrayList arrayList2 = asbVar.a;
        if (arrayList2.contains(lo1Var)) {
            return asbVar;
        }
        arrayList2.add(lo1Var);
        if (lo1Var instanceof tc4) {
            tc4 tc4Var = (tc4) lo1Var;
            tc4Var.x0.c(tc4Var.y0 == 0 ? 1 : 0, asbVar, arrayList);
        }
        int i9 = asbVar.b;
        if (i2 == 0) {
            lo1Var.s0 = i9;
            lo1Var.J.c(i2, asbVar, arrayList);
            lo1Var.L.c(i2, asbVar, arrayList);
        } else {
            lo1Var.t0 = i9;
            lo1Var.K.c(i2, asbVar, arrayList);
            lo1Var.N.c(i2, asbVar, arrayList);
            lo1Var.M.c(i2, asbVar, arrayList);
        }
        lo1Var.Q.c(i2, asbVar, arrayList);
        return asbVar;
    }

    public static yr8[] y(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        yr8[] yr8VarArr = new yr8[bundleArr.length];
        for (int i2 = 0; i2 < bundleArr.length; i2++) {
            Bundle bundle = bundleArr[i2];
            ArrayList<String> stringArrayList = bundle.getStringArrayList("allowedDataTypes");
            HashSet hashSet = new HashSet();
            if (stringArrayList != null) {
                int size = stringArrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    String str = stringArrayList.get(i3);
                    i3++;
                    hashSet.add(str);
                }
            }
            yr8VarArr[i2] = new yr8(bundle.getString("resultKey"), bundle.getCharSequence("label"), bundle.getCharSequenceArray("choices"), bundle.getBoolean("allowFreeFormInput"), 0, bundle.getBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS), hashSet);
        }
        return yr8VarArr;
    }

    public static String z() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }
}
