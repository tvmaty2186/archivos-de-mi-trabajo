package com.mbridge.msdk.config.component.common.express;

import com.mbridge.msdk.config.component.common.express.node.f;
import com.mbridge.msdk.config.component.common.express.node.g;
import com.mbridge.msdk.config.component.common.express.node.h;
import com.mbridge.msdk.config.component.common.express.node.i;
import com.mbridge.msdk.config.component.common.express.node.j;
import defpackage.do3;
import defpackage.y02;
import defpackage.zg0;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class a {
    private Map<String, Integer> a;
    private List<String> b;
    private int c;

    public a() {
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry("=", 0);
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry2 = new AbstractMap.SimpleImmutableEntry("+=", 0);
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry3 = new AbstractMap.SimpleImmutableEntry("-=", 0);
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry4 = new AbstractMap.SimpleImmutableEntry("*=", 0);
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry5 = new AbstractMap.SimpleImmutableEntry("/=", 0);
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry6 = new AbstractMap.SimpleImmutableEntry("%=", 0);
        String strC = com.mbridge.msdk.config.component.common.util.c.c("883");
        Objects.requireNonNull(strC);
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry7 = new AbstractMap.SimpleImmutableEntry(strC, 1);
        String strC2 = com.mbridge.msdk.config.component.common.util.c.c("882");
        Objects.requireNonNull(strC2);
        Map.Entry[] entryArr = {simpleImmutableEntry, simpleImmutableEntry2, simpleImmutableEntry3, simpleImmutableEntry4, simpleImmutableEntry5, simpleImmutableEntry6, simpleImmutableEntry7, new AbstractMap.SimpleImmutableEntry(strC2, 2), new AbstractMap.SimpleImmutableEntry("==", 3), new AbstractMap.SimpleImmutableEntry("!=", 3), new AbstractMap.SimpleImmutableEntry(">", 4), new AbstractMap.SimpleImmutableEntry("<", 4), new AbstractMap.SimpleImmutableEntry(">=", 4), new AbstractMap.SimpleImmutableEntry("<=", 4), new AbstractMap.SimpleImmutableEntry("in", 4), new AbstractMap.SimpleImmutableEntry("IN", 4), new AbstractMap.SimpleImmutableEntry(Marker.ANY_NON_NULL_MARKER, 5), new AbstractMap.SimpleImmutableEntry("-", 5), new AbstractMap.SimpleImmutableEntry(Marker.ANY_MARKER, 6), new AbstractMap.SimpleImmutableEntry("/", 6), new AbstractMap.SimpleImmutableEntry("%", 6)};
        HashMap map = new HashMap(21);
        for (int i2 = 0; i2 < 21; i2++) {
            Map.Entry entry = entryArr[i2];
            Object key = entry.getKey();
            Objects.requireNonNull(key);
            Object value = entry.getValue();
            Objects.requireNonNull(value);
            if (map.put(key, value) != null) {
                zg0.p(y02.m(key, "duplicate key: "));
                throw null;
            }
        }
        this.a = Collections.unmodifiableMap(map);
    }

    private com.mbridge.msdk.config.component.common.express.node.d a(com.mbridge.msdk.config.component.common.express.node.d dVar, boolean z) {
        com.mbridge.msdk.config.component.common.express.node.d iVar;
        com.mbridge.msdk.config.component.common.express.node.d jVar;
        com.mbridge.msdk.config.component.common.express.node.e eVar;
        com.mbridge.msdk.config.component.common.express.node.d aVar;
        int i2;
        if (dVar == null) {
            List<String> list = this.b;
            int i3 = this.c;
            this.c = i3 + 1;
            iVar = new i(list.get(i3));
        } else {
            iVar = dVar;
        }
        int i4 = this.c;
        while (this.c < this.b.size()) {
            boolean z2 = true;
            String strI = "";
            if (this.b.get(this.c - 1).startsWith("$") && this.c >= i4) {
                while (true) {
                    if (this.c - 1 < this.b.size()) {
                        String str = this.b.get(this.c - 1);
                        if (this.c == this.b.size() || (this.c < this.b.size() && ("!><".indexOf(this.b.get(this.c).charAt(0)) >= 0 || this.b.get(this.c).equals(com.mbridge.msdk.config.component.common.util.c.c("883")) || this.b.get(this.c).equals(com.mbridge.msdk.config.component.common.util.c.c("882")) || this.b.get(this.c).equals("IN")))) {
                            iVar = new i(do3.i(strI, str));
                            break;
                        }
                        String str2 = this.b.get(this.c);
                        if (this.a.containsKey(this.b.get(this.c)) || "/".indexOf(str2.charAt(0)) == 0) {
                            break;
                        }
                        if ("{[(.".indexOf(str2.charAt(0)) >= 0) {
                            this.c = i4;
                            i4++;
                        } else {
                            strI = do3.i(strI, str);
                            this.c++;
                        }
                    }
                    z2 = false;
                    break;
                }
                if (z2) {
                    this.c = i4;
                    return iVar;
                }
            } else if (this.b.get(this.c).equals(".")) {
                i4 = this.c;
                List<String> list2 = this.b;
                this.c = i4 + 2;
                String str3 = list2.get(i4 + 1);
                if (this.c >= this.b.size() || !this.b.get(this.c).equals("(")) {
                    jVar = new j(iVar, str3);
                    iVar = jVar;
                } else {
                    this.c++;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = 1;
                    while (this.c < this.b.size() && i5 > 0) {
                        String str4 = this.b.get(this.c);
                        if (str4.equals("(")) {
                            i5++;
                        } else if (str4.equals(")")) {
                            i5--;
                        }
                        if (i5 > 0) {
                            if (str4.equals(",") && i5 == 1) {
                                a aVar2 = new a();
                                StringBuilder sb = new StringBuilder();
                                Iterator it = arrayList2.iterator();
                                if (it.hasNext()) {
                                    while (true) {
                                        sb.append((CharSequence) it.next());
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        sb.append((CharSequence) " ");
                                    }
                                }
                                arrayList.add(aVar2.a(sb.toString()));
                                arrayList2.clear();
                            } else {
                                arrayList2.add(str4);
                            }
                        }
                        this.c++;
                    }
                    if (!arrayList2.isEmpty()) {
                        a aVar3 = new a();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it2 = arrayList2.iterator();
                        if (it2.hasNext()) {
                            while (true) {
                                sb2.append((CharSequence) it2.next());
                                if (!it2.hasNext()) {
                                    break;
                                }
                                sb2.append((CharSequence) " ");
                            }
                        }
                        arrayList.add(aVar3.a(sb2.toString()));
                    }
                    eVar = new com.mbridge.msdk.config.component.common.express.node.e(iVar, str3, arrayList);
                    iVar = eVar;
                }
            } else if (this.b.get(this.c - 1).equals("[") || this.b.get(this.c).equals("[")) {
                if (this.b.get(this.c).equals("[")) {
                    i4 = this.c;
                    this.c = i4 + 1;
                }
                if (this.c >= this.b.size() || !this.b.get(this.c).equals("?")) {
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = this.c;
                    int i7 = i6 - 2;
                    if (i7 < 0 || ((i6 > 2 && this.b.get(i7).equals("(")) || ((i2 = this.c) > 2 && this.a.containsKey(this.b.get(i2 - 2))))) {
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        int i8 = 1;
                        while (this.c < this.b.size() && i8 > 0) {
                            String str5 = this.b.get(this.c);
                            if (str5.equals("[")) {
                                i8++;
                            } else if (str5.equals("]")) {
                                i8--;
                            }
                            if (i8 > 0) {
                                if (str5.equals(",") && i8 == 1) {
                                    a aVar4 = new a();
                                    StringBuilder sb3 = new StringBuilder();
                                    Iterator it3 = arrayList5.iterator();
                                    if (it3.hasNext()) {
                                        while (true) {
                                            sb3.append((CharSequence) it3.next());
                                            if (!it3.hasNext()) {
                                                break;
                                            }
                                            sb3.append((CharSequence) " ");
                                        }
                                    }
                                    arrayList4.add(aVar4.a(sb3.toString()));
                                    arrayList5.clear();
                                } else {
                                    arrayList5.add(str5);
                                }
                            }
                            this.c++;
                        }
                        if (!arrayList5.isEmpty()) {
                            a aVar5 = new a();
                            StringBuilder sb4 = new StringBuilder();
                            Iterator it4 = arrayList5.iterator();
                            if (it4.hasNext()) {
                                while (true) {
                                    sb4.append((CharSequence) it4.next());
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    sb4.append((CharSequence) " ");
                                }
                            }
                            arrayList4.add(aVar5.a(sb4.toString()));
                        }
                        aVar = new com.mbridge.msdk.config.component.common.express.node.a(arrayList4);
                    } else {
                        int i9 = 1;
                        while (this.c < this.b.size() && i9 > 0) {
                            String str6 = this.b.get(this.c);
                            if (str6.equals("[")) {
                                i9++;
                            } else if (str6.equals("]")) {
                                i9--;
                            }
                            if (i9 > 0) {
                                arrayList3.add(str6);
                            }
                            this.c++;
                        }
                        a aVar6 = new a();
                        StringBuilder sb5 = new StringBuilder();
                        Iterator it5 = arrayList3.iterator();
                        if (it5.hasNext()) {
                            while (true) {
                                sb5.append((CharSequence) it5.next());
                                if (!it5.hasNext()) {
                                    break;
                                }
                                sb5.append((CharSequence) " ");
                            }
                        }
                        jVar = new f(iVar, aVar6.a(sb5.toString()));
                        iVar = jVar;
                    }
                } else {
                    this.c++;
                    ArrayList arrayList6 = new ArrayList();
                    int i10 = 1;
                    while (this.c < this.b.size() && i10 > 0) {
                        String str7 = this.b.get(this.c);
                        if (str7.equals("[")) {
                            i10++;
                        } else if (str7.equals("]")) {
                            i10--;
                        }
                        if (i10 > 0) {
                            arrayList6.add(str7);
                        }
                        this.c++;
                    }
                    a aVar7 = new a();
                    StringBuilder sb6 = new StringBuilder();
                    Iterator it6 = arrayList6.iterator();
                    if (it6.hasNext()) {
                        while (true) {
                            sb6.append((CharSequence) it6.next());
                            if (!it6.hasNext()) {
                                break;
                            }
                            sb6.append((CharSequence) " ");
                        }
                    }
                    com.mbridge.msdk.config.component.common.express.node.d dVarA = aVar7.a(sb6.toString());
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(dVarA);
                    aVar = new com.mbridge.msdk.config.component.common.express.node.e(iVar, com.mbridge.msdk.config.component.common.util.c.c("877"), arrayList7);
                }
                iVar = aVar;
            } else if (this.b.get(this.c - 1).equals("{") || this.b.get(this.c).equals("{")) {
                if (this.b.get(this.c).equals("{")) {
                    int i11 = this.c;
                    this.c = i11 + 1;
                    i4 = i11;
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                int i12 = 1;
                while (this.c < this.b.size() && i12 > 0) {
                    String str8 = this.b.get(this.c);
                    if (str8.equals("{")) {
                        i12++;
                    } else if (str8.equals("}")) {
                        i12--;
                    }
                    if (i12 > 0) {
                        if (str8.equals(",") && i12 == 1) {
                            a aVar8 = new a();
                            StringBuilder sb7 = new StringBuilder();
                            Iterator it7 = arrayList9.iterator();
                            if (it7.hasNext()) {
                                while (true) {
                                    sb7.append((CharSequence) it7.next());
                                    if (!it7.hasNext()) {
                                        break;
                                    }
                                    sb7.append((CharSequence) " ");
                                }
                            }
                            arrayList8.add(aVar8.a(sb7.toString()));
                            arrayList9.clear();
                        } else {
                            arrayList9.add(str8);
                        }
                    }
                    this.c++;
                }
                if (!arrayList9.isEmpty()) {
                    a aVar9 = new a();
                    StringBuilder sb8 = new StringBuilder();
                    Iterator it8 = arrayList9.iterator();
                    if (it8.hasNext()) {
                        while (true) {
                            sb8.append((CharSequence) it8.next());
                            if (!it8.hasNext()) {
                                break;
                            }
                            sb8.append((CharSequence) " ");
                        }
                    }
                    arrayList8.add(aVar9.a(sb8.toString()));
                }
                aVar = new h(arrayList8);
                iVar = aVar;
            } else {
                boolean zEquals = this.b.get(this.c).equals(":");
                int i13 = this.c;
                if (zEquals) {
                    String str9 = this.b.get(i13 - 1);
                    int i14 = this.c;
                    List<String> list3 = this.b;
                    this.c = i14 + 2;
                    String str10 = list3.get(i14 + 1);
                    a aVar10 = new a();
                    CharSequence[] charSequenceArr = {str9};
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(charSequenceArr[0]);
                    com.mbridge.msdk.config.component.common.express.node.d dVarA2 = aVar10.a(sb9.toString());
                    a aVar11 = new a();
                    CharSequence[] charSequenceArr2 = {str10};
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(charSequenceArr2[0]);
                    jVar = new g(dVarA2, aVar11.a(sb10.toString()));
                    i4 = i13;
                    iVar = jVar;
                } else {
                    String str11 = this.b.get(i13 - 1);
                    if (this.c < this.b.size() && this.b.get(this.c).equals("(")) {
                        i iVar2 = new i("");
                        this.c++;
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = new ArrayList();
                        int i15 = 1;
                        while (this.c < this.b.size() && i15 > 0) {
                            String str12 = this.b.get(this.c);
                            if (str12.equals("(")) {
                                i15++;
                            } else if (str12.equals(")")) {
                                i15--;
                            }
                            if (i15 > 0) {
                                if (str12.equals(",") && i15 == 1) {
                                    a aVar12 = new a();
                                    StringBuilder sb11 = new StringBuilder();
                                    Iterator it9 = arrayList11.iterator();
                                    if (it9.hasNext()) {
                                        while (true) {
                                            sb11.append((CharSequence) it9.next());
                                            if (!it9.hasNext()) {
                                                break;
                                            }
                                            sb11.append((CharSequence) " ");
                                        }
                                    }
                                    arrayList10.add(aVar12.a(sb11.toString()));
                                    arrayList11.clear();
                                } else {
                                    arrayList11.add(str12);
                                }
                            }
                            this.c++;
                        }
                        if (!arrayList11.isEmpty()) {
                            a aVar13 = new a();
                            StringBuilder sb12 = new StringBuilder();
                            Iterator it10 = arrayList11.iterator();
                            if (it10.hasNext()) {
                                while (true) {
                                    sb12.append((CharSequence) it10.next());
                                    if (!it10.hasNext()) {
                                        break;
                                    }
                                    sb12.append((CharSequence) " ");
                                }
                            }
                            arrayList10.add(aVar13.a(sb12.toString()));
                        }
                        eVar = new com.mbridge.msdk.config.component.common.express.node.e(iVar2, str11, arrayList10);
                        i4 = i13;
                        iVar = eVar;
                    } else {
                        if (this.c >= this.b.size() || this.a.containsKey(this.b.get(this.c)) || "/".indexOf(str11.charAt(0)) == 0 || (z && ")".indexOf(this.b.get(this.c).charAt(0)) >= 0)) {
                            break;
                        }
                        this.c++;
                        i4 = i13;
                    }
                }
            }
        }
        return iVar;
    }

    private List<String> b(String str) {
        int i2;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        boolean z = false;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\"') {
                sb.append(cCharAt);
                z = !z;
            } else if (z) {
                sb.append(cCharAt);
            } else if (Character.isWhitespace(cCharAt)) {
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
            } else if ("().,!><=|&+-*/%{}[]:".indexOf(cCharAt) >= 0) {
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
                if ((cCharAt == '!' || cCharAt == '=' || cCharAt == '>' || cCharAt == '<' || cCharAt == '+' || cCharAt == '-' || cCharAt == '*' || cCharAt == '/' || cCharAt == '%') && (i2 = i3 + 1) < length && str.charAt(i2) == '=') {
                    arrayList.add(cCharAt + "=");
                    i3 = i2;
                } else {
                    arrayList.add(String.valueOf(cCharAt));
                }
            } else {
                sb.append(cCharAt);
            }
            i3++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    private com.mbridge.msdk.config.component.common.express.node.d c(com.mbridge.msdk.config.component.common.express.node.d dVar, boolean z) {
        if (!this.b.get(this.c).equals("(")) {
            return a(dVar, z);
        }
        this.c++;
        com.mbridge.msdk.config.component.common.express.node.d dVarB = b(dVar, true);
        int i2 = this.c + 1;
        this.c = i2;
        return i2 > this.b.size() - 1 ? dVarB : b(dVarB, false);
    }

    private com.mbridge.msdk.config.component.common.express.node.d b(com.mbridge.msdk.config.component.common.express.node.d dVar, boolean z) {
        return a(dVar, 0, z);
    }

    private com.mbridge.msdk.config.component.common.express.node.d a(com.mbridge.msdk.config.component.common.express.node.d dVar, int i2, boolean z) {
        String str;
        Integer num;
        com.mbridge.msdk.config.component.common.express.node.d cVar;
        com.mbridge.msdk.config.component.common.express.node.d dVarC = c(dVar, z);
        while (this.c < this.b.size() && (num = this.a.get((str = this.b.get(this.c)))) != null && num.intValue() >= i2) {
            int i3 = this.c + 1;
            this.c = i3;
            if (i3 > this.b.size() - 1) {
                break;
            }
            com.mbridge.msdk.config.component.common.express.node.d dVarA = a(dVar, num.intValue() + 1, z);
            if (str.matches("=|\\+=|-=|\\*=|/=|%=")) {
                cVar = new com.mbridge.msdk.config.component.common.express.node.b(str, dVarC, dVarA);
            } else {
                cVar = new com.mbridge.msdk.config.component.common.express.node.c(str, dVarC, dVarA);
            }
            dVarC = cVar;
        }
        return dVarC;
    }

    public com.mbridge.msdk.config.component.common.express.node.d a(String str) {
        this.b = b(str);
        this.c = 0;
        return b(null, false);
    }
}
