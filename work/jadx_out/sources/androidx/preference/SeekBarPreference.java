package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.renderscript.R;
import i0.AbstractC1821b;

/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* renamed from: r, reason: collision with root package name */
    public final int f6364r;

    /* renamed from: s, reason: collision with root package name */
    public final int f6365s;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1821b.f21831i, R.attr.seekBarPreferenceStyle, 0);
        int i6 = obtainStyledAttributes.getInt(3, 0);
        int i7 = obtainStyledAttributes.getInt(1, 100);
        i7 = i7 < i6 ? i6 : i7;
        if (i7 != this.f6364r) {
            this.f6364r = i7;
        }
        int i8 = obtainStyledAttributes.getInt(4, 0);
        if (i8 != this.f6365s) {
            this.f6365s = Math.min(this.f6364r - i6, Math.abs(i8));
        }
        obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.getBoolean(5, false);
        obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i6) {
        return Integer.valueOf(typedArray.getInt(i6, 0));
    }
}
