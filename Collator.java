package com.facebook.hermes.intl;

import android.icu.text.RuleBasedCollator;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import defpackage.as7;
import defpackage.bh7;
import defpackage.du4;
import defpackage.f94;
import defpackage.iw6;
import defpackage.kh5;
import defpackage.lh5;
import defpackage.ox2;
import defpackage.te6;
import defpackage.xx5;
import defpackage.yk7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@ox2
public class Collator {
    public final IPlatformCollator$Usage a;
    public final IPlatformCollator$Sensitivity b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final IPlatformCollator$CaseFirst f;
    public final xx5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xx5 f899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final du4 f900i;

    @ox2
    public Collator(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        Object obj = BuildConfig.FLAVOR;
        this.d = BuildConfig.FLAVOR;
        du4 du4Var = new du4();
        du4Var.a = null;
        this.f900i = du4Var;
        OptionHelpers$OptionType optionHelpers$OptionType = OptionHelpers$OptionType.STRING;
        Map<String, Object> map2 = map;
        this.a = (IPlatformCollator$Usage) te6.A0(IPlatformCollator$Usage.class, (String) te6.G(map2, "usage", optionHelpers$OptionType, bh7.d, "sort"));
        HashMap map3 = new HashMap();
        map3.put("localeMatcher", te6.G(map2, "localeMatcher", optionHelpers$OptionType, bh7.a, "best fit"));
        OptionHelpers$OptionType optionHelpers$OptionType2 = OptionHelpers$OptionType.BOOLEAN;
        lh5 lh5Var = f94.e;
        Object objG = te6.G(map2, "numeric", optionHelpers$OptionType2, lh5Var, lh5Var);
        map3.put("kn", objG instanceof lh5 ? objG : String.valueOf(((Boolean) objG).booleanValue()));
        map3.put("kf", te6.G(map2, "caseFirst", optionHelpers$OptionType, bh7.c, lh5Var));
        HashMap mapS = yk7.S(list, map3, Arrays.asList("co", "kf", "kn"));
        xx5 xx5Var = (xx5) mapS.get("locale");
        this.g = xx5Var;
        xx5Var.a();
        this.f899h = new xx5(xx5Var.a);
        Object objA = f94.a(mapS, "co");
        this.d = (String) (objA instanceof kh5 ? obj : objA);
        Object objA2 = f94.a(mapS, "kn");
        if (objA2 instanceof kh5) {
            this.e = false;
        } else {
            this.e = Boolean.parseBoolean((String) objA2);
        }
        Object objA3 = f94.a(mapS, "kf");
        this.f = (IPlatformCollator$CaseFirst) te6.A0(IPlatformCollator$CaseFirst.class, (String) (objA3 instanceof kh5 ? TJAdUnitConstants.String.FALSE : objA3));
        if (this.a == IPlatformCollator$Usage.SEARCH) {
            xx5 xx5Var2 = this.g;
            xx5Var2.a();
            HashMap map4 = a.a;
            String str = map4.containsKey("collation") ? (String) map4.get("collation") : "collation";
            ArrayList arrayList = new ArrayList();
            String keywordValue = xx5Var2.a.getKeywordValue(str);
            if (keywordValue != null && !keywordValue.isEmpty()) {
                Collections.addAll(arrayList, keywordValue.split("-|_"));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList2.add(a.b((String) obj2));
            }
            arrayList2.add(a.b("search"));
            this.g.c("co", arrayList2);
        }
        Object objG2 = te6.G(map2, "sensitivity", OptionHelpers$OptionType.STRING, bh7.b, lh5Var);
        if (!(objG2 instanceof lh5)) {
            this.b = (IPlatformCollator$Sensitivity) te6.A0(IPlatformCollator$Sensitivity.class, (String) objG2);
        } else if (this.a == IPlatformCollator$Usage.SORT) {
            this.b = IPlatformCollator$Sensitivity.VARIANT;
        } else {
            this.b = IPlatformCollator$Sensitivity.LOCALE;
        }
        this.c = ((Boolean) te6.G(map2, "ignorePunctuation", OptionHelpers$OptionType.BOOLEAN, lh5Var, Boolean.FALSE)).booleanValue();
        du4 du4Var2 = this.f900i;
        xx5 xx5Var3 = this.g;
        xx5Var3.a();
        RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) android.icu.text.Collator.getInstance(xx5Var3.a);
        du4Var2.a = ruleBasedCollator;
        ruleBasedCollator.setDecomposition(17);
        if (this.e) {
            ((RuleBasedCollator) du4Var2.a).setNumericCollation(true);
        }
        int i3 = as7.b[this.f.ordinal()];
        RuleBasedCollator ruleBasedCollator2 = (RuleBasedCollator) du4Var2.a;
        if (i3 == 1) {
            ruleBasedCollator2.setUpperCaseFirst(true);
        } else if (i3 != 2) {
            ruleBasedCollator2.setCaseFirstDefault();
        } else {
            ruleBasedCollator2.setLowerCaseFirst(true);
        }
        int i4 = as7.a[this.b.ordinal()];
        if (i4 == 1) {
            ((RuleBasedCollator) du4Var2.a).setStrength(0);
        } else if (i4 == 2) {
            ((RuleBasedCollator) du4Var2.a).setStrength(1);
        } else if (i4 == 3) {
            ((RuleBasedCollator) du4Var2.a).setStrength(0);
            ((RuleBasedCollator) du4Var2.a).setCaseLevel(true);
        } else if (i4 == 4) {
            ((RuleBasedCollator) du4Var2.a).setStrength(2);
        }
        if (this.c) {
            ((RuleBasedCollator) du4Var2.a).setAlternateHandlingShifted(true);
        }
    }

    @ox2
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        return ((String) te6.G(map, "localeMatcher", OptionHelpers$OptionType.STRING, bh7.a, "best fit")).equals("best fit") ? Arrays.asList(iw6.k((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(iw6.I((String[]) list.toArray(new String[list.size()])));
    }

    @ox2
    public double compare(String str, String str2) {
        return ((RuleBasedCollator) this.f900i.a).compare(str, str2);
    }

    @ox2
    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xx5 xx5Var = this.f899h;
        xx5Var.a();
        linkedHashMap.put("locale", xx5Var.a.toLanguageTag().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.a.toString());
        IPlatformCollator$Sensitivity iPlatformCollator$Sensitivity = IPlatformCollator$Sensitivity.LOCALE;
        IPlatformCollator$Sensitivity iPlatformCollator$Sensitivity2 = this.b;
        if (iPlatformCollator$Sensitivity2 == iPlatformCollator$Sensitivity) {
            du4 du4Var = this.f900i;
            RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) du4Var.a;
            if (ruleBasedCollator != null) {
                int strength = ruleBasedCollator.getStrength();
                if (strength == 0) {
                    iPlatformCollator$Sensitivity = ((RuleBasedCollator) du4Var.a).isCaseLevel() ? IPlatformCollator$Sensitivity.CASE : IPlatformCollator$Sensitivity.BASE;
                } else {
                    iPlatformCollator$Sensitivity = strength == 1 ? IPlatformCollator$Sensitivity.ACCENT : IPlatformCollator$Sensitivity.VARIANT;
                }
            }
            linkedHashMap.put("sensitivity", iPlatformCollator$Sensitivity.toString());
        } else {
            linkedHashMap.put("sensitivity", iPlatformCollator$Sensitivity2.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.c));
        linkedHashMap.put("collation", this.d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.e));
        linkedHashMap.put("caseFirst", this.f.toString());
        return linkedHashMap;
    }
}
