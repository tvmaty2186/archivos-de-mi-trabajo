package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.Uri;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import android.view.View;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.a;
import com.facebook.hermes.intl.JSRangeErrorException;
import com.google.common.primitives.ImmutableIntArray;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import io.bidmachine.analytics.Filter;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.protobuf.sdk.Monitor;
import io.bidmachine.protobuf.sdk.Reader;
import java.net.InetAddress;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class jx6 {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static final int[] c = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static ScheduledExecutorService d;

    public static void A(Context context, String str, int i2, String str2) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) SeriesSecondaryListActivity.class);
        intent.putExtra("_pre_page_name", "discover");
        intent.putExtra("extra_title", str);
        intent.putExtra("extra_sort_type", i2);
        intent.putExtra("extra_conditions", str2);
        context.startActivity(intent);
    }

    public static void B(MediaFormat mediaFormat, String str, int i2) {
        if (i2 != -1) {
            mediaFormat.setInteger(str, i2);
        }
    }

    public static uj6 C(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = jya.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                te6.J0("Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zp7.b(new gl7(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e) {
                    te6.K0("Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new wib(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new uj6(arrayList);
    }

    public static qza D(gl7 gl7Var, boolean z, boolean z2) throws ParserException {
        if (z) {
            M(3, gl7Var, false);
        }
        gl7Var.r((int) gl7Var.k(), StandardCharsets.UTF_8);
        long jK = gl7Var.k();
        String[] strArr = new String[(int) jK];
        for (int i2 = 0; i2 < jK; i2++) {
            strArr[i2] = gl7Var.r((int) gl7Var.k(), StandardCharsets.UTF_8);
        }
        if (z2 && (gl7Var.t() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new qza(strArr);
    }

    public static void E(MediaFormat mediaFormat, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mediaFormat.setByteBuffer(dv9.h("csd-", i2), ByteBuffer.wrap((byte[]) list.get(i2)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x013f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0142  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0148  */
    /* JADX WARN: Code duplicated, block: B:87:0x014b  */
    /* JADX WARN: Code duplicated, block: B:89:0x014e A[RETURN] */
    public static mp9 F(di3 di3Var, boolean z, boolean z2) {
        mp9 mp9Var;
        int i2;
        long jN;
        int i3;
        int i4;
        boolean z3;
        int[] iArr;
        long length = di3Var.getLength();
        long j = -1;
        int i5 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j2 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i5 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j2 = length;
        }
        int i6 = (int) j2;
        gl7 gl7Var = new gl7(64);
        int i7 = 0;
        int i8 = 0;
        boolean z4 = false;
        while (true) {
            if (i8 < i6) {
                gl7Var.C(8);
                if (di3Var.peekFully(gl7Var.a, i7, 8, true)) {
                    long jV = gl7Var.v();
                    int iG = gl7Var.g();
                    if (jV == 1) {
                        j = j;
                        di3Var.peekFully(gl7Var.a, 8, 8);
                        i3 = 16;
                        gl7Var.E(16);
                        jN = gl7Var.n();
                    } else {
                        j = j;
                        if (jV == 0) {
                            long length2 = di3Var.getLength();
                            if (length2 != j) {
                                jV = (length2 - di3Var.getPeekPosition()) + 8;
                            }
                        }
                        jN = jV;
                        i3 = 8;
                    }
                    long j3 = i3;
                    mp9Var = null;
                    int i9 = 4;
                    if (jN < j3) {
                        return new s57(i9);
                    }
                    int i10 = i8 + i3;
                    if (iG == 1836019574) {
                        i6 += (int) jN;
                        if (i5 != 0 && i6 > length) {
                            i6 = (int) length;
                        }
                        i8 = i10;
                        i7 = 0;
                    } else if (iG == 1836019558 || iG == 1836475768) {
                        i2 = 1;
                    } else {
                        if (iG == 1835295092) {
                            z4 = true;
                        }
                        long j4 = length;
                        if ((((long) i10) + jN) - j3 >= i6) {
                            i2 = 0;
                        } else {
                            int i11 = (int) (jN - j3);
                            i8 = i10 + i11;
                            if (iG != 1718909296) {
                                i4 = 0;
                                if (i11 != 0) {
                                    di3Var.advancePeekPosition(i11);
                                }
                            } else {
                                if (i11 < 8) {
                                    return new s57(4);
                                }
                                gl7Var.C(i11);
                                i4 = 0;
                                di3Var.peekFully(gl7Var.a, 0, i11);
                                if (y(gl7Var.g(), z2)) {
                                    z4 = true;
                                }
                                gl7Var.G(4);
                                int iA = gl7Var.a() / 4;
                                if (!z4 && iA > 0) {
                                    iArr = new int[iA];
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= iA) {
                                            z3 = z4;
                                            break;
                                        }
                                        int iG2 = gl7Var.g();
                                        iArr[i12] = iG2;
                                        if (y(iG2, z2)) {
                                            z3 = true;
                                            break;
                                        }
                                        i12++;
                                    }
                                } else {
                                    z3 = z4;
                                    iArr = null;
                                }
                                if (!z3) {
                                    ll4 ll4Var = new ll4(17);
                                    if (iArr != null) {
                                        ImmutableIntArray.copyOf(iArr);
                                        return ll4Var;
                                    }
                                    ImmutableIntArray.of();
                                    return ll4Var;
                                }
                                z4 = z3;
                            }
                            i7 = i4;
                            length = j4;
                        }
                    }
                }
                if (!z4) {
                    return k53.c;
                }
                if (z != i2) {
                    return i2 != 0 ? v57.c : v57.d;
                }
                return mp9Var;
            }
            mp9Var = null;
            i2 = i7;
            if (!z4) {
                return k53.c;
            }
            if (z != i2) {
                if (i2 != 0) {
                }
            }
            return mp9Var;
        }
    }

    public static final String G(al1 al1Var, int i2) {
        d dVar = (d) al1Var;
        dVar.j(AndroidCompositionLocals_androidKt.a);
        Resources resources = ((Context) dVar.j(AndroidCompositionLocals_androidKt.b)).getResources();
        resources.getClass();
        String string = resources.getString(i2);
        string.getClass();
        return string;
    }

    public static final void H(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void I(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    public static final eb0 J(yq4 yq4Var) {
        eb0 eb0Var;
        int i2 = yq4Var.a;
        if (i2 == 1) {
            eb0Var = eb0.e;
            eb0Var.getClass();
        } else if (i2 == 3) {
            eb0Var = eb0.p;
            eb0Var.getClass();
        } else if (i2 == 5) {
            eb0Var = eb0.o;
            eb0Var.getClass();
        } else if (i2 == 6) {
            eb0Var = eb0.m;
            eb0Var.getClass();
        } else if (i2 != 7) {
            eb0Var = eb0.q;
            eb0Var.getClass();
        } else {
            eb0Var = eb0.p;
            eb0Var.getClass();
        }
        return new eb0(eb0Var, i2, yq4Var.b);
    }

    public static final String K(float f) {
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f2 = f * fPow;
        int i2 = (int) f2;
        if (f2 - i2 >= 0.5f) {
            i2++;
        }
        float f3 = i2 / fPow;
        return iMax > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }

    public static String L(String str) {
        vm4 vm4VarB;
        Object objH;
        int[] iArr;
        int iIntValue;
        Object objH2;
        str.getClass();
        try {
            um4 um4Var = new um4();
            um4Var.e(null, str);
            vm4VarB = um4Var.b();
        } catch (IllegalArgumentException unused) {
            vm4VarB = null;
        }
        if (vm4VarB == null) {
            return "url_invalid";
        }
        if (!vm4VarB.j) {
            return "url_requires_https";
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(new URI(str).getRawUserInfo());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        if (objH != null || vm4VarB.e().length() > 0 || vm4VarB.a().length() > 0) {
            return "url_userinfo_forbidden";
        }
        String lowerCase = vm4VarB.d.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strA0 = StringsKt.A0(lowerCase, '.');
        if (Intrinsics.b(strA0, "localhost") || kotlin.text.d.o(strA0, ".localhost", false)) {
            return "url_localhost_forbidden";
        }
        List listD0 = StringsKt.d0(strA0, new char[]{'.'}, 6);
        if (listD0.size() != 4) {
            iArr = null;
            break;
        }
        iArr = new int[4];
        int size = listD0.size();
        loop0: for (int i2 = 0; i2 < size; i2++) {
            String str2 = (String) listD0.get(i2);
            if (str2.length() != 0) {
                int i3 = 0;
                while (true) {
                    if (i3 < str2.length()) {
                        char cCharAt = str2.charAt(i3);
                        if ('0' <= cCharAt && cCharAt < ':') {
                            i3++;
                        }
                    } else {
                        Integer intOrNull = StringsKt.toIntOrNull(str2);
                        if (intOrNull != null && (iIntValue = intOrNull.intValue()) >= 0 && iIntValue < 256) {
                            iArr[i2] = iIntValue;
                        }
                    }
                }
            }
            iArr = null;
            break;
        }
        if (iArr != null) {
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (i4 == 0 || i4 == 10 || i4 == 127) {
                return "url_private_ip_forbidden";
            }
            if (i4 == 100 && 64 <= i5 && i5 < 128) {
                return "url_private_ip_forbidden";
            }
            if (i4 == 169 && i5 == 254) {
                return "url_private_ip_forbidden";
            }
            if (i4 == 172 && 16 <= i5 && i5 < 32) {
                return "url_private_ip_forbidden";
            }
            if (i4 == 192 && i5 == 168) {
                return "url_private_ip_forbidden";
            }
        } else if (StringsKt.N(strA0, ':')) {
            try {
                px8 px8Var3 = Result.Companion;
                objH2 = Result.m806constructorimpl(InetAddress.getByName(StringsKt.q0('%', strA0, strA0)));
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                objH2 = y02.h(th2);
            }
            if (Result.m812isFailureimpl(objH2)) {
                objH2 = null;
            }
            InetAddress inetAddress = (InetAddress) objH2;
            if (inetAddress != null) {
                if (inetAddress.isAnyLocalAddress() || inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isSiteLocalAddress()) {
                    return "url_private_ip_forbidden";
                }
                byte[] address = inetAddress.getAddress();
                if (address.length == 16 && (address[0] & 254) == 252) {
                    return "url_private_ip_forbidden";
                }
            }
        }
        return null;
    }

    public static boolean M(int i2, gl7 gl7Var, boolean z) throws ParserException {
        if (gl7Var.a() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("too short header: " + gl7Var.a(), null);
        }
        if (gl7Var.t() != i2) {
            if (z) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected header type " + Integer.toHexString(i2), null);
        }
        if (gl7Var.t() == 118 && gl7Var.t() == 111 && gl7Var.t() == 114 && gl7Var.t() == 98 && gl7Var.t() == 105 && gl7Var.t() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }

    public static Filter.Expression a(Monitor.FilterExpression filterExpression) {
        Filter.Operator operator;
        Filter.Value valueM761boximpl;
        filterExpression.getClass();
        Monitor.FilterExpression.NodeCase nodeCase = filterExpression.getNodeCase();
        int i2 = nodeCase == null ? -1 : p3c.a[nodeCase.ordinal()];
        int i3 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3 && filterExpression.hasRule()) {
                    Monitor.Rule rule = filterExpression.getRule();
                    rule.getClass();
                    if (rule.getPathCount() != 0) {
                        ob8 pathList = rule.getPathList();
                        pathList.getClass();
                        List listQ0 = CollectionsKt.q0(pathList);
                        if (!listQ0.isEmpty()) {
                            Monitor.Operator op = rule.getOp();
                            op.getClass();
                            switch (p3c.b[op.ordinal()]) {
                                case 1:
                                    operator = Filter.Operator.IN;
                                    break;
                                case 2:
                                    operator = Filter.Operator.NOT_IN;
                                    break;
                                case 3:
                                    operator = Filter.Operator.EQ;
                                    break;
                                case 4:
                                    operator = Filter.Operator.NEQ;
                                    break;
                                case 5:
                                    operator = Filter.Operator.EXISTS;
                                    break;
                                case 6:
                                    operator = Filter.Operator.NOT_EXISTS;
                                    break;
                                case 7:
                                    operator = Filter.Operator.GT;
                                    break;
                                case 8:
                                    operator = Filter.Operator.GTE;
                                    break;
                                case 9:
                                    operator = Filter.Operator.LT;
                                    break;
                                case 10:
                                    operator = Filter.Operator.LTE;
                                    break;
                                default:
                                    operator = null;
                                    break;
                            }
                            if (operator != null) {
                                Monitor.MissingBehavior missing = rule.getMissing();
                                missing.getClass();
                                int i4 = p3c.c[missing.ordinal()];
                                Filter.MissingBehavior missingBehavior = i4 != 1 ? i4 != 2 ? Filter.MissingBehavior.FAIL : Filter.MissingBehavior.FAIL : Filter.MissingBehavior.PASS;
                                List<Monitor.Value> valuesList = rule.getValuesList();
                                if (operator == Filter.Operator.EXISTS || operator == Filter.Operator.NOT_EXISTS) {
                                    valuesList.getClass();
                                    if (valuesList.isEmpty()) {
                                        return new Filter.Expression.Rule(listQ0, operator, EmptyList.INSTANCE, missingBehavior);
                                    }
                                } else if (!valuesList.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Monitor.Value value : valuesList) {
                                        value.getClass();
                                        Monitor.Value.KindCase kindCase = value.getKindCase();
                                        int i5 = kindCase == null ? -1 : p3c.d[kindCase.ordinal()];
                                        if (i5 == 1) {
                                            String stringValue = value.getStringValue();
                                            stringValue.getClass();
                                            valueM761boximpl = Filter.Value.StringValue.m761boximpl(Filter.Value.StringValue.m762constructorimpl(stringValue));
                                        } else if (i5 == 2) {
                                            valueM761boximpl = Filter.Value.BoolValue.m738boximpl(Filter.Value.BoolValue.m739constructorimpl(value.getBoolValue()));
                                        } else if (i5 != 3) {
                                            valueM761boximpl = i5 != 4 ? null : Filter.Value.DoubleValue.m745boximpl(Filter.Value.DoubleValue.m746constructorimpl(value.getDoubleValue()));
                                        } else {
                                            valueM761boximpl = Filter.Value.LongValue.m753boximpl(Filter.Value.LongValue.m754constructorimpl(value.getIntValue()));
                                        }
                                        if (valueM761boximpl != null) {
                                            arrayList.add(valueM761boximpl);
                                        }
                                    }
                                    return new Filter.Expression.Rule(listQ0, operator, arrayList, missingBehavior);
                                }
                            }
                        }
                    }
                }
            } else if (filterExpression.hasAny()) {
                Monitor.Any any = filterExpression.getAny();
                any.getClass();
                ArrayList arrayList2 = new ArrayList();
                int itemsCount = any.getItemsCount();
                while (i3 < itemsCount) {
                    Monitor.FilterExpression items = any.getItems(i3);
                    items.getClass();
                    Filter.Expression expressionA = a(items);
                    if (expressionA != null) {
                        arrayList2.add(expressionA);
                        i3++;
                    }
                }
                return new Filter.Expression.AnyOf(arrayList2);
            }
        } else if (filterExpression.hasAll()) {
            Monitor.All all = filterExpression.getAll();
            all.getClass();
            ArrayList arrayList3 = new ArrayList();
            int itemsCount2 = all.getItemsCount();
            while (i3 < itemsCount2) {
                Monitor.FilterExpression items2 = all.getItems(i3);
                items2.getClass();
                Filter.Expression expressionA2 = a(items2);
                if (expressionA2 != null) {
                    arrayList3.add(expressionA2);
                    i3++;
                }
            }
            return new Filter.Expression.AllOf(arrayList3);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Multi-variable type inference failed */
    public static MonitorConfig b(Monitor.Configuration configuration) {
        Filter filter;
        MonitorConfig.ConfigExtension configExtension;
        MonitorConfig.ConfigExtension genericConfigExtension;
        long jQ0;
        Filter filter2;
        configuration.getClass();
        boolean value = configuration.hasShouldReport() ? configuration.getShouldReport().getValue() : false;
        Object[] objArr = 0;
        if (configuration.hasFilter()) {
            Monitor.EventFilter filter3 = configuration.getFilter();
            filter3.getClass();
            if (filter3.hasExpr()) {
                Monitor.FilterExpression expr = filter3.getExpr();
                expr.getClass();
                Filter.Expression expressionA = a(expr);
                if (expressionA == null) {
                    filter2 = null;
                } else {
                    filter2 = new Filter(expressionA);
                }
            } else {
                filter2 = null;
            }
            filter = filter2;
        } else {
            filter = null;
        }
        if (!configuration.hasImpExtension()) {
            if (configuration.hasGenExtension()) {
                Monitor.Configuration.GenericExtension genExtension = configuration.getGenExtension();
                genExtension.getClass();
                genericConfigExtension = new MonitorConfig.GenericConfigExtension(genExtension.hasConfig() ? genExtension.getConfig().getValue() : null);
            } else {
                configExtension = null;
            }
            String value2 = configuration.getName().getValue();
            value2.getClass();
            String value3 = configuration.getUrl().getValue();
            value3.getClass();
            return new MonitorConfig(value2, value3, configuration.getBatchSize().getValue(), configuration.getInterval().getValue(), value, filter, configExtension);
        }
        Monitor.Configuration.ImpExtension impExtension = configuration.getImpExtension();
        impExtension.getClass();
        String value4 = impExtension.hasIaaQuery() ? impExtension.getIaaQuery().getValue() : null;
        if (impExtension.hasTtlSeconds()) {
            c33 c33Var = d33.b;
            jQ0 = rv.q0(impExtension.getTtlSeconds().getValue(), DurationUnit.SECONDS);
        } else {
            c33 c33Var2 = d33.b;
            long jP0 = rv.p0(90, DurationUnit.DAYS);
            DurationUnit durationUnit = DurationUnit.SECONDS;
            jQ0 = rv.q0(d33.k(jP0, durationUnit), durationUnit);
        }
        genericConfigExtension = new MonitorConfig.ImpConfigExtension(value4, jQ0, objArr == true ? 1 : 0);
        configExtension = genericConfigExtension;
        String value5 = configuration.getName().getValue();
        value5.getClass();
        String value6 = configuration.getUrl().getValue();
        value6.getClass();
        return new MonitorConfig(value5, value6, configuration.getBatchSize().getValue(), configuration.getInterval().getValue(), value, filter, configExtension);
    }

    public static ReaderConfig c(Reader.Configuration configuration) {
        ReaderConfig.Rule purRule;
        configuration.getClass();
        boolean value = configuration.hasUniqueOnly() ? configuration.getUniqueOnly().getValue() : true;
        String value2 = configuration.getName().getValue();
        value2.getClass();
        String value3 = configuration.getUrl().getValue();
        value3.getClass();
        long value4 = configuration.getUpdateInterval().getValue();
        List<Reader.Rule> rulesList = configuration.getRulesList();
        rulesList.getClass();
        ArrayList arrayList = new ArrayList();
        for (Reader.Rule rule : rulesList) {
            rule.getClass();
            if (rule.hasGeneralRule()) {
                Reader.Rule.GeneralRule generalRule = rule.getGeneralRule();
                String value5 = generalRule.getTag().getValue();
                value5.getClass();
                String value6 = generalRule.getPath().getValue();
                value6.getClass();
                purRule = new ReaderConfig.Rule.GeneralRule(value5, value6);
            } else if (rule.hasPurRule()) {
                Reader.Rule.PurRule purRule2 = rule.getPurRule();
                String value7 = purRule2.hasQuery() ? purRule2.getQuery().getValue() : null;
                boolean value8 = purRule2.hasShouldReport() ? purRule2.getShouldReport().getValue() : true;
                String value9 = purRule2.getTag().getValue();
                value9.getClass();
                String value10 = purRule2.getPath().getValue();
                value10.getClass();
                purRule = new ReaderConfig.Rule.PurRule(value9, value10, value7, value8);
            } else {
                purRule = null;
            }
            if (purRule != null) {
                arrayList.add(purRule);
            }
        }
        return new ReaderConfig(value2, value3, value4, value, arrayList);
    }

    public static void d(float[] fArr, float f) {
        if (f <= 0.5f) {
            fArr[0] = 1.0f - (f * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f * 2.0f) - 1.0f;
        }
    }

    public static Pair e(int i2) {
        int i3 = (int) (((z69.i() - 32.0f) - ((i2 - 1) * 5.0f)) / i2);
        ip0.c = z69.i();
        return new Pair(Integer.valueOf(i3), Integer.valueOf(i3));
    }

    public static final void f(View view) {
        view.getClass();
        mb9 mb9VarA = rb9.a((Function2) a.a(view).b);
        while (mb9VarA.hasNext()) {
            ArrayList arrayList = q((View) mb9VarA.next()).a;
            for (int iH = cd1.h(arrayList); -1 < iH; iH--) {
                ((h7b) ((j38) arrayList.get(iH))).a.c();
            }
        }
    }

    public static boolean g(RecommendBook recommendBook) {
        if (recommendBook == null) {
            return false;
        }
        StartPlay start_play = recommendBook.getStart_play();
        String play_info = start_play != null ? start_play.getPlay_info() : null;
        if (play_info == null || play_info.length() == 0) {
            return false;
        }
        return recommendBook.getBook_type() == 1 || recommendBook.getBook_type() == 2;
    }

    public static String h(String str) {
        vm4 vm4VarB;
        try {
            um4 um4Var = new um4();
            um4Var.e(null, str);
            vm4VarB = um4Var.b();
        } catch (IllegalArgumentException unused) {
            vm4VarB = null;
        }
        if (vm4VarB == null) {
            return "";
        }
        um4 um4VarF = vm4VarB.f();
        um4VarF.f4303h = null;
        return um4VarF.b().f4393i;
    }

    public static final bm6 i(bm6 bm6Var, zg9 zg9Var) {
        bm6Var.getClass();
        zg9Var.getClass();
        return jna.F(bm6Var, zg9Var, 59391);
    }

    public static final bm6 j(bm6 bm6Var) {
        bm6Var.getClass();
        return jna.F(bm6Var, null, 61439);
    }

    public static cw5 k(fg3 fg3Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = fg3Var.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (fg3Var.d(i3, jElapsedRealtime)) {
                i2++;
            }
        }
        return new cw5(1, 0, length, i2);
    }

    public static xx5 l(String str) {
        xx5 xx5Var = new xx5();
        xx5Var.a = null;
        xx5Var.b = null;
        xx5Var.c = false;
        ULocale.Builder builder = new ULocale.Builder();
        xx5Var.b = builder;
        try {
            builder.setLanguageTag(str);
            xx5Var.c = true;
            return xx5Var;
        } catch (RuntimeException e) {
            throw new JSRangeErrorException(e.getMessage());
        }
    }

    public static jx6 m(int i2, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i2 = 2;
        }
        if (i2 == 0) {
            return new zm6(dArr, dArr2);
        }
        if (i2 == 2) {
            double d2 = dArr[0];
            double[] dArr3 = dArr2[0];
            px1 px1Var = new px1();
            px1Var.e = d2;
            px1Var.f = dArr3;
            return px1Var;
        }
        ss5 ss5Var = new ss5();
        int length = dArr2[0].length;
        ss5Var.g = new double[length];
        ss5Var.e = dArr;
        ss5Var.f = dArr2;
        if (length > 2) {
            double d3 = 0.0d;
            int i3 = 0;
            while (true) {
                double d4 = d3;
                if (i3 >= dArr.length) {
                    break;
                }
                double d5 = dArr2[i3][0];
                if (i3 > 0) {
                    Math.hypot(d5 - d3, d5 - d4);
                }
                i3++;
                d3 = d5;
            }
        }
        return ss5Var;
    }

    public static final Network n(ConnectivityManager connectivityManager) {
        connectivityManager.getClass();
        return connectivityManager.getActiveNetwork();
    }

    public static ColorStateList o(Context context, int i2) {
        return pq1.getColorStateList(context, i2);
    }

    public static Drawable p(Context context, int i2) {
        return rw8.b().c(context, i2);
    }

    public static final k38 q(View view) {
        k38 k38Var = (k38) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (k38Var != null) {
            return k38Var;
        }
        k38 k38Var2 = new k38();
        view.setTag(R.id.pooling_container_listener_holder_tag, k38Var2);
        return k38Var2;
    }

    public static long u(Uri uri) {
        Cursor cursorQuery = fd7.c().f2761h.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            return 0L;
        }
        try {
            cursorQuery.moveToFirst();
            return cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
        } finally {
            cursorQuery.close();
        }
    }

    public static boolean y(int i2, boolean z) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        if (i2 == 1751476579 && z) {
            return true;
        }
        for (int i3 = 0; i3 < 29; i3++) {
            if (c[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean z(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public abstract double r(double d2);

    public abstract void s(double d2, double[] dArr);

    public abstract void t(double d2, float[] fArr);

    public abstract double v(double d2);

    public abstract void w(double d2, double[] dArr);

    public abstract double[] x();
}
