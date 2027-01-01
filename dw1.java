package defpackage;

import io.bidmachine.rendering.model.engagedclick.CreativeProfile;
import io.bidmachine.rendering.model.engagedclick.ProfileSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.a;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class dw1 {
    public static final ArrayList a;
    public static final ArrayList b;
    public static final List c;
    public static final Regex d;

    static {
        List listI = cd1.i("appdata.playable", "\"type\":\"p\"", "playable_click", "engaged_click_tracker", "tmlPlay", "window.dapi", "playable.js", "asset_provider=luna", "af_ad_type=playable", "af_ad_format=playable", "game.js", "playableInteraction", "playablefactory");
        ArrayList arrayList = new ArrayList(dd1.o(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        a = arrayList;
        List listI2 = cd1.i("<canvas", "webgl", "requestAnimationFrame", "ontouchstart", "phaser", "pixi", "cocos", "createjs", "playcanvas", "three.js", "bamAdConfig");
        ArrayList arrayList2 = new ArrayList(dd1.o(listI2, 10));
        Iterator it2 = listI2.iterator();
        while (it2.hasNext()) {
            String lowerCase2 = ((String) it2.next()).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            arrayList2.add(lowerCase2);
        }
        b = arrayList2;
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        c = a.b(new Regex("addEventListener\\s*\\(\\s*[\"'`]?(touch|pointer)", regexOption));
        d = new Regex("<script[^>]*src\\s*=\\s*[\"']?http", regexOption);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:29:0x0069->B:45:?, LOOP_END, SYNTHETIC] */
    public static ew1 a(String str) {
        List list;
        Iterator it;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        ArrayList arrayList = a;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (StringsKt.M(lowerCase, (CharSequence) obj, false)) {
                    return new ew1(CreativeProfile.LIKELY_PLAYABLE, ProfileSource.ADM_HINT);
                }
            }
        }
        ArrayList arrayList2 = b;
        if (arrayList2 != null && arrayList2.isEmpty()) {
            list = c;
            if (list instanceof Collection) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (((Regex) it.next()).containsMatchIn(lowerCase)) {
                    }
                }
            } else {
                it = list.iterator();
                while (it.hasNext()) {
                    if (((Regex) it.next()).containsMatchIn(lowerCase)) {
                    }
                }
            }
            if (lowerCase.length() <= 1500) {
            }
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i3);
            i3++;
            if (StringsKt.M(lowerCase, (CharSequence) obj2, false)) {
            }
        }
        list = c;
        if ((list instanceof Collection) || !list.isEmpty()) {
            it = list.iterator();
            while (it.hasNext()) {
                if (((Regex) it.next()).containsMatchIn(lowerCase)) {
                }
            }
        }
        return (lowerCase.length() <= 1500 || !d.containsMatchIn(lowerCase)) ? ew1.c : new ew1(CreativeProfile.INTERACTIVE_HTML, ProfileSource.ADM_HINT);
        return new ew1(CreativeProfile.INTERACTIVE_HTML, ProfileSource.ADM_HINT);
    }
}
