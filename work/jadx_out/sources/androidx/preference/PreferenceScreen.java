package androidx.preference;

import G.b;
import android.content.Context;
import android.util.AttributeSet;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, b.b(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle));
    }
}
