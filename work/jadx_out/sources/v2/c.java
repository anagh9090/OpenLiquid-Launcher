package v2;

import I2.C;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.renderscript.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final C2170b f24380a;

    /* renamed from: b, reason: collision with root package name */
    public final C2170b f24381b = new C2170b();

    /* renamed from: c, reason: collision with root package name */
    public final float f24382c;

    /* renamed from: d, reason: collision with root package name */
    public final float f24383d;
    public final float e;

    public c(Context context) {
        AttributeSet attributeSet;
        int i6;
        int i7;
        boolean z5;
        int intValue;
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        int intValue6;
        int intValue7;
        Locale locale;
        int next;
        Locale.Category unused;
        C2170b c2170b = new C2170b();
        int i8 = c2170b.f24364k;
        if (i8 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i8);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next == 2) {
                    if (TextUtils.equals(xml.getName(), "badge")) {
                        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                        attributeSet = asAttributeSet;
                        i6 = asAttributeSet.getStyleAttribute();
                    } else {
                        throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i8));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            i6 = 0;
        }
        if (i6 == 0) {
            i7 = R.style.Widget_MaterialComponents_Badge;
        } else {
            i7 = i6;
        }
        TypedArray g = C.g(context, attributeSet, AbstractC2111a.f24006a, R.attr.badgeStyle, i7, new int[0]);
        Resources resources = context.getResources();
        this.f24382c = g.getDimensionPixelSize(2, resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius));
        this.e = g.getDimensionPixelSize(4, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding));
        this.f24383d = g.getDimensionPixelSize(5, resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius));
        C2170b c2170b2 = this.f24381b;
        int i9 = c2170b.f24367n;
        c2170b2.f24367n = i9 == -2 ? 255 : i9;
        CharSequence charSequence = c2170b.f24371r;
        c2170b2.f24371r = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        C2170b c2170b3 = this.f24381b;
        int i10 = c2170b.f24372s;
        c2170b3.f24372s = i10 == 0 ? R.plurals.mtrl_badge_content_description : i10;
        int i11 = c2170b.f24373t;
        c2170b3.f24373t = i11 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i11;
        Boolean bool = c2170b.f24375v;
        if (bool != null && !bool.booleanValue()) {
            z5 = false;
        } else {
            z5 = true;
        }
        c2170b3.f24375v = Boolean.valueOf(z5);
        C2170b c2170b4 = this.f24381b;
        int i12 = c2170b.f24369p;
        c2170b4.f24369p = i12 == -2 ? g.getInt(8, 4) : i12;
        int i13 = c2170b.f24368o;
        if (i13 != -2) {
            this.f24381b.f24368o = i13;
        } else if (g.hasValue(9)) {
            this.f24381b.f24368o = g.getInt(9, 0);
        } else {
            this.f24381b.f24368o = -1;
        }
        C2170b c2170b5 = this.f24381b;
        Integer num = c2170b.f24365l;
        if (num == null) {
            intValue = e5.b.v(context, g, 0).getDefaultColor();
        } else {
            intValue = num.intValue();
        }
        c2170b5.f24365l = Integer.valueOf(intValue);
        Integer num2 = c2170b.f24366m;
        if (num2 != null) {
            this.f24381b.f24366m = num2;
        } else if (g.hasValue(3)) {
            this.f24381b.f24366m = Integer.valueOf(e5.b.v(context, g, 3).getDefaultColor());
        } else {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, AbstractC2111a.f24002F);
            obtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList v5 = e5.b.v(context, obtainStyledAttributes, 3);
            e5.b.v(context, obtainStyledAttributes, 4);
            e5.b.v(context, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            int i14 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
            obtainStyledAttributes.getResourceId(i14, 0);
            obtainStyledAttributes.getString(i14);
            obtainStyledAttributes.getBoolean(14, false);
            e5.b.v(context, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, 0.0f);
            obtainStyledAttributes.getFloat(8, 0.0f);
            obtainStyledAttributes.getFloat(9, 0.0f);
            obtainStyledAttributes.recycle();
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, AbstractC2111a.f24024u);
            obtainStyledAttributes2.hasValue(0);
            obtainStyledAttributes2.getFloat(0, 0.0f);
            obtainStyledAttributes2.recycle();
            this.f24381b.f24366m = Integer.valueOf(v5.getDefaultColor());
        }
        C2170b c2170b6 = this.f24381b;
        Integer num3 = c2170b.f24374u;
        if (num3 == null) {
            intValue2 = g.getInt(1, 8388661);
        } else {
            intValue2 = num3.intValue();
        }
        c2170b6.f24374u = Integer.valueOf(intValue2);
        C2170b c2170b7 = this.f24381b;
        Integer num4 = c2170b.f24376w;
        if (num4 == null) {
            intValue3 = g.getDimensionPixelOffset(6, 0);
        } else {
            intValue3 = num4.intValue();
        }
        c2170b7.f24376w = Integer.valueOf(intValue3);
        C2170b c2170b8 = this.f24381b;
        if (c2170b.f24376w == null) {
            intValue4 = g.getDimensionPixelOffset(10, 0);
        } else {
            intValue4 = c2170b.f24377x.intValue();
        }
        c2170b8.f24377x = Integer.valueOf(intValue4);
        C2170b c2170b9 = this.f24381b;
        Integer num5 = c2170b.f24378y;
        if (num5 == null) {
            intValue5 = g.getDimensionPixelOffset(7, c2170b9.f24376w.intValue());
        } else {
            intValue5 = num5.intValue();
        }
        c2170b9.f24378y = Integer.valueOf(intValue5);
        C2170b c2170b10 = this.f24381b;
        Integer num6 = c2170b.f24379z;
        if (num6 == null) {
            intValue6 = g.getDimensionPixelOffset(11, c2170b10.f24377x.intValue());
        } else {
            intValue6 = num6.intValue();
        }
        c2170b10.f24379z = Integer.valueOf(intValue6);
        C2170b c2170b11 = this.f24381b;
        Integer num7 = c2170b.f24362A;
        if (num7 == null) {
            intValue7 = 0;
        } else {
            intValue7 = num7.intValue();
        }
        c2170b11.f24362A = Integer.valueOf(intValue7);
        C2170b c2170b12 = this.f24381b;
        Integer num8 = c2170b.f24363B;
        c2170b12.f24363B = Integer.valueOf(num8 != null ? num8.intValue() : 0);
        g.recycle();
        Locale locale2 = c2170b.f24370q;
        if (locale2 == null) {
            C2170b c2170b13 = this.f24381b;
            if (Build.VERSION.SDK_INT >= 24) {
                unused = Locale.Category.FORMAT;
                locale = Locale.getDefault(Locale.Category.FORMAT);
            } else {
                locale = Locale.getDefault();
            }
            c2170b13.f24370q = locale;
        } else {
            this.f24381b.f24370q = locale2;
        }
        this.f24380a = c2170b;
    }
}
