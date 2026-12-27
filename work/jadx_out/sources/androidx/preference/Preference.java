package androidx.preference;

import G.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.renderscript.R;
import i0.AbstractC1821b;
import i0.InterfaceC1820a;

/* loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* renamed from: k, reason: collision with root package name */
    public final Context f6357k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6358l;

    /* renamed from: m, reason: collision with root package name */
    public final CharSequence f6359m;

    /* renamed from: n, reason: collision with root package name */
    public final CharSequence f6360n;

    /* renamed from: o, reason: collision with root package name */
    public final String f6361o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f6362p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1820a f6363q;

    public Preference(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f6358l = Integer.MAX_VALUE;
        this.f6357k = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1821b.f21829f, i6, i7);
        obtainStyledAttributes.getResourceId(23, obtainStyledAttributes.getResourceId(0, 0));
        String string = obtainStyledAttributes.getString(26);
        this.f6361o = string == null ? obtainStyledAttributes.getString(6) : string;
        CharSequence text = obtainStyledAttributes.getText(34);
        this.f6359m = text == null ? obtainStyledAttributes.getText(4) : text;
        CharSequence text2 = obtainStyledAttributes.getText(33);
        this.f6360n = text2 == null ? obtainStyledAttributes.getText(7) : text2;
        this.f6358l = obtainStyledAttributes.getInt(28, obtainStyledAttributes.getInt(8, Integer.MAX_VALUE));
        if (obtainStyledAttributes.getString(22) == null) {
            obtainStyledAttributes.getString(13);
        }
        obtainStyledAttributes.getResourceId(27, obtainStyledAttributes.getResourceId(3, R.layout.preference));
        obtainStyledAttributes.getResourceId(35, obtainStyledAttributes.getResourceId(9, 0));
        obtainStyledAttributes.getBoolean(21, obtainStyledAttributes.getBoolean(2, true));
        boolean z5 = obtainStyledAttributes.getBoolean(30, obtainStyledAttributes.getBoolean(5, true));
        obtainStyledAttributes.getBoolean(29, obtainStyledAttributes.getBoolean(1, true));
        if (obtainStyledAttributes.getString(19) == null) {
            obtainStyledAttributes.getString(10);
        }
        obtainStyledAttributes.getBoolean(16, obtainStyledAttributes.getBoolean(16, z5));
        obtainStyledAttributes.getBoolean(17, obtainStyledAttributes.getBoolean(17, z5));
        if (obtainStyledAttributes.hasValue(18)) {
            this.f6362p = c(obtainStyledAttributes, 18);
        } else if (obtainStyledAttributes.hasValue(11)) {
            this.f6362p = c(obtainStyledAttributes, 11);
        }
        obtainStyledAttributes.getBoolean(31, obtainStyledAttributes.getBoolean(12, true));
        if (obtainStyledAttributes.hasValue(32)) {
            obtainStyledAttributes.getBoolean(32, obtainStyledAttributes.getBoolean(14, true));
        }
        obtainStyledAttributes.getBoolean(24, obtainStyledAttributes.getBoolean(15, false));
        obtainStyledAttributes.getBoolean(25, obtainStyledAttributes.getBoolean(25, true));
        obtainStyledAttributes.getBoolean(20, obtainStyledAttributes.getBoolean(20, false));
        obtainStyledAttributes.recycle();
    }

    public CharSequence a() {
        InterfaceC1820a interfaceC1820a = this.f6363q;
        if (interfaceC1820a != null) {
            return interfaceC1820a.k(this);
        }
        return this.f6360n;
    }

    public void b() {
    }

    public Object c(TypedArray typedArray, int i6) {
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i6 = preference2.f6358l;
        int i7 = this.f6358l;
        if (i7 != i6) {
            return i7 - i6;
        }
        CharSequence charSequence = preference2.f6359m;
        CharSequence charSequence2 = this.f6359m;
        if (charSequence2 == charSequence) {
            return 0;
        }
        if (charSequence2 == null) {
            return 1;
        }
        if (charSequence == null) {
            return -1;
        }
        return charSequence2.toString().compareToIgnoreCase(charSequence.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.f6359m;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence a6 = a();
        if (!TextUtils.isEmpty(a6)) {
            sb.append(a6);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.b(context, R.attr.preferenceStyle, android.R.attr.preferenceStyle), 0);
    }
}
