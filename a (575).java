package com.crazymaple.reelshort.novel.htmltext;

import android.text.Editable;
import android.text.Layout;
import android.text.style.AlignmentSpan;
import android.text.style.BulletSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.crazymaple.im.config.CmImConfig;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.do3;
import defpackage.il4;
import defpackage.jl4;
import defpackage.kl4;
import defpackage.ll4;
import defpackage.ml4;
import defpackage.nl4;
import defpackage.ol4;
import defpackage.pl4;
import defpackage.ql4;
import defpackage.rl4;
import java.util.HashMap;
import java.util.Stack;
import org.xml.sax.Attributes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static int d;
    public static final BulletSpan e;
    public Stack a;
    public Stack b;
    public StringBuilder c;

    static {
        HashMap map = new HashMap();
        map.put("darkgray", -5658199);
        map.put(CmImConfig.ENV_GRAY, -8355712);
        map.put("lightgray", -2894893);
        map.put("darkgrey", -5658199);
        map.put("grey", -8355712);
        do3.s(map, "lightgrey", -2894893, -16744448, "green");
        d = -1;
        e = new BulletSpan(10);
    }

    public static void a(Editable editable, Class cls, boolean z, Object... objArr) {
        Object objB = b(editable, cls);
        int spanStart = editable.getSpanStart(objB);
        int length = editable.length();
        editable.removeSpan(objB);
        if (spanStart != length) {
            if (z) {
                editable.append("\n");
                length++;
            }
            for (Object obj : objArr) {
                editable.setSpan(obj, spanStart, length, 33);
            }
        }
    }

    public static Object b(Editable editable, Class cls) {
        Object[] spans = editable.getSpans(0, editable.length(), cls);
        if (spans.length == 0) {
            return null;
        }
        for (int length = spans.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(spans[i2]) == 17) {
                return spans[i2];
            }
        }
        return null;
    }

    public static Object c(Editable editable, Class cls) {
        Object[] spans = editable.getSpans(0, editable.length(), cls);
        if (spans.length == 0) {
            return null;
        }
        return spans[spans.length - 1];
    }

    public static void e(Editable editable, Object obj, Object... objArr) {
        int spanStart = editable.getSpanStart(obj);
        editable.removeSpan(obj);
        int length = editable.length();
        if (spanStart != length) {
            for (Object obj2 : objArr) {
                editable.setSpan(obj2, spanStart, length, 33);
            }
        }
    }

    public static void f(Editable editable, Object obj) {
        int length = editable.length();
        editable.setSpan(obj, length, length, 17);
    }

    public final boolean d(boolean z, String str, Editable editable, Attributes attributes) {
        int i2;
        Stack stack = this.b;
        Stack stack2 = this.a;
        if (z) {
            if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_UL_TAG")) {
                stack2.push(str);
            } else if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_OL_TAG")) {
                stack2.push(str);
                stack.push(1);
            } else if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_LI_TAG")) {
                if (editable.length() > 0 && editable.charAt(editable.length() - 1) != '\n') {
                    editable.append("\n");
                }
                if (!stack2.isEmpty()) {
                    String str2 = (String) stack2.peek();
                    if (str2.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_OL_TAG")) {
                        nl4 nl4Var = new nl4(0);
                        int length = editable.length();
                        editable.setSpan(nl4Var, length, length, 17);
                        stack.push(Integer.valueOf(((Integer) stack.pop()).intValue() + 1));
                    } else if (str2.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_UL_TAG")) {
                        ql4 ql4Var = new ql4(0);
                        int length2 = editable.length();
                        editable.setSpan(ql4Var, length2, length2, 17);
                    }
                }
            } else if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_A_TAG")) {
                String value = attributes != null ? attributes.getValue("href") : null;
                il4 il4Var = new il4();
                il4Var.a = value;
                f(editable, il4Var);
            } else if (str.equalsIgnoreCase("code")) {
                f(editable, new ll4(0));
            } else {
                int i3 = 0;
                if (str.equalsIgnoreCase(TtmlNode.CENTER)) {
                    f(editable, new kl4(i3));
                } else if (str.equalsIgnoreCase("s") || str.equalsIgnoreCase("strike")) {
                    f(editable, new ol4(0));
                } else {
                    if (!str.equals("HTML_TEXTVIEW_SPAN_TAG")) {
                        return false;
                    }
                    String value2 = attributes.getValue("", "style");
                    if (value2 != null) {
                        if (value2.toLowerCase().contains("text-decoration") && value2.contains("line-through")) {
                            f(editable, new pl4());
                        }
                        if (value2.toLowerCase().contains("text-decoration") && value2.contains(TtmlNode.UNDERLINE)) {
                            f(editable, new rl4());
                        }
                        if (value2.toLowerCase().contains("font-style") && value2.contains(TtmlNode.ITALIC)) {
                            f(editable, new ml4());
                        }
                        if (value2.toLowerCase().contains("font-weight") && value2.contains(TtmlNode.BOLD)) {
                            f(editable, new jl4());
                        }
                    }
                }
            }
        } else if (str.equalsIgnoreCase(TtmlNode.TAG_BR)) {
            editable.append("\n");
            editable.append("\n");
        } else if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_UL_TAG")) {
            stack2.pop();
        } else if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_OL_TAG")) {
            stack2.pop();
            stack.pop();
        } else if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_LI_TAG")) {
            if (!stack2.isEmpty()) {
                int i4 = d;
                int i5 = i4 > -1 ? i4 * 2 : 20;
                if (((String) stack2.peek()).equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_UL_TAG")) {
                    if (editable.length() > 0 && editable.charAt(editable.length() - 1) != '\n') {
                        editable.append("\n");
                    }
                    int i6 = d;
                    int leadingMargin = i6 > -1 ? i6 : 10;
                    BulletSpan bulletSpan = i6 > -1 ? new BulletSpan(d) : e;
                    if (stack2.size() > 1) {
                        leadingMargin -= bulletSpan.getLeadingMargin(true);
                        if (stack2.size() > 2) {
                            leadingMargin -= (stack2.size() - 2) * i5;
                        }
                    }
                    a(editable, ql4.class, false, new LeadingMarginSpan.Standard((stack2.size() - 1) * i5), new BulletSpan(leadingMargin));
                } else if (((String) stack2.peek()).equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_OL_TAG")) {
                    if (editable.length() > 0) {
                        i2 = 10;
                        if (editable.charAt(editable.length() - 1) != '\n') {
                            editable.append("\n");
                        }
                    } else {
                        i2 = 10;
                    }
                    int leadingMargin2 = d;
                    if (leadingMargin2 <= -1) {
                        leadingMargin2 = i2;
                    }
                    NumberSpan numberSpan = new NumberSpan(leadingMargin2, ((Integer) stack.lastElement()).intValue() - 1);
                    if (stack2.size() > 1) {
                        leadingMargin2 -= numberSpan.getLeadingMargin(true);
                        if (stack2.size() > 2) {
                            leadingMargin2 -= (stack2.size() - 2) * i5;
                        }
                    }
                    a(editable, nl4.class, false, new LeadingMarginSpan.Standard((stack2.size() - 1) * i5), new NumberSpan(leadingMargin2, ((Integer) stack.lastElement()).intValue() - 1));
                }
            }
        } else if (str.equalsIgnoreCase("HTML_TEXTVIEW_ESCAPED_A_TAG")) {
            Object objB = b(editable, il4.class);
            a(editable, il4.class, false, new HtmlTagHandler$1(objB instanceof il4 ? ((il4) objB).a : null));
        } else if (str.equalsIgnoreCase("code")) {
            a(editable, ll4.class, false, new TypefaceSpan("monospace"));
        } else if (str.equalsIgnoreCase(TtmlNode.CENTER)) {
            a(editable, kl4.class, true, new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER));
        } else if (str.equalsIgnoreCase("s") || str.equalsIgnoreCase("strike")) {
            a(editable, ol4.class, false, new StrikethroughSpan());
        } else {
            if (!str.equalsIgnoreCase("HTML_TEXTVIEW_SPAN_TAG")) {
                return false;
            }
            pl4 pl4Var = (pl4) c(editable, pl4.class);
            if (pl4Var != null) {
                e(editable, pl4Var, new StrikethroughSpan());
            }
            rl4 rl4Var = (rl4) c(editable, rl4.class);
            if (rl4Var != null) {
                e(editable, rl4Var, new UnderlineSpan());
            }
            jl4 jl4Var = (jl4) c(editable, jl4.class);
            if (jl4Var != null) {
                e(editable, jl4Var, new StyleSpan(1));
            }
            ml4 ml4Var = (ml4) c(editable, ml4.class);
            if (ml4Var != null) {
                e(editable, ml4Var, new StyleSpan(2));
            }
        }
        StringBuilder sb = this.c;
        if (str.equalsIgnoreCase("table")) {
            sb.append("<");
            if (!z) {
                sb.append("/");
            }
            sb.append(str.toLowerCase());
            sb.append(">");
        }
        return true;
    }
}
