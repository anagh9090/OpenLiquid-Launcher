package I0;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class k extends c {

    /* renamed from: d, reason: collision with root package name */
    public final Pattern f1537d;

    public k() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f1537d = Pattern.compile("\\A\\d+");
    }

    @Override // I0.c
    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return true;
        }
        return false;
    }

    @Override // I0.c
    public final boolean b() {
        int i6;
        PackageInfo packageInfo;
        boolean b2 = super.b();
        if (b2 && (i6 = Build.VERSION.SDK_INT) < 29) {
            int i7 = H0.c.f1434a;
            if (i6 >= 26) {
                packageInfo = d.a();
            } else {
                try {
                    packageInfo = H0.c.a();
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    packageInfo = null;
                }
            }
            if (packageInfo == null) {
                return false;
            }
            Matcher matcher = this.f1537d.matcher(packageInfo.versionName);
            if (!matcher.find() || Integer.parseInt(packageInfo.versionName.substring(matcher.start(), matcher.end())) < 105) {
                return false;
            }
            return true;
        }
        return b2;
    }
}
