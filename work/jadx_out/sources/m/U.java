package m;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: l, reason: collision with root package name */
    public static final RectF f22466l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f22467m = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f22468a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f22469b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f22470c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f22471d = -1.0f;
    public float e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f22472f = new int[0];
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f22473h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f22474i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f22475j;

    /* renamed from: k, reason: collision with root package name */
    public final T f22476k;

    static {
        new ConcurrentHashMap();
    }

    public U(TextView textView) {
        this.f22474i = textView;
        this.f22475j = textView.getContext();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            this.f22476k = new S();
        } else if (i6 >= 23) {
            this.f22476k = new Q();
        } else {
            this.f22476k = new T();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr) {
                if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i7 = 0; i7 < size; i7++) {
                    iArr2[i7] = ((Integer) arrayList.get(i7)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f22467m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, null)) != null) {
                method.setAccessible(true);
                concurrentHashMap.put(str, method);
            }
            return method;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object e(Object obj, String str, Object obj2) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception unused) {
            return obj2;
        }
    }

    public final void a() {
        int measuredWidth;
        if (f()) {
            if (this.f22469b) {
                if (this.f22474i.getMeasuredHeight() > 0 && this.f22474i.getMeasuredWidth() > 0) {
                    if (this.f22476k.b(this.f22474i)) {
                        measuredWidth = 1048576;
                    } else {
                        measuredWidth = (this.f22474i.getMeasuredWidth() - this.f22474i.getTotalPaddingLeft()) - this.f22474i.getTotalPaddingRight();
                    }
                    int height = (this.f22474i.getHeight() - this.f22474i.getCompoundPaddingBottom()) - this.f22474i.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = f22466l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = measuredWidth;
                                rectF.bottom = height;
                                float c6 = c(rectF);
                                if (c6 != this.f22474i.getTextSize()) {
                                    g(0, c6);
                                }
                            } finally {
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f22469b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence charSequence;
        int i6;
        StaticLayout staticLayout;
        StaticLayout.Builder obtain;
        StaticLayout.Builder alignment;
        StaticLayout.Builder lineSpacing;
        StaticLayout.Builder includePad;
        int breakStrategy;
        StaticLayout.Builder breakStrategy2;
        int hyphenationFrequency;
        StaticLayout.Builder hyphenationFrequency2;
        int i7;
        StaticLayout build;
        CharSequence transformation;
        int length = this.f22472f.length;
        if (length != 0) {
            int i8 = length - 1;
            int i9 = 1;
            int i10 = 0;
            while (i9 <= i8) {
                int i11 = (i9 + i8) / 2;
                int i12 = this.f22472f[i11];
                TextView textView = this.f22474i;
                CharSequence text = textView.getText();
                TransformationMethod transformationMethod = textView.getTransformationMethod();
                if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                    charSequence = transformation;
                } else {
                    charSequence = text;
                }
                int i13 = Build.VERSION.SDK_INT;
                int maxLines = textView.getMaxLines();
                TextPaint textPaint = this.f22473h;
                if (textPaint == null) {
                    this.f22473h = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.f22473h.set(textView.getPaint());
                this.f22473h.setTextSize(i12);
                Layout.Alignment alignment2 = (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
                int round = Math.round(rectF.right);
                if (i13 >= 23) {
                    obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f22473h, round);
                    alignment = obtain.setAlignment(alignment2);
                    lineSpacing = alignment.setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier());
                    includePad = lineSpacing.setIncludePad(textView.getIncludeFontPadding());
                    breakStrategy = textView.getBreakStrategy();
                    breakStrategy2 = includePad.setBreakStrategy(breakStrategy);
                    hyphenationFrequency = textView.getHyphenationFrequency();
                    hyphenationFrequency2 = breakStrategy2.setHyphenationFrequency(hyphenationFrequency);
                    if (maxLines == -1) {
                        i7 = Integer.MAX_VALUE;
                    } else {
                        i7 = maxLines;
                    }
                    hyphenationFrequency2.setMaxLines(i7);
                    try {
                        this.f22476k.a(obtain, textView);
                    } catch (ClassCastException unused) {
                    }
                    build = obtain.build();
                    staticLayout = build;
                    i6 = -1;
                } else {
                    i6 = -1;
                    staticLayout = new StaticLayout(charSequence, this.f22473h, round, alignment2, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
                }
                if ((maxLines != i6 && (staticLayout.getLineCount() > maxLines || staticLayout.getLineEnd(staticLayout.getLineCount() - 1) != charSequence.length())) || staticLayout.getHeight() > rectF.bottom) {
                    i10 = i11 - 1;
                    i8 = i10;
                } else {
                    int i14 = i11 + 1;
                    i10 = i9;
                    i9 = i14;
                }
            }
            return this.f22472f[i10];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final boolean f() {
        if (j() && this.f22468a != 0) {
            return true;
        }
        return false;
    }

    public final void g(int i6, float f6) {
        Resources resources;
        Context context = this.f22475j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        float applyDimension = TypedValue.applyDimension(i6, f6, resources.getDisplayMetrics());
        TextView textView = this.f22474i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f22469b = false;
                try {
                    Method d6 = d("nullLayouts");
                    if (d6 != null) {
                        d6.invoke(textView, null);
                    }
                } catch (Exception unused) {
                }
                if (!isInLayout) {
                    textView.requestLayout();
                } else {
                    textView.forceLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f22468a == 1) {
            if (!this.g || this.f22472f.length == 0) {
                int floor = ((int) Math.floor((this.e - this.f22471d) / this.f22470c)) + 1;
                int[] iArr = new int[floor];
                for (int i6 = 0; i6 < floor; i6++) {
                    iArr[i6] = Math.round((i6 * this.f22470c) + this.f22471d);
                }
                this.f22472f = b(iArr);
            }
            this.f22469b = true;
        } else {
            this.f22469b = false;
        }
        return this.f22469b;
    }

    public final boolean i() {
        boolean z5;
        if (this.f22472f.length > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.g = z5;
        if (z5) {
            this.f22468a = 1;
            this.f22471d = r0[0];
            this.e = r0[r1 - 1];
            this.f22470c = -1.0f;
        }
        return z5;
    }

    public final boolean j() {
        return !(this.f22474i instanceof AppCompatEditText);
    }

    public final void k(float f6, float f7, float f8) {
        if (f6 > 0.0f) {
            if (f7 > f6) {
                if (f8 > 0.0f) {
                    this.f22468a = 1;
                    this.f22471d = f6;
                    this.e = f7;
                    this.f22470c = f8;
                    this.g = false;
                    return;
                }
                throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
            }
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
    }
}
