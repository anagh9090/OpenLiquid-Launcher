package G;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f1231a;

    /* renamed from: b, reason: collision with root package name */
    public final Configuration f1232b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1233c;

    public j(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        int hashCode;
        this.f1231a = colorStateList;
        this.f1232b = configuration;
        if (theme == null) {
            hashCode = 0;
        } else {
            hashCode = theme.hashCode();
        }
        this.f1233c = hashCode;
    }
}
