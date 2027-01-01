package defpackage;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import androidx.fragment.app.w;
import androidx.window.core.a;
import coil.size.Scale;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.google.android.gms.ads.AdError;
import com.google.android.material.appbar.MaterialToolbar;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PayGoodsConfig;
import com.newleaf.app.android.victor.bean.PayGoodsPrice;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.notification.PushChannel;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.protobuf.EventTypeExtended;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yzb implements d69, an9 {
    public static s1c a = null;
    public static final int[] b = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] c = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] d = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] e = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] f = {5, 8, 10, 12};
    public static final int[] g = {6, 9, 12, 15};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4676h = {2, 4, 6, 8};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4677i = {9, 11, 13, 16};
    public static final int[] j = {5, 8, 10, 12};
    public static final int[][] k = {new int[]{120256, 125680, 128380, 120032, 125560, 128318, 108736, 119920, 108640, 86080, 108592, 86048, 110016, 120560, 125820, 109792, 120440, 125758, 88256, 109680, 88160, 89536, 110320, 120700, 89312, 110200, 120638, 89200, 110140, 89840, 110460, 89720, 110398, 89980, 128506, 119520, 125304, 128190, 107712, 119408, 125244, 107616, 119352, 84032, 107568, 119324, 84000, 107544, 83984, 108256, 119672, 125374, 85184, 108144, 119612, 85088, 108088, 119582, 85040, 108060, 85728, 108408, 119742, 85616, 108348, 85560, 108318, 85880, 108478, 85820, 85790, 107200, 119152, 125116, 107104, 119096, 125086, 83008, 107056, 119068, 82976, 107032, 82960, 82952, 83648, 107376, 119228, 83552, 107320, 119198, 83504, 107292, 83480, 83468, 83824, 107452, 83768, 107422, 83740, 83900, 106848, 118968, 125022, 82496, 106800, 118940, 82464, 106776, 118926, 82448, 106764, 82440, 106758, 82784, 106936, 119006, 82736, 106908, 82712, 106894, 82700, 82694, 106974, 82830, 82240, 106672, 118876, 82208, 106648, 118862, 82192, 106636, 82184, 106630, 82180, 82352, 82328, 82316, 82080, 118830, 106572, 106566, 82050, 117472, 124280, 127678, 103616, 117360, 124220, 103520, 117304, 124190, 75840, 103472, 75808, 104160, 117624, 124350, 76992, 104048, 117564, 76896, 103992, 76848, 76824, 77536, 104312, 117694, 77424, 104252, 77368, 77340, 77688, 104382, 77628, 77758, 121536, 126320, 128700, 121440, 126264, 128670, 111680, 121392, 126236, 111648, 121368, 126222, 111632, 121356, 103104, 117104, 124092, 112320, 103008, 117048, 124062, 112224, 121656, 126366, 93248, 74784, 102936, 117006, 93216, 112152, 93200, 75456, 103280, 117180, 93888, 75360, 103224, 117150, 93792, 112440, 121758, 93744, 75288, 93720, 75632, 103356, 94064, 75576, 103326, 94008, 112542, 93980, 75708, 94140, 75678, 94110, 121184, 126136, 128606, 111168, 121136, 126108, 111136, 121112, 126094, 111120, 121100, 111112, 111108, 102752, 116920, 123998, 111456, 102704, 116892, 91712, 74272, 121244, 116878, 91680, 74256, 102668, 91664, 111372, 102662, 74244, 74592, 102840, 116958, 92000, 74544, 102812, 91952, 111516, 102798, 91928, 74508, 74502, 74680, 102878, 92088, 74652, 92060, 74638, 92046, 92126, 110912, 121008, 126044, 110880, 120984, 126030, 110864, 120972, 110856, 120966, 110852, 110850, 74048, 102576, 116828, 90944, 74016, 102552, 116814, 90912, 111000, 121038, 90896, 73992, 102534, 90888, 110982, 90884, 74160, 102620, 91056, 74136, 102606, 91032, 111054, 91020, 74118, 91014, 91100, 91086, 110752, 120920, 125998, 110736, 120908, 110728, 120902, 110724, 110722, 73888, 102488, 116782, 90528, 73872, 102476, 90512, 110796, 102470, 90504, 73860, 90500, 73858, 73944, 90584, 90572, 90566, 120876, 120870, 110658, 102444, 73800, 90312, 90308, 90306, 101056, 116080, 123580, 100960, 116024, 70720, 100912, 115996, 70688, 100888, 70672, 70664, 71360, 101232, 116156, 71264, 101176, 116126, 71216, 101148, 71192, 71180, 71536, 101308, 71480, 101278, 71452, 71612, 71582, 118112, 124600, 127838, 105024, 118064, 124572, 104992, 118040, 124558, 104976, 118028, 104968, 118022, 100704, 115896, 123486, 105312, 100656, 115868, 79424, 70176, 118172, 115854, 79392, 105240, 100620, 79376, 70152, 79368, 70496, 100792, 115934, 79712, 70448, 118238, 79664, 105372, 100750, 79640, 70412, 79628, 70584, 100830, 79800, 70556, 79772, 70542, 70622, 79838, 122176, 126640, 128860, 122144, 126616, 128846, 122128, 126604, 122120, 126598, 122116, 104768, 117936, 124508, 113472, 104736, 126684, 124494, 113440, 122264, 126670, 113424, 104712, 117894, 113416, 122246, 104706, 69952, 100528, 115804, 78656, 69920, 100504, 115790, 96064, 78624, 104856, 117966, 96032, 113560, 122318, 100486, 96016, 78600, 104838, 96008, 69890, 70064, 100572, 78768, 70040, 100558, 96176, 78744, 104910, 96152, 113614, 70022, 78726, 70108, 78812, 70094, 96220, 78798, 122016, 126552, 128814, 122000, 126540, 121992, 126534, 121988, 121986, 104608, 117848, 124462, 113056, 104592, 126574, 113040, 122060, 117830, 113032, 104580, 113028, 104578, 113026, 69792, 100440, 115758, 78240, 69776, 100428, 95136, 78224, 104652, 100422, 95120, 113100, 69764, 95112, 78212, 69762, 78210, 69848, 100462, 78296, 69836, 95192, 78284, 69830, 95180, 78278, 69870, 95214, 121936, 126508, 121928, 126502, 121924, 121922, 104528, 117804, 112848, 104520, 117798, 112840, 121958, 112836, 104514, 112834, 69712, 100396, 78032, 69704, 100390, 94672, 78024, 104550, 94664, 112870, 69698, 94660, 78018, 94658, 78060, 94700, 94694, 126486, 121890, 117782, 104484, 104482, 69672, 77928, 94440, 69666, 77922, 99680, 68160, 99632, 68128, 99608, 115342, 68112, 99596, 68104, 99590, 68448, 99768, 115422, 68400, 99740, 68376, 99726, 68364, 68358, 68536, 99806, 68508, 68494, 68574, 101696, 116400, 123740, 101664, 116376, 101648, 116364, 101640, 116358, 101636, 67904, 99504, 115292, 72512, 67872, 116444, 115278, 72480, 101784, 116430, 72464, 67848, 99462, 72456, 101766, 67842, 68016, 99548, 72624, 67992, 99534, 72600, 101838, 72588, 67974, 68060, 72668, 68046, 72654, 118432, 124760, 127918, 118416, 124748, 118408, 124742, 118404, 118402, 101536, 116312, 105888, 101520, 116300, 105872, 118476, 116294, 105864, 101508, 105860, 101506, 105858, 67744, 99416, 72096, 67728, 116334, 80800, 72080, 101580, 99398, 80784, 105932, 67716, 80776, 72068, 67714, 72066, 67800, 99438, 72152, 67788, 80856, 72140, 67782, 80844, 72134, 67822, 72174, 80878, 126800, 128940, 126792, 128934, 126788, 126786, 118352, 124716, 122576, 126828, 124710, 122568, 126822, 122564, 118338, 122562, 101456, 116268, 105680, 101448, 116262, 114128, 105672, 118374, 114120, 122598, 101442, 114116, 105666, 114114, 67664, 99372, 71888, 67656, 99366, 80336, 71880, 101478, 97232, 80328, 105702, 67650, 97224, 114150, 71874, 97220, 67692, 71916, 67686, 80364, 71910, 97260, 80358, 97254, 126760, 128918, 126756, 126754, 118312, 124694, 122472, 126774, 122468, 118306, 122466, 101416, 116246, 105576, 101412, 113896, 105572, 101410, 113892, 105570, 113890, 67624, 99350, 71784, 101430, 80104, 71780, 67618, 96744, 80100, 71778, 96740, 80098, 96738, 71798, 96758, 126738, 122420, 122418, 105524, 113780, 113778, 71732, 79988, 96500, 96498, 66880, 66848, 98968, 66832, 66824, 66820, 66992, 66968, 66956, 66950, 67036, 67022, DefaultOggSeeker.MATCH_BYTE_RANGE, 99984, 115532, 99976, 115526, 99972, 99970, 66720, 98904, 69024, 100056, 98892, 69008, 100044, 69000, 100038, 68996, 66690, 68994, 66776, 98926, 69080, 100078, 69068, 66758, 69062, 66798, 69102, 116560, 116552, 116548, 116546, 99920, 102096, 116588, 115494, 102088, 116582, 102084, 99906, 102082, 66640, 68816, 66632, 98854, 73168, 68808, 66628, 73160, 68804, 66626, 73156, 68802, 66668, 68844, 66662, 73196, 68838, 73190, 124840, 124836, 124834, 116520, 118632, 124854, 118628, 116514, 118626, 99880, 115478, 101992, 116534, 106216, 101988, 99874, 106212, 101986, 106210, 66600, 98838, 68712, 99894, 72936, 68708, 66594, 81384, 72932, 68706, 81380, 72930, 66614, 68726, 72950, 81398, 128980, 128978, 124820, 126900, 124818, 126898, 116500, 118580, 116498, 122740, 118578, 122738, 99860, 101940, 99858, 106100, 101938, 114420}, new int[]{128352, 129720, 125504, 128304, 129692, 125472, 128280, 129678, 125456, 128268, 125448, 128262, 125444, 125792, 128440, 129758, 120384, 125744, 128412, 120352, 125720, 128398, 120336, 125708, 120328, 125702, 120324, 120672, 125880, 128478, 110144, 120624, 125852, 110112, 120600, 125838, 110096, 120588, 110088, 120582, 110084, 110432, 120760, 125918, 89664, 110384, 120732, 89632, 110360, 120718, 89616, 110348, 89608, 110342, 89952, 110520, 120798, 89904, 110492, 89880, 110478, 89868, 90040, 110558, 90012, 89998, 125248, 128176, 129628, 125216, 128152, 129614, 125200, 128140, 125192, 128134, 125188, 125186, 119616, 125360, 128220, 119584, 125336, 128206, 119568, 125324, 119560, 125318, 119556, 119554, 108352, 119728, 125404, 108320, 119704, 125390, 108304, 119692, 108296, 119686, 108292, 108290, 85824, 108464, 119772, 85792, 108440, 119758, 85776, 108428, 85768, 108422, 85764, 85936, 108508, 85912, 108494, 85900, 85894, 85980, 85966, 125088, 128088, 129582, 125072, 128076, 125064, 128070, 125060, 125058, 119200, 125144, 128110, 119184, 125132, 119176, 125126, 119172, 119170, 107424, 119256, 125166, 107408, 119244, 107400, 119238, 107396, 107394, 83872, 107480, 119278, 83856, 107468, 83848, 107462, 83844, 83842, 83928, 107502, 83916, 83910, 83950, 125008, 128044, 125000, 128038, 124996, 124994, 118992, 125036, 118984, 125030, 118980, 118978, 106960, 119020, 106952, 119014, 106948, 106946, 82896, 106988, 82888, 106982, 82884, 82882, 82924, 82918, 124968, 128022, 124964, 124962, 118888, 124982, 118884, 118882, 106728, 118902, 106724, 106722, 82408, 106742, 82404, 82402, 124948, 124946, 118836, 118834, 106612, 106610, 124224, 127664, 129372, 124192, 127640, 129358, 124176, 127628, 124168, 127622, 124164, 124162, 117568, 124336, 127708, 117536, 124312, 127694, 117520, 124300, 117512, 124294, 117508, 117506, 104256, 117680, 124380, 104224, 117656, 124366, 104208, 117644, 104200, 117638, 104196, 104194, 77632, 104368, 117724, 77600, 104344, 117710, 77584, 104332, 77576, 104326, 77572, 77744, 104412, 77720, 104398, 77708, 77702, 77788, 77774, 128672, 129880, 93168, 128656, 129868, 92664, 128648, 129862, 92412, 128644, 128642, 124064, 127576, 129326, 126368, 124048, 129902, 126352, 128716, 127558, 126344, 124036, 126340, 124034, 126338, 117152, 124120, 127598, 121760, 117136, 124108, 121744, 126412, 124102, 121736, 117124, 121732, 117122, 121730, 103328, 117208, 124142, 112544, 103312, 117196, 112528, 121804, 117190, 112520, 103300, 112516, 103298, 112514, 75680, 103384, 117230, 94112, 75664, 103372, 94096, 112588, 103366, 94088, 75652, 94084, 75650, 75736, 103406, 94168, 75724, 94156, 75718, 94150, 75758, 128592, 129836, 91640, 128584, 129830, 91388, 128580, 91262, 128578, 123984, 127532, 126160, 123976, 127526, 126152, 128614, 126148, 123970, 126146, 116944, 124012, 121296, 116936, 124006, 121288, 126182, 121284, 116930, 121282, 102864, 116972, 111568, 102856, 116966, 111560, 121318, 111556, 102850, 111554, 74704, 102892, 92112, 74696, 102886, 92104, 111590, 92100, 74690, 92098, 74732, 92140, 74726, 92134, 128552, 129814, 90876, 128548, 90750, 128546, 123944, 127510, 126056, 128566, 126052, 123938, 126050, 116840, 123958, 121064, 116836, 121060, 116834, 121058, 102632, 116854, 111080, 121078, 111076, 102626, 111074, 74216, 102646, 91112, 74212, 91108, 74210, 91106, 74230, 91126, 128532, 90494, 128530, 123924, 126004, 123922, 126002, 116788, 120948, 116786, 120946, 102516, 110836, 102514, 110834, 73972, 90612, 73970, 90610, 128522, 123914, 125978, 116762, 120890, 102458, 110714, 123552, 127320, 129198, 123536, 127308, 123528, 127302, 123524, 123522, 116128, 123608, 127342, 116112, 123596, 116104, 123590, 116100, 116098, 101280, 116184, 123630, 101264, 116172, 101256, 116166, 101252, 101250, 71584, 101336, 116206, 71568, 101324, 71560, 101318, 71556, 71554, 71640, 101358, 71628, 71622, 71662, 127824, 129452, 79352, 127816, 129446, 79100, 127812, 78974, 127810, 123472, 127276, 124624, 123464, 127270, 124616, 127846, 124612, 123458, 124610, 115920, 123500, 118224, 115912, 123494, 118216, 124646, 118212, 115906, 118210, 100816, 115948, 105424, 100808, 115942, 105416, 118246, 105412, 100802, 105410, 70608, 100844, 79824, 70600, 100838, 79816, 105446, 79812, 70594, 79810, 70636, 79852, 70630, 79846, 129960, 95728, 113404, 129956, 95480, 113278, 129954, 95356, 95294, 127784, 129430, 78588, 128872, 129974, 95996, 78462, 128868, 127778, 95870, 128866, 123432, 127254, 124520, 123428, 126696, 128886, 123426, 126692, 124514, 126690, 115816, 123446, 117992, 115812, 122344, 117988, 115810, 122340, 117986, 122338, 100584, 115830, 104936, 100580, 113640, 104932, 100578, 113636, 104930, 113634, 70120, 100598, 78824, 70116, 96232, 78820, 70114, 96228, 78818, 96226, 70134, 78838, 129940, 94968, 113022, 129938, 94844, 94782, 127764, 78206, 128820, 127762, 95102, 128818, 123412, 124468, 123410, 126580, 124466, 126578, 115764, 117876, 115762, 122100, 117874, 122098, 100468, 104692, 100466, 113140, 104690, 113138, 69876, 78324, 69874, 95220, 78322, 95218, 129930, 94588, 94526, 127754, 128794, 123402, 124442, 126522, 115738, 117818, 121978, 100410, 104570, 112890, 69754, 78074, 94714, 94398, 123216, 127148, 123208, 127142, 123204, 123202, 115408, 123244, 115400, 123238, 115396, 115394, 99792, 115436, 99784, 115430, 99780, 99778, 68560, 99820, 68552, 99814, 68548, 68546, 68588, 68582, 127400, 129238, 72444, 127396, 72318, 127394, 123176, 127126, 123752, 123172, 123748, 123170, 123746, 115304, 123190, 116456, 115300, 116452, 115298, 116450, 99560, 115318, 101864, 99556, 101860, 99554, 101858, 68072, 99574, 72680, 68068, 72676, 68066, 72674, 68086, 72694, 129492, 80632, 105854, 129490, 80508, 80446, 127380, 72062, 127924, 127378, 80766, 127922, 123156, 123700, 123154, 124788, 123698, 124786, 115252, 116340, 115250, 118516, 116338, 118514, 99444, 101620, 99442, 105972, 101618, 105970, 67828, 72180, 67826, 80884, 72178, 80882, 97008, 114044, 96888, 113982, 96828, 96798, 129482, 80252, 130010, 97148, 80190, 97086, 127370, 127898, 128954, 123146, 123674, 124730, 126842, 115226, 116282, 118394, 122618, 99386, 101498, 105722, 114170, 67706, 71930, 80378, 96632, 113854, 96572, 96542, 80062, 96702, 96444, 96414, 96350, 123048, 123044, 123042, 115048, 123062, 115044, 115042, 99048, 115062, 99044, 99042, 67048, 99062, 67044, 67042, 67062, 127188, 68990, 127186, 123028, 123316, 123026, 123314, 114996, 115572, 114994, 115570, 98932, 100084, 98930, 100082, 66804, 69108, 66802, 69106, 129258, 73084, 73022, 127178, 127450, 123018, 123290, 123834, 114970, 115514, 116602, 98874, 99962, 102138, 66682, 68858, 73210, 81272, 106174, 81212, 81182, 72894, 81342, 97648, 114364, 97592, 114334, 97564, 97550, 81084, 97724, 81054, 97694, 97464, 114270, 97436, 97422, 80990, 97502, 97372, 97358, 97326, 114868, 114866, 98676, 98674, 66292, 66290, 123098, 114842, 115130, 98618, 99194, 66170, 67322, 69310, 73404, 73374, 81592, 106334, 81564, 81550, 73310, 81630, 97968, 114524, 97944, 114510, 97932, 97926, 81500, 98012, 81486, 97998, 97880, 114478, 97868, 97862, 81454, 97902, 97836, 97830, 69470, 73564, 73550, 81752, 106414, 81740, 81734, 73518, 81774, 81708, 81702}, new int[]{109536, 120312, 86976, 109040, 120060, 86496, 108792, 119934, 86256, 108668, 86136, 129744, 89056, 110072, 129736, 88560, 109820, 129732, 88312, 109694, 129730, 88188, 128464, 129772, 89592, 128456, 129766, 89340, 128452, 89214, 128450, 125904, 128492, 125896, 128486, 125892, 125890, 120784, 125932, 120776, 125926, 120772, 120770, 110544, 120812, 110536, 120806, 110532, 84928, 108016, 119548, 84448, 107768, 119422, 84208, 107644, 84088, 107582, 84028, 129640, 85488, 108284, 129636, 85240, 108158, 129634, 85116, 85054, 128232, 129654, 85756, 128228, 85630, 128226, 125416, 128246, 125412, 125410, 119784, 125430, 119780, 119778, 108520, 119798, 108516, 108514, 83424, 107256, 119166, 83184, 107132, 83064, 107070, 83004, 82974, 129588, 83704, 107390, 129586, 83580, 83518, 128116, 83838, 128114, 125172, 125170, 119284, 119282, 107508, 107506, 82672, 106876, 82552, 106814, 82492, 82462, 129562, 82812, 82750, 128058, 125050, 119034, 82296, 106686, 82236, 82206, 82366, 82108, 82078, 76736, 103920, 117500, 76256, 103672, 117374, 76016, 103548, 75896, 103486, 75836, 129384, 77296, 104188, 129380, 77048, 104062, 129378, 76924, 76862, 127720, 129398, 77564, 127716, 77438, 127714, 124392, 127734, 124388, 124386, 117736, 124406, 117732, 117730, 104424, 117750, 104420, 104418, 112096, 121592, 126334, 92608, 111856, 121468, 92384, 111736, 121406, 92272, 111676, 92216, 111646, 92188, 75232, 103160, 117118, 93664, 74992, 103036, 93424, 112252, 102974, 93304, 74812, 93244, 74782, 93214, 129332, 75512, 103294, 129908, 129330, 93944, 75388, 129906, 93820, 75326, 93758, 127604, 75646, 128756, 127602, 94078, 128754, 124148, 126452, 124146, 126450, 117236, 121844, 117234, 121842, 103412, 103410, 91584, 111344, 121212, 91360, 111224, 121150, 91248, 111164, 91192, 111134, 91164, 91150, 74480, 102780, 91888, 74360, 102718, 91768, 111422, 91708, 74270, 91678, 129306, 74620, 129850, 92028, 74558, 91966, 127546, 128634, 124026, 126202, 116986, 121338, 102906, 90848, 110968, 121022, 90736, 110908, 90680, 110878, 90652, 90638, 74104, 102590, 91000, 74044, 90940, 74014, 90910, 74174, 91070, 90480, 110780, 90424, 110750, 90396, 90382, 73916, 90556, 73886, 90526, 90296, 110686, 90268, 90254, 73822, 90334, 90204, 90190, 71136, 101112, 116094, 70896, 100988, 70776, 100926, 70716, 70686, 129204, 71416, 101246, 129202, 71292, 71230, 127348, 71550, 127346, 123636, 123634, 116212, 116210, 101364, 101362, 79296, 105200, 118140, 79072, 105080, 118078, 78960, 105020, 78904, 104990, 78876, 78862, 70384, 100732, 79600, 70264, 100670, 79480, 105278, 79420, 70174, 79390, 129178, 70524, 129466, 79740, 70462, 79678, 127290, 127866, 123514, 124666, 115962, 118266, 100858, 113376, 122232, 126654, 95424, 113264, 122172, 95328, 113208, 122142, 95280, 113180, 95256, 113166, 95244, 78560, 104824, 117950, 95968, 78448, 104764, 95856, 113468, 104734, 95800, 78364, 95772, 78350, 95758, 70008, 100542, 78712, 69948, 96120, 78652, 69918, 96060, 78622, 96030, 70078, 78782, 96190, 94912, 113008, 122044, 94816, 112952, 122014, 94768, 112924, 94744, 112910, 94732, 94726, 78192, 104636, 95088, 78136, 104606, 95032, 113054, 95004, 78094, 94990, 69820, 78268, 69790, 95164, 78238, 95134, 94560, 112824, 121950, 94512, 112796, 94488, 112782, 94476, 94470, 78008, 104542, 94648, 77980, 94620, 77966, 94606, 69726, 78046, 94686, 94384, 112732, 94360, 112718, 94348, 94342, 77916, 94428, 77902, 94414, 94296, 112686, 94284, 94278, 77870, 94318, 94252, 94246, 68336, 99708, 68216, 99646, 68156, 68126, 68476, 68414, 127162, 123258, 115450, 99834, 72416, 101752, 116414, 72304, 101692, 72248, 101662, 72220, 72206, 67960, 99518, 72568, 67900, 72508, 67870, 72478, 68030, 72638, 80576, 105840, 118460, 80480, 105784, 118430, 80432, 105756, 80408, 105742, 80396, 80390, 72048, 101564, 80752, 71992, 101534, 80696, 71964, 80668, 71950, 80654, 67772, 72124, 67742, 80828, 72094, 80798, 114016, 122552, 126814, 96832, 113968, 122524, 96800, 113944, 122510, 96784, 113932, 96776, 113926, 96772, 80224, 105656, 118366, 97120, 80176, 105628, 97072, 114076, 105614, 97048, 80140, 97036, 80134, 97030, 71864, 101470, 80312, 71836, 97208, 80284, 71822, 97180, 80270, 97166, 67678, 71902, 80350, 97246, 96576, 113840, 122460, 96544, 113816, 122446, 96528, 113804, 96520, 113798, 96516, 96514, 80048, 105564, 96688, 80024, 105550, 96664, 113870, 96652, 80006, 96646, 71772, 80092, 71758, 96732, 80078, 96718, 96416, 113752, 122414, 96400, 113740, 96392, 113734, 96388, 96386, 79960, 105518, 96472, 79948, 96460, 79942, 96454, 71726, 79982, 96494, 96336, 113708, 96328, 113702, 96324, 96322, 79916, 96364, 79910, 96358, 96296, 113686, 96292, 96290, 79894, 96310, 66936, 99006, 66876, 66846, 67006, 68976, 100028, 68920, DescriptorProtos$Edition.EDITION_99998_TEST_ONLY_VALUE, 68892, 68878, 66748, 69052, 66718, 69022, 73056, 102072, 116574, 73008, 102044, 72984, 102030, 72972, 72966, 68792, 99934, 73144, 68764, 73116, 68750, 73102, 66654, 68830, 73182, 81216, 106160, 118620, 81184, 106136, 118606, 81168, 106124, 81160, 106118, 81156, 81154, 72880, 101980, 81328, 72856, 101966, 81304, 106190, 81292, 72838, 81286, 68700, 72924, 68686, 81372, 72910, 81358, 114336, 122712, 126894, 114320, 122700, 114312, 122694, 114308, 114306, 81056, 106072, 118574, 97696, 81040, 106060, 97680, 114380, 106054, 97672, 81028, 97668, 81026, 97666, 72792, 101934, 81112, 72780, 97752, 81100, 72774, 97740, 81094, 97734, 68654, 72814, 81134, 97774, 114256, 122668, 114248, 122662, 114244, 114242, 80976, 106028, 97488, 80968, 106022, 97480, 114278, 97476, 80962, 97474, 72748, 81004, 72742, 97516, 80998, 97510, 114216, 122646, 114212, 114210, 80936, 106006, 97384, 80932, 97380, 80930, 97378, 72726, 80950, 97398, 114196, 114194, 80916, 97332, 80914, 97330, 66236, 66206, 67256, 99166, 67228, 67214, 66142, 67294, 69296, 100188, 69272, 100174, 69260, 69254, 67164, 69340, 67150, 69326, 73376, 102232, 116654, 73360, 102220, 73352, 102214, 73348, 73346, 69208, 100142, 73432, 102254, 73420, 69190, 73414, 67118, 69230, 73454, 106320, 118700, 106312, 118694, 106308, 106306, 73296, 102188, 81616, 106348, 102182, 81608, 73284, 81604, 73282, 81602, 69164, 73324, 69158, 81644, 73318, 81638, 122792, 126934, 122788, 122786, 106280, 118678, 114536, 106276, 114532, 106274, 114530, 73256, 102166, 81512, 73252, 98024, 81508, 73250, 98020, 81506, 98018, 69142, 73270, 81526, 98038, 122772, 122770, 106260, 114484, 106258, 114482, 73236, 81460, 73234, 97908, 81458, 97906, 122762, 106250, 114458, 73226, 81434, 97850, 66396, 66382, 67416, 99246, 67404, 67398, 66350, 67438, 69456, 100268, 69448, 100262, 69444, 69442, 67372, 69484, 67366, 69478, 102312, 116694, 102308, 102306, 69416, 100246, 73576, 102326, 73572, 69410, 73570, 67350, 69430, 73590, 118740, 118738, 102292, 106420, 102290, 106418, 69396, 73524, 69394, 81780, 73522, 81778, 118730, 102282, 106394, 69386, 73498, 81722, 66476, 66470, 67496, 99286, 67492, 67490, 66454, 67510, 100308, 100306, 67476, 69556, 67474, 69554, 116714}};
    public static final c79 l = new c79(4);
    public static volatile xo m = null;
    public static boolean n = false;
    public static Method o = null;
    public static boolean p = false;
    public static Field q;
    public static final /* synthetic */ int r = 0;
    public static gc1 s;

    public static a A(String str) {
        String strGroup;
        if (str == null || StringsKt.V(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
            return null;
        }
        int i2 = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        if (strGroup2 == null) {
            return null;
        }
        int i3 = Integer.parseInt(strGroup2);
        String strGroup3 = matcher.group(3);
        if (strGroup3 == null) {
            return null;
        }
        int i4 = Integer.parseInt(strGroup3);
        String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
        strGroup4.getClass();
        return new a(i2, i3, i4, strGroup4);
    }

    public static OkHttpGlideModule B(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                if (objNewInstance instanceof OkHttpGlideModule) {
                    return (OkHttpGlideModule) objNewInstance;
                }
                my5.h(y02.m(objNewInstance, "Expected instanceof GlideModule, but found: "));
                return null;
            } catch (IllegalAccessException e2) {
                M(cls, e2);
                throw null;
            } catch (InstantiationException e3) {
                M(cls, e3);
                throw null;
            } catch (NoSuchMethodException e4) {
                M(cls, e4);
                throw null;
            } catch (InvocationTargetException e5) {
                M(cls, e5);
                throw null;
            }
        } catch (ClassNotFoundException e6) {
            l2c.l("Unable to find GlideModule implementation", e6);
            return null;
        }
    }

    public static int C(b31 b31Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && b31Var.h(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return b31Var.i(iArr[i2]) + i4;
    }

    public static int D(int i2, hl7 hl7Var) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return hl7Var.q() + 1;
            case 7:
                return hl7Var.v() + 1;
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

    public static final void E(Bitmap bitmap) {
        bitmap.getClass();
        try {
            bitmap.recycle();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }

    public static final void F(String str, Map map) {
        String str2;
        Unit unit;
        map.getClass();
        if (map.isEmpty()) {
            str2 = str;
        } else {
            str2 = str + " " + map;
        }
        zy5.a.f("CMSRN-Metrics", str2);
        try {
            px8 px8Var = Result.Companion;
            xo xoVar = m;
            if (xoVar != null) {
                xoVar.invoke(str, map);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    public static PayWays G(PayWays payWays, SkuDetail skuDetail) {
        Double dH;
        PayWays payWaysCopy$default;
        List<Integer> vip_types;
        Object obj = null;
        if (payWays == null) {
            return null;
        }
        if (skuDetail != null) {
            if (skuDetail.getDiscount_off() == 100) {
                dH = Double.valueOf(0.0d);
            } else {
                String promotion_price = skuDetail.getPromotion_price();
                if (promotion_price == null) {
                    promotion_price = skuDetail.getPrice();
                    if (StringsKt.V(promotion_price) || promotion_price.equalsIgnoreCase("null")) {
                        promotion_price = null;
                    }
                } else {
                    if (StringsKt.V(promotion_price) || promotion_price.equalsIgnoreCase("null")) {
                        promotion_price = null;
                    }
                    if (promotion_price == null) {
                        promotion_price = skuDetail.getPrice();
                        if (StringsKt.V(promotion_price)) {
                            promotion_price = null;
                        } else {
                            promotion_price = null;
                        }
                    }
                }
                dH = promotion_price != null ? c.h(promotion_price) : null;
            }
            if (dH != null) {
                double dDoubleValue = dH.doubleValue();
                List<PayGoodsConfig> goods_configs = payWays.getGoods_configs();
                if (goods_configs != null) {
                    for (Object obj2 : goods_configs) {
                        PayGoodsConfig payGoodsConfig = (PayGoodsConfig) obj2;
                        List<Integer> goods_types = payGoodsConfig.getGoods_types();
                        if (goods_types != null && goods_types.contains(Integer.valueOf(skuDetail.getType())) && (skuDetail.getVip_type() <= 0 || ((vip_types = payGoodsConfig.getVip_types()) != null && vip_types.contains(Integer.valueOf(skuDetail.getVip_type()))))) {
                            PayGoodsPrice price = payGoodsConfig.getPrice();
                            Double gte = price != null ? price.getGte() : null;
                            PayGoodsPrice price2 = payGoodsConfig.getPrice();
                            Double lte = price2 != null ? price2.getLte() : null;
                            if (gte == null || dDoubleValue == 0.0d || dDoubleValue >= gte.doubleValue()) {
                                if (lte == null || dDoubleValue <= lte.doubleValue()) {
                                    obj = obj2;
                                    break;
                                }
                            }
                        }
                    }
                    PayGoodsConfig payGoodsConfig2 = (PayGoodsConfig) obj;
                    if (payGoodsConfig2 != null) {
                        Integer show_good = payGoodsConfig2.getShow_good();
                        int iIntValue = show_good != null ? show_good.intValue() : payWays.getShow_good();
                        Integer show_more = payGoodsConfig2.getShow_more();
                        int iIntValue2 = show_more != null ? show_more.intValue() : payWays.getShow_more();
                        Integer show_num = payGoodsConfig2.getShow_num();
                        int iIntValue3 = show_num != null ? show_num.intValue() : payWays.getShow_num();
                        Integer show_price = payGoodsConfig2.getShow_price();
                        PayWays payWaysCopy$default2 = PayWays.copy$default(payWays, null, null, iIntValue, iIntValue2, iIntValue3, show_price != null ? show_price.intValue() : payWays.getShow_price(), null, 0, null, null, null, null, 4035, null);
                        List<Integer> iap = payGoodsConfig2.getIap();
                        List<Integer> subscription = payGoodsConfig2.getSubscription();
                        if (iap == null && subscription == null) {
                            payWaysCopy$default = payWays;
                        } else {
                            List<PurchaseItem> listH = H(iap, payWays.getAll_pay_ways(), payWays.getIap(), 1);
                            List<PurchaseItem> listH2 = H(subscription, payWays.getAll_pay_ways(), payWays.getSubscription(), 2);
                            List<PurchaseItem> list = listH;
                            if (list == null || list.isEmpty()) {
                                listH = payWays.getIap();
                            }
                            List<PurchaseItem> list2 = listH;
                            List<PurchaseItem> list3 = listH2;
                            if (list3 == null || list3.isEmpty()) {
                                listH2 = payWays.getSubscription();
                            }
                            payWaysCopy$default = PayWays.copy$default(payWays, list2, listH2, 0, 0, 0, 0, null, 0, null, null, null, null, 4092, null);
                        }
                        if (payWaysCopy$default != null) {
                            return PayWays.copy$default(payWaysCopy$default2, payWaysCopy$default.getIap(), payWaysCopy$default.getSubscription(), 0, 0, 0, 0, null, 0, null, null, null, null, 4092, null);
                        }
                    }
                }
            }
        }
        return payWays;
    }

    public static List H(List list, List list2, List list3, int i2) {
        Object next;
        if (list == null) {
            return list3;
        }
        List listQ0 = CollectionsKt.q0(CollectionsKt.s0(list));
        if (listQ0 != null) {
            if (listQ0.isEmpty()) {
                return new ArrayList();
            }
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = listQ0.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        PurchaseItem purchaseItem = (PurchaseItem) next;
                        if (purchaseItem.getReport_channel() == iIntValue && (purchaseItem.getUse_type() == i2 || purchaseItem.getUse_type() == 0)) {
                            break;
                        }
                    }
                    PurchaseItem purchaseItem2 = (PurchaseItem) next;
                    if (purchaseItem2 != null) {
                        arrayList.add(purchaseItem2);
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    public static pla I(pla plaVar, String[] strArr, Map map) {
        int i2 = 0;
        if (plaVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (pla) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                pla plaVar2 = new pla();
                int length = strArr.length;
                while (i2 < length) {
                    plaVar2.a((pla) map.get(strArr[i2]));
                    i2++;
                }
                return plaVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                plaVar.a((pla) map.get(strArr[0]));
                return plaVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i2 < length2) {
                    plaVar.a((pla) map.get(strArr[i2]));
                    i2++;
                }
            }
        }
        return plaVar;
    }

    public static final void J(View view) {
        view.getClass();
        view.setBackground(new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#280202"), 0.9f), new qx1(Color.parseColor("#610000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
    }

    public static void K(Context context, h78 h78Var) {
        context.getClass();
        io.bidmachine.rendering.view.a aVar = (io.bidmachine.rendering.view.a) io.bidmachine.rendering.view.a.c.get();
        if (aVar != null && aVar.isShowing()) {
            if (Intrinsics.b(aVar.a, h78Var)) {
                return;
            } else {
                aVar.dismiss();
            }
        }
        io.bidmachine.rendering.view.a aVar2 = new io.bidmachine.rendering.view.a(context, h78Var);
        io.bidmachine.rendering.view.a.c = new WeakReference(aVar2);
        try {
            aVar2.show();
        } catch (Throwable th) {
            mq5.h(th);
        }
    }

    public static void L(ds5 ds5Var, w wVar, String str, String str2, CatalogOpenType catalogOpenType) {
        ds5Var.getClass();
        wVar.getClass();
        str.getClass();
        com.crazymaple.reelshort.common.catalogmanager.a aVarD = d11.d(str);
        ArrayList arrayList = aVarD.e;
        if (!arrayList.contains(ds5Var)) {
            arrayList.add(ds5Var);
            ds5Var.getLifecycle().a(aVarD);
        }
        rv.S(aVarD.c, "ComicCatalogManagerImpl  addObserver mLifecycles size=" + arrayList.size());
        ComicCatalogDialog comicCatalogDialog = new ComicCatalogDialog();
        Bundle bundleC = yz0.c("book_id", str, "t_book_id", str2);
        bundleC.putInt("entry_type", catalogOpenType != null ? catalogOpenType.getValue() : CatalogOpenType.DETAIL.getValue());
        comicCatalogDialog.setArguments(bundleC);
        comicCatalogDialog.show(wVar, "ComicCatalogDialog");
    }

    public static void M(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(ij6.m(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }

    public static final SpannableString N(so soVar, xe2 xe2Var, tu3 tu3Var) {
        pv3 pv3Var;
        int i2;
        int i3;
        xe2Var.getClass();
        tu3Var.getClass();
        String str = soVar.a;
        SpannableString spannableString = new SpannableString(str);
        List list = soVar.b;
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            ro roVar = (ro) list.get(i4);
            wq9 wq9Var = (wq9) roVar.a;
            int i5 = roVar.b;
            int i6 = roVar.c;
            long jA = wq9Var.a.a();
            int i7 = i4;
            long j2 = wq9Var.b;
            pv3 pv3Var2 = wq9Var.c;
            mv3 mv3Var = wq9Var.d;
            z9a z9aVar = wq9Var.j;
            String str2 = str;
            qx5 qx5Var = wq9Var.k;
            List list2 = list;
            int i8 = size;
            long j3 = wq9Var.l;
            i9a i9aVar = wq9Var.m;
            androidx.compose.ui.text.style.a aVar = wq9Var.a;
            androidx.compose.ui.text.platform.extensions.a.a(spannableString, (kd1.b(jA, aVar.a()) ? aVar : jA != kd1.f3479i ? new be1(jA) : o9a.a).a(), i5, i6);
            androidx.compose.ui.text.platform.extensions.a.b(spannableString, j2, xe2Var, i5, i6);
            if (pv3Var2 == null && mv3Var == null) {
                i3 = 33;
            } else {
                if (pv3Var2 == null) {
                    pv3Var = pv3.d;
                }
                if (mv3Var != null) {
                    pv3Var = pv3Var2;
                    i2 = mv3Var.a;
                } else {
                    pv3Var = pv3Var2;
                    i2 = 0;
                }
                StyleSpan styleSpan = new StyleSpan(qhc.A(pv3Var, i2));
                i3 = 33;
                spannableString.setSpan(styleSpan, i5, i6, 33);
            }
            if (i9aVar != null) {
                int i9 = i9aVar.a;
                if ((i9 | 1) == i9) {
                    spannableString.setSpan(new UnderlineSpan(), i5, i6, i3);
                }
                if ((i9 | 2) == i9) {
                    spannableString.setSpan(new StrikethroughSpan(), i5, i6, i3);
                }
            }
            if (z9aVar != null) {
                spannableString.setSpan(new ScaleXSpan(z9aVar.a), i5, i6, i3);
            }
            if (qx5Var != null) {
                androidx.compose.ui.text.platform.extensions.a.c(spannableString, ux5.a.a(qx5Var), i5, i6);
            }
            if (j3 != kd1.f3479i) {
                spannableString.setSpan(new BackgroundColorSpan(in7.I0(j3)), i5, i6, 33);
            }
            i4 = i7 + 1;
            str = str2;
            list = list2;
            size = i8;
        }
        int length = str.length();
        List list3 = soVar.d;
        ArrayList arrayList = new ArrayList(list3.size());
        int size2 = list3.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Object obj = list3.get(i10);
            ro roVar2 = (ro) obj;
            if ((roVar2.a instanceof j1b) && to.b(0, length, roVar2.b, roVar2.c)) {
                arrayList.add(obj);
            }
        }
        int size3 = arrayList.size();
        for (int i11 = 0; i11 < size3; i11++) {
            ro roVar3 = (ro) arrayList.get(i11);
            j1b j1bVar = (j1b) roVar3.a;
            int i12 = roVar3.b;
            int i13 = roVar3.c;
            j1bVar.getClass();
            TtsSpan ttsSpanBuild = new TtsSpan.VerbatimBuilder(j1bVar.a).build();
            ttsSpanBuild.getClass();
            spannableString.setSpan(ttsSpanBuild, i12, i13, 33);
        }
        return spannableString;
    }

    public static AdError O(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorS = bxb.s(101, "Missing or invalid ad Unit ID configured for this ad source instance in the AdMob or Ad Manager UI.");
            Log.e("yzb", adErrorS.toString());
            return adErrorS;
        }
        if (!TextUtils.isEmpty(str2)) {
            return null;
        }
        AdError adErrorS2 = bxb.s(101, "Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.");
        Log.e("yzb", adErrorS2.toString());
        return adErrorS2;
    }

    public static AdError P(String str, String str2, String str3) {
        AdError adErrorO = O(str, str2);
        if (adErrorO != null) {
            return adErrorO;
        }
        if (!TextUtils.isEmpty(str3)) {
            return null;
        }
        AdError adErrorS = bxb.s(103, "Missing or invalid Mintegral bidding signal in this ad request.");
        adErrorS.toString();
        return adErrorS;
    }

    public static synchronized s1c c(Context context) {
        try {
            if (a == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                a = new s1c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static void d(boolean z) {
        if (z) {
            return;
        }
        l2c.o();
    }

    public static void e(boolean z, String str) {
        if (z) {
            return;
        }
        zg0.o(str);
    }

    public static void f(Object obj) {
        if (obj != null) {
            return;
        }
        l2c.o();
    }

    public static void g(Object obj, String str) {
        if (obj != null) {
            return;
        }
        zg0.o(str);
    }

    public static boolean h(hl7 hl7Var, wp3 wp3Var, int i2, sp3 sp3Var) {
        long jR = hl7Var.r();
        long j2 = jR >>> 16;
        if (j2 != i2) {
            return false;
        }
        boolean z = (j2 & 1) == 1;
        int i3 = (int) ((jR >> 12) & 15);
        int i4 = (int) ((jR >> 8) & 15);
        int i5 = (int) ((jR >> 4) & 15);
        int i6 = (int) ((jR >> 1) & 7);
        boolean z2 = (jR & 1) == 1;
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
            long jW = hl7Var.w();
            if (!z) {
                jW *= (long) wp3Var.c;
            }
            sp3Var.b = jW;
            int iD = D(i3, hl7Var);
            if (iD == -1 || iD > wp3Var.c) {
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
                    int iV = hl7Var.v();
                    if (i4 == 14) {
                        iV *= 10;
                    }
                    if (iV != i7) {
                        return false;
                    }
                } else if (hl7Var.q() * 1000 != i7) {
                    return false;
                }
            }
            int iQ = hl7Var.q();
            int i8 = hl7Var.b;
            byte[] bArr = hl7Var.a;
            int i9 = i8 - 1;
            int i10 = 0;
            for (int i11 = hl7Var.b; i11 < i9; i11++) {
                i10 = iya.l[i10 ^ (bArr[i11] & 255)];
            }
            int i12 = iya.a;
            return iQ == i10;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static final double i(int i2, int i3, int i4, int i5, Scale scale) {
        double d2 = ((double) i4) / ((double) i2);
        double d3 = ((double) i5) / ((double) i3);
        int i6 = e42.$EnumSwitchMapping$0[scale.ordinal()];
        if (i6 == 1) {
            return Math.max(d2, d3);
        }
        if (i6 == 2) {
            return Math.min(d2, d3);
        }
        l2c.g();
        return 0.0d;
    }

    public static int j(Context context, float f2) {
        Resources resources = context.getResources();
        if (resources == null) {
            return 0;
        }
        return (int) TypedValue.applyDimension(1, f2 + 0.5f, resources.getDisplayMetrics());
    }

    public static final Bitmap k(byte[] bArr, BitmapFactory.Options options) {
        try {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean l(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = d7b.a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        c7b c7bVarA = c7b.a(view);
        WeakReference weakReference2 = c7bVarA.c;
        if (weakReference2 == null || weakReference2.get() != keyEvent) {
            c7bVarA.c = new WeakReference(keyEvent);
            if (c7bVarA.b == null) {
                c7bVarA.b = new SparseArray();
            }
            SparseArray sparseArray = c7bVarA.b;
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                sparseArray.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
            }
            if (weakReference != null) {
                View view2 = (View) weakReference.get();
                if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                    return true;
                }
                throw dv9.d(size, arrayList);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fe  */
    public static boolean m(sl5 sl5Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue;
        if (sl5Var != null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                return sl5Var.superDispatchKeyEvent(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!n) {
                            try {
                                o = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            n = true;
                        }
                        Method method = o;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke == null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                WeakHashMap weakHashMap = d7b.a;
                if (Build.VERSION.SDK_INT < 28 ? c7b.a(decorView).b(decorView, keyEvent) : false) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (!(callback instanceof Dialog)) {
                if (view != null) {
                    WeakHashMap weakHashMap2 = d7b.a;
                    if (!(i2 >= 28 ? false : c7b.a(view).b(view, keyEvent))) {
                        if (sl5Var.superDispatchKeyEvent(keyEvent)) {
                        }
                    }
                } else if (sl5Var.superDispatchKeyEvent(keyEvent)) {
                }
                return true;
            }
            Dialog dialog = (Dialog) callback;
            if (!p) {
                try {
                    Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                    q = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused3) {
                }
                p = true;
            }
            Field field = q;
            if (field != null) {
                try {
                    onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                } catch (IllegalAccessException unused4) {
                    onKeyListener = null;
                }
            } else {
                onKeyListener = null;
            }
            if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            Window window2 = dialog.getWindow();
            if (window2.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView2 = window2.getDecorView();
            WeakHashMap weakHashMap3 = d7b.a;
            if (Build.VERSION.SDK_INT < 28 ? c7b.a(decorView2).b(decorView2, keyEvent) : false) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
        }
        return false;
    }

    public static void n(int i2, int i3, qc0 qc0Var) {
        int i4 = 1 << (i3 - 1);
        int i5 = (i2 & i4) != 0 ? 1 : 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i2 & i4) != 0 ? 1 : 0;
            if (i5 == i8) {
                i6++;
            } else {
                for (int i9 = 0; i9 < i6; i9++) {
                    int i10 = qc0Var.b;
                    qc0Var.b = i10 + 1;
                    qc0Var.a[i10] = (byte) i5;
                }
                qc0Var.getClass();
                i6 = 1;
                i5 = i8;
            }
            i4 >>= 1;
        }
        for (int i11 = 0; i11 < i6; i11++) {
            int i12 = qc0Var.b;
            qc0Var.b = i12 + 1;
            qc0Var.a[i12] = (byte) i5;
        }
        qc0Var.getClass();
    }

    public static InvocationHandler o() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = fi.d();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                kd4.k(e2);
                return null;
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static final Object p(Class cls, String str, Class[] clsArr, Object[] objArr, PackageManager packageManager) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(packageManager, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable unused) {
            Class superclass = cls.getSuperclass();
            if (superclass != null) {
                return p(superclass, str, clsArr, objArr, packageManager);
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static af4 q(BookDetailSeriesItem bookDetailSeriesItem) {
        StartPlay startPlay;
        bookDetailSeriesItem.getClass();
        String book_id = bookDetailSeriesItem.getBook_id();
        if (book_id != null) {
            startPlay = null;
        } else {
            HallBookBean book_info = bookDetailSeriesItem.getBook_info();
            if (book_info != null) {
                book_id = book_info.getBook_id();
                startPlay = null;
            } else {
                book_id = null;
                startPlay = null;
            }
        }
        int sort = bookDetailSeriesItem.getSort();
        StartPlay startPlay2 = startPlay;
        String name = bookDetailSeriesItem.getName();
        StartPlay start_play = startPlay2;
        String type = bookDetailSeriesItem.getType();
        HallBookBean book_info2 = bookDetailSeriesItem.getBook_info();
        Object book_pic = book_info2 != null ? book_info2.getBook_pic() : start_play;
        HallBookBean book_info3 = bookDetailSeriesItem.getBook_info();
        Object book_title = book_info3 != null ? book_info3.getBook_title() : start_play;
        HallBookBean book_info4 = bookDetailSeriesItem.getBook_info();
        long read_count = book_info4 != null ? book_info4.getRead_count() : 0L;
        HallBookBean book_info5 = bookDetailSeriesItem.getBook_info();
        long score = book_info5 != null ? book_info5.getScore() : 0L;
        HallBookBean book_info6 = bookDetailSeriesItem.getBook_info();
        int iIs_preview = book_info6 != null ? book_info6.is_preview() : 0;
        HallBookBean book_info7 = bookDetailSeriesItem.getBook_info();
        boolean have_trailer = book_info7 != null ? book_info7.getHave_trailer() : true;
        HallBookBean book_info8 = bookDetailSeriesItem.getBook_info();
        int book_type = book_info8 != null ? book_info8.getBook_type() : 0;
        HallBookBean book_info9 = bookDetailSeriesItem.getBook_info();
        Object t_book_id = book_info9 != null ? book_info9.getT_book_id() : start_play;
        HallBookBean book_info10 = bookDetailSeriesItem.getBook_info();
        Object book_mark = book_info10 != null ? book_info10.getBook_mark() : start_play;
        HallBookBean book_info11 = bookDetailSeriesItem.getBook_info();
        Object report = book_info11 != null ? book_info11.getReport() : start_play;
        HallBookBean book_info12 = bookDetailSeriesItem.getBook_info();
        if (book_info12 != null) {
            start_play = book_info12.getStart_play();
        }
        return new af4(book_id, sort, name, type, book_pic, book_title, read_count, score, iIs_preview, have_trailer, book_type, t_book_id, book_mark, report, start_play);
    }

    public static z87 r(Bundle bundle) {
        bundle.getClass();
        String string = bundle.getString("messageId", "");
        string.getClass();
        String string2 = bundle.getString("title", "");
        string2.getClass();
        String string3 = bundle.getString("content", "");
        string3.getClass();
        String string4 = bundle.getString("image", "");
        string4.getClass();
        String string5 = bundle.getString("btnContent");
        int i2 = bundle.getInt("uiStyle", 2);
        uc8 uc8Var = PushChannel.Companion;
        String string6 = bundle.getString("channelName", "");
        uc8Var.getClass();
        return new z87(string, string2, string3, string4, string5, i2, uc8.b(string6), bundle.getBoolean("noClear", true), bundle.getBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS), bundle.getBoolean("isCallType", false), bundle.getInt("tagUiType", 0), bundle.getInt("btnQuantity", 1), bundle.getString("btnContentSecond"), bundle.getInt("fullContentUiType", 0), bundle.getInt("pushType", 99), bundle.getInt("progressValue", 0), bundle.getBoolean("isSilent", true));
    }

    public static ActionMenuView s(Toolbar toolbar) {
        for (int i2 = 0; i2 < toolbar.getChildCount(); i2++) {
            View childAt = toolbar.getChildAt(i2);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    public static ImageButton t(Toolbar toolbar) {
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return null;
        }
        for (int i2 = 0; i2 < toolbar.getChildCount(); i2++) {
            View childAt = toolbar.getChildAt(i2);
            if (childAt instanceof ImageButton) {
                ImageButton imageButton = (ImageButton) childAt;
                if (imageButton.getDrawable() == navigationIcon) {
                    return imageButton;
                }
            }
        }
        return null;
    }

    public static b31 u(byte[] bArr) {
        byte[] bArr2;
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new b31(bArr, bArr.length, 2, (byte) 0);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = bArrCopyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b4 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b4;
            }
        }
        b31 b31Var = new b31(bArrCopyOf, bArrCopyOf.length, 2, (byte) 0);
        if (bArrCopyOf[0] == 31) {
            b31 b31Var2 = new b31(bArrCopyOf, bArrCopyOf.length, 2, (byte) 0);
            while (b31Var2.b() >= 16) {
                b31Var2.t(2);
                int i4 = b31Var2.i(14) & 16383;
                int iMin = Math.min(8 - b31Var.c, 14);
                int i5 = b31Var.c;
                int i6 = (8 - i5) - iMin;
                byte[] bArr3 = b31Var.d;
                int i7 = b31Var.b;
                byte b5 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr3[i7]);
                bArr3[i7] = b5;
                int i8 = 14 - iMin;
                bArr3[i7] = (byte) (b5 | ((i4 >>> i8) << i6));
                int i9 = i7 + 1;
                while (true) {
                    bArr2 = b31Var.d;
                    if (i8 > 8) {
                        bArr2[i9] = (byte) (i4 >>> (i8 - 8));
                        i8 -= 8;
                        i9++;
                    }
                }
                int i10 = 8 - i8;
                byte b6 = (byte) (bArr2[i9] & ((1 << i10) - 1));
                bArr2[i9] = b6;
                bArr2[i9] = (byte) (((i4 & ((1 << i8) - 1)) << i10) | b6);
                b31Var.t(14);
                b31Var.a();
            }
        }
        b31Var.p(bArrCopyOf, bArrCopyOf.length);
        return b31Var;
    }

    public static ArrayList v(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < materialToolbar.getChildCount(); i2++) {
            View childAt = materialToolbar.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.an9
    public float a(ViewGroup viewGroup, View view) {
        return view.getTranslationY();
    }

    public Matrix w(Matrix matrix, Rect rect, int i2, int i3, float f2, float f3) {
        x(matrix, rect, i2, i3, f2, f3, rect.width() / i2, rect.height() / i3);
        return matrix;
    }

    public abstract void x(Matrix matrix, Rect rect, int i2, int i3, float f2, float f3, float f4, float f5);

    public abstract void y(int i2);

    public abstract void z(Typeface typeface, boolean z);
}
