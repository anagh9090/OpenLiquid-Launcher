package androidx.preference;

import G.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.bumptech.glide.manager.d;
import com.google.android.renderscript.R;
import i0.AbstractC1821b;
import i0.InterfaceC1820a;

/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* renamed from: r, reason: collision with root package name */
    public final CharSequence[] f6355r;

    /* renamed from: s, reason: collision with root package name */
    public final String f6356s;

    public ListPreference(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1821b.f21828d, i6, i7);
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(2);
        this.f6355r = textArray == null ? obtainStyledAttributes.getTextArray(0) : textArray;
        if (obtainStyledAttributes.getTextArray(3) == null) {
            obtainStyledAttributes.getTextArray(1);
        }
        if (obtainStyledAttributes.getBoolean(4, obtainStyledAttributes.getBoolean(4, false))) {
            if (d.f6852m == null) {
                d.f6852m = new d(15);
            }
            this.f6363q = d.f6852m;
            b();
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1821b.f21829f, i6, i7);
        String string = obtainStyledAttributes2.getString(33);
        this.f6356s = string == null ? obtainStyledAttributes2.getString(7) : string;
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        InterfaceC1820a interfaceC1820a = this.f6363q;
        if (interfaceC1820a != null) {
            return interfaceC1820a.k(this);
        }
        CharSequence a6 = super.a();
        String str = this.f6356s;
        if (str != null) {
            String format = String.format(str, "");
            if (!TextUtils.equals(format, a6)) {
                return format;
            }
        }
        return a6;
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i6) {
        return typedArray.getString(i6);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.b(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }

    public ListPreference(Context context) {
        this(context, null);
    }
}
