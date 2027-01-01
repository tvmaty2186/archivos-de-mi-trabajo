package io.adjoe.utils.widget.notification.htmlparser.sequencerenderer;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import defpackage.cx8;
import defpackage.dv9;
import io.adjoe.R;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.imageloader.AdjoeImageLoader;
import io.adjoe.utils.widget.notification.htmlparser.Sequence;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.ImageSequenceMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/SequenceRenderer;", "", "", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "sequences", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "imageLoader", "Lio/adjoe/executor/JoExecutorScope;", "exec", "Lkotlin/Function1;", "Landroid/text/SpannableString;", "", "onRender", "<init>", "(Ljava/util/List;Lio/adjoe/internal/imageloader/AdjoeImageLoader;Lio/adjoe/executor/JoExecutorScope;Lkotlin/jvm/functions/Function1;)V", "Landroid/app/Activity;", "activity", "renderSequence", "(Landroid/app/Activity;)V", "Companion", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SequenceRenderer {
    public final List a;
    public final AdjoeImageLoader b;
    public final JoExecutorScope c;
    public final Function1 d;
    public String e;
    public final ArrayList f;
    public SpannableString g;

    public SequenceRenderer(@NotNull List<? extends Sequence> list, @Nullable AdjoeImageLoader adjoeImageLoader, @NotNull JoExecutorScope joExecutorScope, @NotNull Function1<? super SpannableString, Unit> function1) {
        list.getClass();
        joExecutorScope.getClass();
        function1.getClass();
        this.a = list;
        this.b = adjoeImageLoader;
        this.c = joExecutorScope;
        this.d = function1;
        this.e = "";
        this.f = new ArrayList();
    }

    public static final void access$clearRenderer(SequenceRenderer sequenceRenderer) {
        sequenceRenderer.e = "";
        sequenceRenderer.f.clear();
    }

    public static final void access$updateSequence(final SequenceRenderer sequenceRenderer, Activity activity) {
        sequenceRenderer.getClass();
        SpannableString spannableString = new SpannableString(sequenceRenderer.e);
        ArrayList arrayList = sequenceRenderer.f;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Formatter formatter = (Formatter) obj;
            if (formatter instanceof Formatter.Bold) {
                Typeface typefaceB = cx8.b(R.font.bold, activity);
                if (typefaceB != null) {
                    Formatter.Bold bold = (Formatter.Bold) formatter;
                    spannableString.setSpan(new StyleSpan(typefaceB.getStyle()), bold.start, bold.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String, 33);
                }
            } else if (formatter instanceof Formatter.Color) {
                Formatter.Color color = (Formatter.Color) formatter;
                if (color.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_COLOR java.lang.String != null) {
                    spannableString.setSpan(new ForegroundColorSpan(color.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_COLOR java.lang.String.intValue()), color.start, color.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String, 33);
                }
            } else if (formatter instanceof Formatter.Image) {
                Formatter.Image image = (Formatter.Image) formatter;
                spannableString.setSpan(new CenteredImageSpan(image.drawable), image.start, image.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String, 18);
            }
        }
        sequenceRenderer.g = spannableString;
        sequenceRenderer.c.ui(new Function0<Unit>() { // from class: io.adjoe.utils.widget.notification.htmlparser.sequencerenderer.SequenceRenderer$updateSequence$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m704invoke() {
                SequenceRenderer sequenceRenderer2 = this.a;
                Function1 function1 = sequenceRenderer2.d;
                SpannableString spannableString2 = sequenceRenderer2.g;
                if (spannableString2 != null) {
                    function1.invoke(spannableString2);
                } else {
                    Intrinsics.h("renderedSequence");
                    throw null;
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m704invoke();
                return Unit.a;
            }
        });
    }

    public final void a(Activity activity, List list) {
        final SequenceRenderer sequenceRenderer = this;
        final Activity activity2 = activity;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Sequence sequence = (Sequence) it.next();
            int length = sequenceRenderer.e.length();
            final int i2 = length - 1;
            if (sequence instanceof Sequence.Text) {
                sequenceRenderer.e += ((Sequence.Text) sequence).value;
            } else if (sequence instanceof Sequence.Bold) {
                sequenceRenderer.a(activity2, ((Sequence.Bold) sequence).value.sequenceList);
                sequenceRenderer.f.add(new Formatter.Bold(i2, sequenceRenderer.e.length()));
            } else if (sequence instanceof Sequence.Color) {
                Sequence.Color color = (Sequence.Color) sequence;
                sequenceRenderer.a(activity2, color.value.sequenceList);
                sequenceRenderer.f.add(new Formatter.Color(i2, sequenceRenderer.e.length(), color.value.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_COLOR java.lang.String));
            } else {
                if (sequence instanceof Sequence.Image) {
                    final Sequence.Image image = (Sequence.Image) sequence;
                    ImageSequenceMapper.MapperSequence mapperSequence = image.value;
                    if (mapperSequence.drawable != null || mapperSequence.url != null) {
                        String strL = dv9.l(new StringBuilder(), sequenceRenderer.e, "%image%");
                        sequenceRenderer.e = strL;
                        final int length2 = strL.length();
                        ImageSequenceMapper.MapperSequence mapperSequence2 = image.value;
                        Drawable drawable = mapperSequence2.drawable;
                        if (drawable != null) {
                            drawable.setBounds(0, 0, mapperSequence2.width, mapperSequence2.height);
                            sequenceRenderer.f.add(new Formatter.Image(length, length2, drawable));
                        }
                        String str = image.value.url;
                        if (str != null) {
                            ColorDrawable colorDrawable = new ColorDrawable(activity2.getResources().getColor(android.R.color.transparent));
                            ImageSequenceMapper.MapperSequence mapperSequence3 = image.value;
                            colorDrawable.setBounds(0, 0, mapperSequence3.width, mapperSequence3.height);
                            final Formatter.Image image2 = new Formatter.Image(length, length2, colorDrawable);
                            sequenceRenderer.f.add(image2);
                            AdjoeImageLoader adjoeImageLoader = sequenceRenderer.b;
                            if (adjoeImageLoader != null) {
                                adjoeImageLoader.loadImage(str, Integer.valueOf(image.value.width), Integer.valueOf(image.value.height), new Function1<Bitmap, Unit>() { // from class: io.adjoe.utils.widget.notification.htmlparser.sequencerenderer.SequenceRenderer$imageSequenceOnCreate$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final void invoke(@NotNull final Bitmap bitmap) {
                                        bitmap.getClass();
                                        final SequenceRenderer sequenceRenderer2 = this.a;
                                        JoExecutorScope joExecutorScope = sequenceRenderer2.c;
                                        final Activity activity3 = activity2;
                                        final Sequence.Image image3 = image;
                                        final Formatter.Image image4 = image2;
                                        final int i3 = i2;
                                        final int i4 = length2;
                                        joExecutorScope.cpu(new Function0<Unit>() { // from class: io.adjoe.utils.widget.notification.htmlparser.sequencerenderer.SequenceRenderer$imageSequenceOnCreate$2$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m702invoke() {
                                                Bitmap bitmap2 = bitmap;
                                                Resources resources = activity3.getResources();
                                                resources.getClass();
                                                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap2);
                                                ImageSequenceMapper.MapperSequence mapperSequence4 = image3.value;
                                                bitmapDrawable.setBounds(0, 0, mapperSequence4.width, mapperSequence4.height);
                                                sequenceRenderer2.f.remove(image4);
                                                sequenceRenderer2.f.add(new Formatter.Image(i3 + 1, i4, bitmapDrawable));
                                                SequenceRenderer.access$updateSequence(sequenceRenderer2, activity3);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m702invoke();
                                                return Unit.a;
                                            }
                                        });
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Bitmap) obj);
                                        return Unit.a;
                                    }
                                }, new Function1<Exception, Unit>() { // from class: io.adjoe.utils.widget.notification.htmlparser.sequencerenderer.SequenceRenderer$imageSequenceOnCreate$2$2
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((Exception) obj);
                                        return Unit.a;
                                    }

                                    public final void invoke(@NotNull Exception exc) {
                                        exc.getClass();
                                    }
                                });
                            }
                        }
                    }
                }
                sequenceRenderer = this;
                activity2 = activity;
            }
        }
    }

    public final void renderSequence(@NotNull final Activity activity) {
        activity.getClass();
        this.c.cpu(new Function0<Unit>() { // from class: io.adjoe.utils.widget.notification.htmlparser.sequencerenderer.SequenceRenderer.renderSequence.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m703invoke() {
                SequenceRenderer.access$clearRenderer(SequenceRenderer.this);
                SequenceRenderer sequenceRenderer = SequenceRenderer.this;
                sequenceRenderer.a(activity, sequenceRenderer.a);
                SequenceRenderer.access$updateSequence(SequenceRenderer.this, activity);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m703invoke();
                return Unit.a;
            }
        });
    }
}
