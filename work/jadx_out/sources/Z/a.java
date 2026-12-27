package Z;

import android.text.Editable;
import androidx.emoji2.text.r;

/* loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f4149a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f4150b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f4151c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f4151c;
        if (cls != null) {
            return new r(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
