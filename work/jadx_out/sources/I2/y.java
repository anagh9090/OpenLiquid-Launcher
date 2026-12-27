package I2;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: l, reason: collision with root package name */
    public static final int f1667l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f1668m;

    /* renamed from: n, reason: collision with root package name */
    public static Constructor f1669n;

    /* renamed from: o, reason: collision with root package name */
    public static TextDirectionHeuristic f1670o;

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f1671a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f1672b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1673c;

    /* renamed from: d, reason: collision with root package name */
    public int f1674d;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1678j;
    public Layout.Alignment e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f, reason: collision with root package name */
    public int f1675f = Integer.MAX_VALUE;
    public float g = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public int f1676h = f1667l;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1677i = true;

    /* renamed from: k, reason: collision with root package name */
    public TextUtils.TruncateAt f1679k = null;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 23) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        f1667l = i6;
    }

    public y(CharSequence charSequence, TextPaint textPaint, int i6) {
        this.f1671a = charSequence;
        this.f1672b = textPaint;
        this.f1673c = i6;
        this.f1674d = charSequence.length();
    }

    public final StaticLayout a() {
        char c6;
        boolean z5;
        TextDirectionHeuristic textDirectionHeuristic;
        StaticLayout.Builder obtain;
        TextDirectionHeuristic textDirectionHeuristic2;
        StaticLayout build;
        if (this.f1671a == null) {
            this.f1671a = "";
        }
        int max = Math.max(0, this.f1673c);
        CharSequence charSequence = this.f1671a;
        int i6 = this.f1675f;
        TextPaint textPaint = this.f1672b;
        if (i6 == 1) {
            c6 = '\t';
            charSequence = TextUtils.ellipsize(charSequence, textPaint, max, this.f1679k);
        } else {
            c6 = '\t';
        }
        int min = Math.min(charSequence.length(), this.f1674d);
        this.f1674d = min;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 23) {
            if (this.f1678j && this.f1675f == 1) {
                this.e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
            obtain.setAlignment(this.e);
            obtain.setIncludePad(this.f1677i);
            if (this.f1678j) {
                textDirectionHeuristic2 = TextDirectionHeuristics.RTL;
            } else {
                textDirectionHeuristic2 = TextDirectionHeuristics.LTR;
            }
            obtain.setTextDirection(textDirectionHeuristic2);
            TextUtils.TruncateAt truncateAt = this.f1679k;
            if (truncateAt != null) {
                obtain.setEllipsize(truncateAt);
            }
            obtain.setMaxLines(this.f1675f);
            float f6 = this.g;
            if (f6 != 1.0f) {
                obtain.setLineSpacing(0.0f, f6);
            }
            if (this.f1675f > 1) {
                obtain.setHyphenationFrequency(this.f1676h);
            }
            build = obtain.build();
            return build;
        }
        if (!f1668m) {
            try {
                if (this.f1678j && i7 >= 23) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                } else {
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                }
                f1670o = textDirectionHeuristic;
                Class[] clsArr = new Class[13];
                clsArr[0] = CharSequence.class;
                Class cls = Integer.TYPE;
                clsArr[1] = cls;
                clsArr[2] = cls;
                clsArr[3] = TextPaint.class;
                clsArr[4] = cls;
                clsArr[5] = Layout.Alignment.class;
                clsArr[6] = TextDirectionHeuristic.class;
                Class cls2 = Float.TYPE;
                clsArr[7] = cls2;
                clsArr[8] = cls2;
                clsArr[c6] = Boolean.TYPE;
                clsArr[10] = TextUtils.TruncateAt.class;
                clsArr[11] = cls;
                clsArr[12] = cls;
                Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(clsArr);
                f1669n = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f1668m = true;
            } catch (Exception e) {
                throw new x(e);
            }
        }
        try {
            Constructor constructor = f1669n;
            constructor.getClass();
            Integer valueOf = Integer.valueOf(this.f1674d);
            Integer valueOf2 = Integer.valueOf(max);
            Layout.Alignment alignment = this.e;
            TextDirectionHeuristic textDirectionHeuristic3 = f1670o;
            textDirectionHeuristic3.getClass();
            Float valueOf3 = Float.valueOf(1.0f);
            Float valueOf4 = Float.valueOf(0.0f);
            Boolean valueOf5 = Boolean.valueOf(this.f1677i);
            Integer valueOf6 = Integer.valueOf(max);
            Integer valueOf7 = Integer.valueOf(this.f1675f);
            Object[] objArr = new Object[13];
            objArr[0] = charSequence;
            objArr[1] = 0;
            objArr[2] = valueOf;
            objArr[3] = textPaint;
            objArr[4] = valueOf2;
            objArr[5] = alignment;
            objArr[6] = textDirectionHeuristic3;
            objArr[7] = valueOf3;
            objArr[8] = valueOf4;
            objArr[c6] = valueOf5;
            objArr[10] = null;
            objArr[11] = valueOf6;
            objArr[12] = valueOf7;
            return (StaticLayout) constructor.newInstance(objArr);
        } catch (Exception e4) {
            throw new x(e4);
        }
    }
}
